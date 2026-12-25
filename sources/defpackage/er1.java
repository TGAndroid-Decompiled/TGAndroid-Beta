package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class er1 implements dxc {
    public final byte a;
    public final Object b;
    public final Object c;

    public er1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        kcb[] kcbVarArr;
        byte b = this.a;
        dg2 dg2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                wx1 wx1Var = (wx1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                qh7 qh7Var = wx1Var.z5;
                if (view instanceof dg2) {
                    dg2Var = (dg2) view;
                }
                wx1Var.s6(uRLSpan, false, qh7Var, dg2Var);
                return Boolean.TRUE;
            case 1:
                return dx8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                ndb ndbVar = (ndb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((cxc) obj2).a(starGift);
                mcb mcbVar = ndbVar.Z1.Q;
                for (kcb kcbVar : mcbVar.n) {
                    if (kcbVar != null) {
                        TL_stars.StarGift starGift2 = kcbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            kcbVar.c(true);
                        }
                    }
                }
                return new z08(ndbVar, starGift, new ut9(mcbVar, starGift, (byte) 19), (byte) 9);
        }
    }
}
