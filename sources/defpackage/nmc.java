package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class nmc implements View.OnClickListener {
    public final byte a;
    public final enc b;
    public final VoIPService c;

    public nmc(enc encVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = encVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        enc encVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new pmc(encVar, (byte) 8));
                int i = encVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                gl.d3(new pmc(encVar, (byte) 10));
                int i2 = encVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
