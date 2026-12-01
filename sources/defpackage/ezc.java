package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class ezc implements nhc {
    public final byte a;
    public final nzc b;
    public final c c;
    public final long d;

    public ezc(nzc nzcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = nzcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final nzc nzcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final shc shcVar = (shc) obj3;
                TLRPC.User user = nzcVar.f;
                String str2 = nzcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = nzcVar.m0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, nzcVar.n, new shc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        shc shcVar2 = shcVar;
                        nzc nzcVar2 = nzcVar;
                        String str3 = (String) obj4;
                        nzcVar2.getClass();
                        switch (b2) {
                            case 0:
                                shcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    nzcVar2.fragmentView.postDelayed(new azc(nzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                shcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    nzcVar2.fragmentView.postDelayed(new azc(nzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new dzc(nzcVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final shc shcVar2 = (shc) obj3;
                TLRPC.User user2 = nzcVar.f;
                String str4 = nzcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = nzcVar.m0();
                }
                String str5 = nzcVar.n;
                shc shcVar3 = new shc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        shc shcVar22 = shcVar2;
                        nzc nzcVar2 = nzcVar;
                        String str32 = (String) obj4;
                        nzcVar2.getClass();
                        switch (b2) {
                            case 0:
                                shcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    nzcVar2.fragmentView.postDelayed(new azc(nzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                shcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    nzcVar2.fragmentView.postDelayed(new azc(nzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                dzc dzcVar = new dzc(nzcVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, shcVar3, dzcVar);
                return;
        }
    }
}
