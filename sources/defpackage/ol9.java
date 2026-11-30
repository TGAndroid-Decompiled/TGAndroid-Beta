package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ol9 implements xp9 {
    public final em9 a;

    public ol9(em9 em9Var) {
        this.a = em9Var;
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
        return hl.M(f);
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
        return hl.M(f);
    }

    public final void c(mk0 mk0Var, int i) {
        em9 em9Var = this.a;
        cm9 cm9Var = em9Var.p3;
        if (i == 7) {
            em9Var.X4(mk0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        em9Var.j4 = null;
        em9Var.k4 = mk0Var;
        rk9 rk9Var = em9Var.R3;
        if (rk9Var != null) {
            rk9Var.d();
        }
        if (mk0Var != null) {
            aq9.c(mk0Var.b, "");
            View F1 = em9Var.F1(mk0Var);
            if (F1 instanceof aq9) {
                ((aq9) F1).getEditText().setTextSilently("");
            }
        }
        rk9 rk9Var2 = em9Var.R3;
        if (rk9Var2 != null) {
            rk9Var2.h();
        }
        switch (i) {
            case 1:
                cm9Var.f(3);
                return;
            case 2:
                cm9Var.f(6);
                return;
            case 3:
                c82.W(em9Var.getContext(), "", new hl9(em9Var, (byte) 0), em9Var.o3);
                return;
            case 4:
            case 5:
                cm9Var.f(1);
                return;
            case 6:
                em9Var.s3();
                return;
            default:
                return;
        }
    }

    public final void d(mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        em9 em9Var = this.a;
        if (z4) {
            if (mk0Var == null) {
                mk0Var = em9Var.d5();
            }
            if (mk0Var != null) {
                ArrayList arrayList = mk0Var.k;
                if (em9Var.t3.indexOf(mk0Var) >= 0 && !em9.w3(mk0Var) && !mk0Var.i) {
                    rk9 rk9Var = em9Var.R3;
                    if (rk9Var != null) {
                        rk9Var.d();
                    }
                    if (arrayList.isEmpty() && !aq9.n(mk0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        mk0Var.b = pageblockblockquote;
                    } else {
                        if (aq9.n(mk0Var.b)) {
                            long a = dj9.a();
                            TL_iv.RichText h = aq9.h(mk0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                em9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        mk0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(dj9.a()));
                    }
                    em9Var.w4();
                    if (z3 && (em9Var.findFocus() instanceof tj9)) {
                        em9Var.W1();
                        rk9 rk9Var2 = em9Var.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.h();
                        }
                        em9Var.c3(mk0Var);
                        return;
                    }
                    em9Var.g3.O(false);
                    rk9 rk9Var3 = em9Var.R3;
                    if (rk9Var3 != null) {
                        rk9Var3.h();
                    }
                    em9Var.post(new il9(em9Var, mk0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        em9Var.X4(mk0Var, pageBlock, i, i2, z, z2);
    }
}
