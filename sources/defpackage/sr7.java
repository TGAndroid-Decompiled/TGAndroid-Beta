package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sr7 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public sr7(at7 at7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = at7Var;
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
                ((at7) obj).getMessagesController().R3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                sgb sgbVar = (sgb) obj;
                int i = sgbVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        sgbVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull c2 = kq7.w1(i).c2(j2);
                    if (c2 != null && (peerSettings = c2.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    kq7.w1(i).c4.edit().putLong(qz6.m(j2, "dialog_bar_paying_"), 0L).apply();
                    kq7.w1(i).n3(kq7.w1(i).b2(Long.valueOf(j2)), kq7.w1(i).O0(Long.valueOf(-j2)), true);
                    b03.r(i).D(true);
                    e38.f(i).k(246, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public sr7(sgb sgbVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = sgbVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
