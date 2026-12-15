package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class b77 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public b77(j77 j77Var, boolean z, a77 a77Var, String str, boolean z2) {
        this.d = j77Var;
        this.b = z;
        this.e = a77Var;
        this.f = str;
        this.c = z2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                j77 j77Var = (j77) obj3;
                j77Var.getClass();
                bm.f3(new jx6(j77Var, this.b, (a77) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                s4b s4bVar = (s4b) obj3;
                s4bVar.getClass();
                bm.f3(new jx6(s4bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public b77(s4b s4bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = s4bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
