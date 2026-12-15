package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class e77 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public e77(m77 m77Var, boolean z, d77 d77Var, String str, boolean z2) {
        this.d = m77Var;
        this.b = z;
        this.e = d77Var;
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
                m77 m77Var = (m77) obj3;
                m77Var.getClass();
                bm.f3(new mx6(m77Var, this.b, (d77) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                v4b v4bVar = (v4b) obj3;
                v4bVar.getClass();
                bm.f3(new mx6(v4bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public e77(v4b v4bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = v4bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
