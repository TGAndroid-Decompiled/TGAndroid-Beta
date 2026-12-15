package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class p07 extends MediaRouter2$TransferCallback {
    public final q07 a;

    public p07(q07 q07Var) {
        this.a = q07Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        q07 q07Var = this.a;
        f27 f27Var = (f27) q07Var.w.remove(routingController);
        if (f27Var != null) {
            w55 w55Var = (w55) q07Var.s.b;
            if (f27Var == w55Var.e) {
                n27 c = w55Var.c();
                if (w55Var.e() != c) {
                    w55Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = w55.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        n27 n27Var;
        q07 q07Var = this.a;
        q07Var.w.remove(routingController);
        if (routingController2 == q07Var.r.getSystemController()) {
            w55 w55Var = (w55) q07Var.s.b;
            n27 c = w55Var.c();
            if (w55Var.e() != c) {
                w55Var.j(c, 3);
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
        String id = hi6.g(selectedRoutes.get(0)).getId();
        q07Var.w.put(routingController2, new m07(q07Var, routingController2, id));
        w55 w55Var2 = (w55) q07Var.s.b;
        ArrayList arrayList = w55Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                n27Var = (n27) obj;
                if (n27Var.c() == w55Var2.r && TextUtils.equals(id, n27Var.b)) {
                    break;
                }
            } else {
                n27Var = null;
                break;
            }
        }
        if (n27Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            w55Var2.j(n27Var, 3);
        }
        q07Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
