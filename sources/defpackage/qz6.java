package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class qz6 extends MediaRouter2$TransferCallback {
    public final rz6 a;

    public qz6(rz6 rz6Var) {
        this.a = rz6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        rz6 rz6Var = this.a;
        h17 h17Var = (h17) rz6Var.w.remove(routingController);
        if (h17Var != null) {
            e55 e55Var = (e55) rz6Var.s.b;
            if (h17Var == e55Var.e) {
                p17 c = e55Var.c();
                if (e55Var.e() != c) {
                    e55Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = e55.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        p17 p17Var;
        rz6 rz6Var = this.a;
        rz6Var.w.remove(routingController);
        if (routingController2 == rz6Var.r.getSystemController()) {
            e55 e55Var = (e55) rz6Var.s.b;
            p17 c = e55Var.c();
            if (e55Var.e() != c) {
                e55Var.j(c, 3);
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
        String id = ih6.f(selectedRoutes.get(0)).getId();
        rz6Var.w.put(routingController2, new nz6(rz6Var, routingController2, id));
        e55 e55Var2 = (e55) rz6Var.s.b;
        ArrayList arrayList = e55Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p17Var = (p17) obj;
                if (p17Var.c() == e55Var2.r && TextUtils.equals(id, p17Var.b)) {
                    break;
                }
            } else {
                p17Var = null;
                break;
            }
        }
        if (p17Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            e55Var2.j(p17Var, 3);
        }
        rz6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
