package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class n77 extends MediaRouter2$TransferCallback {
    public final o77 a;

    public n77(o77 o77Var) {
        this.a = o77Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        o77 o77Var = this.a;
        d97 d97Var = (d97) o77Var.w.remove(routingController);
        if (d97Var != null) {
            pb5 pb5Var = (pb5) o77Var.s.b;
            if (d97Var == pb5Var.e) {
                l97 c = pb5Var.c();
                if (pb5Var.e() != c) {
                    pb5Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = pb5.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        l97 l97Var;
        o77 o77Var = this.a;
        o77Var.w.remove(routingController);
        if (routingController2 == o77Var.r.getSystemController()) {
            pb5 pb5Var = (pb5) o77Var.s.b;
            l97 c = pb5Var.c();
            if (pb5Var.e() != c) {
                pb5Var.j(c, 3);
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
        String id = po6.f(selectedRoutes.get(0)).getId();
        o77Var.w.put(routingController2, new k77(o77Var, routingController2, id));
        pb5 pb5Var2 = (pb5) o77Var.s.b;
        ArrayList arrayList = pb5Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l97Var = (l97) obj;
                if (l97Var.c() == pb5Var2.r && TextUtils.equals(id, l97Var.b)) {
                    break;
                }
            } else {
                l97Var = null;
                break;
            }
        }
        if (l97Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            pb5Var2.j(l97Var, 3);
        }
        o77Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
