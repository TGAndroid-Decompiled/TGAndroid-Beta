package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class dpc implements View.OnClickListener {
    public final byte a;
    public final spc b;

    public dpc(spc spcVar, byte b) {
        this.a = b;
        this.b = spcVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        spc spcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    gl.r(spcVar.S0);
                    spcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (spcVar.n0 && spcVar.m0 && System.currentTimeMillis() - spcVar.K0 > 500) {
                    gl.r(spcVar.S0);
                    spcVar.R0 = false;
                    spcVar.K0 = System.currentTimeMillis();
                    spcVar.a0.setRelativePosition(spcVar.Z);
                    spcVar.b0 = true;
                    spcVar.H0 = true;
                    spcVar.q0 = spcVar.p0;
                    spcVar.y();
                    return;
                }
                return;
            case 2:
                if (spcVar.H0 && System.currentTimeMillis() - spcVar.K0 > 500) {
                    gl.r(spcVar.S0);
                    spcVar.R0 = false;
                    spcVar.K0 = System.currentTimeMillis();
                    spcVar.Z.setRelativePosition(spcVar.a0);
                    spcVar.b0 = false;
                    spcVar.H0 = false;
                    spcVar.q0 = spcVar.p0;
                    spcVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - spcVar.K0 >= 500) {
                    spcVar.K0 = System.currentTimeMillis();
                    boolean z = spcVar.C0;
                    if (!z && spcVar.B0) {
                        spcVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - spcVar.K0 >= 500) {
                    spcVar.K0 = System.currentTimeMillis();
                    if (spcVar.B0) {
                        spcVar.c(!spcVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (spcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    spcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(spcVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                spcVar.g();
                return;
        }
    }
}
