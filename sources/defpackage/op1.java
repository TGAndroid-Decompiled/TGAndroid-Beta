package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class op1 implements dnc {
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
        r3b[] r3bVarArr;
        byte b = this.a;
        yd2 yd2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                db7 db7Var = gw1Var.v5;
                if (view instanceof yd2) {
                    yd2Var = (yd2) view;
                }
                gw1Var.l6(uRLSpan, false, db7Var, yd2Var);
                return Boolean.TRUE;
            case 1:
                return zp8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((cnc) obj2).a(starGift);
                t3b t3bVar = ((v4b) obj3).W1.N;
                for (r3b r3bVar : t3bVar.n) {
                    if (r3bVar != null) {
                        TL_stars.StarGift starGift2 = r3bVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            r3bVar.c(true);
                        }
                    }
                }
                return new wo9(t3bVar, starGift, (byte) 14);
        }
    }
}
