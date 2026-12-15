package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class uq9 implements dv9 {
    public final kr9 a;

    public uq9(kr9 kr9Var) {
        this.a = kr9Var;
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
        kr9 kr9Var = this.a;
        ir9 ir9Var = kr9Var.q3;
        if (i == 7) {
            kr9Var.b5(wl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        kr9Var.k4 = null;
        kr9Var.l4 = wl0Var;
        yp9 yp9Var = kr9Var.S3;
        if (yp9Var != null) {
            yp9Var.d();
        }
        if (wl0Var != null) {
            gv9.c(wl0Var.b, "");
            View J1 = kr9Var.J1(wl0Var);
            if (J1 instanceof gv9) {
                ((gv9) J1).getEditText().setTextSilently("");
            }
        }
        yp9 yp9Var2 = kr9Var.S3;
        if (yp9Var2 != null) {
            yp9Var2.h();
        }
        switch (i) {
            case 1:
                ir9Var.i(3);
                return;
            case 2:
                ir9Var.i(6);
                return;
            case 3:
                q92.p0(kr9Var.getContext(), "", new ip9(kr9Var, (byte) 1), kr9Var.p3);
                return;
            case 4:
            case 5:
                ir9Var.i(1);
                return;
            case 6:
                kr9Var.w3();
                return;
            default:
                return;
        }
    }

    public final void d(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        kr9 kr9Var = this.a;
        if (z4) {
            if (wl0Var == null) {
                wl0Var = kr9Var.h5();
            }
            if (wl0Var != null) {
                ArrayList arrayList = wl0Var.k;
                if (kr9Var.u3.indexOf(wl0Var) >= 0 && !kr9.A3(wl0Var) && !wl0Var.i) {
                    yp9 yp9Var = kr9Var.S3;
                    if (yp9Var != null) {
                        yp9Var.d();
                    }
                    if (arrayList.isEmpty() && !gv9.n(wl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        wl0Var.b = pageblockblockquote;
                    } else {
                        if (gv9.n(wl0Var.b)) {
                            long a = io9.a();
                            TL_iv.RichText h = gv9.h(wl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                kr9Var.v3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        wl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(io9.a()));
                    }
                    kr9Var.A4();
                    if (z3 && (kr9Var.findFocus() instanceof zo9)) {
                        kr9Var.a2();
                        yp9 yp9Var2 = kr9Var.S3;
                        if (yp9Var2 != null) {
                            yp9Var2.h();
                        }
                        kr9Var.g3(wl0Var);
                        return;
                    }
                    kr9Var.h3.O(false);
                    yp9 yp9Var3 = kr9Var.S3;
                    if (yp9Var3 != null) {
                        yp9Var3.h();
                    }
                    kr9Var.post(new pq9(kr9Var, wl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        kr9Var.b5(wl0Var, pageBlock, i, i2, z, z2);
    }
}
