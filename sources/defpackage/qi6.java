package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qi6 implements omc, vd {
    public final byte a;
    public final kj6 b;

    public qi6(kj6 kj6Var, byte b) {
        this.a = b;
        this.b = kj6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kj6 kj6Var = this.b;
        zhc zhcVar = (zhc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = zhcVar.d;
        if (i != 1 && zhcVar.c != kj6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj6Var.getParentActivity());
                alertDialog$Builder.a.S = fi6.M0(2131752669, null);
                alertDialog$Builder.a.U = fi6.M0(2131752670, null);
                alertDialog$Builder.j(fi6.M0(2131745963, null), new qi6(kj6Var, (byte) 3));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                kj6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (kj6Var.x != null && zhcVar.c != kj6Var.f) {
            kj6Var.x = null;
            kj6Var.a.h3.O(true);
        } else {
            lj6 lj6Var = new lj6(8);
            TLRPC.GeoPoint geoPoint = kj6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = kj6Var.y;
                TLRPC.GeoPoint geoPoint2 = kj6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                lj6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            lj6Var.M0 = new s64(kj6Var, lj6Var, (byte) 22);
            if (geoPoint == null && !TextUtils.isEmpty(kj6Var.y)) {
                de deVar = new de(3, null, kj6Var.getParentActivity());
                deVar.j0 = false;
                deVar.r(200L);
                Utilities.g.b(new oi6(kj6Var, lj6Var, deVar));
                return;
            }
            kj6Var.presentFragment(lj6Var);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        kj6 kj6Var = this.b;
        switch (b) {
            case 1:
                kj6Var.c0();
                return;
            case 2:
                kj6Var.finishFragment();
                return;
            default:
                kj6Var.b.b(true);
                TLRPC.UserFull Y1 = kj6Var.getMessagesController().Y1(kj6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                kj6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new xi6(kj6Var, (byte) 1));
                return;
        }
    }
}
