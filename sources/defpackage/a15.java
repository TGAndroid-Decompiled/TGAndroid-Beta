package defpackage;

import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class a15 implements w7f {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public a15(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ezc ezcVar = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                nfd nfdVar = (nfd) obj;
                ((fi) obj3).a(((g15) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                g36 g36Var = (g36) obj4;
                v0e v0eVar = (v0e) obj3;
                rad radVar = (rad) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (radVar instanceof sad) {
                    ezcVar = ((sad) radVar).updates;
                    gj7.w1(g36Var.a).f4(ezcVar, false);
                } else if (radVar instanceof tad) {
                    nm.h3(new b36(g36Var, (tad) radVar, this.b, (byte) 1));
                }
                nm.h3(new ke5(g36Var, tL_error, ezcVar, v0eVar, (byte) 7));
                return;
            case 2:
                gj7 gj7Var = (gj7) obj4;
                yq2 yq2Var = (yq2) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tLEnumObject != null) {
                    gj7Var.j3(0, j, true);
                }
                yq2Var.a(tLEnumObject, tL_error2);
                return;
            case 3:
                gj7 gj7Var2 = (gj7) obj4;
                yq2 yq2Var2 = (yq2) obj3;
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tLEnumObject2 != null) {
                    gj7Var2.j3(0, j, true);
                }
                yq2Var2.a(tLEnumObject2, tL_error3);
                return;
            case 4:
                io6 io6Var = (io6) obj3;
                i5d i5dVar = (i5d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ze) obj4).dismiss();
                if (tL_error4 != null) {
                    io6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    io6Var.a(Long.valueOf(j), i5dVar, null);
                    return;
                }
            case 5:
                nl9 nl9Var = (nl9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                f2b f2bVar = (f2b) obj;
                d21 d21Var = (d21) obj2;
                d21Var.d();
                o5b.u(nl9Var.a, f2bVar.a).f(f2bVar.b, tL_starGiftUnique, this.b, null, true, new p(nl9Var, d21Var, tL_starGiftUnique, (byte) 27));
                return;
            default:
                ((d7b) obj4).U0((d3f) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public a15(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
