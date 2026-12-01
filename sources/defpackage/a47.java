package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class a47 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public a47(i47 i47Var, boolean z, z37 z37Var, String str, boolean z2) {
        this.d = i47Var;
        this.b = z;
        this.e = z37Var;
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
                i47 i47Var = (i47) obj3;
                i47Var.getClass();
                gl.d3(new hu6(i47Var, this.b, (z37) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                xza xzaVar = (xza) obj3;
                xzaVar.getClass();
                gl.d3(new hu6(xzaVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public a47(xza xzaVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = xzaVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
