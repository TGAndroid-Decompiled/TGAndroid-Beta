package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class dpc implements View.OnClickListener {
    public final byte a;
    public final vpc b;
    public final VoIPService c;

    public dpc(vpc vpcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = vpcVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new fpc(vpcVar, (byte) 8));
                int i = vpcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                gl.d3(new fpc(vpcVar, (byte) 10));
                int i2 = vpcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
