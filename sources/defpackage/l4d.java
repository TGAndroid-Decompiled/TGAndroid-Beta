package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class l4d implements smc {
    public final byte a;
    public final t4d b;
    public final c c;
    public final long d;

    public l4d(t4d t4dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = t4dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final t4d t4dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final xmc xmcVar = (xmc) obj3;
                TLRPC.User user = t4dVar.f;
                String str2 = t4dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = t4dVar.o0();
                }
                this.c.r0(user, str2, this.d, str, bArr, null, t4dVar.n, new xmc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        xmc xmcVar2 = xmcVar;
                        t4d t4dVar2 = t4dVar;
                        String str3 = (String) obj4;
                        t4dVar2.getClass();
                        switch (b2) {
                            case 0:
                                xmcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    t4dVar2.fragmentView.postDelayed(new h4d(t4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                xmcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    t4dVar2.fragmentView.postDelayed(new h4d(t4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new k4d(t4dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final xmc xmcVar2 = (xmc) obj3;
                TLRPC.User user2 = t4dVar.f;
                String str4 = t4dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = t4dVar.o0();
                }
                String str5 = t4dVar.n;
                xmc xmcVar3 = new xmc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        xmc xmcVar22 = xmcVar2;
                        t4d t4dVar2 = t4dVar;
                        String str32 = (String) obj4;
                        t4dVar2.getClass();
                        switch (b2) {
                            case 0:
                                xmcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    t4dVar2.fragmentView.postDelayed(new h4d(t4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                xmcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    t4dVar2.fragmentView.postDelayed(new h4d(t4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                k4d k4dVar = new k4d(t4dVar, (byte) 3);
                this.c.r0(user2, str4, this.d, str3, bArr, null, str5, xmcVar3, k4dVar);
                return;
        }
    }
}
