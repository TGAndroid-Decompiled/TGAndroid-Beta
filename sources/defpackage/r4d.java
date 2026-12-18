package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class r4d implements View.OnClickListener {
    public final byte a;
    public final i5d b;
    public final VoIPService c;

    public r4d(i5d i5dVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = i5dVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        i5d i5dVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new t4d(i5dVar, (byte) 8));
                int i = i5dVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                cm.f3(new t4d(i5dVar, (byte) 10));
                int i2 = i5dVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
