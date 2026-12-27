package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cp6 implements ohe, ve {
    public final byte a;
    public final wp6 b;

    public cp6(wp6 wp6Var, byte b) {
        this.a = b;
        this.b = wp6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wp6 wp6Var = this.b;
        lce lceVar = (lce) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = lceVar.d;
        if (i != 1 && lceVar.c != wp6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wp6Var.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131752637, null);
                alertDialog$Builder.a.X = qo6.M0(2131752638, null);
                alertDialog$Builder.j(qo6.M0(2131745885, null), new cp6(wp6Var, (byte) 3));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                wp6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (wp6Var.x != null && lceVar.c != wp6Var.f) {
            wp6Var.x = null;
            wp6Var.a.j3.O(true);
        } else {
            xp6 xp6Var = new xp6(8);
            TLRPC.GeoPoint geoPoint = wp6Var.x;
            if (geoPoint != null) {
                ?? tLObject = new TLObject();
                tLObject.address = wp6Var.y;
                TLRPC.GeoPoint geoPoint2 = wp6Var.x;
                tLObject.geo_point = geoPoint2;
                xp6Var.L0 = tLObject;
                geoPoint = geoPoint2;
            }
            xp6Var.P0 = new j04(wp6Var, xp6Var, (byte) 25);
            if (geoPoint == null && !TextUtils.isEmpty(wp6Var.y)) {
                df dfVar = new df(3, null, wp6Var.getParentActivity());
                dfVar.m0 = false;
                dfVar.r(200L);
                Utilities.g.b(new ap6(wp6Var, xp6Var, dfVar));
                return;
            }
            wp6Var.presentFragment(xp6Var);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        wp6 wp6Var = this.b;
        switch (b) {
            case 1:
                wp6Var.j0();
                return;
            case 2:
                wp6Var.finishFragment();
                return;
            default:
                wp6Var.b.b(true);
                TLRPC.UserFull c2 = wp6Var.getMessagesController().c2(wp6Var.getUserConfig().e());
                TLMethod<?> tLMethod = new TLMethod<>();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                wp6Var.getConnectionsManager().sendRequest(tLMethod, new jp6(wp6Var, (byte) 1));
                return;
        }
    }
}
