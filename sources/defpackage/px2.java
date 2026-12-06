package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class px2 implements ut7 {
    public final byte a;
    public final Object b;

    public px2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        ya yaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f40 f40Var = (f40) obj;
                if (i == 25) {
                    f40Var.o(false);
                    return;
                }
                return;
            case 1:
                iub iubVar = (iub) obj;
                if (i == 265) {
                    iubVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((iy0) obj).invalidate();
                return;
            case 3:
                i79 i79Var = (i79) obj;
                if (objArr.length > 1 && objArr[1] == i79Var.k2) {
                    i79Var.y0();
                    return;
                }
                return;
            case 4:
                vrb vrbVar = (vrb) obj;
                if (i == 259) {
                    ul.e3(new rcb(vrbVar, (byte) 23));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                m2d m2dVar = (m2d) obj;
                if (!m2dVar.r && (yaVar = m2dVar.a) != null) {
                    yaVar.h3.O(true);
                    return;
                }
                return;
        }
    }
}
