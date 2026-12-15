package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class huc implements View.OnClickListener {
    public final byte a;
    public final yuc b;
    public final VoIPService c;

    public huc(yuc yucVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = yucVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        yuc yucVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new juc(yucVar, (byte) 8));
                int i = yucVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                bm.f3(new juc(yucVar, (byte) 10));
                int i2 = yucVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
