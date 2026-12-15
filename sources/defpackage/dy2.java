package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class dy2 implements kv7 {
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
                nwb nwbVar = (nwb) obj;
                if (i == 265) {
                    nwbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((ny0) obj).invalidate();
                return;
            case 3:
                g99 g99Var = (g99) obj;
                if (objArr.length > 1 && objArr[1] == g99Var.k2) {
                    g99Var.y0();
                    return;
                }
                return;
            case 4:
                aub aubVar = (aub) obj;
                if (i == 259) {
                    bm.f3(new vtb(aubVar, (byte) 0));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                r4d r4dVar = (r4d) obj;
                if (!r4dVar.r && (zaVar = r4dVar.a) != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
        }
    }
}
