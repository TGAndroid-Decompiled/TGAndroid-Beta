package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class c77 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public c77(k77 k77Var, boolean z, b77 b77Var, String str, boolean z2) {
        this.d = k77Var;
        this.b = z;
        this.e = b77Var;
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
                k77 k77Var = (k77) obj3;
                k77Var.getClass();
                bm.f3(new kx6(k77Var, this.b, (b77) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                t4b t4bVar = (t4b) obj3;
                t4bVar.getClass();
                bm.f3(new kx6(t4bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public c77(t4b t4bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = t4bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
