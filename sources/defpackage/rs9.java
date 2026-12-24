package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class rs9 implements ax9 {
    public final ht9 a;

    public rs9(ht9 ht9Var) {
        this.a = ht9Var;
    }

    public final int a(vl0 vl0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((vl0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return bm.M(f);
    }

    public final int b(vl0 vl0Var) {
        float f;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf > 0 && ((vl0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return bm.M(f);
    }

    public final void c(vl0 vl0Var, int i) {
        ht9 ht9Var = this.a;
        ft9 ft9Var = ht9Var.p3;
        if (i == 7) {
            ht9Var.c5(vl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        ht9Var.j4 = null;
        ht9Var.k4 = vl0Var;
        wr9 wr9Var = ht9Var.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        if (vl0Var != null) {
            dx9.c(vl0Var.b, "");
            View K1 = ht9Var.K1(vl0Var);
            if (K1 instanceof dx9) {
                ((dx9) K1).getEditText().setTextSilently("");
            }
        }
        wr9 wr9Var2 = ht9Var.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        switch (i) {
            case 1:
                ft9Var.i(3);
                return;
            case 2:
                ft9Var.i(6);
                return;
            case 3:
                l92.p0(ht9Var.getContext(), "", new gr9(ht9Var, (byte) 1), ht9Var.o3);
                return;
            case 4:
            case 5:
                ft9Var.i(1);
                return;
            case 6:
                ht9Var.x3();
                return;
            default:
                return;
        }
    }

    public final void d(vl0 vl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        ht9 ht9Var = this.a;
        if (z4) {
            if (vl0Var == null) {
                vl0Var = ht9Var.i5();
            }
            if (vl0Var != null) {
                ArrayList arrayList = vl0Var.k;
                if (ht9Var.t3.indexOf(vl0Var) >= 0 && !ht9.B3(vl0Var) && !vl0Var.i) {
                    wr9 wr9Var = ht9Var.R3;
                    if (wr9Var != null) {
                        wr9Var.d();
                    }
                    if (arrayList.isEmpty() && !dx9.n(vl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        vl0Var.b = pageblockblockquote;
                    } else {
                        if (dx9.n(vl0Var.b)) {
                            long a = fq9.a();
                            TL_iv.RichText h = dx9.h(vl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                ht9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        vl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(fq9.a()));
                    }
                    ht9Var.B4();
                    if (z3 && (ht9Var.findFocus() instanceof wq9)) {
                        ht9Var.b2();
                        wr9 wr9Var2 = ht9Var.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.h();
                        }
                        ht9Var.h3(vl0Var);
                        return;
                    }
                    ht9Var.g3.O(false);
                    wr9 wr9Var3 = ht9Var.R3;
                    if (wr9Var3 != null) {
                        wr9Var3.h();
                    }
                    ht9Var.post(new ms9(ht9Var, vl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        ht9Var.c5(vl0Var, pageBlock, i, i2, z, z2);
    }
}
