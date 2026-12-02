package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class bqc implements View.OnClickListener {
    public final byte a;
    public final qqc b;

    public bqc(qqc qqcVar, byte b) {
        this.a = b;
        this.b = qqcVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        qqc qqcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    ol.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (qqcVar.n0 && qqcVar.m0 && System.currentTimeMillis() - qqcVar.K0 > 500) {
                    ol.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    qqcVar.K0 = System.currentTimeMillis();
                    qqcVar.a0.setRelativePosition(qqcVar.Z);
                    qqcVar.b0 = true;
                    qqcVar.H0 = true;
                    qqcVar.q0 = qqcVar.p0;
                    qqcVar.y();
                    return;
                }
                return;
            case 2:
                if (qqcVar.H0 && System.currentTimeMillis() - qqcVar.K0 > 500) {
                    ol.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    qqcVar.K0 = System.currentTimeMillis();
                    qqcVar.Z.setRelativePosition(qqcVar.a0);
                    qqcVar.b0 = false;
                    qqcVar.H0 = false;
                    qqcVar.q0 = qqcVar.p0;
                    qqcVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - qqcVar.K0 >= 500) {
                    qqcVar.K0 = System.currentTimeMillis();
                    boolean z = qqcVar.C0;
                    if (!z && qqcVar.B0) {
                        qqcVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - qqcVar.K0 >= 500) {
                    qqcVar.K0 = System.currentTimeMillis();
                    if (qqcVar.B0) {
                        qqcVar.c(!qqcVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (qqcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    qqcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(qqcVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                qqcVar.g();
                return;
        }
    }
}
