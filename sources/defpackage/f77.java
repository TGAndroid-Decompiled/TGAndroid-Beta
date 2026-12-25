package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class f77 extends MediaRouter2$TransferCallback {
    public final g77 a;

    public f77(g77 g77Var) {
        this.a = g77Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        g77 g77Var = this.a;
        v87 v87Var = (v87) g77Var.w.remove(routingController);
        if (v87Var != null) {
            sb5 sb5Var = (sb5) g77Var.s.b;
            if (v87Var == sb5Var.e) {
                e97 c = sb5Var.c();
                if (sb5Var.e() != c) {
                    sb5Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = sb5.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        e97 e97Var;
        g77 g77Var = this.a;
        g77Var.w.remove(routingController);
        if (routingController2 == g77Var.r.getSystemController()) {
            sb5 sb5Var = (sb5) g77Var.s.b;
            e97 c = sb5Var.c();
            if (sb5Var.e() != c) {
                sb5Var.j(c, 3);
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
        String id = to6.f(selectedRoutes.get(0)).getId();
        g77Var.w.put(routingController2, new c77(g77Var, routingController2, id));
        sb5 sb5Var2 = (sb5) g77Var.s.b;
        ArrayList arrayList = sb5Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e97Var = (e97) obj;
                if (e97Var.c() == sb5Var2.r && TextUtils.equals(id, e97Var.b)) {
                    break;
                }
            } else {
                e97Var = null;
                break;
            }
        }
        if (e97Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            sb5Var2.j(e97Var, 3);
        }
        g77Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
