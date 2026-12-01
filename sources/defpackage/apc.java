package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class apc implements View.OnClickListener {
    public final byte a;
    public final spc b;
    public final VoIPService c;

    public apc(spc spcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = spcVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        spc spcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new cpc(spcVar, (byte) 8));
                int i = spcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                gl.d3(new cpc(spcVar, (byte) 10));
                int i2 = spcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
