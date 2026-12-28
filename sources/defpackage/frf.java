package defpackage;

import org.telegram.ui.Wallet.c;
public final class frf implements y7f {
    public final byte a;
    public final nrf b;
    public final c c;
    public final long d;

    public frf(nrf nrfVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = nrfVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final nrf nrfVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final d8f d8fVar = (d8f) obj3;
                qzc qzcVar = nrfVar.f;
                String str2 = nrfVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = nrfVar.v0();
                }
                this.c.u0(qzcVar, str2, this.d, str, bArr, null, nrfVar.n, new d8f() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        d8f d8fVar2 = d8fVar;
                        nrf nrfVar2 = nrfVar;
                        String str3 = (String) obj4;
                        nrfVar2.getClass();
                        switch (b2) {
                            case 0:
                                d8fVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    nrfVar2.fragmentView.postDelayed(new brf(nrfVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                d8fVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    nrfVar2.fragmentView.postDelayed(new brf(nrfVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new erf(nrfVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final d8f d8fVar2 = (d8f) obj3;
                qzc qzcVar2 = nrfVar.f;
                String str4 = nrfVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = nrfVar.v0();
                }
                String str5 = nrfVar.n;
                d8f d8fVar3 = new d8f() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        d8f d8fVar22 = d8fVar2;
                        nrf nrfVar2 = nrfVar;
                        String str32 = (String) obj4;
                        nrfVar2.getClass();
                        switch (b2) {
                            case 0:
                                d8fVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    nrfVar2.fragmentView.postDelayed(new brf(nrfVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                d8fVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    nrfVar2.fragmentView.postDelayed(new brf(nrfVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                erf erfVar = new erf(nrfVar, (byte) 3);
                this.c.u0(qzcVar2, str4, this.d, str3, bArr, null, str5, d8fVar3, erfVar);
                return;
        }
    }
}
