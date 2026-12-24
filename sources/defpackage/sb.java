package defpackage;

import android.app.Activity;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tlgen.TLMethod_bots_updateStarRefProgram;
public final class sb implements Runnable {
    public final byte a;
    public final fc b;

    public sb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = null;
        fc fcVar = this.b;
        switch (b) {
            case 0:
                Activity parentActivity = fcVar.getParentActivity();
                if (!fcVar.Z && fcVar.b0.end_date == 0) {
                    i = 2131754312;
                } else {
                    i = 2131754299;
                }
                s11.u(parentActivity, wi6.M0(i, null));
                return;
            case 1:
                xb xbVar = fcVar.W;
                int i2 = fcVar.b0.end_date;
                if (i2 != 0) {
                    str = aea.f((i2 - fcVar.getConnectionsManager().getCurrentTime()) * 1000);
                }
                xbVar.g(str, true);
                if (fcVar.b0.end_date != 0 && fcVar.e0) {
                    bm.h3(fcVar.Y, 1000L);
                    return;
                }
                return;
            default:
                TLMethod_bots_updateStarRefProgram tLMethod_bots_updateStarRefProgram = new TLMethod_bots_updateStarRefProgram();
                tLMethod_bots_updateStarRefProgram.bot = fcVar.getMessagesController().q1(fcVar.S);
                TL_payments.starRefProgram starrefprogram = fcVar.b0;
                tLMethod_bots_updateStarRefProgram.commission_permille = starrefprogram.commission_permille;
                int i3 = starrefprogram.duration_months;
                tLMethod_bots_updateStarRefProgram.duration_months = i3;
                int i4 = tLMethod_bots_updateStarRefProgram.flags;
                if (i3 > 0) {
                    tLMethod_bots_updateStarRefProgram.flags = i4 | 1;
                    starrefprogram.duration_months = i3 | 1;
                } else {
                    tLMethod_bots_updateStarRefProgram.flags = i4 & (-2);
                    starrefprogram.duration_months = i3 & (-2);
                }
                de deVar = new de(3, null, fcVar.getParentActivity());
                deVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod_bots_updateStarRefProgram, new tb(fcVar, deVar, (byte) 1));
                return;
        }
    }
}
