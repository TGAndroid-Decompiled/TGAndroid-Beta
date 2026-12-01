package defpackage;

import android.app.Activity;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
public final class ob implements Runnable {
    public final byte a;
    public final bc b;

    public ob(bc bcVar, byte b) {
        this.a = b;
        this.b = bcVar;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = null;
        bc bcVar = this.b;
        switch (b) {
            case 0:
                Activity parentActivity = bcVar.getParentActivity();
                if (!bcVar.Z && bcVar.b0.end_date == 0) {
                    i = 2131754312;
                } else {
                    i = 2131754299;
                }
                y01.u(parentActivity, ve6.M0(i, null));
                return;
            case 1:
                tb tbVar = bcVar.W;
                int i2 = bcVar.b0.end_date;
                if (i2 != 0) {
                    str = z7a.f((i2 - bcVar.getConnectionsManager().getCurrentTime()) * 1000);
                }
                tbVar.g(str, true);
                if (bcVar.b0.end_date != 0 && bcVar.e0) {
                    gl.e3(bcVar.Y, 1000L);
                    return;
                }
                return;
            default:
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = bcVar.getMessagesController().o1(bcVar.S);
                TL_payments.starRefProgram starrefprogram = bcVar.b0;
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
                hd hdVar = new hd(3, null, bcVar.getParentActivity());
                hdVar.q(150L);
                bcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new pb(bcVar, hdVar, (byte) 1));
                return;
        }
    }
}
