package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class qrc implements View.OnClickListener {
    public final byte a;
    public final esc b;

    public qrc(esc escVar, byte b) {
        this.a = b;
        this.b = escVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        esc escVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    pl.r(escVar.S0);
                    escVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (escVar.n0 && escVar.m0 && System.currentTimeMillis() - escVar.K0 > 500) {
                    pl.r(escVar.S0);
                    escVar.R0 = false;
                    escVar.K0 = System.currentTimeMillis();
                    escVar.a0.setRelativePosition(escVar.Z);
                    escVar.b0 = true;
                    escVar.H0 = true;
                    escVar.q0 = escVar.p0;
                    escVar.y();
                    return;
                }
                return;
            case 2:
                if (escVar.H0 && System.currentTimeMillis() - escVar.K0 > 500) {
                    pl.r(escVar.S0);
                    escVar.R0 = false;
                    escVar.K0 = System.currentTimeMillis();
                    escVar.Z.setRelativePosition(escVar.a0);
                    escVar.b0 = false;
                    escVar.H0 = false;
                    escVar.q0 = escVar.p0;
                    escVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - escVar.K0 >= 500) {
                    escVar.K0 = System.currentTimeMillis();
                    boolean z = escVar.C0;
                    if (!z && escVar.B0) {
                        escVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - escVar.K0 >= 500) {
                    escVar.K0 = System.currentTimeMillis();
                    if (escVar.B0) {
                        escVar.c(!escVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (escVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    escVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(escVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                escVar.g();
                return;
        }
    }
}
