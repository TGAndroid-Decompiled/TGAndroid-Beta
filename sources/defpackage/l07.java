package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class l07 extends MediaRouter2$TransferCallback {
    public final m07 a;

    public l07(m07 m07Var) {
        this.a = m07Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        m07 m07Var = this.a;
        b27 b27Var = (b27) m07Var.w.remove(routingController);
        if (b27Var != null) {
            t55 t55Var = (t55) m07Var.s.b;
            if (b27Var == t55Var.e) {
                j27 c = t55Var.c();
                if (t55Var.e() != c) {
                    t55Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = t55.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        j27 j27Var;
        m07 m07Var = this.a;
        m07Var.w.remove(routingController);
        if (routingController2 == m07Var.r.getSystemController()) {
            t55 t55Var = (t55) m07Var.s.b;
            j27 c = t55Var.c();
            if (t55Var.e() != c) {
                t55Var.j(c, 3);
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
        String id = ei6.g(selectedRoutes.get(0)).getId();
        m07Var.w.put(routingController2, new i07(m07Var, routingController2, id));
        t55 t55Var2 = (t55) m07Var.s.b;
        ArrayList arrayList = t55Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j27Var = (j27) obj;
                if (j27Var.c() == t55Var2.r && TextUtils.equals(id, j27Var.b)) {
                    break;
                }
            } else {
                j27Var = null;
                break;
            }
        }
        if (j27Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            t55Var2.j(j27Var, 3);
        }
        m07Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
