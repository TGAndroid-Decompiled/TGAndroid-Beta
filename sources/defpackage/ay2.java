package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class ay2 implements tw7 {
    public final byte a;
    public final Object b;

    public ay2(Object obj, byte b) {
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
                fzb fzbVar = (fzb) obj;
                if (i == 268) {
                    fzbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((jy0) obj).invalidate();
                return;
            case 3:
                hb9 hb9Var = (hb9) obj;
                if (objArr.length > 1 && objArr[1] == hb9Var.k2) {
                    hb9Var.y0();
                    return;
                }
                return;
            case 4:
                rwb rwbVar = (rwb) obj;
                if (i == 262) {
                    bm.g3(new mcb(rwbVar, (byte) 28));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                m8d m8dVar = (m8d) obj;
                if (!m8dVar.r && (zaVar = m8dVar.a) != null) {
                    zaVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
