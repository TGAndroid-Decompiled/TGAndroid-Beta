package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ti6 implements xmc, vd {
    public final byte a;
    public final nj6 b;

    public ti6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nj6 nj6Var = this.b;
        iic iicVar = (iic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = iicVar.d;
        if (i != 1 && iicVar.c != nj6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nj6Var.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131752669, null);
                alertDialog$Builder.a.U = ii6.M0(2131752670, null);
                alertDialog$Builder.j(ii6.M0(2131745963, null), new ti6(nj6Var, (byte) 3));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                nj6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (nj6Var.x != null && iicVar.c != nj6Var.f) {
            nj6Var.x = null;
            nj6Var.a.h3.O(true);
        } else {
            oj6 oj6Var = new oj6(8);
            TLRPC.GeoPoint geoPoint = nj6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = nj6Var.y;
                TLRPC.GeoPoint geoPoint2 = nj6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                oj6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            oj6Var.M0 = new v64(nj6Var, oj6Var, (byte) 22);
            if (geoPoint == null && !TextUtils.isEmpty(nj6Var.y)) {
                de deVar = new de(3, null, nj6Var.getParentActivity());
                deVar.j0 = false;
                deVar.r(200L);
                Utilities.g.b(new ri6(nj6Var, oj6Var, deVar));
                return;
            }
            nj6Var.presentFragment(oj6Var);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        nj6 nj6Var = this.b;
        switch (b) {
            case 1:
                nj6Var.c0();
                return;
            case 2:
                nj6Var.finishFragment();
                return;
            default:
                nj6Var.b.b(true);
                TLRPC.UserFull Y1 = nj6Var.getMessagesController().Y1(nj6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                nj6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new aj6(nj6Var, (byte) 1));
                return;
        }
    }
}
