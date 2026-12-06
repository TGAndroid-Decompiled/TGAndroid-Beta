package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ui7 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public ui7(gk7 gk7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = gk7Var;
        this.b = j;
        this.d = z;
        this.f = inputPeer;
        this.c = j2;
    }

    @Override
    public final void run() {
        TLRPC.PeerSettings peerSettings;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((gk7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                x4b x4bVar = (x4b) obj;
                int i = x4bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        x4bVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull Y1 = qh7.s1(i).Y1(j2);
                    if (Y1 != null && (peerSettings = Y1.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    qh7.s1(i).Z3.edit().putLong(ez6.n(j2, "dialog_bar_paying_"), 0L).apply();
                    qh7.s1(i).i3(qh7.s1(i).X1(Long.valueOf(j2)), qh7.s1(i).M0(Long.valueOf(-j2)), true);
                    nx2.r(i).D(true);
                    yt7.f(i).k(243, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public ui7(x4b x4bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = x4bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
