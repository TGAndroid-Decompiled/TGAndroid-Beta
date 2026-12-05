package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class p1d implements akc {
    public final byte a;
    public final x1d b;
    public final c c;
    public final long d;

    public p1d(x1d x1dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = x1dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final x1d x1dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final fkc fkcVar = (fkc) obj3;
                TLRPC.User user = x1dVar.f;
                String str2 = x1dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = x1dVar.n0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, x1dVar.n, new fkc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        fkc fkcVar2 = fkcVar;
                        x1d x1dVar2 = x1dVar;
                        String str3 = (String) obj4;
                        x1dVar2.getClass();
                        switch (b2) {
                            case 0:
                                fkcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    x1dVar2.fragmentView.postDelayed(new l1d(x1dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                fkcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    x1dVar2.fragmentView.postDelayed(new l1d(x1dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new o1d(x1dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final fkc fkcVar2 = (fkc) obj3;
                TLRPC.User user2 = x1dVar.f;
                String str4 = x1dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = x1dVar.n0();
                }
                String str5 = x1dVar.n;
                fkc fkcVar3 = new fkc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        fkc fkcVar22 = fkcVar2;
                        x1d x1dVar2 = x1dVar;
                        String str32 = (String) obj4;
                        x1dVar2.getClass();
                        switch (b2) {
                            case 0:
                                fkcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    x1dVar2.fragmentView.postDelayed(new l1d(x1dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                fkcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    x1dVar2.fragmentView.postDelayed(new l1d(x1dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                o1d o1dVar = new o1d(x1dVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, fkcVar3, o1dVar);
                return;
        }
    }
}
