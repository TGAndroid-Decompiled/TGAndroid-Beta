package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class jx2 implements uv7 {
    public final byte a;
    public final Object b;

    public jx2(Object obj, byte b) {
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
                rhe rheVar = (rhe) obj;
                if (i == 269) {
                    rheVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                za5 za5Var = (za5) obj;
                if (za5Var.p >= 0 && za5Var.i()) {
                    za5Var.r();
                    return;
                }
                return;
            case 3:
                ((vy0) obj).invalidate();
                return;
            case 4:
                w89 w89Var = (w89) obj;
                if (objArr.length > 1 && objArr[1] == w89Var.n2) {
                    w89Var.y0();
                    return;
                }
                return;
            case 5:
                dfe dfeVar = (dfe) obj;
                if (i == 263) {
                    nm.h3(new ghb(dfeVar, (byte) 12));
                    return;
                }
                return;
            case 6:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                wrf wrfVar = (wrf) obj;
                if (!wrfVar.r && (xaVar = wrfVar.a) != null) {
                    xaVar.j3.O(true);
                    return;
                }
                return;
        }
    }
}
