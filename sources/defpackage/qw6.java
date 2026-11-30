package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class qw6 extends MediaRouter2$TransferCallback {
    public final rw6 a;

    public qw6(rw6 rw6Var) {
        this.a = rw6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        rw6 rw6Var = this.a;
        gy6 gy6Var = (gy6) rw6Var.w.remove(routingController);
        if (gy6Var != null) {
            s15 s15Var = (s15) rw6Var.s.b;
            if (gy6Var == s15Var.e) {
                oy6 c = s15Var.c();
                if (s15Var.e() != c) {
                    s15Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = s15.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        oy6 oy6Var;
        rw6 rw6Var = this.a;
        rw6Var.w.remove(routingController);
        if (routingController2 == rw6Var.r.getSystemController()) {
            s15 s15Var = (s15) rw6Var.s.b;
            oy6 c = s15Var.c();
            if (s15Var.e() != c) {
                s15Var.j(c, 3);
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
        String id = wd6.f(selectedRoutes.get(0)).getId();
        rw6Var.w.put(routingController2, new nw6(rw6Var, routingController2, id));
        s15 s15Var2 = (s15) rw6Var.s.b;
        ArrayList arrayList = s15Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oy6Var = (oy6) obj;
                if (oy6Var.c() == s15Var2.r && TextUtils.equals(id, oy6Var.b)) {
                    break;
                }
            } else {
                oy6Var = null;
                break;
            }
        }
        if (oy6Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            s15Var2.j(oy6Var, 3);
        }
        rw6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
