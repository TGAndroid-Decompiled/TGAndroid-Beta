package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class dy2 implements ov7 {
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
                wwb wwbVar = (wwb) obj;
                if (i == 265) {
                    wwbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((ny0) obj).invalidate();
                return;
            case 3:
                k99 k99Var = (k99) obj;
                if (objArr.length > 1 && objArr[1] == k99Var.k2) {
                    k99Var.y0();
                    return;
                }
                return;
            case 4:
                jub jubVar = (jub) obj;
                if (i == 259) {
                    bm.f3(new fub(jubVar, (byte) 0));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                d5d d5dVar = (d5d) obj;
                if (!d5dVar.r && (zaVar = d5dVar.a) != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
        }
    }
}
