package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class muc implements View.OnClickListener {
    public final byte a;
    public final avc b;

    public muc(avc avcVar, byte b) {
        this.a = b;
        this.b = avcVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        avc avcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    bm.r(avcVar.S0);
                    avcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (avcVar.n0 && avcVar.m0 && System.currentTimeMillis() - avcVar.K0 > 500) {
                    bm.r(avcVar.S0);
                    avcVar.R0 = false;
                    avcVar.K0 = System.currentTimeMillis();
                    avcVar.a0.setRelativePosition(avcVar.Z);
                    avcVar.b0 = true;
                    avcVar.H0 = true;
                    avcVar.q0 = avcVar.p0;
                    avcVar.y();
                    return;
                }
                return;
            case 2:
                if (avcVar.H0 && System.currentTimeMillis() - avcVar.K0 > 500) {
                    bm.r(avcVar.S0);
                    avcVar.R0 = false;
                    avcVar.K0 = System.currentTimeMillis();
                    avcVar.Z.setRelativePosition(avcVar.a0);
                    avcVar.b0 = false;
                    avcVar.H0 = false;
                    avcVar.q0 = avcVar.p0;
                    avcVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - avcVar.K0 >= 500) {
                    avcVar.K0 = System.currentTimeMillis();
                    boolean z = avcVar.C0;
                    if (!z && avcVar.B0) {
                        avcVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - avcVar.K0 >= 500) {
                    avcVar.K0 = System.currentTimeMillis();
                    if (avcVar.B0) {
                        avcVar.c(!avcVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (avcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    avcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(avcVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                avcVar.g();
                return;
        }
    }
}
