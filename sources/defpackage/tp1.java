package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class tp1 implements vbf {
    public final byte a;
    public final Object b;
    public final Object c;

    public tp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        s3b[] s3bVarArr;
        byte b = this.a;
        pd2 pd2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                dc7 dc7Var = yv1Var.A5;
                if (view instanceof pd2) {
                    pd2Var = (pd2) view;
                }
                yv1Var.t6(uRLSpan, false, dc7Var, pd2Var);
                return Boolean.TRUE;
            case 1:
                return gr8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                v4b v4bVar = (v4b) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((ubf) obj2).a(starGift);
                u3b u3bVar = v4bVar.Z1.Q;
                for (s3b s3bVar : u3bVar.n) {
                    if (s3bVar != null) {
                        TL_stars.StarGift starGift2 = s3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            s3bVar.c(true);
                        }
                    }
                }
                return new wy6(v4bVar, starGift, new yn9(u3bVar, starGift, (byte) 18), (byte) 12);
        }
    }
}
