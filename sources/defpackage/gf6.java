package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gf6 implements qhc, ed {
    public final byte a;
    public final ag6 b;

    public gf6(ag6 ag6Var, byte b) {
        this.a = b;
        this.b = ag6Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ag6 ag6Var = this.b;
        fdc fdcVar = (fdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = fdcVar.d;
        if (i != 1 && fdcVar.c != ag6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ag6Var.getParentActivity());
                alertDialog$Builder.a.S = ve6.M0(2131752667, null);
                alertDialog$Builder.a.U = ve6.M0(2131752668, null);
                alertDialog$Builder.j(ve6.M0(2131746040, null), new gf6(ag6Var, (byte) 3));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                ag6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (ag6Var.x != null && fdcVar.c != ag6Var.f) {
            ag6Var.x = null;
            ag6Var.a.g3.O(true);
        } else {
            bg6 bg6Var = new bg6(8);
            TLRPC.GeoPoint geoPoint = ag6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = ag6Var.y;
                TLRPC.GeoPoint geoPoint2 = ag6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                bg6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            bg6Var.M0 = new d54(ag6Var, bg6Var, (byte) 21);
            if (geoPoint == null && !TextUtils.isEmpty(ag6Var.y)) {
                hd hdVar = new hd(3, null, ag6Var.getParentActivity());
                hdVar.j0 = false;
                hdVar.q(200L);
                Utilities.g.c(new ef6(ag6Var, bg6Var, hdVar));
                return;
            }
            ag6Var.presentFragment(bg6Var);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ag6 ag6Var = this.b;
        switch (b) {
            case 1:
                ag6Var.a0();
                return;
            case 2:
                ag6Var.finishFragment();
                return;
            default:
                ag6Var.b.b(true);
                TLRPC.UserFull Y1 = ag6Var.getMessagesController().Y1(ag6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                ag6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new nf6(ag6Var, (byte) 1));
                return;
        }
    }
}
