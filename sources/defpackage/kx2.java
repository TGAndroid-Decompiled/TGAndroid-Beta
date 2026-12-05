package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class kx2 implements nt7 {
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
                a40 a40Var = (a40) obj;
                if (i == 25) {
                    a40Var.o(false);
                    return;
                }
                return;
            case 1:
                bub bubVar = (bub) obj;
                if (i == 265) {
                    bubVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((dy0) obj).invalidate();
                return;
            case 3:
                z69 z69Var = (z69) obj;
                if (objArr.length > 1 && objArr[1] == z69Var.k2) {
                    z69Var.y0();
                    return;
                }
                return;
            case 4:
                orb orbVar = (orb) obj;
                if (i == 259) {
                    pl.e3(new icb(orbVar, (byte) 23));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                f2d f2dVar = (f2d) obj;
                if (!f2dVar.r && (waVar = f2dVar.a) != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
