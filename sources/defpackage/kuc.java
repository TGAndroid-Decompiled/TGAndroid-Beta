package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class kuc implements View.OnClickListener {
    public final byte a;
    public final yuc b;

    public kuc(yuc yucVar, byte b) {
        this.a = b;
        this.b = yucVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        yuc yucVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    bm.r(yucVar.S0);
                    yucVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (yucVar.n0 && yucVar.m0 && System.currentTimeMillis() - yucVar.K0 > 500) {
                    bm.r(yucVar.S0);
                    yucVar.R0 = false;
                    yucVar.K0 = System.currentTimeMillis();
                    yucVar.a0.setRelativePosition(yucVar.Z);
                    yucVar.b0 = true;
                    yucVar.H0 = true;
                    yucVar.q0 = yucVar.p0;
                    yucVar.y();
                    return;
                }
                return;
            case 2:
                if (yucVar.H0 && System.currentTimeMillis() - yucVar.K0 > 500) {
                    bm.r(yucVar.S0);
                    yucVar.R0 = false;
                    yucVar.K0 = System.currentTimeMillis();
                    yucVar.Z.setRelativePosition(yucVar.a0);
                    yucVar.b0 = false;
                    yucVar.H0 = false;
                    yucVar.q0 = yucVar.p0;
                    yucVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - yucVar.K0 >= 500) {
                    yucVar.K0 = System.currentTimeMillis();
                    boolean z = yucVar.C0;
                    if (!z && yucVar.B0) {
                        yucVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - yucVar.K0 >= 500) {
                    yucVar.K0 = System.currentTimeMillis();
                    if (yucVar.B0) {
                        yucVar.c(!yucVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (yucVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    yucVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(yucVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                yucVar.g();
                return;
        }
    }
}
