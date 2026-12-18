package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class i67 extends MediaRouter2$TransferCallback {
    public final j67 a;

    public i67(j67 j67Var) {
        this.a = j67Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        j67 j67Var = this.a;
        z77 z77Var = (z77) j67Var.w.remove(routingController);
        if (z77Var != null) {
            la5 la5Var = (la5) j67Var.s.b;
            if (z77Var == la5Var.e) {
                h87 c = la5Var.c();
                if (la5Var.e() != c) {
                    la5Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = la5.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        h87 h87Var;
        j67 j67Var = this.a;
        j67Var.w.remove(routingController);
        if (routingController2 == j67Var.r.getSystemController()) {
            la5 la5Var = (la5) j67Var.s.b;
            h87 c = la5Var.c();
            if (la5Var.e() != c) {
                la5Var.j(c, 3);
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
        String id = nn6.e(selectedRoutes.get(0)).getId();
        j67Var.w.put(routingController2, new f67(j67Var, routingController2, id));
        la5 la5Var2 = (la5) j67Var.s.b;
        ArrayList arrayList = la5Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                h87Var = (h87) obj;
                if (h87Var.c() == la5Var2.r && TextUtils.equals(id, h87Var.b)) {
                    break;
                }
            } else {
                h87Var = null;
                break;
            }
        }
        if (h87Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            la5Var2.j(h87Var, 3);
        }
        j67Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
