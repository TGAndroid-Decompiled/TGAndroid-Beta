package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hk9 implements po9 {
    public final xk9 a;

    public hk9(xk9 xk9Var) {
        this.a = xk9Var;
    }

    public final int a(mk0 mk0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((mk0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return gl.M(f);
    }

    public final int b(mk0 mk0Var) {
        float f;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf > 0 && ((mk0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return gl.M(f);
    }

    public final void c(mk0 mk0Var, int i) {
        xk9 xk9Var = this.a;
        vk9 vk9Var = xk9Var.p3;
        if (i == 7) {
            xk9Var.X4(mk0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        xk9Var.j4 = null;
        xk9Var.k4 = mk0Var;
        kj9 kj9Var = xk9Var.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        if (mk0Var != null) {
            so9.c(mk0Var.b, "");
            View F1 = xk9Var.F1(mk0Var);
            if (F1 instanceof so9) {
                ((so9) F1).getEditText().setTextSilently("");
            }
        }
        kj9 kj9Var2 = xk9Var.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        switch (i) {
            case 1:
                vk9Var.d(3);
                return;
            case 2:
                vk9Var.d(6);
                return;
            case 3:
                b82.W(xk9Var.getContext(), "", new ak9(xk9Var, (byte) 0), xk9Var.o3);
                return;
            case 4:
            case 5:
                vk9Var.d(1);
                return;
            case 6:
                xk9Var.s3();
                return;
            default:
                return;
        }
    }

    public final void d(mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        xk9 xk9Var = this.a;
        if (z4) {
            if (mk0Var == null) {
                mk0Var = xk9Var.d5();
            }
            if (mk0Var != null) {
                ArrayList arrayList = mk0Var.k;
                if (xk9Var.t3.indexOf(mk0Var) >= 0 && !xk9.w3(mk0Var) && !mk0Var.i) {
                    kj9 kj9Var = xk9Var.R3;
                    if (kj9Var != null) {
                        kj9Var.d();
                    }
                    if (arrayList.isEmpty() && !so9.n(mk0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        mk0Var.b = pageblockblockquote;
                    } else {
                        if (so9.n(mk0Var.b)) {
                            long a = wh9.a();
                            TL_iv.RichText h = so9.h(mk0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                xk9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        mk0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(wh9.a()));
                    }
                    xk9Var.w4();
                    if (z3 && (xk9Var.findFocus() instanceof mi9)) {
                        xk9Var.W1();
                        kj9 kj9Var2 = xk9Var.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.h();
                        }
                        xk9Var.c3(mk0Var);
                        return;
                    }
                    xk9Var.g3.O(false);
                    kj9 kj9Var3 = xk9Var.R3;
                    if (kj9Var3 != null) {
                        kj9Var3.h();
                    }
                    xk9Var.post(new bk9(xk9Var, mk0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        xk9Var.X4(mk0Var, pageBlock, i, i2, z, z2);
    }
}
