package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class pm1 implements xmc {
    public final byte a;
    public final gw1 b;

    public pm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.Vb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    gw1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                gw1Var.pa((String) obj, false);
                return;
            case 2:
            case 9:
                gw1Var.ec((pd7) obj);
                return;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    gw1Var.S1 = tL_premium_boostsStatus;
                    gw1Var.getMessagesController().G0().b(gw1Var.l6, tL_premium_boostsStatus, new pm1(gw1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                gw1Var.T1 = (ii1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof yd2) {
                    yd2 yd2Var = (yd2) view;
                    yd2Var.b7 = gw1Var.O7();
                    yd2Var.c7 = gw1Var.b8();
                    boolean a8 = gw1Var.a8();
                    if (yd2Var.d7 != a8) {
                        yd2Var.d7 = a8;
                        gw1Var.A0.getClass();
                        int T = RecyclerView.T(view);
                        yd2Var.I6 = true;
                        yd2Var.forceLayout();
                        if (T >= 0) {
                            gw1Var.D0.g(T);
                        }
                    }
                    yd2Var.e7 = gw1Var.k7();
                    int l7 = gw1Var.l7();
                    if (yd2Var.f7 != l7) {
                        yd2Var.f7 = l7;
                        yd2Var.i4();
                        yd2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof lm1) {
                    lm1 lm1Var = (lm1) view;
                    lm1Var.E = gw1Var.O7();
                    lm1Var.I = gw1Var.b8();
                    int l72 = gw1Var.l7();
                    if (lm1Var.J != l72) {
                        lm1Var.J = l72;
                        lm1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof jh2) {
                    ((jh2) view).getTextView().setTranslationX(gw1Var.l7() / 2.0f);
                    return;
                } else if (view instanceof xp0) {
                    view.invalidate();
                    return;
                } else if (view instanceof nr0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 6:
                Long l = (Long) obj;
                rbc rbcVar = gw1Var.g2;
                if (rbcVar != null) {
                    rbcVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                jt2 jt2Var = gw1Var.f0;
                jt2Var.c.add(((t7) obj).getIconView());
                return;
            case 8:
                pd7 pd7Var = (pd7) obj;
                gw1 gw1Var2 = this.b;
                gw1Var2.y5 = pd7Var;
                gw1Var2.H5.k.suggested_post = pd7Var.c();
                gw1Var2.Zb(true, null, gw1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = gw1.Pd;
                gw1Var.Qa(intValue);
                return;
        }
    }
}
