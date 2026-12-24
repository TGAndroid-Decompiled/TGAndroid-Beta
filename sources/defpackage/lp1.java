package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class lp1 implements dqc {
    public final byte a;
    public final Object b;
    public final Object c;

    public lp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        l5b[] l5bVarArr;
        byte b = this.a;
        yd2 yd2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                fc7 fc7Var = zv1Var.w5;
                if (view instanceof yd2) {
                    yd2Var = (yd2) view;
                }
                zv1Var.l6(uRLSpan, false, fc7Var, yd2Var);
                return Boolean.TRUE;
            case 1:
                return pr8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                o6b o6bVar = (o6b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((cqc) obj2).a(starGift);
                n5b n5bVar = o6bVar.W1.N;
                for (l5b l5bVar : n5bVar.n) {
                    if (l5bVar != null) {
                        TL_stars.StarGift starGift2 = l5bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            l5bVar.c(true);
                        }
                    }
                }
                return new dv7(o6bVar, starGift, new co9(n5bVar, starGift, (byte) 19), (byte) 9);
        }
    }
}
