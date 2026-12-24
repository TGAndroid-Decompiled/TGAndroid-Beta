package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class v7d implements xpc {
    public final byte a;
    public final e8d b;
    public final c c;
    public final long d;

    public v7d(e8d e8dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = e8dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final e8d e8dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final cqc cqcVar = (cqc) obj3;
                TLRPC.User user = e8dVar.f;
                String str2 = e8dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = e8dVar.n0();
                }
                this.c.u0(user, str2, this.d, str, bArr, null, e8dVar.n, new cqc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        cqc cqcVar2 = cqcVar;
                        e8d e8dVar2 = e8dVar;
                        String str3 = (String) obj4;
                        e8dVar2.getClass();
                        switch (b2) {
                            case 0:
                                cqcVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    e8dVar2.fragmentView.postDelayed(new r7d(e8dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                cqcVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    e8dVar2.fragmentView.postDelayed(new r7d(e8dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new u7d(e8dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final cqc cqcVar2 = (cqc) obj3;
                TLRPC.User user2 = e8dVar.f;
                String str4 = e8dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = e8dVar.n0();
                }
                String str5 = e8dVar.n;
                cqc cqcVar3 = new cqc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        cqc cqcVar22 = cqcVar2;
                        e8d e8dVar2 = e8dVar;
                        String str32 = (String) obj4;
                        e8dVar2.getClass();
                        switch (b2) {
                            case 0:
                                cqcVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    e8dVar2.fragmentView.postDelayed(new r7d(e8dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                cqcVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    e8dVar2.fragmentView.postDelayed(new r7d(e8dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                u7d u7dVar = new u7d(e8dVar, (byte) 3);
                this.c.u0(user2, str4, this.d, str3, bArr, null, str5, cqcVar3, u7dVar);
                return;
        }
    }
}
