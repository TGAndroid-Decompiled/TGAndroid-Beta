package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class ux2 implements zu7 {
    public final byte a;
    public final Object b;

    public ux2(Object obj, byte b) {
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
                evb evbVar = (evb) obj;
                if (i == 265) {
                    evbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((ny0) obj).invalidate();
                return;
            case 3:
                o89 o89Var = (o89) obj;
                if (objArr.length > 1 && objArr[1] == o89Var.k2) {
                    o89Var.y0();
                    return;
                }
                return;
            case 4:
                rsb rsbVar = (rsb) obj;
                if (i == 259) {
                    bm.f3(new n7b(rsbVar, (byte) 29));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                i3d i3dVar = (i3d) obj;
                if (!i3dVar.r && (zaVar = i3dVar.a) != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
        }
    }
}
