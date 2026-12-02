package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class in9 implements rr9 {
    public final yn9 a;

    public in9(yn9 yn9Var) {
        this.a = yn9Var;
    }

    public final int a(jl0 jl0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((jl0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return ol.M(f);
    }

    public final int b(jl0 jl0Var) {
        float f;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf > 0 && ((jl0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return ol.M(f);
    }

    public final void c(jl0 jl0Var, int i) {
        yn9 yn9Var = this.a;
        wn9 wn9Var = yn9Var.p3;
        if (i == 7) {
            yn9Var.b5(jl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        yn9Var.j4 = null;
        yn9Var.k4 = jl0Var;
        lm9 lm9Var = yn9Var.R3;
        if (lm9Var != null) {
            lm9Var.d();
        }
        if (jl0Var != null) {
            ur9.c(jl0Var.b, "");
            View J1 = yn9Var.J1(jl0Var);
            if (J1 instanceof ur9) {
                ((ur9) J1).getEditText().setTextSilently("");
            }
        }
        lm9 lm9Var2 = yn9Var.R3;
        if (lm9Var2 != null) {
            lm9Var2.h();
        }
        switch (i) {
            case 1:
                wn9Var.c(3);
                return;
            case 2:
                wn9Var.c(6);
                return;
            case 3:
                j92.o0(yn9Var.getContext(), "", new bn9(yn9Var, (byte) 0), yn9Var.o3);
                return;
            case 4:
            case 5:
                wn9Var.c(1);
                return;
            case 6:
                yn9Var.w3();
                return;
            default:
                return;
        }
    }

    public final void d(jl0 jl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        yn9 yn9Var = this.a;
        if (z4) {
            if (jl0Var == null) {
                jl0Var = yn9Var.h5();
            }
            if (jl0Var != null) {
                ArrayList arrayList = jl0Var.k;
                if (yn9Var.t3.indexOf(jl0Var) >= 0 && !yn9.A3(jl0Var) && !jl0Var.i) {
                    lm9 lm9Var = yn9Var.R3;
                    if (lm9Var != null) {
                        lm9Var.d();
                    }
                    if (arrayList.isEmpty() && !ur9.n(jl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        jl0Var.b = pageblockblockquote;
                    } else {
                        if (ur9.n(jl0Var.b)) {
                            long a = xk9.a();
                            TL_iv.RichText h = ur9.h(jl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                yn9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        jl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(xk9.a()));
                    }
                    yn9Var.A4();
                    if (z3 && (yn9Var.findFocus() instanceof nl9)) {
                        yn9Var.a2();
                        lm9 lm9Var2 = yn9Var.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.h();
                        }
                        yn9Var.g3(jl0Var);
                        return;
                    }
                    yn9Var.g3.O(false);
                    lm9 lm9Var3 = yn9Var.R3;
                    if (lm9Var3 != null) {
                        lm9Var3.h();
                    }
                    yn9Var.post(new cn9(yn9Var, jl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        yn9Var.b5(jl0Var, pageBlock, i, i2, z, z2);
    }
}
