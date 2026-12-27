package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class co1 implements qhe {
    public final byte a;
    public final rx1 b;

    public co1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.lc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    rx1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                rx1Var.Da((String) obj, false);
                return;
            case 2:
            case 10:
                rx1Var.uc((kk7) obj);
                return;
            case 3:
                opc opcVar = (opc) obj;
                if (opcVar != null) {
                    rx1Var.W1 = opcVar;
                    rx1Var.getMessagesController().I0().b(rx1Var.q6, opcVar, new co1(rx1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                rx1Var.X1 = (uj1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof wf2) {
                    wf2 wf2Var = (wf2) view;
                    wf2Var.e7 = rx1Var.a8();
                    wf2Var.f7 = rx1Var.p8();
                    boolean o8 = rx1Var.o8();
                    if (wf2Var.g7 != o8) {
                        wf2Var.g7 = o8;
                        rx1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        wf2Var.L6 = true;
                        wf2Var.forceLayout();
                        if (U >= 0) {
                            rx1Var.H0.g(U);
                        }
                    }
                    wf2Var.h7 = rx1Var.w7();
                    int x7 = rx1Var.x7();
                    if (wf2Var.i7 != x7) {
                        wf2Var.i7 = x7;
                        wf2Var.w4();
                        wf2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof zn1) {
                    zn1 zn1Var = (zn1) view;
                    zn1Var.H = rx1Var.a8();
                    zn1Var.L = rx1Var.p8();
                    int x72 = rx1Var.x7();
                    if (zn1Var.M != x72) {
                        zn1Var.M = x72;
                        zn1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof hj2) {
                    ((hj2) view).getTextView().setTranslationX(rx1Var.x7() / 2.0f);
                    return;
                } else if (view instanceof ir0) {
                    view.invalidate();
                    return;
                } else if (view instanceof ys0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 6:
                Long l = (Long) obj;
                m5e m5eVar = rx1Var.k2;
                if (m5eVar != null) {
                    m5eVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                Uri uri = (Uri) obj;
                if (rx1Var.getParentActivity() != null && rx1Var.fragmentView != null) {
                    x51.b0(rx1Var).o(w51.h, rx1Var.Na).j();
                    return;
                }
                return;
            case 8:
                jv2 jv2Var = rx1Var.j0;
                jv2Var.c.add(((t7) obj).getIconView());
                return;
            case 9:
                kk7 kk7Var = (kk7) obj;
                rx1 rx1Var2 = this.b;
                rx1Var2.D5 = kk7Var;
                rx1Var2.M5.k.suggested_post = kk7Var.c();
                rx1Var2.pc(true, null, rx1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = rx1.Yd;
                rx1Var.eb(intValue);
                return;
        }
    }
}
