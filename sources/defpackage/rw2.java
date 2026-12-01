package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class rw2 implements gr7 {
    public final byte a;
    public final Object b;

    public rw2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        va vaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m30 m30Var = (m30) obj;
                if (i == 25) {
                    m30Var.o(false);
                    return;
                }
                return;
            case 1:
                qrb qrbVar = (qrb) obj;
                if (i == 263) {
                    qrbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((qx0) obj).invalidate();
                return;
            case 3:
                u49 u49Var = (u49) obj;
                if (objArr.length > 1 && objArr[1] == u49Var.k2) {
                    u49Var.y0();
                    return;
                }
                return;
            case 4:
                dpb dpbVar = (dpb) obj;
                if (i == 257) {
                    gl.d3(new lbb(dpbVar, (byte) 19));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                szc szcVar = (szc) obj;
                if (!szcVar.r && (vaVar = szcVar.a) != null) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
