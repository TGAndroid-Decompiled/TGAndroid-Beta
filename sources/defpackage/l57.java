package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class l57 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public l57(t57 t57Var, boolean z, k57 k57Var, String str, boolean z2) {
        this.d = t57Var;
        this.b = z;
        this.e = k57Var;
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
                t57 t57Var = (t57) obj3;
                t57Var.getClass();
                ul.e3(new sv6(t57Var, this.b, (k57) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                m2b m2bVar = (m2b) obj3;
                m2bVar.getClass();
                ul.e3(new sv6(m2bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public l57(m2b m2bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = m2bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
