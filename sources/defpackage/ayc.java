package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class ayc implements igc {
    public final byte a;
    public final kyc b;
    public final c c;
    public final long d;

    public ayc(kyc kycVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final kyc kycVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final ngc ngcVar = (ngc) obj3;
                TLRPC.User user = kycVar.f;
                String str2 = kycVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = kycVar.m0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, kycVar.n, new ngc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        ngc ngcVar2 = ngcVar;
                        kyc kycVar2 = kycVar;
                        String str3 = (String) obj4;
                        kycVar2.getClass();
                        switch (b2) {
                            case 0:
                                ngcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    kycVar2.fragmentView.postDelayed(new wxc(kycVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                ngcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    kycVar2.fragmentView.postDelayed(new wxc(kycVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new zxc(kycVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final ngc ngcVar2 = (ngc) obj3;
                TLRPC.User user2 = kycVar.f;
                String str4 = kycVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = kycVar.m0();
                }
                String str5 = kycVar.n;
                ngc ngcVar3 = new ngc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        ngc ngcVar22 = ngcVar2;
                        kyc kycVar2 = kycVar;
                        String str32 = (String) obj4;
                        kycVar2.getClass();
                        switch (b2) {
                            case 0:
                                ngcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    kycVar2.fragmentView.postDelayed(new wxc(kycVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                ngcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    kycVar2.fragmentView.postDelayed(new wxc(kycVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                zxc zxcVar = new zxc(kycVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, ngcVar3, zxcVar);
                return;
        }
    }
}
