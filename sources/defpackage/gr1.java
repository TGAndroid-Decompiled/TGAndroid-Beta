package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class gr1 implements lyc {
    public final byte a;
    public final Object b;
    public final Object c;

    public gr1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        jdb[] jdbVarArr;
        byte b = this.a;
        eg2 eg2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yx1 yx1Var = (yx1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                fi7 fi7Var = yx1Var.z5;
                if (view instanceof eg2) {
                    eg2Var = (eg2) view;
                }
                yx1Var.s6(uRLSpan, false, fi7Var, eg2Var);
                return Boolean.TRUE;
            case 1:
                return dy8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                meb mebVar = (meb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((kyc) obj2).a(starGift);
                ldb ldbVar = mebVar.Z1.Q;
                for (jdb jdbVar : ldbVar.n) {
                    if (jdbVar != null) {
                        TL_stars.StarGift starGift2 = jdbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            jdbVar.c(true);
                        }
                    }
                }
                return new n18(mebVar, starGift, new vh9(ldbVar, starGift, (byte) 20), (byte) 9);
        }
    }
}
