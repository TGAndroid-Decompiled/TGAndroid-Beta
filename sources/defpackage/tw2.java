package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class tw2 implements kp7 {
    public final byte a;
    public final Object b;

    public tw2(Object obj, byte b) {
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
                c40 c40Var = (c40) obj;
                if (i == 25) {
                    c40Var.o(false);
                    return;
                }
                return;
            case 1:
                rpb rpbVar = (rpb) obj;
                if (i == 263) {
                    rpbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((ey0) obj).invalidate();
                return;
            case 3:
                w29 w29Var = (w29) obj;
                if (objArr.length > 1 && objArr[1] == w29Var.k2) {
                    w29Var.y0();
                    return;
                }
                return;
            case 4:
                enb enbVar = (enb) obj;
                if (i == 257) {
                    hm.c3(new bab(enbVar, (byte) 16));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                rxc rxcVar = (rxc) obj;
                if (!rxcVar.r && (waVar = rxcVar.a) != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
