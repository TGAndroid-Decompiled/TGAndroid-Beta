package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class juc implements View.OnClickListener {
    public final byte a;
    public final avc b;
    public final VoIPService c;

    public juc(avc avcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = avcVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        avc avcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new luc(avcVar, (byte) 8));
                int i = avcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                bm.f3(new luc(avcVar, (byte) 10));
                int i2 = avcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
