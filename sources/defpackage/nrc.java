package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class nrc implements View.OnClickListener {
    public final byte a;
    public final esc b;
    public final VoIPService c;

    public nrc(esc escVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = escVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        esc escVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new prc(escVar, (byte) 8));
                int i = escVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                pl.e3(new prc(escVar, (byte) 10));
                int i2 = escVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
