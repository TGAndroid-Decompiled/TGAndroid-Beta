package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class a0d implements kic {
    public final byte a;
    public final j0d b;
    public final c c;
    public final long d;

    public a0d(j0d j0dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = j0dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final j0d j0dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final pic picVar = (pic) obj3;
                TLRPC.User user = j0dVar.f;
                String str2 = j0dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = j0dVar.n0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, j0dVar.n, new pic() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        pic picVar2 = picVar;
                        j0d j0dVar2 = j0dVar;
                        String str3 = (String) obj4;
                        j0dVar2.getClass();
                        switch (b2) {
                            case 0:
                                picVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    j0dVar2.fragmentView.postDelayed(new wzc(j0dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                picVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    j0dVar2.fragmentView.postDelayed(new wzc(j0dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new zzc(j0dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final pic picVar2 = (pic) obj3;
                TLRPC.User user2 = j0dVar.f;
                String str4 = j0dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = j0dVar.n0();
                }
                String str5 = j0dVar.n;
                pic picVar3 = new pic() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        pic picVar22 = picVar2;
                        j0d j0dVar2 = j0dVar;
                        String str32 = (String) obj4;
                        j0dVar2.getClass();
                        switch (b2) {
                            case 0:
                                picVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    j0dVar2.fragmentView.postDelayed(new wzc(j0dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                picVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    j0dVar2.fragmentView.postDelayed(new wzc(j0dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                zzc zzcVar = new zzc(j0dVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, picVar3, zzcVar);
                return;
        }
    }
}
