package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class uh6 implements vkc, ud {
    public final byte a;
    public final oi6 b;

    public uh6(oi6 oi6Var, byte b) {
        this.a = b;
        this.b = oi6Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        oi6 oi6Var = this.b;
        ggc ggcVar = (ggc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ggcVar.d;
        if (i != 1 && ggcVar.c != oi6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oi6Var.getParentActivity());
                alertDialog$Builder.a.S = jh6.M0(2131752669, null);
                alertDialog$Builder.a.U = jh6.M0(2131752670, null);
                alertDialog$Builder.j(jh6.M0(2131745979, null), new uh6(oi6Var, (byte) 3));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                oi6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (oi6Var.x != null && ggcVar.c != oi6Var.f) {
            oi6Var.x = null;
            oi6Var.a.h3.O(true);
        } else {
            pi6 pi6Var = new pi6(8);
            TLRPC.GeoPoint geoPoint = oi6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = oi6Var.y;
                TLRPC.GeoPoint geoPoint2 = oi6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                pi6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            pi6Var.M0 = new e64(oi6Var, pi6Var, (byte) 21);
            if (geoPoint == null && !TextUtils.isEmpty(oi6Var.y)) {
                ce ceVar = new ce(3, null, oi6Var.getParentActivity());
                ceVar.j0 = false;
                ceVar.r(200L);
                Utilities.g.b(new sh6(oi6Var, pi6Var, ceVar));
                return;
            }
            oi6Var.presentFragment(pi6Var);
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        oi6 oi6Var = this.b;
        switch (b) {
            case 1:
                oi6Var.c0();
                return;
            case 2:
                oi6Var.finishFragment();
                return;
            default:
                oi6Var.b.b(true);
                TLRPC.UserFull Y1 = oi6Var.getMessagesController().Y1(oi6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                oi6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new bi6(oi6Var, (byte) 1));
                return;
        }
    }
}
