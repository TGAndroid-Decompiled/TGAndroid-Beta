package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class bzc implements khc {
    public final byte a;
    public final kzc b;
    public final c c;
    public final long d;

    public bzc(kzc kzcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = kzcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final kzc kzcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final phc phcVar = (phc) obj3;
                TLRPC.User user = kzcVar.f;
                String str2 = kzcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = kzcVar.m0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, kzcVar.n, new phc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        phc phcVar2 = phcVar;
                        kzc kzcVar2 = kzcVar;
                        String str3 = (String) obj4;
                        kzcVar2.getClass();
                        switch (b2) {
                            case 0:
                                phcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    kzcVar2.fragmentView.postDelayed(new xyc(kzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                phcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    kzcVar2.fragmentView.postDelayed(new xyc(kzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new azc(kzcVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final phc phcVar2 = (phc) obj3;
                TLRPC.User user2 = kzcVar.f;
                String str4 = kzcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = kzcVar.m0();
                }
                String str5 = kzcVar.n;
                phc phcVar3 = new phc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        phc phcVar22 = phcVar2;
                        kzc kzcVar2 = kzcVar;
                        String str32 = (String) obj4;
                        kzcVar2.getClass();
                        switch (b2) {
                            case 0:
                                phcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    kzcVar2.fragmentView.postDelayed(new xyc(kzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                phcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    kzcVar2.fragmentView.postDelayed(new xyc(kzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                azc azcVar = new azc(kzcVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, phcVar3, azcVar);
                return;
        }
    }
}
