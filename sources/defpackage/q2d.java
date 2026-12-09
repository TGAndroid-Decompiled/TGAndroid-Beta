package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class q2d implements blc {
    public final byte a;
    public final a3d b;
    public final c c;
    public final long d;

    public q2d(a3d a3dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = a3dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final a3d a3dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final glc glcVar = (glc) obj3;
                TLRPC.User user = a3dVar.f;
                String str2 = a3dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = a3dVar.n0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, a3dVar.n, new glc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        glc glcVar2 = glcVar;
                        a3d a3dVar2 = a3dVar;
                        String str3 = (String) obj4;
                        a3dVar2.getClass();
                        switch (b2) {
                            case 0:
                                glcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    a3dVar2.fragmentView.postDelayed(new m2d(a3dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                glcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    a3dVar2.fragmentView.postDelayed(new m2d(a3dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new p2d(a3dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final glc glcVar2 = (glc) obj3;
                TLRPC.User user2 = a3dVar.f;
                String str4 = a3dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = a3dVar.n0();
                }
                String str5 = a3dVar.n;
                glc glcVar3 = new glc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        glc glcVar22 = glcVar2;
                        a3d a3dVar2 = a3dVar;
                        String str32 = (String) obj4;
                        a3dVar2.getClass();
                        switch (b2) {
                            case 0:
                                glcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    a3dVar2.fragmentView.postDelayed(new m2d(a3dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                glcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    a3dVar2.fragmentView.postDelayed(new m2d(a3dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                p2d p2dVar = new p2d(a3dVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, glcVar3, p2dVar);
                return;
        }
    }
}
