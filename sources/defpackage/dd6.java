package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class dd6 implements efc, ed {
    public final byte a;
    public final xd6 b;

    public dd6(xd6 xd6Var, byte b) {
        this.a = b;
        this.b = xd6Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        xd6 xd6Var = this.b;
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = tacVar.d;
        if (i != 1 && tacVar.c != xd6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xd6Var.getParentActivity());
                alertDialog$Builder.a.S = sc6.M0(2131752667, null);
                alertDialog$Builder.a.U = sc6.M0(2131752668, null);
                alertDialog$Builder.j(sc6.M0(2131746040, null), new dd6(xd6Var, (byte) 3));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                xd6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (xd6Var.x != null && tacVar.c != xd6Var.f) {
            xd6Var.x = null;
            xd6Var.a.g3.O(true);
        } else {
            yd6 yd6Var = new yd6(8);
            TLRPC.GeoPoint geoPoint = xd6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = xd6Var.y;
                TLRPC.GeoPoint geoPoint2 = xd6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                yd6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            yd6Var.M0 = new d44(xd6Var, yd6Var, (byte) 21);
            if (geoPoint == null && !TextUtils.isEmpty(xd6Var.y)) {
                hd hdVar = new hd(3, null, xd6Var.getParentActivity());
                hdVar.j0 = false;
                hdVar.q(200L);
                Utilities.g.c(new bd6(xd6Var, yd6Var, hdVar));
                return;
            }
            xd6Var.presentFragment(yd6Var);
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        xd6 xd6Var = this.b;
        switch (b) {
            case 1:
                xd6Var.Z();
                return;
            case 2:
                xd6Var.finishFragment();
                return;
            default:
                xd6Var.b.b(true);
                TLRPC.UserFull Y1 = xd6Var.getMessagesController().Y1(xd6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                xd6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new kd6(xd6Var, (byte) 1));
                return;
        }
    }
}
