package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class hsc implements View.OnClickListener {
    public final byte a;
    public final vsc b;

    public hsc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    am.r(vscVar.S0);
                    vscVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (vscVar.n0 && vscVar.m0 && System.currentTimeMillis() - vscVar.K0 > 500) {
                    am.r(vscVar.S0);
                    vscVar.R0 = false;
                    vscVar.K0 = System.currentTimeMillis();
                    vscVar.a0.setRelativePosition(vscVar.Z);
                    vscVar.b0 = true;
                    vscVar.H0 = true;
                    vscVar.q0 = vscVar.p0;
                    vscVar.y();
                    return;
                }
                return;
            case 2:
                if (vscVar.H0 && System.currentTimeMillis() - vscVar.K0 > 500) {
                    am.r(vscVar.S0);
                    vscVar.R0 = false;
                    vscVar.K0 = System.currentTimeMillis();
                    vscVar.Z.setRelativePosition(vscVar.a0);
                    vscVar.b0 = false;
                    vscVar.H0 = false;
                    vscVar.q0 = vscVar.p0;
                    vscVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - vscVar.K0 >= 500) {
                    vscVar.K0 = System.currentTimeMillis();
                    boolean z = vscVar.C0;
                    if (!z && vscVar.B0) {
                        vscVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - vscVar.K0 >= 500) {
                    vscVar.K0 = System.currentTimeMillis();
                    if (vscVar.B0) {
                        vscVar.c(!vscVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (vscVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    vscVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(vscVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                vscVar.g();
                return;
        }
    }
}
