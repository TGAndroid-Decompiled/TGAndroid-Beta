package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ff6 implements thc, ed {
    public final byte a;
    public final zf6 b;

    public ff6(zf6 zf6Var, byte b) {
        this.a = b;
        this.b = zf6Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zf6 zf6Var = this.b;
        hdc hdcVar = (hdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = hdcVar.d;
        if (i != 1 && hdcVar.c != zf6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zf6Var.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131752667, null);
                alertDialog$Builder.a.U = ue6.M0(2131752668, null);
                alertDialog$Builder.j(ue6.M0(2131746035, null), new ff6(zf6Var, (byte) 3));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                zf6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (zf6Var.x != null && hdcVar.c != zf6Var.f) {
            zf6Var.x = null;
            zf6Var.a.g3.O(true);
        } else {
            ag6 ag6Var = new ag6(8);
            TLRPC.GeoPoint geoPoint = zf6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = zf6Var.y;
                TLRPC.GeoPoint geoPoint2 = zf6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                ag6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            ag6Var.M0 = new c54(zf6Var, ag6Var, (byte) 21);
            if (geoPoint == null && !TextUtils.isEmpty(zf6Var.y)) {
                hd hdVar = new hd(3, null, zf6Var.getParentActivity());
                hdVar.j0 = false;
                hdVar.q(200L);
                Utilities.g.c(new df6(zf6Var, ag6Var, hdVar));
                return;
            }
            zf6Var.presentFragment(ag6Var);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        zf6 zf6Var = this.b;
        switch (b) {
            case 1:
                zf6Var.b0();
                return;
            case 2:
                zf6Var.finishFragment();
                return;
            default:
                zf6Var.b.b(true);
                TLRPC.UserFull Y1 = zf6Var.getMessagesController().Y1(zf6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                zf6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new mf6(zf6Var, (byte) 1));
                return;
        }
    }
}
