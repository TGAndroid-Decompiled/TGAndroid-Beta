package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class dy2 implements qv7 {
    public final byte a;
    public final Object b;

    public dy2(Object obj, byte b) {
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
                k40 k40Var = (k40) obj;
                if (i == 25) {
                    k40Var.o(false);
                    return;
                }
                return;
            case 1:
                ywb ywbVar = (ywb) obj;
                if (i == 265) {
                    ywbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((ny0) obj).invalidate();
                return;
            case 3:
                m99 m99Var = (m99) obj;
                if (objArr.length > 1 && objArr[1] == m99Var.k2) {
                    m99Var.y0();
                    return;
                }
                return;
            case 4:
                lub lubVar = (lub) obj;
                if (i == 259) {
                    bm.f3(new wrb(lubVar, (byte) 1));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                f5d f5dVar = (f5d) obj;
                if (!f5dVar.r && (zaVar = f5dVar.a) != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
        }
    }
}
