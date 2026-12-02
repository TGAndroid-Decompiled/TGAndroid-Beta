package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class kx2 implements as7 {
    public final byte a;
    public final Object b;

    public kx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z30 z30Var = (z30) obj;
                if (i == 25) {
                    z30Var.o(false);
                    return;
                }
                return;
            case 1:
                osb osbVar = (osb) obj;
                if (i == 263) {
                    osbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((cy0) obj).invalidate();
                return;
            case 3:
                q59 q59Var = (q59) obj;
                if (objArr.length > 1 && objArr[1] == q59Var.k2) {
                    q59Var.y0();
                    return;
                }
                return;
            case 4:
                bqb bqbVar = (bqb) obj;
                if (i == 257) {
                    ol.d3(new ocb(bqbVar, (byte) 17));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                s0d s0dVar = (s0d) obj;
                if (!s0dVar.r && (waVar = s0dVar.a) != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
