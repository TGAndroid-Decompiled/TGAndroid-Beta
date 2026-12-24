package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class sxc implements View.OnClickListener {
    public final byte a;
    public final hyc b;

    public sxc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (hycVar.n0 && hycVar.m0 && System.currentTimeMillis() - hycVar.K0 > 500) {
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    hycVar.K0 = System.currentTimeMillis();
                    hycVar.a0.setRelativePosition(hycVar.Z);
                    hycVar.b0 = true;
                    hycVar.H0 = true;
                    hycVar.q0 = hycVar.p0;
                    hycVar.y();
                    return;
                }
                return;
            case 2:
                if (hycVar.H0 && System.currentTimeMillis() - hycVar.K0 > 500) {
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    hycVar.K0 = System.currentTimeMillis();
                    hycVar.Z.setRelativePosition(hycVar.a0);
                    hycVar.b0 = false;
                    hycVar.H0 = false;
                    hycVar.q0 = hycVar.p0;
                    hycVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - hycVar.K0 >= 500) {
                    hycVar.K0 = System.currentTimeMillis();
                    boolean z = hycVar.C0;
                    if (!z && hycVar.B0) {
                        hycVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - hycVar.K0 >= 500) {
                    hycVar.K0 = System.currentTimeMillis();
                    if (hycVar.B0) {
                        hycVar.c(!hycVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (hycVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    hycVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(hycVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                hycVar.g();
                return;
        }
    }
}
