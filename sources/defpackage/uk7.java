package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uk7 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public uk7(am7 am7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = am7Var;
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
                ((am7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                e7b e7bVar = (e7b) obj;
                int i = e7bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        e7bVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull Y1 = mj7.s1(i).Y1(j2);
                    if (Y1 != null && (peerSettings = Y1.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    mj7.s1(i).Z3.edit().putLong(e37.n(j2, "dialog_bar_paying_"), 0L).apply();
                    mj7.s1(i).i3(mj7.s1(i).X1(Long.valueOf(j2)), mj7.s1(i).M0(Long.valueOf(-j2)), true);
                    by2.r(i).D(true);
                    sv7.f(i).k(243, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public uk7(e7b e7bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = e7bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
