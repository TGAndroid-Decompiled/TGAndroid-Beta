package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class r07 extends MediaRouter2$TransferCallback {
    public final s07 a;

    public r07(s07 s07Var) {
        this.a = s07Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        s07 s07Var = this.a;
        h27 h27Var = (h27) s07Var.w.remove(routingController);
        if (h27Var != null) {
            y55 y55Var = (y55) s07Var.s.b;
            if (h27Var == y55Var.e) {
                p27 c = y55Var.c();
                if (y55Var.e() != c) {
                    y55Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = y55.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        p27 p27Var;
        s07 s07Var = this.a;
        s07Var.w.remove(routingController);
        if (routingController2 == s07Var.r.getSystemController()) {
            y55 y55Var = (y55) s07Var.s.b;
            p27 c = y55Var.c();
            if (y55Var.e() != c) {
                y55Var.j(c, 3);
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
        String id = ji6.g(selectedRoutes.get(0)).getId();
        s07Var.w.put(routingController2, new o07(s07Var, routingController2, id));
        y55 y55Var2 = (y55) s07Var.s.b;
        ArrayList arrayList = y55Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p27Var = (p27) obj;
                if (p27Var.c() == y55Var2.r && TextUtils.equals(id, p27Var.b)) {
                    break;
                }
            } else {
                p27Var = null;
                break;
            }
        }
        if (p27Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            y55Var2.j(p27Var, 3);
        }
        s07Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
