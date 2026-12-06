package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class vrc implements View.OnClickListener {
    public final byte a;
    public final msc b;
    public final VoIPService c;

    public vrc(msc mscVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = mscVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new xrc(mscVar, (byte) 8));
                int i = mscVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                ul.e3(new xrc(mscVar, (byte) 10));
                int i2 = mscVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
