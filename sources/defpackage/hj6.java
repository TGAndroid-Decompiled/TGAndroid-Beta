package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hj6 implements aqc, vd {
    public final byte a;
    public final bk6 b;

    public hj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bk6 bk6Var = this.b;
        ykc ykcVar = (ykc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ykcVar.d;
        if (i != 1 && ykcVar.c != bk6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bk6Var.getParentActivity());
                alertDialog$Builder.a.S = wi6.M0(2131752669, null);
                alertDialog$Builder.a.U = wi6.M0(2131752670, null);
                alertDialog$Builder.j(wi6.M0(2131745913, null), new hj6(bk6Var, (byte) 3));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                bk6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (bk6Var.x != null && ykcVar.c != bk6Var.f) {
            bk6Var.x = null;
            bk6Var.a.g3.O(true);
        } else {
            ck6 ck6Var = new ck6(8);
            TLRPC.GeoPoint geoPoint = bk6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = bk6Var.y;
                TLRPC.GeoPoint geoPoint2 = bk6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                ck6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            ck6Var.M0 = new t64(bk6Var, ck6Var, (byte) 22);
            if (geoPoint == null && !TextUtils.isEmpty(bk6Var.y)) {
                de deVar = new de(3, null, bk6Var.getParentActivity());
                deVar.j0 = false;
                deVar.r(200L);
                Utilities.g.b(new fj6(bk6Var, ck6Var, deVar));
                return;
            }
            bk6Var.presentFragment(ck6Var);
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        bk6 bk6Var = this.b;
        switch (b) {
            case 1:
                bk6Var.b0();
                return;
            case 2:
                bk6Var.finishFragment();
                return;
            default:
                bk6Var.b.b(true);
                TLRPC.UserFull a2 = bk6Var.getMessagesController().a2(bk6Var.getUserConfig().e());
                TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                if (a2 != null) {
                    a2.business_location = null;
                    a2.flags2 &= -3;
                }
                bk6Var.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new oj6(bk6Var, (byte) 1));
                return;
        }
    }
}
