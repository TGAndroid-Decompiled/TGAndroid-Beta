package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class no9 implements ws9 {
    public final dp9 a;

    public no9(dp9 dp9Var) {
        this.a = dp9Var;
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
        dp9 dp9Var = this.a;
        bp9 bp9Var = dp9Var.p3;
        if (i == 7) {
            dp9Var.a5(kl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        dp9Var.j4 = null;
        dp9Var.k4 = kl0Var;
        rn9 rn9Var = dp9Var.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        if (kl0Var != null) {
            zs9.c(kl0Var.b, "");
            View I1 = dp9Var.I1(kl0Var);
            if (I1 instanceof zs9) {
                ((zs9) I1).getEditText().setTextSilently("");
            }
        }
        rn9 rn9Var2 = dp9Var.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        switch (i) {
            case 1:
                bp9Var.c(3);
                return;
            case 2:
                bp9Var.c(6);
                return;
            case 3:
                j92.o0(dp9Var.getContext(), "", new wm7(dp9Var, (byte) 29), dp9Var.o3);
                return;
            case 4:
            case 5:
                bp9Var.c(1);
                return;
            case 6:
                dp9Var.v3();
                return;
            default:
                return;
        }
    }

    public final void d(kl0 kl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        dp9 dp9Var = this.a;
        if (z4) {
            if (kl0Var == null) {
                kl0Var = dp9Var.g5();
            }
            if (kl0Var != null) {
                ArrayList arrayList = kl0Var.k;
                if (dp9Var.t3.indexOf(kl0Var) >= 0 && !dp9.z3(kl0Var) && !kl0Var.i) {
                    rn9 rn9Var = dp9Var.R3;
                    if (rn9Var != null) {
                        rn9Var.d();
                    }
                    if (arrayList.isEmpty() && !zs9.n(kl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        kl0Var.b = pageblockblockquote;
                    } else {
                        if (zs9.n(kl0Var.b)) {
                            long a = dm9.a();
                            TL_iv.RichText h = zs9.h(kl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                dp9Var.u3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        kl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(dm9.a()));
                    }
                    dp9Var.z4();
                    if (z3 && (dp9Var.findFocus() instanceof tm9)) {
                        dp9Var.Z1();
                        rn9 rn9Var2 = dp9Var.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.h();
                        }
                        dp9Var.f3(kl0Var);
                        return;
                    }
                    dp9Var.g3.O(false);
                    rn9 rn9Var3 = dp9Var.R3;
                    if (rn9Var3 != null) {
                        rn9Var3.h();
                    }
                    dp9Var.post(new ho9(dp9Var, kl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        dp9Var.a5(kl0Var, pageBlock, i, i2, z, z2);
    }
}
