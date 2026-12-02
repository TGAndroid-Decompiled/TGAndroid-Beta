package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class b0d implements lic {
    public final byte a;
    public final k0d b;
    public final c c;
    public final long d;

    public b0d(k0d k0dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = k0dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final k0d k0dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final qic qicVar = (qic) obj3;
                TLRPC.User user = k0dVar.f;
                String str2 = k0dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = k0dVar.n0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, k0dVar.n, new qic() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        qic qicVar2 = qicVar;
                        k0d k0dVar2 = k0dVar;
                        String str3 = (String) obj4;
                        k0dVar2.getClass();
                        switch (b2) {
                            case 0:
                                qicVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    k0dVar2.fragmentView.postDelayed(new xzc(k0dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                qicVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    k0dVar2.fragmentView.postDelayed(new xzc(k0dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new a0d(k0dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final qic qicVar2 = (qic) obj3;
                TLRPC.User user2 = k0dVar.f;
                String str4 = k0dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = k0dVar.n0();
                }
                String str5 = k0dVar.n;
                qic qicVar3 = new qic() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        qic qicVar22 = qicVar2;
                        k0d k0dVar2 = k0dVar;
                        String str32 = (String) obj4;
                        k0dVar2.getClass();
                        switch (b2) {
                            case 0:
                                qicVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    k0dVar2.fragmentView.postDelayed(new xzc(k0dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                qicVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    k0dVar2.fragmentView.postDelayed(new xzc(k0dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                a0d a0dVar = new a0d(k0dVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, qicVar3, a0dVar);
                return;
        }
    }
}
