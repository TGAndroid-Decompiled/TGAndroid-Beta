package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bk7 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public bk7(ml7 ml7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = ml7Var;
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
                ((ml7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                s5b s5bVar = (s5b) obj;
                int i = s5bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        s5bVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull Y1 = xi7.s1(i).Y1(j2);
                    if (Y1 != null && (peerSettings = Y1.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    xi7.s1(i).Z3.edit().putLong(j07.n(j2, "dialog_bar_paying_"), 0L).apply();
                    xi7.s1(i).i3(xi7.s1(i).X1(Long.valueOf(j2)), xi7.s1(i).M0(Long.valueOf(-j2)), true);
                    sx2.r(i).D(true);
                    dv7.f(i).k(243, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public bk7(s5b s5bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = s5bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
