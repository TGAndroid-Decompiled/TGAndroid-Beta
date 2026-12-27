package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ez9 implements m3a {
    public final uz9 a;

    public ez9(uz9 uz9Var) {
        this.a = uz9Var;
    }

    public final int a(jn0 jn0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((jn0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return an.M(f);
    }

    public final int b(jn0 jn0Var) {
        float f;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf > 0 && ((jn0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return an.M(f);
    }

    public final void c(jn0 jn0Var, int i) {
        uz9 uz9Var = this.a;
        sz9 sz9Var = uz9Var.s3;
        if (i == 7) {
            uz9Var.d5(jn0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        uz9Var.m4 = null;
        uz9Var.n4 = jn0Var;
        iy9 iy9Var = uz9Var.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        if (jn0Var != null) {
            p3a.c(jn0Var.b, "");
            View L1 = uz9Var.L1(jn0Var);
            if (L1 instanceof p3a) {
                ((p3a) L1).getEditText().setTextSilently("");
            }
        }
        iy9 iy9Var2 = uz9Var.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        switch (i) {
            case 1:
                sz9Var.L(3);
                return;
            case 2:
                sz9Var.L(6);
                return;
            case 3:
                ib2.p0(uz9Var.getContext(), "", new rx9(uz9Var, (byte) 1), uz9Var.r3);
                return;
            case 4:
            case 5:
                sz9Var.L(1);
                return;
            case 6:
                uz9Var.y3();
                return;
            default:
                return;
        }
    }

    public final void d(jn0 jn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        uz9 uz9Var = this.a;
        if (z4) {
            if (jn0Var == null) {
                jn0Var = uz9Var.j5();
            }
            if (jn0Var != null) {
                ArrayList arrayList = jn0Var.k;
                if (uz9Var.w3.indexOf(jn0Var) >= 0 && !uz9.C3(jn0Var) && !jn0Var.i) {
                    iy9 iy9Var = uz9Var.U3;
                    if (iy9Var != null) {
                        iy9Var.d();
                    }
                    if (arrayList.isEmpty() && !p3a.n(jn0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        jn0Var.b = pageblockblockquote;
                    } else {
                        if (p3a.n(jn0Var.b)) {
                            long a = sw9.a();
                            TL_iv.RichText i3 = p3a.i(jn0Var.b);
                            if (i3 != null && !(i3 instanceof TL_iv.textEmpty)) {
                                uz9Var.x3.put(Long.valueOf(a), i3);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        jn0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(sw9.a()));
                    }
                    uz9Var.C4();
                    if (z3 && (uz9Var.findFocus() instanceof ix9)) {
                        uz9Var.c2();
                        iy9 iy9Var2 = uz9Var.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.h();
                        }
                        uz9Var.i3(jn0Var);
                        return;
                    }
                    uz9Var.j3.O(false);
                    iy9 iy9Var3 = uz9Var.U3;
                    if (iy9Var3 != null) {
                        iy9Var3.h();
                    }
                    uz9Var.post(new zy9(uz9Var, jn0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        uz9Var.d5(jn0Var, pageBlock, i, i2, z, z2);
    }
}
