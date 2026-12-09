package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class qsc implements View.OnClickListener {
    public final byte a;
    public final etc b;

    public qsc(etc etcVar, byte b) {
        this.a = b;
        this.b = etcVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        etc etcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (etcVar.n0 && etcVar.m0 && System.currentTimeMillis() - etcVar.K0 > 500) {
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    etcVar.K0 = System.currentTimeMillis();
                    etcVar.a0.setRelativePosition(etcVar.Z);
                    etcVar.b0 = true;
                    etcVar.H0 = true;
                    etcVar.q0 = etcVar.p0;
                    etcVar.y();
                    return;
                }
                return;
            case 2:
                if (etcVar.H0 && System.currentTimeMillis() - etcVar.K0 > 500) {
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    etcVar.K0 = System.currentTimeMillis();
                    etcVar.Z.setRelativePosition(etcVar.a0);
                    etcVar.b0 = false;
                    etcVar.H0 = false;
                    etcVar.q0 = etcVar.p0;
                    etcVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - etcVar.K0 >= 500) {
                    etcVar.K0 = System.currentTimeMillis();
                    boolean z = etcVar.C0;
                    if (!z && etcVar.B0) {
                        etcVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - etcVar.K0 >= 500) {
                    etcVar.K0 = System.currentTimeMillis();
                    if (etcVar.B0) {
                        etcVar.c(!etcVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (etcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    etcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(etcVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                etcVar.g();
                return;
        }
    }
}
