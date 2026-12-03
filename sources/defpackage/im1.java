package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class im1 implements qic {
    public final byte a;
    public final cw1 b;

    public im1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.Wb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    cw1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                cw1Var.sa((String) obj, false);
                return;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    cw1Var.S1 = tL_premium_boostsStatus;
                    cw1Var.getMessagesController().G0().b(cw1Var.l6, tL_premium_boostsStatus, new im1(cw1Var, (byte) 4));
                    return;
                }
                return;
            case 3:
            case 9:
                cw1Var.ec((fb7) obj);
                return;
            case 4:
                cw1Var.T1 = (yh1) obj;
                return;
            case 5:
                Long l = (Long) obj;
                j7c j7cVar = cw1Var.g2;
                if (j7cVar != null) {
                    j7cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 6:
                View view = (View) obj;
                if (view instanceof md2) {
                    md2 md2Var = (md2) view;
                    md2Var.Z6 = cw1Var.R7();
                    md2Var.a7 = cw1Var.e8();
                    boolean d8 = cw1Var.d8();
                    if (md2Var.b7 != d8) {
                        md2Var.b7 = d8;
                        cw1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        md2Var.I6 = true;
                        md2Var.forceLayout();
                        if (S >= 0) {
                            cw1Var.D0.g(S);
                        }
                    }
                    md2Var.c7 = cw1Var.m7();
                    int n7 = cw1Var.n7();
                    if (md2Var.d7 != n7) {
                        md2Var.d7 = n7;
                        md2Var.e4();
                        md2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof fm1) {
                    fm1 fm1Var = (fm1) view;
                    fm1Var.f0 = cw1Var.R7();
                    fm1Var.j0 = cw1Var.e8();
                    cw1Var.d8();
                    cw1Var.m7();
                    int n72 = cw1Var.n7();
                    if (fm1Var.k0 != n72) {
                        fm1Var.k0 = n72;
                        fm1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof sg2) {
                    ((sg2) view).getTextView().setTranslationX(cw1Var.n7() / 2.0f);
                    return;
                } else if (view instanceof mp0) {
                    view.invalidate();
                    return;
                } else if (view instanceof cr0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 7:
                ps2 ps2Var = cw1Var.f0;
                ps2Var.c.add(((r7) obj).getIconView());
                return;
            case 8:
                fb7 fb7Var = (fb7) obj;
                cw1 cw1Var2 = this.b;
                cw1Var2.y5 = fb7Var;
                cw1Var2.H5.k.suggested_post = fb7Var.c();
                cw1Var2.ac(true, null, cw1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = cw1.Hd;
                cw1Var.Ta(intValue);
                return;
        }
    }
}
