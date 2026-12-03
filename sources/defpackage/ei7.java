package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ei7 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public ei7(pj7 pj7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = pj7Var;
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
                ((pj7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                c3b c3bVar = (c3b) obj;
                int i = c3bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        c3bVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull Y1 = ah7.s1(i).Y1(j2);
                    if (Y1 != null && (peerSettings = Y1.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    ah7.s1(i).Z3.edit().putLong(x07.n(j2, "dialog_bar_paying_"), 0L).apply();
                    ah7.s1(i).i3(ah7.s1(i).X1(Long.valueOf(j2)), ah7.s1(i).M0(Long.valueOf(-j2)), true);
                    jx2.r(i).D(true);
                    es7.f(i).k(241, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public ei7(c3b c3bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = c3bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
