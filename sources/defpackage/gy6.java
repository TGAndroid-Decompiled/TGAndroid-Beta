package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class gy6 extends MediaRouter2$TransferCallback {
    public final hy6 a;

    public gy6(hy6 hy6Var) {
        this.a = hy6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        hy6 hy6Var = this.a;
        xz6 xz6Var = (xz6) hy6Var.w.remove(routingController);
        if (xz6Var != null) {
            k35 k35Var = (k35) hy6Var.s.b;
            if (xz6Var == k35Var.e) {
                g07 c = k35Var.c();
                if (k35Var.e() != c) {
                    k35Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = k35.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        g07 g07Var;
        hy6 hy6Var = this.a;
        hy6Var.w.remove(routingController);
        if (routingController2 == hy6Var.r.getSystemController()) {
            k35 k35Var = (k35) hy6Var.s.b;
            g07 c = k35Var.c();
            if (k35Var.e() != c) {
                k35Var.j(c, 3);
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
        String id = of6.f(selectedRoutes.get(0)).getId();
        hy6Var.w.put(routingController2, new dy6(hy6Var, routingController2, id));
        k35 k35Var2 = (k35) hy6Var.s.b;
        ArrayList arrayList = k35Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                g07Var = (g07) obj;
                if (g07Var.c() == k35Var2.r && TextUtils.equals(id, g07Var.b)) {
                    break;
                }
            } else {
                g07Var = null;
                break;
            }
        }
        if (g07Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            k35Var2.j(g07Var, 3);
        }
        hy6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
