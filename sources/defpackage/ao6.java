package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ao6 implements wvc, wd {
    public final byte a;
    public final uo6 b;

    public ao6(uo6 uo6Var, byte b) {
        this.a = b;
        this.b = uo6Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        uo6 uo6Var = this.b;
        zqc zqcVar = (zqc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = zqcVar.d;
        if (i != 1 && zqcVar.c != uo6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uo6Var.getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131752669, null);
                alertDialog$Builder.a.X = on6.M0(2131752670, null);
                alertDialog$Builder.j(on6.M0(2131745927, null), new ao6(uo6Var, (byte) 3));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                uo6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (uo6Var.x != null && zqcVar.c != uo6Var.f) {
            uo6Var.x = null;
            uo6Var.a.k3.O(true);
        } else {
            vo6 vo6Var = new vo6(8);
            TLRPC.GeoPoint geoPoint = uo6Var.x;
            if (geoPoint != null) {
                TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                tL_channelLocation.address = uo6Var.y;
                TLRPC.GeoPoint geoPoint2 = uo6Var.x;
                tL_channelLocation.geo_point = geoPoint2;
                vo6Var.L0 = tL_channelLocation;
                geoPoint = geoPoint2;
            }
            vo6Var.P0 = new p34(uo6Var, vo6Var, (byte) 24);
            if (geoPoint == null && !TextUtils.isEmpty(uo6Var.y)) {
                ee eeVar = new ee(3, null, uo6Var.getParentActivity());
                eeVar.m0 = false;
                eeVar.r(200L);
                Utilities.g.b(new yn6(uo6Var, vo6Var, eeVar));
                return;
            }
            uo6Var.presentFragment(vo6Var);
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        uo6 uo6Var = this.b;
        switch (b) {
            case 1:
                uo6Var.i0();
                return;
            case 2:
                uo6Var.finishFragment();
                return;
            default:
                uo6Var.b.b(true);
                TLRPC.UserFull Y1 = uo6Var.getMessagesController().Y1(uo6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                uo6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new ho6(uo6Var, (byte) 1));
                return;
        }
    }
}
