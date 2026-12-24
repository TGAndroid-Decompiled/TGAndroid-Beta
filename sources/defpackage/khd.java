package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class khd implements fyc {
    public final byte a;
    public final thd b;
    public final c c;
    public final long d;

    public khd(thd thdVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = thdVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final thd thdVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final kyc kycVar = (kyc) obj3;
                TLRPC.User user = thdVar.f;
                String str2 = thdVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = thdVar.u0();
                }
                this.c.u0(user, str2, this.d, str, bArr, null, thdVar.n, new kyc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        kyc kycVar2 = kycVar;
                        thd thdVar2 = thdVar;
                        String str3 = (String) obj4;
                        thdVar2.getClass();
                        switch (b2) {
                            case 0:
                                kycVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    thdVar2.fragmentView.postDelayed(new ghd(thdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                kycVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    thdVar2.fragmentView.postDelayed(new ghd(thdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new jhd(thdVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final kyc kycVar2 = (kyc) obj3;
                TLRPC.User user2 = thdVar.f;
                String str4 = thdVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = thdVar.u0();
                }
                String str5 = thdVar.n;
                kyc kycVar3 = new kyc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        kyc kycVar22 = kycVar2;
                        thd thdVar2 = thdVar;
                        String str32 = (String) obj4;
                        thdVar2.getClass();
                        switch (b2) {
                            case 0:
                                kycVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    thdVar2.fragmentView.postDelayed(new ghd(thdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                kycVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    thdVar2.fragmentView.postDelayed(new ghd(thdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                jhd jhdVar = new jhd(thdVar, (byte) 3);
                this.c.u0(user2, str4, this.d, str3, bArr, null, str5, kycVar3, jhdVar);
                return;
        }
    }
}
