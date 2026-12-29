package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class lx2 implements ax7 {
    public final byte a;
    public final Object b;

    public lx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        xa xaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                d50 d50Var = (d50) obj;
                if (i == 25) {
                    d50Var.o(false);
                    return;
                }
                return;
            case 1:
                nke nkeVar = (nke) obj;
                if (i == 269) {
                    nkeVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                bb5 bb5Var = (bb5) obj;
                if (bb5Var.p >= 0 && bb5Var.i()) {
                    bb5Var.r();
                    return;
                }
                return;
            case 3:
                ((vy0) obj).invalidate();
                return;
            case 4:
                pa9 pa9Var = (pa9) obj;
                if (objArr.length > 1 && objArr[1] == pa9Var.n2) {
                    pa9Var.y0();
                    return;
                }
                return;
            case 5:
                zhe zheVar = (zhe) obj;
                if (i == 263) {
                    nm.h3(new vib(zheVar, (byte) 14));
                    return;
                }
                return;
            case 6:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                pvf pvfVar = (pvf) obj;
                if (!pvfVar.r && (xaVar = pvfVar.a) != null) {
                    xaVar.j3.O(true);
                    return;
                }
                return;
        }
    }
}
