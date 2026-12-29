package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLMethod;
public final class qb implements Runnable {
    public final byte a;
    public final dc b;

    public qb(dc dcVar, byte b) {
        this.a = b;
        this.b = dcVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = null;
        dc dcVar = this.b;
        switch (b) {
            case 0:
                Activity parentActivity = dcVar.getParentActivity();
                if (!dcVar.c0 && dcVar.e0.end_date == 0) {
                    i = 2131754312;
                } else {
                    i = 2131754299;
                }
                f21.u(parentActivity, fj6.M0(i, null));
                return;
            case 1:
                vb vbVar = dcVar.Z;
                int i2 = dcVar.e0.end_date;
                if (i2 != 0) {
                    str = bda.f((i2 - dcVar.getConnectionsManager().getCurrentTime()) * 1000);
                }
                vbVar.g(str, true);
                if (dcVar.e0.end_date != 0 && dcVar.h0) {
                    nm.i3(dcVar.b0, 1000L);
                    return;
                }
                return;
            default:
                ?? tLMethod = new TLMethod();
                tLMethod.bot = dcVar.getMessagesController().s1(dcVar.V);
                ctc ctcVar = dcVar.e0;
                tLMethod.commission_permille = ctcVar.commission_permille;
                int i3 = ctcVar.duration_months;
                tLMethod.duration_months = i3;
                int i4 = tLMethod.flags;
                if (i3 > 0) {
                    tLMethod.flags = i4 | 1;
                    ctcVar.duration_months = i3 | 1;
                } else {
                    tLMethod.flags = i4 & (-2);
                    ctcVar.duration_months = i3 & (-2);
                }
                ze zeVar = new ze(3, null, dcVar.getParentActivity());
                zeVar.r(150L);
                dcVar.getConnectionsManager().sendRequest(tLMethod, new rb(dcVar, zeVar, (byte) 1));
                return;
        }
    }
}
