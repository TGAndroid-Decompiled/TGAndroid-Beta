package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gp6 implements axc, we {
    public final byte a;
    public final aq6 b;

    public gp6(aq6 aq6Var, byte b) {
        this.a = b;
        this.b = aq6Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        aq6 aq6Var = this.b;
        yrc yrcVar = (yrc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = yrcVar.d;
        if (i != 1 && yrcVar.c != aq6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aq6Var.getParentActivity());
                alertDialog$Builder.a.V = uo6.M0(2131752637, null);
                alertDialog$Builder.a.X = uo6.M0(2131752638, null);
                alertDialog$Builder.j(uo6.M0(2131745885, null), new gp6(aq6Var, (byte) 3));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                aq6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (aq6Var.x != null && yrcVar.c != aq6Var.f) {
            aq6Var.x = null;
            aq6Var.a.j3.O(true);
        } else {
            bq6 bq6Var = new bq6(8);
            TLRPC.GeoPoint geoPoint = aq6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = aq6Var.y;
                TLRPC.GeoPoint geoPoint2 = aq6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                bq6Var.L0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            bq6Var.P0 = new v44(aq6Var, bq6Var, (byte) 24);
            if (geoPoint == null && !TextUtils.isEmpty(aq6Var.y)) {
                ef efVar = new ef(3, null, aq6Var.getParentActivity());
                efVar.m0 = false;
                efVar.r(200L);
                Utilities.g.b(new ep6(aq6Var, bq6Var, efVar));
                return;
            }
            aq6Var.presentFragment(bq6Var);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        aq6 aq6Var = this.b;
        switch (b) {
            case 1:
                aq6Var.i0();
                return;
            case 2:
                aq6Var.finishFragment();
                return;
            default:
                aq6Var.b.b(true);
                TLRPC.UserFull c2 = aq6Var.getMessagesController().c2(aq6Var.getUserConfig().e());
                TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                aq6Var.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new np6(aq6Var, (byte) 1));
                return;
        }
    }
}
