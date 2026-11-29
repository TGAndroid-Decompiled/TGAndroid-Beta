package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class hw6 extends MediaRouter2$TransferCallback {
    public final iw6 a;

    public hw6(iw6 iw6Var) {
        this.a = iw6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        iw6 iw6Var = this.a;
        yx6 yx6Var = (yx6) iw6Var.w.remove(routingController);
        if (yx6Var != null) {
            t15 t15Var = (t15) iw6Var.s.b;
            if (yx6Var == t15Var.e) {
                gy6 c = t15Var.c();
                if (t15Var.e() != c) {
                    t15Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = t15.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        gy6 gy6Var;
        iw6 iw6Var = this.a;
        iw6Var.w.remove(routingController);
        if (routingController2 == iw6Var.r.getSystemController()) {
            t15 t15Var = (t15) iw6Var.s.b;
            gy6 c = t15Var.c();
            if (t15Var.e() != c) {
                t15Var.j(c, 3);
                return;
            }
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "Selected routes are empty. This shouldn't happen.");
            return;
        }
        int i = 0;
        String id = mo6.e(selectedRoutes.get(0)).getId();
        iw6Var.w.put(routingController2, new ew6(iw6Var, routingController2, id));
        t15 t15Var2 = (t15) iw6Var.s.b;
        ArrayList arrayList = t15Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gy6Var = (gy6) obj;
                if (gy6Var.c() == t15Var2.r && TextUtils.equals(id, gy6Var.b)) {
                    break;
                }
            } else {
                gy6Var = null;
                break;
            }
        }
        if (gy6Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            t15Var2.j(gy6Var, 3);
        }
        iw6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
