package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class t47 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public t47(b57 b57Var, boolean z, s47 s47Var, String str, boolean z2) {
        this.d = b57Var;
        this.b = z;
        this.e = s47Var;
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
                b57 b57Var = (b57) obj3;
                b57Var.getClass();
                ol.d3(new av6(b57Var, this.b, (s47) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                p0b p0bVar = (p0b) obj3;
                p0bVar.getClass();
                ol.d3(new av6(p0bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public t47(p0b p0bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = p0bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
