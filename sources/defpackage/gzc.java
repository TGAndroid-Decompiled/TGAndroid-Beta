package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class gzc implements qhc {
    public final byte a;
    public final pzc b;
    public final c c;
    public final long d;

    public gzc(pzc pzcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = pzcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final pzc pzcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final vhc vhcVar = (vhc) obj3;
                TLRPC.User user = pzcVar.f;
                String str2 = pzcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = pzcVar.n0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, pzcVar.n, new vhc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        vhc vhcVar2 = vhcVar;
                        pzc pzcVar2 = pzcVar;
                        String str3 = (String) obj4;
                        pzcVar2.getClass();
                        switch (b2) {
                            case 0:
                                vhcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    pzcVar2.fragmentView.postDelayed(new czc(pzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                vhcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    pzcVar2.fragmentView.postDelayed(new czc(pzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new fzc(pzcVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final vhc vhcVar2 = (vhc) obj3;
                TLRPC.User user2 = pzcVar.f;
                String str4 = pzcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = pzcVar.n0();
                }
                String str5 = pzcVar.n;
                vhc vhcVar3 = new vhc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        vhc vhcVar22 = vhcVar2;
                        pzc pzcVar2 = pzcVar;
                        String str32 = (String) obj4;
                        pzcVar2.getClass();
                        switch (b2) {
                            case 0:
                                vhcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    pzcVar2.fragmentView.postDelayed(new czc(pzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                vhcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    pzcVar2.fragmentView.postDelayed(new czc(pzcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                fzc fzcVar = new fzc(pzcVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, vhcVar3, fzcVar);
                return;
        }
    }
}
