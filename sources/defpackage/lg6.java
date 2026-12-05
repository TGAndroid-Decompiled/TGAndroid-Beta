package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lg6 implements dkc, nd {
    public final byte a;
    public final fh6 b;

    public lg6(fh6 fh6Var, byte b) {
        this.a = b;
        this.b = fh6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fh6 fh6Var = this.b;
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = rfcVar.d;
        if (i != 1 && rfcVar.c != fh6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh6Var.getParentActivity());
                alertDialog$Builder.a.S = ag6.M0(2131752667, null);
                alertDialog$Builder.a.U = ag6.M0(2131752668, null);
                alertDialog$Builder.j(ag6.M0(2131745995, null), new lg6(fh6Var, (byte) 3));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                fh6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (fh6Var.x != null && rfcVar.c != fh6Var.f) {
            fh6Var.x = null;
            fh6Var.a.g3.O(true);
        } else {
            gh6 gh6Var = new gh6(8);
            TLRPC.GeoPoint geoPoint = fh6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = fh6Var.y;
                TLRPC.GeoPoint geoPoint2 = fh6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                gh6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            gh6Var.M0 = new y54(fh6Var, gh6Var, (byte) 21);
            if (geoPoint == null && !TextUtils.isEmpty(fh6Var.y)) {
                qd qdVar = new qd(3, null, fh6Var.getParentActivity());
                qdVar.j0 = false;
                qdVar.q(200L);
                Utilities.g.b(new jg6(fh6Var, gh6Var, qdVar));
                return;
            }
            fh6Var.presentFragment(gh6Var);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        fh6 fh6Var = this.b;
        switch (b) {
            case 1:
                fh6Var.b0();
                return;
            case 2:
                fh6Var.finishFragment();
                return;
            default:
                fh6Var.b.b(true);
                TLRPC.UserFull Y1 = fh6Var.getMessagesController().Y1(fh6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                fh6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new sg6(fh6Var, (byte) 1));
                return;
        }
    }
}
