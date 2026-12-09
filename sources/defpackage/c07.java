package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class c07 extends MediaRouter2$TransferCallback {
    public final d07 a;

    public c07(d07 d07Var) {
        this.a = d07Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        d07 d07Var = this.a;
        t17 t17Var = (t17) d07Var.w.remove(routingController);
        if (t17Var != null) {
            e55 e55Var = (e55) d07Var.s.b;
            if (t17Var == e55Var.e) {
                b27 c = e55Var.c();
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
        b27 b27Var;
        d07 d07Var = this.a;
        d07Var.w.remove(routingController);
        if (routingController2 == d07Var.r.getSystemController()) {
            e55 e55Var = (e55) d07Var.s.b;
            b27 c = e55Var.c();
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
        String id = jh6.f(selectedRoutes.get(0)).getId();
        d07Var.w.put(routingController2, new zz6(d07Var, routingController2, id));
        e55 e55Var2 = (e55) d07Var.s.b;
        ArrayList arrayList = e55Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                b27Var = (b27) obj;
                if (b27Var.c() == e55Var2.r && TextUtils.equals(id, b27Var.b)) {
                    break;
                }
            } else {
                b27Var = null;
                break;
            }
        }
        if (b27Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            e55Var2.j(b27Var, 3);
        }
        d07Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
