package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class c37 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public c37(k37 k37Var, boolean z, b37 b37Var, String str, boolean z2) {
        this.d = k37Var;
        this.b = z;
        this.e = b37Var;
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
                k37 k37Var = (k37) obj3;
                k37Var.getClass();
                hl.d3(new kt6(k37Var, this.b, (b37) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                sya syaVar = (sya) obj3;
                syaVar.getClass();
                hl.d3(new kt6(syaVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public c37(sya syaVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = syaVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
