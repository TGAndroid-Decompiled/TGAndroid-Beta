package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sm1 implements ubf {
    public final byte a;
    public final yv1 b;

    public sm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.nc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    yv1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                yv1Var.Da((String) obj, false);
                return;
            case 2:
            case 10:
                yv1Var.wc((ne7) obj);
                return;
            case 3:
                ujd ujdVar = (ujd) obj;
                if (ujdVar != null) {
                    yv1Var.W1 = ujdVar;
                    yv1Var.getMessagesController().I0().b(yv1Var.q6, ujdVar, new sm1(yv1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                yv1Var.X1 = (ki1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof pd2) {
                    pd2 pd2Var = (pd2) view;
                    pd2Var.e7 = yv1Var.a8();
                    pd2Var.f7 = yv1Var.p8();
                    boolean o8 = yv1Var.o8();
                    if (pd2Var.g7 != o8) {
                        pd2Var.g7 = o8;
                        yv1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        pd2Var.L6 = true;
                        pd2Var.forceLayout();
                        if (U >= 0) {
                            yv1Var.H0.g(U);
                        }
                    }
                    pd2Var.h7 = yv1Var.w7();
                    int x7 = yv1Var.x7();
                    if (pd2Var.i7 != x7) {
                        pd2Var.i7 = x7;
                        pd2Var.A4();
                        pd2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof pm1) {
                    pm1 pm1Var = (pm1) view;
                    pm1Var.H = yv1Var.a8();
                    pm1Var.L = yv1Var.p8();
                    int x72 = yv1Var.x7();
                    if (pm1Var.M != x72) {
                        pm1Var.M = x72;
                        pm1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof vg2) {
                    ((vg2) view).getTextView().setTranslationX(yv1Var.x7() / 2.0f);
                    return;
                } else if (view instanceof kq0) {
                    view.invalidate();
                    return;
                } else if (view instanceof as0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 6:
                Long l = (Long) obj;
                rze rzeVar = yv1Var.k2;
                if (rzeVar != null) {
                    rzeVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                Uri uri = (Uri) obj;
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    v41.b0(yv1Var).o(u41.h, yv1Var.Na).j();
                    return;
                }
                return;
            case 8:
                vs2 vs2Var = yv1Var.j0;
                vs2Var.c.add(((r7) obj).getIconView());
                return;
            case 9:
                ne7 ne7Var = (ne7) obj;
                yv1 yv1Var2 = this.b;
                yv1Var2.D5 = ne7Var;
                yv1Var2.M5.k.suggested_post = ne7Var.c();
                yv1Var2.rc(true, null, yv1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = yv1.Yd;
                yv1Var.eb(intValue);
                return;
        }
    }
}
