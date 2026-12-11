package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class esc implements View.OnClickListener {
    public final byte a;
    public final vsc b;
    public final VoIPService c;

    public esc(vsc vscVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = vscVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                am.f3(new gsc(vscVar, (byte) 8));
                int i = vscVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                am.f3(new gsc(vscVar, (byte) 10));
                int i2 = vscVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
