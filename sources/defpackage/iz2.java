package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class iz2 implements r18 {
    public final byte a;
    public final Object b;

    public iz2(Object obj, byte b) {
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
                u40 u40Var = (u40) obj;
                if (i == 25) {
                    u40Var.o(false);
                    return;
                }
                return;
            case 1:
                z4c z4cVar = (z4c) obj;
                if (i == 265) {
                    z4cVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((bz0) obj).invalidate();
                return;
            case 3:
                hg9 hg9Var = (hg9) obj;
                if (objArr.length > 1 && objArr[1] == hg9Var.n2) {
                    hg9Var.y0();
                    return;
                }
                return;
            case 4:
                k2c k2cVar = (k2c) obj;
                if (i == 259) {
                    cm.f3(new stb(k2cVar, (byte) 6));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                nfd nfdVar = (nfd) obj;
                if (!nfdVar.r && (zaVar = nfdVar.a) != null) {
                    zaVar.k3.O(true);
                    return;
                }
                return;
        }
    }
}
