package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ar1 implements rhe {
    public final byte a;
    public final Object b;
    public final Object c;

    public ar1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        ddb[] ddbVarArr;
        byte b = this.a;
        wf2 wf2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                rx1 rx1Var = (rx1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                vh7 vh7Var = rx1Var.A5;
                if (view instanceof wf2) {
                    wf2Var = (wf2) view;
                }
                rx1Var.t6(uRLSpan, false, vh7Var, wf2Var);
                return Boolean.TRUE;
            case 1:
                return yx8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                geb gebVar = (geb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((qhe) obj2).a(starGift);
                fdb fdbVar = gebVar.Z1.Q;
                for (ddb ddbVar : fdbVar.n) {
                    if (ddbVar != null) {
                        TL_stars.StarGift starGift2 = ddbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            ddbVar.c(true);
                        }
                    }
                }
                return new mn7(gebVar, starGift, new pu9(fdbVar, starGift, (byte) 19), (byte) 10);
        }
    }
}
