package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lk7 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public lk7(wl7 wl7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = wl7Var;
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
                ((wl7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                a7b a7bVar = (a7b) obj;
                int i = a7bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        a7bVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull Y1 = ij7.s1(i).Y1(j2);
                    if (Y1 != null && (peerSettings = Y1.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    ij7.s1(i).Z3.edit().putLong(a37.n(j2, "dialog_bar_paying_"), 0L).apply();
                    ij7.s1(i).i3(ij7.s1(i).X1(Long.valueOf(j2)), ij7.s1(i).M0(Long.valueOf(-j2)), true);
                    by2.r(i).D(true);
                    ov7.f(i).k(243, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public lk7(a7b a7bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = a7bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
