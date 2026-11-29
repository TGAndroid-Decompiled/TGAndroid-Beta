package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class bxc implements mfc {
    public final byte a;
    public final jxc b;
    public final c c;
    public final long d;

    public bxc(jxc jxcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = jxcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final jxc jxcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final rfc rfcVar = (rfc) obj3;
                TLRPC.User user = jxcVar.f;
                String str2 = jxcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = jxcVar.n0();
                }
                this.c.n0(user, str2, this.d, str, bArr, null, jxcVar.n, new rfc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        rfc rfcVar2 = rfcVar;
                        jxc jxcVar2 = jxcVar;
                        String str3 = (String) obj4;
                        jxcVar2.getClass();
                        switch (b2) {
                            case 0:
                                rfcVar2.a(str3);
                                if (!c.K(str3) && str3 == null) {
                                    jxcVar2.fragmentView.postDelayed(new xwc(jxcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                rfcVar2.a(str3);
                                if (!c.K(str3) && str3 == null) {
                                    jxcVar2.fragmentView.postDelayed(new xwc(jxcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new axc(jxcVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final rfc rfcVar2 = (rfc) obj3;
                TLRPC.User user2 = jxcVar.f;
                String str4 = jxcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = jxcVar.n0();
                }
                String str5 = jxcVar.n;
                rfc rfcVar3 = new rfc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        rfc rfcVar22 = rfcVar2;
                        jxc jxcVar2 = jxcVar;
                        String str32 = (String) obj4;
                        jxcVar2.getClass();
                        switch (b2) {
                            case 0:
                                rfcVar22.a(str32);
                                if (!c.K(str32) && str32 == null) {
                                    jxcVar2.fragmentView.postDelayed(new xwc(jxcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                rfcVar22.a(str32);
                                if (!c.K(str32) && str32 == null) {
                                    jxcVar2.fragmentView.postDelayed(new xwc(jxcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                axc axcVar = new axc(jxcVar, (byte) 3);
                this.c.n0(user2, str4, this.d, str3, bArr, null, str5, rfcVar3, axcVar);
                return;
        }
    }
}
