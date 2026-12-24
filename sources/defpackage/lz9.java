package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class lz9 implements t3a {
    public final b0a a;

    public lz9(b0a b0aVar) {
        this.a = b0aVar;
    }

    public final int a(nn0 nn0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((nn0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return cn.M(f);
    }

    public final int b(nn0 nn0Var) {
        float f;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf > 0 && ((nn0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return cn.M(f);
    }

    public final void c(nn0 nn0Var, int i) {
        b0a b0aVar = this.a;
        zz9 zz9Var = b0aVar.s3;
        if (i == 7) {
            b0aVar.c5(nn0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        b0aVar.m4 = null;
        b0aVar.n4 = nn0Var;
        py9 py9Var = b0aVar.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        if (nn0Var != null) {
            w3a.c(nn0Var.b, "");
            View K1 = b0aVar.K1(nn0Var);
            if (K1 instanceof w3a) {
                ((w3a) K1).getEditText().setTextSilently("");
            }
        }
        py9 py9Var2 = b0aVar.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        switch (i) {
            case 1:
                zz9Var.k(3);
                return;
            case 2:
                zz9Var.k(6);
                return;
            case 3:
                qb2.o0(b0aVar.getContext(), "", new fz9(b0aVar, (byte) 0), b0aVar.r3);
                return;
            case 4:
            case 5:
                zz9Var.k(1);
                return;
            case 6:
                b0aVar.x3();
                return;
            default:
                return;
        }
    }

    public final void d(nn0 nn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        b0a b0aVar = this.a;
        if (z4) {
            if (nn0Var == null) {
                nn0Var = b0aVar.i5();
            }
            if (nn0Var != null) {
                ArrayList arrayList = nn0Var.k;
                if (b0aVar.w3.indexOf(nn0Var) >= 0 && !b0a.B3(nn0Var) && !nn0Var.i) {
                    py9 py9Var = b0aVar.U3;
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    if (arrayList.isEmpty() && !w3a.n(nn0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        nn0Var.b = pageblockblockquote;
                    } else {
                        if (w3a.n(nn0Var.b)) {
                            long a = zw9.a();
                            TL_iv.RichText i3 = w3a.i(nn0Var.b);
                            if (i3 != null && !(i3 instanceof TL_iv.textEmpty)) {
                                b0aVar.x3.put(Long.valueOf(a), i3);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        nn0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(zw9.a()));
                    }
                    b0aVar.B4();
                    if (z3 && (b0aVar.findFocus() instanceof px9)) {
                        b0aVar.b2();
                        py9 py9Var2 = b0aVar.U3;
                        if (py9Var2 != null) {
                            py9Var2.h();
                        }
                        b0aVar.h3(nn0Var);
                        return;
                    }
                    b0aVar.j3.O(false);
                    py9 py9Var3 = b0aVar.U3;
                    if (py9Var3 != null) {
                        py9Var3.h();
                    }
                    b0aVar.post(new gz9(b0aVar, nn0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        b0aVar.c5(nn0Var, pageBlock, i, i2, z, z2);
    }
}
