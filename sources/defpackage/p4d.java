package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class p4d implements xmc {
    public final byte a;
    public final x4d b;
    public final c c;
    public final long d;

    public p4d(x4d x4dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = x4dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final x4d x4dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final cnc cncVar = (cnc) obj3;
                TLRPC.User user = x4dVar.f;
                String str2 = x4dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = x4dVar.o0();
                }
                this.c.r0(user, str2, this.d, str, bArr, null, x4dVar.n, new cnc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        cnc cncVar2 = cncVar;
                        x4d x4dVar2 = x4dVar;
                        String str3 = (String) obj4;
                        x4dVar2.getClass();
                        switch (b2) {
                            case 0:
                                cncVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    x4dVar2.fragmentView.postDelayed(new l4d(x4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                cncVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    x4dVar2.fragmentView.postDelayed(new l4d(x4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new o4d(x4dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final cnc cncVar2 = (cnc) obj3;
                TLRPC.User user2 = x4dVar.f;
                String str4 = x4dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = x4dVar.o0();
                }
                String str5 = x4dVar.n;
                cnc cncVar3 = new cnc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        cnc cncVar22 = cncVar2;
                        x4d x4dVar2 = x4dVar;
                        String str32 = (String) obj4;
                        x4dVar2.getClass();
                        switch (b2) {
                            case 0:
                                cncVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    x4dVar2.fragmentView.postDelayed(new l4d(x4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                cncVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    x4dVar2.fragmentView.postDelayed(new l4d(x4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                o4d o4dVar = new o4d(x4dVar, (byte) 3);
                this.c.r0(user2, str4, this.d, str3, bArr, null, str5, cncVar3, o4dVar);
                return;
        }
    }
}
