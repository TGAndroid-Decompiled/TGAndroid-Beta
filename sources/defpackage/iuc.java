package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class iuc implements View.OnClickListener {
    public final byte a;
    public final wuc b;

    public iuc(wuc wucVar, byte b) {
        this.a = b;
        this.b = wucVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        wuc wucVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    bm.r(wucVar.S0);
                    wucVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (wucVar.n0 && wucVar.m0 && System.currentTimeMillis() - wucVar.K0 > 500) {
                    bm.r(wucVar.S0);
                    wucVar.R0 = false;
                    wucVar.K0 = System.currentTimeMillis();
                    wucVar.a0.setRelativePosition(wucVar.Z);
                    wucVar.b0 = true;
                    wucVar.H0 = true;
                    wucVar.q0 = wucVar.p0;
                    wucVar.y();
                    return;
                }
                return;
            case 2:
                if (wucVar.H0 && System.currentTimeMillis() - wucVar.K0 > 500) {
                    bm.r(wucVar.S0);
                    wucVar.R0 = false;
                    wucVar.K0 = System.currentTimeMillis();
                    wucVar.Z.setRelativePosition(wucVar.a0);
                    wucVar.b0 = false;
                    wucVar.H0 = false;
                    wucVar.q0 = wucVar.p0;
                    wucVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - wucVar.K0 >= 500) {
                    wucVar.K0 = System.currentTimeMillis();
                    boolean z = wucVar.C0;
                    if (!z && wucVar.B0) {
                        wucVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - wucVar.K0 >= 500) {
                    wucVar.K0 = System.currentTimeMillis();
                    if (wucVar.B0) {
                        wucVar.c(!wucVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (wucVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    wucVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(wucVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                wucVar.g();
                return;
        }
    }
}
