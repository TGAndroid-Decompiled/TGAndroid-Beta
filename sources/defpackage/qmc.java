package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class qmc implements View.OnClickListener {
    public final byte a;
    public final enc b;

    public qmc(enc encVar, byte b) {
        this.a = b;
        this.b = encVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        enc encVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (encVar.n0 && encVar.m0 && System.currentTimeMillis() - encVar.K0 > 500) {
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    encVar.K0 = System.currentTimeMillis();
                    encVar.a0.setRelativePosition(encVar.Z);
                    encVar.b0 = true;
                    encVar.H0 = true;
                    encVar.q0 = encVar.p0;
                    encVar.y();
                    return;
                }
                return;
            case 2:
                if (encVar.H0 && System.currentTimeMillis() - encVar.K0 > 500) {
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    encVar.K0 = System.currentTimeMillis();
                    encVar.Z.setRelativePosition(encVar.a0);
                    encVar.b0 = false;
                    encVar.H0 = false;
                    encVar.q0 = encVar.p0;
                    encVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - encVar.K0 >= 500) {
                    encVar.K0 = System.currentTimeMillis();
                    boolean z = encVar.C0;
                    if (!z && encVar.B0) {
                        encVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - encVar.K0 >= 500) {
                    encVar.K0 = System.currentTimeMillis();
                    if (encVar.B0) {
                        encVar.c(!encVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (encVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    encVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(encVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                encVar.g();
                return;
        }
    }
}
