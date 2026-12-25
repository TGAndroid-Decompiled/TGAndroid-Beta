package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class j03 implements r28 {
    public final byte a;
    public final Object b;

    public j03(Object obj, byte b) {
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
                u50 u50Var = (u50) obj;
                if (i == 25) {
                    u50Var.o(false);
                    return;
                }
                return;
            case 1:
                u5c u5cVar = (u5c) obj;
                if (i == 269) {
                    u5cVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((zz0) obj).invalidate();
                return;
            case 3:
                bh9 bh9Var = (bh9) obj;
                if (objArr.length > 1 && objArr[1] == bh9Var.n2) {
                    bh9Var.y0();
                    return;
                }
                return;
            case 4:
                f3c f3cVar = (f3c) obj;
                if (i == 263) {
                    cn.g3(new tsb(f3cVar, (byte) 11));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                tgd tgdVar = (tgd) obj;
                if (!tgdVar.r && (zaVar = tgdVar.a) != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
        }
    }
}
