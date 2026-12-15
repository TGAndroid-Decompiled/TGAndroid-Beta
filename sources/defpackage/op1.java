package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class op1 implements ymc {
    public final byte a;
    public final Object b;
    public final Object c;

    public op1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        o3b[] o3bVarArr;
        byte b = this.a;
        yd2 yd2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                ab7 ab7Var = gw1Var.v5;
                if (view instanceof yd2) {
                    yd2Var = (yd2) view;
                }
                gw1Var.l6(uRLSpan, false, ab7Var, yd2Var);
                return Boolean.TRUE;
            case 1:
                return wp8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((xmc) obj2).a(starGift);
                q3b q3bVar = ((s4b) obj3).W1.N;
                for (o3b o3bVar : q3bVar.n) {
                    if (o3bVar != null) {
                        TL_stars.StarGift starGift2 = o3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            o3bVar.c(true);
                        }
                    }
                }
                return new to9(q3bVar, starGift, (byte) 14);
        }
    }
}
