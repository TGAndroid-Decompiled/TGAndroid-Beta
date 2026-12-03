package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class fy6 extends MediaRouter2$TransferCallback {
    public final gy6 a;

    public fy6(gy6 gy6Var) {
        this.a = gy6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        gy6 gy6Var = this.a;
        wz6 wz6Var = (wz6) gy6Var.w.remove(routingController);
        if (wz6Var != null) {
            j35 j35Var = (j35) gy6Var.s.b;
            if (wz6Var == j35Var.e) {
                f07 c = j35Var.c();
                if (j35Var.e() != c) {
                    j35Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = j35.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        f07 f07Var;
        gy6 gy6Var = this.a;
        gy6Var.w.remove(routingController);
        if (routingController2 == gy6Var.r.getSystemController()) {
            j35 j35Var = (j35) gy6Var.s.b;
            f07 c = j35Var.c();
            if (j35Var.e() != c) {
                j35Var.j(c, 3);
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
        String id = nf6.f(selectedRoutes.get(0)).getId();
        gy6Var.w.put(routingController2, new cy6(gy6Var, routingController2, id));
        j35 j35Var2 = (j35) gy6Var.s.b;
        ArrayList arrayList = j35Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f07Var = (f07) obj;
                if (f07Var.c() == j35Var2.r && TextUtils.equals(id, f07Var.b)) {
                    break;
                }
            } else {
                f07Var = null;
                break;
            }
        }
        if (f07Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            j35Var2.j(f07Var, 3);
        }
        gy6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
