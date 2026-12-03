package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bg6 implements oic, nd {
    public final byte a;
    public final vg6 b;

    public bg6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        vg6 vg6Var = this.b;
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = cecVar.d;
        if (i != 1 && cecVar.c != vg6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                alertDialog$Builder.a.S = qf6.M0(2131752667, null);
                alertDialog$Builder.a.U = qf6.M0(2131752668, null);
                alertDialog$Builder.j(qf6.M0(2131746035, null), new bg6(vg6Var, (byte) 3));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                vg6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (vg6Var.x != null && cecVar.c != vg6Var.f) {
            vg6Var.x = null;
            vg6Var.a.g3.O(true);
        } else {
            wg6 wg6Var = new wg6(8);
            TLRPC.GeoPoint geoPoint = vg6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = vg6Var.y;
                TLRPC.GeoPoint geoPoint2 = vg6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                wg6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            wg6Var.M0 = new y54(vg6Var, wg6Var, (byte) 21);
            if (geoPoint == null && !TextUtils.isEmpty(vg6Var.y)) {
                qd qdVar = new qd(3, null, vg6Var.getParentActivity());
                qdVar.j0 = false;
                qdVar.q(200L);
                Utilities.g.b(new zf6(vg6Var, wg6Var, qdVar));
                return;
            }
            vg6Var.presentFragment(wg6Var);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        vg6 vg6Var = this.b;
        switch (b) {
            case 1:
                vg6Var.b0();
                return;
            case 2:
                vg6Var.finishFragment();
                return;
            default:
                vg6Var.b.b(true);
                TLRPC.UserFull Y1 = vg6Var.getMessagesController().Y1(vg6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                vg6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new ig6(vg6Var, (byte) 1));
                return;
        }
    }
}
