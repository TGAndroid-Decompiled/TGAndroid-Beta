package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class q07 extends MediaRouter2$TransferCallback {
    public final r07 a;

    public q07(r07 r07Var) {
        this.a = r07Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        r07 r07Var = this.a;
        f27 f27Var = (f27) r07Var.w.remove(routingController);
        if (f27Var != null) {
            m75 m75Var = (m75) r07Var.s.b;
            if (f27Var == m75Var.e) {
                o27 c = m75Var.c();
                if (m75Var.e() != c) {
                    m75Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = m75.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        o27 o27Var;
        r07 r07Var = this.a;
        r07Var.w.remove(routingController);
        if (routingController2 == r07Var.r.getSystemController()) {
            m75 m75Var = (m75) r07Var.s.b;
            o27 c = m75Var.c();
            if (m75Var.e() != c) {
                m75Var.j(c, 3);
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
        String id = ji6.f(selectedRoutes.get(0)).getId();
        r07Var.w.put(routingController2, new n07(r07Var, routingController2, id));
        m75 m75Var2 = (m75) r07Var.s.b;
        ArrayList arrayList = m75Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                o27Var = (o27) obj;
                if (o27Var.c() == m75Var2.r && TextUtils.equals(id, o27Var.b)) {
                    break;
                }
            } else {
                o27Var = null;
                break;
            }
        }
        if (o27Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            m75Var2.j(o27Var, 3);
        }
        r07Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
