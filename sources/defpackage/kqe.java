package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class kqe implements View.OnClickListener {
    public final byte a;
    public final yqe b;

    public kqe(yqe yqeVar, byte b) {
        this.a = b;
        this.b = yqeVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        yqe yqeVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (yqeVar.q0 && yqeVar.p0 && System.currentTimeMillis() - yqeVar.N0 > 500) {
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    yqeVar.N0 = System.currentTimeMillis();
                    yqeVar.d0.setRelativePosition(yqeVar.c0);
                    yqeVar.e0 = true;
                    yqeVar.K0 = true;
                    yqeVar.t0 = yqeVar.s0;
                    yqeVar.y();
                    return;
                }
                return;
            case 2:
                if (yqeVar.K0 && System.currentTimeMillis() - yqeVar.N0 > 500) {
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    yqeVar.N0 = System.currentTimeMillis();
                    yqeVar.c0.setRelativePosition(yqeVar.d0);
                    yqeVar.e0 = false;
                    yqeVar.K0 = false;
                    yqeVar.t0 = yqeVar.s0;
                    yqeVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - yqeVar.N0 >= 500) {
                    yqeVar.N0 = System.currentTimeMillis();
                    boolean z = yqeVar.F0;
                    if (!z && yqeVar.E0) {
                        yqeVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - yqeVar.N0 >= 500) {
                    yqeVar.N0 = System.currentTimeMillis();
                    if (yqeVar.E0) {
                        yqeVar.c(!yqeVar.F0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (yqeVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    yqeVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(yqeVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                yqeVar.g();
                return;
        }
    }
}
