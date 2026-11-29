package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class u27 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public u27(c37 c37Var, boolean z, t27 t27Var, String str, boolean z2) {
        this.d = c37Var;
        this.b = z;
        this.e = t27Var;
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
                c37 c37Var = (c37) obj3;
                c37Var.getClass();
                hm.c3(new ct6(c37Var, this.b, (t27) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                sxa sxaVar = (sxa) obj3;
                sxaVar.getClass();
                hm.c3(new ct6(sxaVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public u27(sxa sxaVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = sxaVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
