package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class g2d implements skc {
    public final byte a;
    public final p2d b;
    public final c c;
    public final long d;

    public g2d(p2d p2dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = p2dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final p2d p2dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final xkc xkcVar = (xkc) obj3;
                TLRPC.User user = p2dVar.f;
                String str2 = p2dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = p2dVar.o0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, p2dVar.n, new xkc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        xkc xkcVar2 = xkcVar;
                        p2d p2dVar2 = p2dVar;
                        String str3 = (String) obj4;
                        p2dVar2.getClass();
                        switch (b2) {
                            case 0:
                                xkcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    p2dVar2.fragmentView.postDelayed(new c2d(p2dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                xkcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    p2dVar2.fragmentView.postDelayed(new c2d(p2dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new f2d(p2dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final xkc xkcVar2 = (xkc) obj3;
                TLRPC.User user2 = p2dVar.f;
                String str4 = p2dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = p2dVar.o0();
                }
                String str5 = p2dVar.n;
                xkc xkcVar3 = new xkc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        xkc xkcVar22 = xkcVar2;
                        p2d p2dVar2 = p2dVar;
                        String str32 = (String) obj4;
                        p2dVar2.getClass();
                        switch (b2) {
                            case 0:
                                xkcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    p2dVar2.fragmentView.postDelayed(new c2d(p2dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                xkcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    p2dVar2.fragmentView.postDelayed(new c2d(p2dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                f2d f2dVar = new f2d(p2dVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, xkcVar3, f2dVar);
                return;
        }
    }
}
