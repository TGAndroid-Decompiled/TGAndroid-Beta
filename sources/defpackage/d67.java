package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class d67 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public d67(l67 l67Var, boolean z, c67 c67Var, String str, boolean z2) {
        this.d = l67Var;
        this.b = z;
        this.e = c67Var;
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
                l67 l67Var = (l67) obj3;
                l67Var.getClass();
                am.f3(new lw6(l67Var, this.b, (c67) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                d3b d3bVar = (d3b) obj3;
                d3bVar.getClass();
                am.f3(new lw6(d3bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public d67(d3b d3bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = d3bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
