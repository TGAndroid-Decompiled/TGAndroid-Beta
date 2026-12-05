package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class f57 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public f57(n57 n57Var, boolean z, e57 e57Var, String str, boolean z2) {
        this.d = n57Var;
        this.b = z;
        this.e = e57Var;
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
                n57 n57Var = (n57) obj3;
                n57Var.getClass();
                pl.e3(new mv6(n57Var, this.b, (e57) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                d2b d2bVar = (d2b) obj3;
                d2bVar.getClass();
                pl.e3(new mv6(d2bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public f57(d2b d2bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = d2bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
