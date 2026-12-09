package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vh6 implements elc, vd {
    public final byte a;
    public final pi6 b;

    public vh6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pi6 pi6Var = this.b;
        sgc sgcVar = (sgc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = sgcVar.d;
        if (i != 1 && sgcVar.c != pi6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pi6Var.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131752668, null);
                alertDialog$Builder.a.U = kh6.M0(2131752669, null);
                alertDialog$Builder.j(kh6.M0(2131745987, null), new vh6(pi6Var, (byte) 3));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                pi6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (pi6Var.x != null && sgcVar.c != pi6Var.f) {
            pi6Var.x = null;
            pi6Var.a.h3.O(true);
        } else {
            qi6 qi6Var = new qi6(8);
            TLRPC.GeoPoint geoPoint = pi6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = pi6Var.y;
                TLRPC.GeoPoint geoPoint2 = pi6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                qi6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            qi6Var.M0 = new g64(pi6Var, qi6Var, (byte) 21);
            if (geoPoint == null && !TextUtils.isEmpty(pi6Var.y)) {
                de deVar = new de(3, null, pi6Var.getParentActivity());
                deVar.j0 = false;
                deVar.r(200L);
                Utilities.g.b(new th6(pi6Var, qi6Var, deVar));
                return;
            }
            pi6Var.presentFragment(qi6Var);
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 1:
                pi6Var.b0();
                return;
            case 2:
                pi6Var.finishFragment();
                return;
            default:
                pi6Var.b.b(true);
                TLRPC.UserFull Y1 = pi6Var.getMessagesController().Y1(pi6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                pi6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new ci6(pi6Var, (byte) 1));
                return;
        }
    }
}
