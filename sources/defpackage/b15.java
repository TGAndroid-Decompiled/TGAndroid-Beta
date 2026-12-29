package defpackage;

import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class b15 implements nbf {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public b15(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        y1d y1dVar = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                hid hidVar = (hid) obj;
                ((fi) obj3).a(((h15) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                h36 h36Var = (h36) obj4;
                s3e s3eVar = (s3e) obj3;
                ldd lddVar = (ldd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (lddVar instanceof mdd) {
                    y1dVar = ((mdd) lddVar).updates;
                    mk7.w1(h36Var.a).d4(y1dVar, false);
                } else if (lddVar instanceof ndd) {
                    nm.h3(new c36(h36Var, (ndd) lddVar, this.b, (byte) 1));
                }
                nm.h3(new me5(h36Var, tL_error, y1dVar, s3eVar, (byte) 7));
                return;
            case 2:
                mk7 mk7Var = (mk7) obj4;
                zq2 zq2Var = (zq2) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tLEnumObject != null) {
                    mk7Var.h3(0, j, true);
                }
                zq2Var.a(tLEnumObject, tL_error2);
                return;
            case 3:
                mk7 mk7Var2 = (mk7) obj4;
                zq2 zq2Var2 = (zq2) obj3;
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tLEnumObject2 != null) {
                    mk7Var2.h3(0, j, true);
                }
                zq2Var2.a(tLEnumObject2, tL_error3);
                return;
            case 4:
                dp6 dp6Var = (dp6) obj3;
                c8d c8dVar = (c8d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ze) obj4).dismiss();
                if (tL_error4 != null) {
                    dp6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    dp6Var.a(Long.valueOf(j), c8dVar, null);
                    return;
                }
            case 5:
                gn9 gn9Var = (gn9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                y3b y3bVar = (y3b) obj;
                e21 e21Var = (e21) obj2;
                e21Var.d();
                h7b.u(gn9Var.a, y3bVar.a).f(y3bVar.b, tL_starGiftUnique, this.b, null, true, new p(gn9Var, e21Var, tL_starGiftUnique, (byte) 27));
                return;
            default:
                ((w8b) obj4).U0((v6f) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public b15(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
