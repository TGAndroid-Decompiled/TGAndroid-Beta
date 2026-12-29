package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class tkf implements View.OnClickListener {
    public final byte a;
    public final jlf b;
    public final VoIPService c;

    public tkf(jlf jlfVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = jlfVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        jlf jlfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new vkf(jlfVar, (byte) 8));
                int i = jlfVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                nm.h3(new vkf(jlfVar, (byte) 10));
                int i2 = jlfVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
