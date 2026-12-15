package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class qq9 implements zu9 {
    public final gr9 a;

    public qq9(gr9 gr9Var) {
        this.a = gr9Var;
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
        gr9 gr9Var = this.a;
        er9 er9Var = gr9Var.q3;
        if (i == 7) {
            gr9Var.b5(wl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        gr9Var.k4 = null;
        gr9Var.l4 = wl0Var;
        tp9 tp9Var = gr9Var.S3;
        if (tp9Var != null) {
            tp9Var.d();
        }
        if (wl0Var != null) {
            cv9.c(wl0Var.b, "");
            View J1 = gr9Var.J1(wl0Var);
            if (J1 instanceof cv9) {
                ((cv9) J1).getEditText().setTextSilently("");
            }
        }
        tp9 tp9Var2 = gr9Var.S3;
        if (tp9Var2 != null) {
            tp9Var2.h();
        }
        switch (i) {
            case 1:
                er9Var.i(3);
                return;
            case 2:
                er9Var.i(6);
                return;
            case 3:
                q92.p0(gr9Var.getContext(), "", new kq9(gr9Var, (byte) 0), gr9Var.p3);
                return;
            case 4:
            case 5:
                er9Var.i(1);
                return;
            case 6:
                gr9Var.w3();
                return;
            default:
                return;
        }
    }

    public final void d(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        gr9 gr9Var = this.a;
        if (z4) {
            if (wl0Var == null) {
                wl0Var = gr9Var.h5();
            }
            if (wl0Var != null) {
                ArrayList arrayList = wl0Var.k;
                if (gr9Var.u3.indexOf(wl0Var) >= 0 && !gr9.A3(wl0Var) && !wl0Var.i) {
                    tp9 tp9Var = gr9Var.S3;
                    if (tp9Var != null) {
                        tp9Var.d();
                    }
                    if (arrayList.isEmpty() && !cv9.n(wl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        wl0Var.b = pageblockblockquote;
                    } else {
                        if (cv9.n(wl0Var.b)) {
                            long a = eo9.a();
                            TL_iv.RichText h = cv9.h(wl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                gr9Var.v3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        wl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(eo9.a()));
                    }
                    gr9Var.A4();
                    if (z3 && (gr9Var.findFocus() instanceof vo9)) {
                        gr9Var.a2();
                        tp9 tp9Var2 = gr9Var.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.h();
                        }
                        gr9Var.g3(wl0Var);
                        return;
                    }
                    gr9Var.h3.O(false);
                    tp9 tp9Var3 = gr9Var.S3;
                    if (tp9Var3 != null) {
                        tp9Var3.h();
                    }
                    gr9Var.post(new lq9(gr9Var, wl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        gr9Var.b5(wl0Var, pageBlock, i, i2, z, z2);
    }
}
