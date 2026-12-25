package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class cgd implements xwc {
    public final byte a;
    public final kgd b;
    public final c c;
    public final long d;

    public cgd(kgd kgdVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = kgdVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final kgd kgdVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final cxc cxcVar = (cxc) obj3;
                TLRPC.User user = kgdVar.f;
                String str2 = kgdVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = kgdVar.v0();
                }
                this.c.u0(user, str2, this.d, str, bArr, null, kgdVar.n, new cxc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        cxc cxcVar2 = cxcVar;
                        kgd kgdVar2 = kgdVar;
                        String str3 = (String) obj4;
                        kgdVar2.getClass();
                        switch (b2) {
                            case 0:
                                cxcVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    kgdVar2.fragmentView.postDelayed(new yfd(kgdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                cxcVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    kgdVar2.fragmentView.postDelayed(new yfd(kgdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new bgd(kgdVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final cxc cxcVar2 = (cxc) obj3;
                TLRPC.User user2 = kgdVar.f;
                String str4 = kgdVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = kgdVar.v0();
                }
                String str5 = kgdVar.n;
                cxc cxcVar3 = new cxc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        cxc cxcVar22 = cxcVar2;
                        kgd kgdVar2 = kgdVar;
                        String str32 = (String) obj4;
                        kgdVar2.getClass();
                        switch (b2) {
                            case 0:
                                cxcVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    kgdVar2.fragmentView.postDelayed(new yfd(kgdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                cxcVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    kgdVar2.fragmentView.postDelayed(new yfd(kgdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                bgd bgdVar = new bgd(kgdVar, (byte) 3);
                this.c.u0(user2, str4, this.d, str3, bArr, null, str5, cxcVar3, bgdVar);
                return;
        }
    }
}
