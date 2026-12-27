package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class hqe implements View.OnClickListener {
    public final byte a;
    public final yqe b;
    public final VoIPService c;

    public hqe(yqe yqeVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = yqeVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        yqe yqeVar = this.b;
        switch (b) {
            case 0:
                an.h3(new jqe(yqeVar, (byte) 8));
                int i = yqeVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                an.h3(new jqe(yqeVar, (byte) 10));
                int i2 = yqeVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
