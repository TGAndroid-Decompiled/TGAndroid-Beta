package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLMethod;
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
                g31.u(parentActivity, qo6.M0(i, null));
                return;
            case 1:
                xb xbVar = fcVar.Z;
                int i2 = fcVar.e0.end_date;
                if (i2 != 0) {
                    str = jla.f((i2 - fcVar.getConnectionsManager().getCurrentTime()) * 1000);
                }
                xbVar.g(str, true);
                if (fcVar.e0.end_date != 0 && fcVar.h0) {
                    an.i3(fcVar.b0, 1000L);
                    return;
                }
                return;
            default:
                ?? tLMethod = new TLMethod();
                tLMethod.bot = fcVar.getMessagesController().s1(fcVar.V);
                TL_payments.starRefProgram starrefprogram = fcVar.e0;
                tLMethod.commission_permille = starrefprogram.commission_permille;
                int i3 = starrefprogram.duration_months;
                tLMethod.duration_months = i3;
                int i4 = tLMethod.flags;
                if (i3 > 0) {
                    tLMethod.flags = i4 | 1;
                    starrefprogram.duration_months = i3 | 1;
                } else {
                    tLMethod.flags = i4 & (-2);
                    starrefprogram.duration_months = i3 & (-2);
                }
                df dfVar = new df(3, null, fcVar.getParentActivity());
                dfVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod, new tb(fcVar, dfVar, (byte) 1));
                return;
        }
    }
}
