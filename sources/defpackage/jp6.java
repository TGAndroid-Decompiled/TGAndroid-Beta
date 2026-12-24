package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jp6 implements iyc, we {
    public final byte a;
    public final dq6 b;

    public jp6(dq6 dq6Var, byte b) {
        this.a = b;
        this.b = dq6Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dq6 dq6Var = this.b;
        htc htcVar = (htc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = htcVar.d;
        if (i != 1 && htcVar.c != dq6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dq6Var.getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131752637, null);
                alertDialog$Builder.a.X = xo6.M0(2131752638, null);
                alertDialog$Builder.j(xo6.M0(2131745882, null), new jp6(dq6Var, (byte) 3));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                dq6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (dq6Var.x != null && htcVar.c != dq6Var.f) {
            dq6Var.x = null;
            dq6Var.a.j3.O(true);
        } else {
            eq6 eq6Var = new eq6(8);
            TLRPC.GeoPoint geoPoint = dq6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = dq6Var.y;
                TLRPC.GeoPoint geoPoint2 = dq6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                eq6Var.L0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            eq6Var.P0 = new x44(dq6Var, eq6Var, (byte) 24);
            if (geoPoint == null && !TextUtils.isEmpty(dq6Var.y)) {
                ef efVar = new ef(3, null, dq6Var.getParentActivity());
                efVar.m0 = false;
                efVar.r(200L);
                Utilities.g.b(new hp6(dq6Var, eq6Var, efVar));
                return;
            }
            dq6Var.presentFragment(eq6Var);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        dq6 dq6Var = this.b;
        switch (b) {
            case 1:
                dq6Var.i0();
                return;
            case 2:
                dq6Var.finishFragment();
                return;
            default:
                dq6Var.b.b(true);
                TLRPC.UserFull b2 = dq6Var.getMessagesController().b2(dq6Var.getUserConfig().e());
                TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                if (b2 != null) {
                    b2.business_location = null;
                    b2.flags2 &= -3;
                }
                dq6Var.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new qp6(dq6Var, (byte) 1));
                return;
        }
    }
}
