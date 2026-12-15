package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class si6 implements vmc, vd {
    public final byte a;
    public final mj6 b;

    public si6(mj6 mj6Var, byte b) {
        this.a = b;
        this.b = mj6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        mj6 mj6Var = this.b;
        gic gicVar = (gic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = gicVar.d;
        if (i != 1 && gicVar.c != mj6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj6Var.getParentActivity());
                alertDialog$Builder.a.S = hi6.M0(2131752669, null);
                alertDialog$Builder.a.U = hi6.M0(2131752670, null);
                alertDialog$Builder.j(hi6.M0(2131745963, null), new si6(mj6Var, (byte) 3));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                mj6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (mj6Var.x != null && gicVar.c != mj6Var.f) {
            mj6Var.x = null;
            mj6Var.a.h3.O(true);
        } else {
            nj6 nj6Var = new nj6(8);
            TLRPC.GeoPoint geoPoint = mj6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = mj6Var.y;
                TLRPC.GeoPoint geoPoint2 = mj6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                nj6Var.I0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            nj6Var.M0 = new u64(mj6Var, nj6Var, (byte) 22);
            if (geoPoint == null && !TextUtils.isEmpty(mj6Var.y)) {
                de deVar = new de(3, null, mj6Var.getParentActivity());
                deVar.j0 = false;
                deVar.r(200L);
                Utilities.g.b(new qi6(mj6Var, nj6Var, deVar));
                return;
            }
            mj6Var.presentFragment(nj6Var);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        mj6 mj6Var = this.b;
        switch (b) {
            case 1:
                mj6Var.c0();
                return;
            case 2:
                mj6Var.finishFragment();
                return;
            default:
                mj6Var.b.b(true);
                TLRPC.UserFull Y1 = mj6Var.getMessagesController().Y1(mj6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                mj6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new zi6(mj6Var, (byte) 1));
                return;
        }
    }
}
