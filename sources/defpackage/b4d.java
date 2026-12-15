package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class b4d implements lmc {
    public final byte a;
    public final j4d b;
    public final c c;
    public final long d;

    public b4d(j4d j4dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = j4dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final j4d j4dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final qmc qmcVar = (qmc) obj3;
                TLRPC.User user = j4dVar.f;
                String str2 = j4dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = j4dVar.o0();
                }
                this.c.r0(user, str2, this.d, str, bArr, null, j4dVar.n, new qmc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        qmc qmcVar2 = qmcVar;
                        j4d j4dVar2 = j4dVar;
                        String str3 = (String) obj4;
                        j4dVar2.getClass();
                        switch (b2) {
                            case 0:
                                qmcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    j4dVar2.fragmentView.postDelayed(new x3d(j4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                qmcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    j4dVar2.fragmentView.postDelayed(new x3d(j4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new a4d(j4dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final qmc qmcVar2 = (qmc) obj3;
                TLRPC.User user2 = j4dVar.f;
                String str4 = j4dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = j4dVar.o0();
                }
                String str5 = j4dVar.n;
                qmc qmcVar3 = new qmc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        qmc qmcVar22 = qmcVar2;
                        j4d j4dVar2 = j4dVar;
                        String str32 = (String) obj4;
                        j4dVar2.getClass();
                        switch (b2) {
                            case 0:
                                qmcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    j4dVar2.fragmentView.postDelayed(new x3d(j4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                qmcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    j4dVar2.fragmentView.postDelayed(new x3d(j4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                a4d a4dVar = new a4d(j4dVar, (byte) 3);
                this.c.r0(user2, str4, this.d, str3, bArr, null, str5, qmcVar3, a4dVar);
                return;
        }
    }
}
