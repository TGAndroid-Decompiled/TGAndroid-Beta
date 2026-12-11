package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class qm1 implements xkc {
    public final byte a;
    public final hw1 b;

    public qm1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.Yb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    hw1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                hw1Var.ta((String) obj, false);
                return;
            case 2:
            case 9:
                hw1Var.hc((pc7) obj);
                return;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    hw1Var.S1 = tL_premium_boostsStatus;
                    hw1Var.getMessagesController().G0().b(hw1Var.l6, tL_premium_boostsStatus, new qm1(hw1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                hw1Var.T1 = (fi1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof td2) {
                    td2 td2Var = (td2) view;
                    td2Var.Y6 = hw1Var.S7();
                    td2Var.Z6 = hw1Var.f8();
                    boolean e8 = hw1Var.e8();
                    if (td2Var.a7 != e8) {
                        td2Var.a7 = e8;
                        hw1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        td2Var.H6 = true;
                        td2Var.forceLayout();
                        if (S >= 0) {
                            hw1Var.D0.g(S);
                        }
                    }
                    td2Var.b7 = hw1Var.n7();
                    int o7 = hw1Var.o7();
                    if (td2Var.c7 != o7) {
                        td2Var.c7 = o7;
                        td2Var.f4();
                        td2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof mm1) {
                    mm1 mm1Var = (mm1) view;
                    mm1Var.e0 = hw1Var.S7();
                    mm1Var.i0 = hw1Var.f8();
                    hw1Var.e8();
                    hw1Var.n7();
                    int o72 = hw1Var.o7();
                    if (mm1Var.j0 != o72) {
                        mm1Var.j0 = o72;
                        mm1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof zg2) {
                    ((zg2) view).getTextView().setTranslationX(hw1Var.o7() / 2.0f);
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
                r9c r9cVar = hw1Var.g2;
                if (r9cVar != null) {
                    r9cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                xs2 xs2Var = hw1Var.f0;
                xs2Var.c.add(((t7) obj).getIconView());
                return;
            case 8:
                pc7 pc7Var = (pc7) obj;
                hw1 hw1Var2 = this.b;
                hw1Var2.y5 = pc7Var;
                hw1Var2.H5.k.suggested_post = pc7Var.c();
                hw1Var2.cc(true, null, hw1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = hw1.Qd;
                hw1Var.Ua(intValue);
                return;
        }
    }
}
