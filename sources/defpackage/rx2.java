package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class rx2 implements nu7 {
    public final byte a;
    public final Object b;

    public rx2(Object obj, byte b) {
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
                k40 k40Var = (k40) obj;
                if (i == 25) {
                    k40Var.o(false);
                    return;
                }
                return;
            case 1:
                avb avbVar = (avb) obj;
                if (i == 265) {
                    avbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((ny0) obj).invalidate();
                return;
            case 3:
                f89 f89Var = (f89) obj;
                if (objArr.length > 1 && objArr[1] == f89Var.k2) {
                    f89Var.y0();
                    return;
                }
                return;
            case 4:
                msb msbVar = (msb) obj;
                if (i == 259) {
                    am.f3(new lab(msbVar, (byte) 27));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                x2d x2dVar = (x2d) obj;
                if (!x2dVar.r && (yaVar = x2dVar.a) != null) {
                    yaVar.h3.O(true);
                    return;
                }
                return;
        }
    }
}
