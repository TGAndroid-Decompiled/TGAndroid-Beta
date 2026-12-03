package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hn9 implements rr9 {
    public final xn9 a;

    public hn9(xn9 xn9Var) {
        this.a = xn9Var;
    }

    public final int a(kl0 kl0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((kl0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return pl.M(f);
    }

    public final int b(kl0 kl0Var) {
        float f;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf > 0 && ((kl0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return pl.M(f);
    }

    public final void c(kl0 kl0Var, int i) {
        xn9 xn9Var = this.a;
        vn9 vn9Var = xn9Var.p3;
        if (i == 7) {
            xn9Var.b5(kl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        xn9Var.j4 = null;
        xn9Var.k4 = kl0Var;
        lm9 lm9Var = xn9Var.R3;
        if (lm9Var != null) {
            lm9Var.d();
        }
        if (kl0Var != null) {
            ur9.c(kl0Var.b, "");
            View J1 = xn9Var.J1(kl0Var);
            if (J1 instanceof ur9) {
                ((ur9) J1).getEditText().setTextSilently("");
            }
        }
        lm9 lm9Var2 = xn9Var.R3;
        if (lm9Var2 != null) {
            lm9Var2.h();
        }
        switch (i) {
            case 1:
                vn9Var.c(3);
                return;
            case 2:
                vn9Var.c(6);
                return;
            case 3:
                k92.o0(xn9Var.getContext(), "", new bn9(xn9Var, (byte) 0), xn9Var.o3);
                return;
            case 4:
            case 5:
                vn9Var.c(1);
                return;
            case 6:
                xn9Var.w3();
                return;
            default:
                return;
        }
    }

    public final void d(kl0 kl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        xn9 xn9Var = this.a;
        if (z4) {
            if (kl0Var == null) {
                kl0Var = xn9Var.h5();
            }
            if (kl0Var != null) {
                ArrayList arrayList = kl0Var.k;
                if (xn9Var.t3.indexOf(kl0Var) >= 0 && !xn9.A3(kl0Var) && !kl0Var.i) {
                    lm9 lm9Var = xn9Var.R3;
                    if (lm9Var != null) {
                        lm9Var.d();
                    }
                    if (arrayList.isEmpty() && !ur9.n(kl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        kl0Var.b = pageblockblockquote;
                    } else {
                        if (ur9.n(kl0Var.b)) {
                            long a = xk9.a();
                            TL_iv.RichText h = ur9.h(kl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                xn9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        kl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(xk9.a()));
                    }
                    xn9Var.A4();
                    if (z3 && (xn9Var.findFocus() instanceof nl9)) {
                        xn9Var.a2();
                        lm9 lm9Var2 = xn9Var.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.h();
                        }
                        xn9Var.g3(kl0Var);
                        return;
                    }
                    xn9Var.g3.O(false);
                    lm9 lm9Var3 = xn9Var.R3;
                    if (lm9Var3 != null) {
                        lm9Var3.h();
                    }
                    xn9Var.post(new cn9(xn9Var, kl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        xn9Var.b5(kl0Var, pageBlock, i, i2, z, z2);
    }
}
