package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class nsc implements View.OnClickListener {
    public final byte a;
    public final etc b;
    public final VoIPService c;

    public nsc(etc etcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = etcVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        etc etcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new psc(etcVar, (byte) 8));
                int i = etcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                bm.f3(new psc(etcVar, (byte) 10));
                int i2 = etcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
