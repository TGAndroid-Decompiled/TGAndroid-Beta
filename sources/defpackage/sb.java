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
                if (!fcVar.c0 && fcVar.e0.end_date == 0) {
                    i = 2131754312;
                } else {
                    i = 2131754299;
                }
                k31.u(parentActivity, uo6.M0(i, null));
                return;
            case 1:
                xb xbVar = fcVar.Z;
                int i2 = fcVar.e0.end_date;
                if (i2 != 0) {
                    str = qka.f((i2 - fcVar.getConnectionsManager().getCurrentTime()) * 1000);
                }
                xbVar.g(str, true);
                if (fcVar.e0.end_date != 0 && fcVar.h0) {
                    cn.h3(fcVar.b0, 1000L);
                    return;
                }
                return;
            default:
                TLMethod_bots_updateStarRefProgram tLMethod_bots_updateStarRefProgram = new TLMethod_bots_updateStarRefProgram();
                tLMethod_bots_updateStarRefProgram.bot = fcVar.getMessagesController().s1(fcVar.V);
                TL_payments.starRefProgram starrefprogram = fcVar.e0;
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
                ef efVar = new ef(3, null, fcVar.getParentActivity());
                efVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod_bots_updateStarRefProgram, new tb(fcVar, efVar, (byte) 1));
                return;
        }
    }
}
