package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class ox6 extends MediaRouter2$TransferCallback {
    public final px6 a;

    public ox6(px6 px6Var) {
        this.a = px6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        px6 px6Var = this.a;
        ez6 ez6Var = (ez6) px6Var.w.remove(routingController);
        if (ez6Var != null) {
            q25 q25Var = (q25) px6Var.s.a;
            if (ez6Var == q25Var.e) {
                nz6 c = q25Var.c();
                if (q25Var.e() != c) {
                    q25Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = q25.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        nz6 nz6Var;
        px6 px6Var = this.a;
        px6Var.w.remove(routingController);
        if (routingController2 == px6Var.r.getSystemController()) {
            q25 q25Var = (q25) px6Var.s.a;
            nz6 c = q25Var.c();
            if (q25Var.e() != c) {
                q25Var.j(c, 3);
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
        String id = ue6.f(selectedRoutes.get(0)).getId();
        px6Var.w.put(routingController2, new lx6(px6Var, routingController2, id));
        q25 q25Var2 = (q25) px6Var.s.a;
        ArrayList arrayList = q25Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                nz6Var = (nz6) obj;
                if (nz6Var.c() == q25Var2.r && TextUtils.equals(id, nz6Var.b)) {
                    break;
                }
            } else {
                nz6Var = null;
                break;
            }
        }
        if (nz6Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            q25Var2.j(nz6Var, 3);
        }
        px6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
