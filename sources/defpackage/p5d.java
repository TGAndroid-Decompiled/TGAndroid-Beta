package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class p5d implements View.OnClickListener {
    public final byte a;
    public final h6d b;
    public final VoIPService c;

    public p5d(h6d h6dVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = h6dVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        h6d h6dVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new r5d(h6dVar, (byte) 8));
                int i = h6dVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                cn.g3(new r5d(h6dVar, (byte) 10));
                int i2 = h6dVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
