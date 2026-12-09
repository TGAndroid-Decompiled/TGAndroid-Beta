package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p67 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public p67(x67 x67Var, boolean z, o67 o67Var, String str, boolean z2) {
        this.d = x67Var;
        this.b = z;
        this.e = o67Var;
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
                x67 x67Var = (x67) obj3;
                x67Var.getClass();
                bm.f3(new xw6(x67Var, this.b, (o67) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                h3b h3bVar = (h3b) obj3;
                h3bVar.getClass();
                bm.f3(new xw6(h3bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public p67(h3b h3bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = h3bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
