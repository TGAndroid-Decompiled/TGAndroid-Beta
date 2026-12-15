package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class o07 extends MediaRouter2$TransferCallback {
    public final p07 a;

    public o07(p07 p07Var) {
        this.a = p07Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        p07 p07Var = this.a;
        e27 e27Var = (e27) p07Var.w.remove(routingController);
        if (e27Var != null) {
            v55 v55Var = (v55) p07Var.s.b;
            if (e27Var == v55Var.e) {
                m27 c = v55Var.c();
                if (v55Var.e() != c) {
                    v55Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = v55.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        m27 m27Var;
        p07 p07Var = this.a;
        p07Var.w.remove(routingController);
        if (routingController2 == p07Var.r.getSystemController()) {
            v55 v55Var = (v55) p07Var.s.b;
            m27 c = v55Var.c();
            if (v55Var.e() != c) {
                v55Var.j(c, 3);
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
        String id = gi6.g(selectedRoutes.get(0)).getId();
        p07Var.w.put(routingController2, new l07(p07Var, routingController2, id));
        v55 v55Var2 = (v55) p07Var.s.b;
        ArrayList arrayList = v55Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m27Var = (m27) obj;
                if (m27Var.c() == v55Var2.r && TextUtils.equals(id, m27Var.b)) {
                    break;
                }
            } else {
                m27Var = null;
                break;
            }
        }
        if (m27Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            v55Var2.j(m27Var, 3);
        }
        p07Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
