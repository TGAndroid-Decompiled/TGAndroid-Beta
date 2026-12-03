package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class kx2 implements zr7 {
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
                nsb nsbVar = (nsb) obj;
                if (i == 263) {
                    nsbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((cy0) obj).invalidate();
                return;
            case 3:
                p59 p59Var = (p59) obj;
                if (objArr.length > 1 && objArr[1] == p59Var.k2) {
                    p59Var.y0();
                    return;
                }
                return;
            case 4:
                aqb aqbVar = (aqb) obj;
                if (i == 257) {
                    ol.d3(new ncb(aqbVar, (byte) 17));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                r0d r0dVar = (r0d) obj;
                if (!r0dVar.r && (waVar = r0dVar.a) != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
