package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class tq9 implements cv9 {
    public final jr9 a;

    public tq9(jr9 jr9Var) {
        this.a = jr9Var;
    }

    public final int a(wl0 wl0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((wl0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return bm.M(f);
    }

    public final int b(wl0 wl0Var) {
        float f;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf > 0 && ((wl0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return bm.M(f);
    }

    public final void c(wl0 wl0Var, int i) {
        jr9 jr9Var = this.a;
        hr9 hr9Var = jr9Var.q3;
        if (i == 7) {
            jr9Var.b5(wl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        jr9Var.k4 = null;
        jr9Var.l4 = wl0Var;
        xp9 xp9Var = jr9Var.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        if (wl0Var != null) {
            fv9.c(wl0Var.b, "");
            View J1 = jr9Var.J1(wl0Var);
            if (J1 instanceof fv9) {
                ((fv9) J1).getEditText().setTextSilently("");
            }
        }
        xp9 xp9Var2 = jr9Var.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        switch (i) {
            case 1:
                hr9Var.i(3);
                return;
            case 2:
                hr9Var.i(6);
                return;
            case 3:
                q92.p0(jr9Var.getContext(), "", new hp9(jr9Var, (byte) 1), jr9Var.p3);
                return;
            case 4:
            case 5:
                hr9Var.i(1);
                return;
            case 6:
                jr9Var.w3();
                return;
            default:
                return;
        }
    }

    public final void d(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        jr9 jr9Var = this.a;
        if (z4) {
            if (wl0Var == null) {
                wl0Var = jr9Var.h5();
            }
            if (wl0Var != null) {
                ArrayList arrayList = wl0Var.k;
                if (jr9Var.u3.indexOf(wl0Var) >= 0 && !jr9.A3(wl0Var) && !wl0Var.i) {
                    xp9 xp9Var = jr9Var.S3;
                    if (xp9Var != null) {
                        xp9Var.d();
                    }
                    if (arrayList.isEmpty() && !fv9.n(wl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        wl0Var.b = pageblockblockquote;
                    } else {
                        if (fv9.n(wl0Var.b)) {
                            long a = ho9.a();
                            TL_iv.RichText h = fv9.h(wl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                jr9Var.v3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        wl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(ho9.a()));
                    }
                    jr9Var.A4();
                    if (z3 && (jr9Var.findFocus() instanceof yo9)) {
                        jr9Var.a2();
                        xp9 xp9Var2 = jr9Var.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.h();
                        }
                        jr9Var.g3(wl0Var);
                        return;
                    }
                    jr9Var.h3.O(false);
                    xp9 xp9Var3 = jr9Var.S3;
                    if (xp9Var3 != null) {
                        xp9Var3.h();
                    }
                    jr9Var.post(new oq9(jr9Var, wl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        jr9Var.b5(wl0Var, pageBlock, i, i2, z, z2);
    }
}
