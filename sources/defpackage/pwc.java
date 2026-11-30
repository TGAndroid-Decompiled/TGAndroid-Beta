package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class pwc implements bfc {
    public final byte a;
    public final zwc b;
    public final c c;
    public final long d;

    public pwc(zwc zwcVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = zwcVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final zwc zwcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final gfc gfcVar = (gfc) obj3;
                TLRPC.User user = zwcVar.f;
                String str2 = zwcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = zwcVar.l0();
                }
                this.c.n0(user, str2, this.d, str, bArr, null, zwcVar.n, new gfc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        gfc gfcVar2 = gfcVar;
                        zwc zwcVar2 = zwcVar;
                        String str3 = (String) obj4;
                        zwcVar2.getClass();
                        switch (b2) {
                            case 0:
                                gfcVar2.a(str3);
                                if (!c.K(str3) && str3 == null) {
                                    zwcVar2.fragmentView.postDelayed(new lwc(zwcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                gfcVar2.a(str3);
                                if (!c.K(str3) && str3 == null) {
                                    zwcVar2.fragmentView.postDelayed(new lwc(zwcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new owc(zwcVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final gfc gfcVar2 = (gfc) obj3;
                TLRPC.User user2 = zwcVar.f;
                String str4 = zwcVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = zwcVar.l0();
                }
                String str5 = zwcVar.n;
                gfc gfcVar3 = new gfc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        gfc gfcVar22 = gfcVar2;
                        zwc zwcVar2 = zwcVar;
                        String str32 = (String) obj4;
                        zwcVar2.getClass();
                        switch (b2) {
                            case 0:
                                gfcVar22.a(str32);
                                if (!c.K(str32) && str32 == null) {
                                    zwcVar2.fragmentView.postDelayed(new lwc(zwcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                gfcVar22.a(str32);
                                if (!c.K(str32) && str32 == null) {
                                    zwcVar2.fragmentView.postDelayed(new lwc(zwcVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                owc owcVar = new owc(zwcVar, (byte) 3);
                this.c.n0(user2, str4, this.d, str3, bArr, null, str5, gfcVar3, owcVar);
                return;
        }
    }
}
