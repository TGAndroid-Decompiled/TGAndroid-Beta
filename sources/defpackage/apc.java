package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class apc implements View.OnClickListener {
    public final byte a;
    public final ppc b;

    public apc(ppc ppcVar, byte b) {
        this.a = b;
        this.b = ppcVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        ppc ppcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    gl.r(ppcVar.S0);
                    ppcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (ppcVar.n0 && ppcVar.m0 && System.currentTimeMillis() - ppcVar.K0 > 500) {
                    gl.r(ppcVar.S0);
                    ppcVar.R0 = false;
                    ppcVar.K0 = System.currentTimeMillis();
                    ppcVar.a0.setRelativePosition(ppcVar.Z);
                    ppcVar.b0 = true;
                    ppcVar.H0 = true;
                    ppcVar.q0 = ppcVar.p0;
                    ppcVar.y();
                    return;
                }
                return;
            case 2:
                if (ppcVar.H0 && System.currentTimeMillis() - ppcVar.K0 > 500) {
                    gl.r(ppcVar.S0);
                    ppcVar.R0 = false;
                    ppcVar.K0 = System.currentTimeMillis();
                    ppcVar.Z.setRelativePosition(ppcVar.a0);
                    ppcVar.b0 = false;
                    ppcVar.H0 = false;
                    ppcVar.q0 = ppcVar.p0;
                    ppcVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - ppcVar.K0 >= 500) {
                    ppcVar.K0 = System.currentTimeMillis();
                    boolean z = ppcVar.C0;
                    if (!z && ppcVar.B0) {
                        ppcVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - ppcVar.K0 >= 500) {
                    ppcVar.K0 = System.currentTimeMillis();
                    if (ppcVar.B0) {
                        ppcVar.c(!ppcVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (ppcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    ppcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(ppcVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                ppcVar.g();
                return;
        }
    }
}
