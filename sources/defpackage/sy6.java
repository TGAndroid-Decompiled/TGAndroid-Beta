package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class sy6 extends MediaRouter2$TransferCallback {
    public final ty6 a;

    public sy6(ty6 ty6Var) {
        this.a = ty6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        ty6 ty6Var = this.a;
        i07 i07Var = (i07) ty6Var.w.remove(routingController);
        if (i07Var != null) {
            t35 t35Var = (t35) ty6Var.s.a;
            if (i07Var == t35Var.e) {
                r07 c = t35Var.c();
                if (t35Var.e() != c) {
                    t35Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = t35.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        r07 r07Var;
        ty6 ty6Var = this.a;
        ty6Var.w.remove(routingController);
        if (routingController2 == ty6Var.r.getSystemController()) {
            t35 t35Var = (t35) ty6Var.s.a;
            r07 c = t35Var.c();
            if (t35Var.e() != c) {
                t35Var.j(c, 3);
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
        String id = zf6.f(selectedRoutes.get(0)).getId();
        ty6Var.w.put(routingController2, new py6(ty6Var, routingController2, id));
        t35 t35Var2 = (t35) ty6Var.s.a;
        ArrayList arrayList = t35Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r07Var = (r07) obj;
                if (r07Var.c() == t35Var2.r && TextUtils.equals(id, r07Var.b)) {
                    break;
                }
            } else {
                r07Var = null;
                break;
            }
        }
        if (r07Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            t35Var2.j(r07Var, 3);
        }
        ty6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
