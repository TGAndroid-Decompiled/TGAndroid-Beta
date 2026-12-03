package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hn9 implements qr9 {
    public final xn9 a;

    public hn9(xn9 xn9Var) {
        this.a = xn9Var;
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
        xn9 xn9Var = this.a;
        vn9 vn9Var = xn9Var.p3;
        if (i == 7) {
            xn9Var.b5(jl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        xn9Var.j4 = null;
        xn9Var.k4 = jl0Var;
        km9 km9Var = xn9Var.R3;
        if (km9Var != null) {
            km9Var.d();
        }
        if (jl0Var != null) {
            tr9.c(jl0Var.b, "");
            View J1 = xn9Var.J1(jl0Var);
            if (J1 instanceof tr9) {
                ((tr9) J1).getEditText().setTextSilently("");
            }
        }
        km9 km9Var2 = xn9Var.R3;
        if (km9Var2 != null) {
            km9Var2.h();
        }
        switch (i) {
            case 1:
                vn9Var.c(3);
                return;
            case 2:
                vn9Var.c(6);
                return;
            case 3:
                j92.o0(xn9Var.getContext(), "", new an9(xn9Var, (byte) 0), xn9Var.o3);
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

    public final void d(jl0 jl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        xn9 xn9Var = this.a;
        if (z4) {
            if (jl0Var == null) {
                jl0Var = xn9Var.h5();
            }
            if (jl0Var != null) {
                ArrayList arrayList = jl0Var.k;
                if (xn9Var.t3.indexOf(jl0Var) >= 0 && !xn9.A3(jl0Var) && !jl0Var.i) {
                    km9 km9Var = xn9Var.R3;
                    if (km9Var != null) {
                        km9Var.d();
                    }
                    if (arrayList.isEmpty() && !tr9.n(jl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        jl0Var.b = pageblockblockquote;
                    } else {
                        if (tr9.n(jl0Var.b)) {
                            long a = wk9.a();
                            TL_iv.RichText h = tr9.h(jl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                xn9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        jl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(wk9.a()));
                    }
                    xn9Var.A4();
                    if (z3 && (xn9Var.findFocus() instanceof ml9)) {
                        xn9Var.a2();
                        km9 km9Var2 = xn9Var.R3;
                        if (km9Var2 != null) {
                            km9Var2.h();
                        }
                        xn9Var.g3(jl0Var);
                        return;
                    }
                    xn9Var.g3.O(false);
                    km9 km9Var3 = xn9Var.R3;
                    if (km9Var3 != null) {
                        km9Var3.h();
                    }
                    xn9Var.post(new bn9(xn9Var, jl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        xn9Var.b5(jl0Var, pageBlock, i, i2, z, z2);
    }
}
