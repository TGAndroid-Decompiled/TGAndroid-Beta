package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class qp1 implements e8f {
    public final byte a;
    public final Object b;
    public final Object c;

    public qp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        z1b[] z1bVarArr;
        byte b = this.a;
        od2 od2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                xa7 xa7Var = yv1Var.A5;
                if (view instanceof od2) {
                    od2Var = (od2) view;
                }
                yv1Var.t6(uRLSpan, false, xa7Var, od2Var);
                return Boolean.TRUE;
            case 1:
                return op8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                c3b c3bVar = (c3b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((d8f) obj2).a(starGift);
                b2b b2bVar = c3bVar.Z1.Q;
                for (z1b z1bVar : b2bVar.n) {
                    if (z1bVar != null) {
                        TL_stars.StarGift starGift2 = z1bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            z1bVar.c(true);
                        }
                    }
                }
                return new bg7(c3bVar, starGift, new jl9(b2bVar, starGift, (byte) 19), (byte) 10);
        }
    }
}
