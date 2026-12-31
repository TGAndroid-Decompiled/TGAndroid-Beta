package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class ay6 extends MediaRouter2$TransferCallback {
    public final by6 a;

    public ay6(by6 by6Var) {
        this.a = by6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        by6 by6Var = this.a;
        pz6 pz6Var = (pz6) by6Var.w.remove(routingController);
        if (pz6Var != null) {
            t45 t45Var = (t45) by6Var.s.b;
            if (pz6Var == t45Var.e) {
                xz6 c = t45Var.c();
                if (t45Var.e() != c) {
                    t45Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = t45.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        xz6 xz6Var;
        by6 by6Var = this.a;
        by6Var.w.remove(routingController);
        if (routingController2 == by6Var.r.getSystemController()) {
            t45 t45Var = (t45) by6Var.s.b;
            xz6 c = t45Var.c();
            if (t45Var.e() != c) {
                t45Var.j(c, 3);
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
        String id = qf6.f(selectedRoutes.get(0)).getId();
        by6Var.w.put(routingController2, new xx6(by6Var, routingController2, id));
        t45 t45Var2 = (t45) by6Var.s.b;
        ArrayList arrayList = t45Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xz6Var = (xz6) obj;
                if (xz6Var.c() == t45Var2.r && TextUtils.equals(id, xz6Var.b)) {
                    break;
                }
            } else {
                xz6Var = null;
                break;
            }
        }
        if (xz6Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            t45Var2.j(xz6Var, 3);
        }
        by6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
