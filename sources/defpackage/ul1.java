package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class ul1 implements vhc {
    public final byte a;
    public final ov1 b;

    public ul1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.Wb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    ov1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                ov1Var.sa((String) obj, false);
                return;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    ov1Var.S1 = tL_premium_boostsStatus;
                    ov1Var.getMessagesController().G0().b(ov1Var.l6, tL_premium_boostsStatus, new ul1(ov1Var, (byte) 3));
                    return;
                }
                return;
            case 3:
                ov1Var.T1 = (kh1) obj;
                return;
            case 4:
                View view = (View) obj;
                if (view instanceof yc2) {
                    yc2 yc2Var = (yc2) view;
                    yc2Var.W6 = ov1Var.R7();
                    yc2Var.X6 = ov1Var.e8();
                    boolean d8 = ov1Var.d8();
                    if (yc2Var.Y6 != d8) {
                        yc2Var.Y6 = d8;
                        ov1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        yc2Var.F6 = true;
                        yc2Var.forceLayout();
                        if (S >= 0) {
                            ov1Var.D0.g(S);
                        }
                    }
                    yc2Var.Z6 = ov1Var.m7();
                    int n7 = ov1Var.n7();
                    if (yc2Var.a7 != n7) {
                        yc2Var.a7 = n7;
                        yc2Var.d4();
                        yc2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof rl1) {
                    rl1 rl1Var = (rl1) view;
                    rl1Var.f0 = ov1Var.R7();
                    rl1Var.j0 = ov1Var.e8();
                    ov1Var.d8();
                    ov1Var.m7();
                    int n72 = ov1Var.n7();
                    if (rl1Var.k0 != n72) {
                        rl1Var.k0 = n72;
                        rl1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof eg2) {
                    ((eg2) view).getTextView().setTranslationX(ov1Var.n7() / 2.0f);
                    return;
                } else if (view instanceof zo0) {
                    view.invalidate();
                    return;
                } else if (view instanceof pq0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 5:
                Long l = (Long) obj;
                q6c q6cVar = ov1Var.g2;
                if (q6cVar != null) {
                    q6cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 6:
                bs2 bs2Var = ov1Var.f0;
                bs2Var.c.add(((r7) obj).getIconView());
                return;
            case 7:
                la7 la7Var = (la7) obj;
                ov1 ov1Var2 = this.b;
                ov1Var2.y5 = la7Var;
                ov1Var2.H5.k.suggested_post = la7Var.c();
                ov1Var2.ac(true, null, ov1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            case 8:
            case 9:
                ov1Var.ec((la7) obj);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = ov1.Ed;
                ov1Var.Ta(intValue);
                return;
        }
    }
}
