package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class d03 implements a38 {
    public final byte a;
    public final Object b;

    public d03(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s50 s50Var = (s50) obj;
                if (i == 25) {
                    s50Var.o(false);
                    return;
                }
                return;
            case 1:
                fqd fqdVar = (fqd) obj;
                if (i == 269) {
                    fqdVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                df5 df5Var = (df5) obj;
                if (df5Var.p >= 0 && df5Var.i()) {
                    df5Var.r();
                    return;
                }
                return;
            case 3:
                ((vz0) obj).invalidate();
                return;
            case 4:
                vh9 vh9Var = (vh9) obj;
                if (objArr.length > 1 && objArr[1] == vh9Var.n2) {
                    vh9Var.y0();
                    return;
                }
                return;
            case 5:
                qnd qndVar = (qnd) obj;
                if (i == 263) {
                    an.h3(new oub(qndVar, (byte) 9));
                    return;
                }
                return;
            case 6:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                k1f k1fVar = (k1f) obj;
                if (!k1fVar.r && (zaVar = k1fVar.a) != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
        }
    }
}
