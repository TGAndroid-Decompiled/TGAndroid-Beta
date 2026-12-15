package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class op1 implements anc {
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
        p3b[] p3bVarArr;
        byte b = this.a;
        yd2 yd2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                bb7 bb7Var = gw1Var.v5;
                if (view instanceof yd2) {
                    yd2Var = (yd2) view;
                }
                gw1Var.l6(uRLSpan, false, bb7Var, yd2Var);
                return Boolean.TRUE;
            case 1:
                return xp8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((zmc) obj2).a(starGift);
                r3b r3bVar = ((t4b) obj3).W1.N;
                for (p3b p3bVar : r3bVar.n) {
                    if (p3bVar != null) {
                        TL_stars.StarGift starGift2 = p3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            p3bVar.c(true);
                        }
                    }
                }
                return new uo9(r3bVar, starGift, (byte) 14);
        }
    }
}
