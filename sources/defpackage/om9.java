package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class om9 implements xq9 {
    public final en9 a;

    public om9(en9 en9Var) {
        this.a = en9Var;
    }

    public final int a(xk0 xk0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((xk0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return gl.M(f);
    }

    public final int b(xk0 xk0Var) {
        float f;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf > 0 && ((xk0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return gl.M(f);
    }

    public final void c(xk0 xk0Var, int i) {
        en9 en9Var = this.a;
        cn9 cn9Var = en9Var.p3;
        if (i == 7) {
            en9Var.a5(xk0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        en9Var.j4 = null;
        en9Var.k4 = xk0Var;
        rl9 rl9Var = en9Var.R3;
        if (rl9Var != null) {
            rl9Var.d();
        }
        if (xk0Var != null) {
            ar9.c(xk0Var.b, "");
            View I1 = en9Var.I1(xk0Var);
            if (I1 instanceof ar9) {
                ((ar9) I1).getEditText().setTextSilently("");
            }
        }
        rl9 rl9Var2 = en9Var.R3;
        if (rl9Var2 != null) {
            rl9Var2.h();
        }
        switch (i) {
            case 1:
                cn9Var.c(3);
                return;
            case 2:
                cn9Var.c(6);
                return;
            case 3:
                w82.o0(en9Var.getContext(), "", new hm9(en9Var, (byte) 0), en9Var.o3);
                return;
            case 4:
            case 5:
                cn9Var.c(1);
                return;
            case 6:
                en9Var.v3();
                return;
            default:
                return;
        }
    }

    public final void d(xk0 xk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        en9 en9Var = this.a;
        if (z4) {
            if (xk0Var == null) {
                xk0Var = en9Var.g5();
            }
            if (xk0Var != null) {
                ArrayList arrayList = xk0Var.k;
                if (en9Var.t3.indexOf(xk0Var) >= 0 && !en9.z3(xk0Var) && !xk0Var.i) {
                    rl9 rl9Var = en9Var.R3;
                    if (rl9Var != null) {
                        rl9Var.d();
                    }
                    if (arrayList.isEmpty() && !ar9.n(xk0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        xk0Var.b = pageblockblockquote;
                    } else {
                        if (ar9.n(xk0Var.b)) {
                            long a = dk9.a();
                            TL_iv.RichText h = ar9.h(xk0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                en9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        xk0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(dk9.a()));
                    }
                    en9Var.z4();
                    if (z3 && (en9Var.findFocus() instanceof tk9)) {
                        en9Var.Z1();
                        rl9 rl9Var2 = en9Var.R3;
                        if (rl9Var2 != null) {
                            rl9Var2.h();
                        }
                        en9Var.f3(xk0Var);
                        return;
                    }
                    en9Var.g3.O(false);
                    rl9 rl9Var3 = en9Var.R3;
                    if (rl9Var3 != null) {
                        rl9Var3.h();
                    }
                    en9Var.post(new im9(en9Var, xk0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        en9Var.a5(xk0Var, pageBlock, i, i2, z, z2);
    }
}
