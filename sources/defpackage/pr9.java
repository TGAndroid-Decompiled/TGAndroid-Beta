package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class pr9 implements yv9 {
    public final fs9 a;

    public pr9(fs9 fs9Var) {
        this.a = fs9Var;
    }

    public final int a(nm0 nm0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((nm0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return nm.M(f);
    }

    public final int b(nm0 nm0Var) {
        float f;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf > 0 && ((nm0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return nm.M(f);
    }

    public final void c(nm0 nm0Var, int i) {
        fs9 fs9Var = this.a;
        ds9 ds9Var = fs9Var.s3;
        if (i == 7) {
            fs9Var.d5(nm0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        fs9Var.m4 = null;
        fs9Var.n4 = nm0Var;
        uq9 uq9Var = fs9Var.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        if (nm0Var != null) {
            bw9.c(nm0Var.b, "");
            View L1 = fs9Var.L1(nm0Var);
            if (L1 instanceof bw9) {
                ((bw9) L1).getEditText().setTextSilently("");
            }
        }
        uq9 uq9Var2 = fs9Var.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        switch (i) {
            case 1:
                ds9Var.t(3);
                return;
            case 2:
                ds9Var.t(6);
                return;
            case 3:
                i92.p0(fs9Var.getContext(), "", new fq9(fs9Var, (byte) 1), fs9Var.r3);
                return;
            case 4:
            case 5:
                ds9Var.t(1);
                return;
            case 6:
                fs9Var.y3();
                return;
            default:
                return;
        }
    }

    public final void d(nm0 nm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        fs9 fs9Var = this.a;
        if (z4) {
            if (nm0Var == null) {
                nm0Var = fs9Var.j5();
            }
            if (nm0Var != null) {
                ArrayList arrayList = nm0Var.k;
                if (fs9Var.w3.indexOf(nm0Var) >= 0 && !fs9.C3(nm0Var) && !nm0Var.i) {
                    uq9 uq9Var = fs9Var.U3;
                    if (uq9Var != null) {
                        uq9Var.d();
                    }
                    if (arrayList.isEmpty() && !bw9.n(nm0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        nm0Var.b = pageblockblockquote;
                    } else {
                        if (bw9.n(nm0Var.b)) {
                            long a = gp9.a();
                            TL_iv.RichText i3 = bw9.i(nm0Var.b);
                            if (i3 != null && !(i3 instanceof TL_iv.textEmpty)) {
                                fs9Var.x3.put(Long.valueOf(a), i3);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        nm0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(gp9.a()));
                    }
                    fs9Var.C4();
                    if (z3 && (fs9Var.findFocus() instanceof wp9)) {
                        fs9Var.c2();
                        uq9 uq9Var2 = fs9Var.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.h();
                        }
                        fs9Var.i3(nm0Var);
                        return;
                    }
                    fs9Var.j3.O(false);
                    uq9 uq9Var3 = fs9Var.U3;
                    if (uq9Var3 != null) {
                        uq9Var3.h();
                    }
                    fs9Var.post(new kr9(fs9Var, nm0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        fs9Var.d5(nm0Var, pageBlock, i, i2, z, z2);
    }
}
