package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class l03 implements f38 {
    public final byte a;
    public final Object b;

    public l03(Object obj, byte b) {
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
                b7c b7cVar = (b7c) obj;
                if (i == 269) {
                    b7cVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((a01) obj).invalidate();
                return;
            case 3:
                bi9 bi9Var = (bi9) obj;
                if (objArr.length > 1 && objArr[1] == bi9Var.n2) {
                    bi9Var.y0();
                    return;
                }
                return;
            case 4:
                l4c l4cVar = (l4c) obj;
                if (i == 263) {
                    cn.g3(new vub(l4cVar, (byte) 9));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                cid cidVar = (cid) obj;
                if (!cidVar.r && (zaVar = cidVar.a) != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
        }
    }
}
