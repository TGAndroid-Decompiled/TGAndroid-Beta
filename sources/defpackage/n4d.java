package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class n4d implements umc {
    public final byte a;
    public final v4d b;
    public final c c;
    public final long d;

    public n4d(v4d v4dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = v4dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final v4d v4dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final zmc zmcVar = (zmc) obj3;
                TLRPC.User user = v4dVar.f;
                String str2 = v4dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = v4dVar.o0();
                }
                this.c.r0(user, str2, this.d, str, bArr, null, v4dVar.n, new zmc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        zmc zmcVar2 = zmcVar;
                        v4d v4dVar2 = v4dVar;
                        String str3 = (String) obj4;
                        v4dVar2.getClass();
                        switch (b2) {
                            case 0:
                                zmcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    v4dVar2.fragmentView.postDelayed(new j4d(v4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                zmcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    v4dVar2.fragmentView.postDelayed(new j4d(v4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new m4d(v4dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final zmc zmcVar2 = (zmc) obj3;
                TLRPC.User user2 = v4dVar.f;
                String str4 = v4dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = v4dVar.o0();
                }
                String str5 = v4dVar.n;
                zmc zmcVar3 = new zmc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        zmc zmcVar22 = zmcVar2;
                        v4d v4dVar2 = v4dVar;
                        String str32 = (String) obj4;
                        v4dVar2.getClass();
                        switch (b2) {
                            case 0:
                                zmcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    v4dVar2.fragmentView.postDelayed(new j4d(v4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                zmcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    v4dVar2.fragmentView.postDelayed(new j4d(v4dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                m4d m4dVar = new m4d(v4dVar, (byte) 3);
                this.c.r0(user2, str4, this.d, str3, bArr, null, str5, zmcVar3, m4dVar);
                return;
        }
    }
}
