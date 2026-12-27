package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class s0f implements lhe {
    public final byte a;
    public final c1f b;
    public final c c;
    public final long d;

    public s0f(c1f c1fVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = c1fVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final c1f c1fVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final qhe qheVar = (qhe) obj3;
                TLRPC.User user = c1fVar.f;
                String str2 = c1fVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = c1fVar.v0();
                }
                this.c.u0(user, str2, this.d, str, bArr, null, c1fVar.n, new qhe() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        qhe qheVar2 = qheVar;
                        c1f c1fVar2 = c1fVar;
                        String str3 = (String) obj4;
                        c1fVar2.getClass();
                        switch (b2) {
                            case 0:
                                qheVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    c1fVar2.fragmentView.postDelayed(new o0f(c1fVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                qheVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    c1fVar2.fragmentView.postDelayed(new o0f(c1fVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new r0f(c1fVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final qhe qheVar2 = (qhe) obj3;
                TLRPC.User user2 = c1fVar.f;
                String str4 = c1fVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = c1fVar.v0();
                }
                String str5 = c1fVar.n;
                qhe qheVar3 = new qhe() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        qhe qheVar22 = qheVar2;
                        c1f c1fVar2 = c1fVar;
                        String str32 = (String) obj4;
                        c1fVar2.getClass();
                        switch (b2) {
                            case 0:
                                qheVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    c1fVar2.fragmentView.postDelayed(new o0f(c1fVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                qheVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    c1fVar2.fragmentView.postDelayed(new o0f(c1fVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                r0f r0fVar = new r0f(c1fVar, (byte) 3);
                this.c.u0(user2, str4, this.d, str3, bArr, null, str5, qheVar3, r0fVar);
                return;
        }
    }
}
