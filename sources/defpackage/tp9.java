package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class tp9 implements cu9 {
    public final jq9 a;

    public tp9(jq9 jq9Var) {
        this.a = jq9Var;
    }

    public final int a(vl0 vl0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((vl0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return bm.M(f);
    }

    public final int b(vl0 vl0Var) {
        float f;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf > 0 && ((vl0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return bm.M(f);
    }

    public final void c(vl0 vl0Var, int i) {
        jq9 jq9Var = this.a;
        hq9 hq9Var = jq9Var.q3;
        if (i == 7) {
            jq9Var.b5(vl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        jq9Var.k4 = null;
        jq9Var.l4 = vl0Var;
        wo9 wo9Var = jq9Var.S3;
        if (wo9Var != null) {
            wo9Var.d();
        }
        if (vl0Var != null) {
            fu9.c(vl0Var.b, "");
            View J1 = jq9Var.J1(vl0Var);
            if (J1 instanceof fu9) {
                ((fu9) J1).getEditText().setTextSilently("");
            }
        }
        wo9 wo9Var2 = jq9Var.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        switch (i) {
            case 1:
                hq9Var.e(3);
                return;
            case 2:
                hq9Var.e(6);
                return;
            case 3:
                s92.o0(jq9Var.getContext(), "", new io7(jq9Var, (byte) 29), jq9Var.p3);
                return;
            case 4:
            case 5:
                hq9Var.e(1);
                return;
            case 6:
                jq9Var.w3();
                return;
            default:
                return;
        }
    }

    public final void d(vl0 vl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        jq9 jq9Var = this.a;
        if (z4) {
            if (vl0Var == null) {
                vl0Var = jq9Var.h5();
            }
            if (vl0Var != null) {
                ArrayList arrayList = vl0Var.k;
                if (jq9Var.u3.indexOf(vl0Var) >= 0 && !jq9.A3(vl0Var) && !vl0Var.i) {
                    wo9 wo9Var = jq9Var.S3;
                    if (wo9Var != null) {
                        wo9Var.d();
                    }
                    if (arrayList.isEmpty() && !fu9.n(vl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        vl0Var.b = pageblockblockquote;
                    } else {
                        if (fu9.n(vl0Var.b)) {
                            long a = in9.a();
                            TL_iv.RichText h = fu9.h(vl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                jq9Var.v3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        vl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(in9.a()));
                    }
                    jq9Var.A4();
                    if (z3 && (jq9Var.findFocus() instanceof yn9)) {
                        jq9Var.a2();
                        wo9 wo9Var2 = jq9Var.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.h();
                        }
                        jq9Var.g3(vl0Var);
                        return;
                    }
                    jq9Var.h3.O(false);
                    wo9 wo9Var3 = jq9Var.S3;
                    if (wo9Var3 != null) {
                        wo9Var3.h();
                    }
                    jq9Var.post(new np9(jq9Var, vl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        jq9Var.b5(vl0Var, pageBlock, i, i2, z, z2);
    }
}
