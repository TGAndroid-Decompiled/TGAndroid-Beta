package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kr7 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public kr7(qs7 qs7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = qs7Var;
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
                ((qs7) obj).getMessagesController().Q3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                return;
            default:
                zfb zfbVar = (zfb) obj;
                int i = zfbVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        zfbVar.a0(-j, j2, this.d);
                        return;
                    }
                    TLRPC.UserFull c2 = cq7.w1(i).c2(j2);
                    if (c2 != null && (peerSettings = c2.settings) != null) {
                        peerSettings.flags &= -16385;
                        peerSettings.charge_paid_message_stars = 0L;
                    }
                    cq7.w1(i).c4.edit().putLong(jz6.m(j2, "dialog_bar_paying_"), 0L).apply();
                    cq7.w1(i).n3(cq7.w1(i).b2(Long.valueOf(j2)), cq7.w1(i).O0(Long.valueOf(-j2)), true);
                    h03.r(i).D(true);
                    v28.f(i).k(246, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public kr7(zfb zfbVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = zfbVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
