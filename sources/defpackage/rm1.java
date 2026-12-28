package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class rm1 implements d8f {
    public final byte a;
    public final yv1 b;

    public rm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.lc(true, false);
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
                yv1Var.uc((hd7) obj);
                return;
            case 3:
                ahd ahdVar = (ahd) obj;
                if (ahdVar != null) {
                    yv1Var.W1 = ahdVar;
                    yv1Var.getMessagesController().I0().b(yv1Var.q6, ahdVar, new rm1(yv1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                yv1Var.X1 = (ji1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof od2) {
                    od2 od2Var = (od2) view;
                    od2Var.e7 = yv1Var.a8();
                    od2Var.f7 = yv1Var.p8();
                    boolean o8 = yv1Var.o8();
                    if (od2Var.g7 != o8) {
                        od2Var.g7 = o8;
                        yv1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        od2Var.L6 = true;
                        od2Var.forceLayout();
                        if (U >= 0) {
                            yv1Var.H0.g(U);
                        }
                    }
                    od2Var.h7 = yv1Var.w7();
                    int x7 = yv1Var.x7();
                    if (od2Var.i7 != x7) {
                        od2Var.i7 = x7;
                        od2Var.w4();
                        od2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof om1) {
                    om1 om1Var = (om1) view;
                    om1Var.H = yv1Var.a8();
                    om1Var.L = yv1Var.p8();
                    int x72 = yv1Var.x7();
                    if (om1Var.M != x72) {
                        om1Var.M = x72;
                        om1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof ug2) {
                    ((ug2) view).getTextView().setTranslationX(yv1Var.x7() / 2.0f);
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
                nwe nweVar = yv1Var.k2;
                if (nweVar != null) {
                    nweVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                Uri uri = (Uri) obj;
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    u41.b0(yv1Var).o(t41.h, yv1Var.Na).j();
                    return;
                }
                return;
            case 8:
                us2 us2Var = yv1Var.j0;
                us2Var.c.add(((r7) obj).getIconView());
                return;
            case 9:
                hd7 hd7Var = (hd7) obj;
                yv1 yv1Var2 = this.b;
                yv1Var2.D5 = hd7Var;
                yv1Var2.M5.k.suggested_post = hd7Var.c();
                yv1Var2.pc(true, null, yv1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = yv1.Yd;
                yv1Var.eb(intValue);
                return;
        }
    }
}
