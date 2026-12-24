package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class a7d implements View.OnClickListener {
    public final byte a;
    public final r7d b;
    public final VoIPService c;

    public a7d(r7d r7dVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = r7dVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        r7d r7dVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new c7d(r7dVar, (byte) 8));
                int i = r7dVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                cn.g3(new c7d(r7dVar, (byte) 10));
                int i2 = r7dVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
