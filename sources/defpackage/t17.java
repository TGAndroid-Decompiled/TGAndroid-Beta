package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class t17 extends MediaRouter2$TransferCallback {
    public final u17 a;

    public t17(u17 u17Var) {
        this.a = u17Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        u17 u17Var = this.a;
        k37 k37Var = (k37) u17Var.w.remove(routingController);
        if (k37Var != null) {
            h65 h65Var = (h65) u17Var.s.b;
            if (k37Var == h65Var.e) {
                s37 c = h65Var.c();
                if (h65Var.e() != c) {
                    h65Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = h65.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        s37 s37Var;
        u17 u17Var = this.a;
        u17Var.w.remove(routingController);
        if (routingController2 == u17Var.r.getSystemController()) {
            h65 h65Var = (h65) u17Var.s.b;
            s37 c = h65Var.c();
            if (h65Var.e() != c) {
                h65Var.j(c, 3);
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
        String id = vi6.f(selectedRoutes.get(0)).getId();
        u17Var.w.put(routingController2, new q17(u17Var, routingController2, id));
        h65 h65Var2 = (h65) u17Var.s.b;
        ArrayList arrayList = h65Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                s37Var = (s37) obj;
                if (s37Var.c() == h65Var2.r && TextUtils.equals(id, s37Var.b)) {
                    break;
                }
            } else {
                s37Var = null;
                break;
            }
        }
        if (s37Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            h65Var2.j(s37Var, 3);
        }
        u17Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
