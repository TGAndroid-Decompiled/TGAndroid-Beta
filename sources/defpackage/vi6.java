package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vi6 implements anc, vd {
    public final byte a;
    public final pj6 b;

    public vi6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pj6 pj6Var = this.b;
        kic kicVar = (kic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = kicVar.d;
        if (i != 1 && kicVar.c != pj6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                alertDialog$Builder.a.S = ki6.M0(2131752669, null);
                alertDialog$Builder.a.U = ki6.M0(2131752670, null);
                alertDialog$Builder.j(ki6.M0(2131745963, null), new vi6(pj6Var, (byte) 3));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                pj6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (pj6Var.x != null && kicVar.c != pj6Var.f) {
            pj6Var.x = null;
            pj6Var.a.h3.O(true);
        } else {
            qj6 qj6Var = new qj6(8);
            TLRPC.GeoPoint geoPoint = pj6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = pj6Var.y;
                TLRPC.GeoPoint geoPoint2 = pj6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                qj6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            qj6Var.M0 = new v64(pj6Var, qj6Var, (byte) 22);
            if (geoPoint == null && !TextUtils.isEmpty(pj6Var.y)) {
                de deVar = new de(3, null, pj6Var.getParentActivity());
                deVar.j0 = false;
                deVar.r(200L);
                Utilities.g.b(new ti6(pj6Var, qj6Var, deVar));
                return;
            }
            pj6Var.presentFragment(qj6Var);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        pj6 pj6Var = this.b;
        switch (b) {
            case 1:
                pj6Var.c0();
                return;
            case 2:
                pj6Var.finishFragment();
                return;
            default:
                pj6Var.b.b(true);
                TLRPC.UserFull Y1 = pj6Var.getMessagesController().Y1(pj6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                pj6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new cj6(pj6Var, (byte) 1));
                return;
        }
    }
}
