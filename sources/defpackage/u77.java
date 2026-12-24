package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class u77 extends MediaRouter2$TransferCallback {
    public final v77 a;

    public u77(v77 v77Var) {
        this.a = v77Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        v77 v77Var = this.a;
        k97 k97Var = (k97) v77Var.w.remove(routingController);
        if (k97Var != null) {
            vb5 vb5Var = (vb5) v77Var.s.b;
            if (k97Var == vb5Var.e) {
                t97 c = vb5Var.c();
                if (vb5Var.e() != c) {
                    vb5Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = vb5.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        t97 t97Var;
        v77 v77Var = this.a;
        v77Var.w.remove(routingController);
        if (routingController2 == v77Var.r.getSystemController()) {
            vb5 vb5Var = (vb5) v77Var.s.b;
            t97 c = vb5Var.c();
            if (vb5Var.e() != c) {
                vb5Var.j(c, 3);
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
        String id = wo6.e(selectedRoutes.get(0)).getId();
        v77Var.w.put(routingController2, new r77(v77Var, routingController2, id));
        vb5 vb5Var2 = (vb5) v77Var.s.b;
        ArrayList arrayList = vb5Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t97Var = (t97) obj;
                if (t97Var.c() == vb5Var2.r && TextUtils.equals(id, t97Var.b)) {
                    break;
                }
            } else {
                t97Var = null;
                break;
            }
        }
        if (t97Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            vb5Var2.j(t97Var, 3);
        }
        v77Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
