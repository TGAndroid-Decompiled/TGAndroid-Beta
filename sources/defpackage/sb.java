package defpackage;

import android.app.Activity;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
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
                l21.u(parentActivity, on6.M0(i, null));
                return;
            case 1:
                xb xbVar = fcVar.Z;
                int i2 = fcVar.e0.end_date;
                if (i2 != 0) {
                    str = yja.f((i2 - fcVar.getConnectionsManager().getCurrentTime()) * 1000);
                }
                xbVar.g(str, true);
                if (fcVar.e0.end_date != 0 && fcVar.h0) {
                    cm.g3(fcVar.b0, 1000L);
                    return;
                }
                return;
            default:
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = fcVar.getMessagesController().o1(fcVar.V);
                TL_payments.starRefProgram starrefprogram = fcVar.e0;
                updatestarrefprogram.commission_permille = starrefprogram.commission_permille;
                int i3 = starrefprogram.duration_months;
                updatestarrefprogram.duration_months = i3;
                int i4 = updatestarrefprogram.flags;
                if (i3 > 0) {
                    updatestarrefprogram.flags = i4 | 1;
                    starrefprogram.duration_months = i3 | 1;
                } else {
                    updatestarrefprogram.flags = i4 & (-2);
                    starrefprogram.duration_months = i3 & (-2);
                }
                ee eeVar = new ee(3, null, fcVar.getParentActivity());
                eeVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new tb(fcVar, eeVar, (byte) 1));
                return;
        }
    }
}
