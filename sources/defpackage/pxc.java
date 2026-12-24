package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class pxc implements View.OnClickListener {
    public final byte a;
    public final hyc b;
    public final VoIPService c;

    public pxc(hyc hycVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = hycVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new rxc(hycVar, (byte) 8));
                int i = hycVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                bm.g3(new rxc(hycVar, (byte) 10));
                int i2 = hycVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
