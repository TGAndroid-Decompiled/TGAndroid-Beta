package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class fuc implements View.OnClickListener {
    public final byte a;
    public final wuc b;
    public final VoIPService c;

    public fuc(wuc wucVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = wucVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        wuc wucVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new huc(wucVar, (byte) 8));
                int i = wucVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                bm.f3(new huc(wucVar, (byte) 10));
                int i2 = wucVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
