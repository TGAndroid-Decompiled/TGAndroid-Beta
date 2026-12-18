package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class kq1 implements zvc {
    public final byte a;
    public final Object b;
    public final Object c;

    public kq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        mbb[] mbbVarArr;
        byte b = this.a;
        bf2 bf2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                zw1 zw1Var = (zw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                ug7 ug7Var = zw1Var.y5;
                if (view instanceof bf2) {
                    bf2Var = (bf2) view;
                }
                zw1Var.s6(uRLSpan, false, ug7Var, bf2Var);
                return Boolean.TRUE;
            case 1:
                return qw8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((yvc) obj2).a(starGift);
                obb obbVar = ((pcb) obj3).Z1.Q;
                for (mbb mbbVar : obbVar.n) {
                    if (mbbVar != null) {
                        TL_stars.StarGift starGift2 = mbbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            mbbVar.c(true);
                        }
                    }
                }
                return new tv9(obbVar, starGift, (byte) 14);
        }
    }
}
