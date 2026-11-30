package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class nv6 extends MediaRouter2$TransferCallback {
    public final ov6 a;

    public nv6(ov6 ov6Var) {
        this.a = ov6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        ov6 ov6Var = this.a;
        ex6 ex6Var = (ex6) ov6Var.w.remove(routingController);
        if (ex6Var != null) {
            x05 x05Var = (x05) ov6Var.s.b;
            if (ex6Var == x05Var.e) {
                nx6 c = x05Var.c();
                if (x05Var.e() != c) {
                    x05Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = x05.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        nx6 nx6Var;
        ov6 ov6Var = this.a;
        ov6Var.w.remove(routingController);
        if (routingController2 == ov6Var.r.getSystemController()) {
            x05 x05Var = (x05) ov6Var.s.b;
            nx6 c = x05Var.c();
            if (x05Var.e() != c) {
                x05Var.j(c, 3);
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
        String id = wr6.c(selectedRoutes.get(0)).getId();
        ov6Var.w.put(routingController2, new kv6(ov6Var, routingController2, id));
        x05 x05Var2 = (x05) ov6Var.s.b;
        ArrayList arrayList = x05Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                nx6Var = (nx6) obj;
                if (nx6Var.c() == x05Var2.r && TextUtils.equals(id, nx6Var.b)) {
                    break;
                }
            } else {
                nx6Var = null;
                break;
            }
        }
        if (nx6Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            x05Var2.j(nx6Var, 3);
        }
        ov6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
