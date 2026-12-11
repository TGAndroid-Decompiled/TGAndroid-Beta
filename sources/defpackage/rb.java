package defpackage;

import android.app.Activity;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
public final class rb implements Runnable {
    public final byte a;
    public final ec b;

    public rb(ec ecVar, byte b) {
        this.a = b;
        this.b = ecVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = null;
        ec ecVar = this.b;
        switch (b) {
            case 0:
                Activity parentActivity = ecVar.getParentActivity();
                if (!ecVar.Z && ecVar.b0.end_date == 0) {
                    i = 2131754312;
                } else {
                    i = 2131754299;
                }
                v11.u(parentActivity, jh6.M0(i, null));
                return;
            case 1:
                wb wbVar = ecVar.W;
                int i2 = ecVar.b0.end_date;
                if (i2 != 0) {
                    str = vaa.f((i2 - ecVar.getConnectionsManager().getCurrentTime()) * 1000);
                }
                wbVar.g(str, true);
                if (ecVar.b0.end_date != 0 && ecVar.e0) {
                    am.g3(ecVar.Y, 1000L);
                    return;
                }
                return;
            default:
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ecVar.getMessagesController().o1(ecVar.S);
                TL_payments.starRefProgram starrefprogram = ecVar.b0;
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
                ce ceVar = new ce(3, null, ecVar.getParentActivity());
                ceVar.r(150L);
                ecVar.getConnectionsManager().sendRequest(updatestarrefprogram, new sb(ecVar, ceVar, (byte) 1));
                return;
        }
    }
}
