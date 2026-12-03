package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class hy6 extends MediaRouter2$TransferCallback {
    public final iy6 a;

    public hy6(iy6 iy6Var) {
        this.a = iy6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        iy6 iy6Var = this.a;
        xz6 xz6Var = (xz6) iy6Var.w.remove(routingController);
        if (xz6Var != null) {
            l35 l35Var = (l35) iy6Var.s.b;
            if (xz6Var == l35Var.e) {
                g07 c = l35Var.c();
                if (l35Var.e() != c) {
                    l35Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = l35.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        g07 g07Var;
        iy6 iy6Var = this.a;
        iy6Var.w.remove(routingController);
        if (routingController2 == iy6Var.r.getSystemController()) {
            l35 l35Var = (l35) iy6Var.s.b;
            g07 c = l35Var.c();
            if (l35Var.e() != c) {
                l35Var.j(c, 3);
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
        String id = pf6.f(selectedRoutes.get(0)).getId();
        iy6Var.w.put(routingController2, new ey6(iy6Var, routingController2, id));
        l35 l35Var2 = (l35) iy6Var.s.b;
        ArrayList arrayList = l35Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                g07Var = (g07) obj;
                if (g07Var.c() == l35Var2.r && TextUtils.equals(id, g07Var.b)) {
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
            l35Var2.j(g07Var, 3);
        }
        iy6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
