package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class rk9 implements zo9 {
    public final hl9 a;

    public rk9(hl9 hl9Var) {
        this.a = hl9Var;
    }

    public final int a(ml0 ml0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((ml0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return hm.L(f);
    }

    public final int b(ml0 ml0Var) {
        float f;
        ArrayList arrayList = this.a.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf > 0 && ((ml0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return hm.L(f);
    }

    public final void c(ml0 ml0Var, int i) {
        hl9 hl9Var = this.a;
        fl9 fl9Var = hl9Var.p3;
        if (i == 7) {
            hl9Var.W4(ml0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        hl9Var.j4 = null;
        hl9Var.k4 = ml0Var;
        uj9 uj9Var = hl9Var.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        if (ml0Var != null) {
            cp9.c(ml0Var.b, "");
            View E1 = hl9Var.E1(ml0Var);
            if (E1 instanceof cp9) {
                ((cp9) E1).getEditText().setTextSilently("");
            }
        }
        uj9 uj9Var2 = hl9Var.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        switch (i) {
            case 1:
                fl9Var.d(3);
                return;
            case 2:
                fl9Var.d(6);
                return;
            case 3:
                y82.W(hl9Var.getContext(), "", new kk9(hl9Var, (byte) 0), hl9Var.o3);
                return;
            case 4:
            case 5:
                fl9Var.d(1);
                return;
            case 6:
                hl9Var.r3();
                return;
            default:
                return;
        }
    }

    public final void d(ml0 ml0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        hl9 hl9Var = this.a;
        if (z4) {
            if (ml0Var == null) {
                ml0Var = hl9Var.c5();
            }
            if (ml0Var != null) {
                ArrayList arrayList = ml0Var.k;
                if (hl9Var.t3.indexOf(ml0Var) >= 0 && !hl9.v3(ml0Var) && !ml0Var.i) {
                    uj9 uj9Var = hl9Var.R3;
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    if (arrayList.isEmpty() && !cp9.n(ml0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        ml0Var.b = pageblockblockquote;
                    } else {
                        if (cp9.n(ml0Var.b)) {
                            long a = ei9.a();
                            TL_iv.RichText h = cp9.h(ml0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                hl9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        ml0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(ei9.a()));
                    }
                    hl9Var.v4();
                    if (z3 && (hl9Var.findFocus() instanceof vi9)) {
                        hl9Var.V1();
                        uj9 uj9Var2 = hl9Var.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.h();
                        }
                        hl9Var.b3(ml0Var);
                        return;
                    }
                    hl9Var.g3.O(false);
                    uj9 uj9Var3 = hl9Var.R3;
                    if (uj9Var3 != null) {
                        uj9Var3.h();
                    }
                    hl9Var.post(new lk9(hl9Var, ml0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        hl9Var.W4(ml0Var, pageBlock, i, i2, z, z2);
    }
}
