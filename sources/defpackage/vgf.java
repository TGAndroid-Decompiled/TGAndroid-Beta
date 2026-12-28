package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class vgf implements View.OnClickListener {
    public final byte a;
    public final lhf b;
    public final VoIPService c;

    public vgf(lhf lhfVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = lhfVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        lhf lhfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new xgf(lhfVar, (byte) 8));
                int i = lhfVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                nm.h3(new xgf(lhfVar, (byte) 10));
                int i2 = lhfVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
