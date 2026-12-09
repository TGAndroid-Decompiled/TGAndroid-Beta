package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class tm1 implements glc {
    public final byte a;
    public final kw1 b;

    public tm1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.Xb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    kw1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                kw1Var.sa((String) obj, false);
                return;
            case 2:
            case 9:
                kw1Var.gc((bd7) obj);
                return;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    kw1Var.S1 = tL_premium_boostsStatus;
                    kw1Var.getMessagesController().G0().b(kw1Var.l6, tL_premium_boostsStatus, new tm1(kw1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                kw1Var.T1 = (hi1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof vd2) {
                    vd2 vd2Var = (vd2) view;
                    vd2Var.Y6 = kw1Var.R7();
                    vd2Var.Z6 = kw1Var.e8();
                    boolean d8 = kw1Var.d8();
                    if (vd2Var.a7 != d8) {
                        vd2Var.a7 = d8;
                        kw1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        vd2Var.H6 = true;
                        vd2Var.forceLayout();
                        if (S >= 0) {
                            kw1Var.D0.g(S);
                        }
                    }
                    vd2Var.b7 = kw1Var.m7();
                    int n7 = kw1Var.n7();
                    if (vd2Var.c7 != n7) {
                        vd2Var.c7 = n7;
                        vd2Var.b4();
                        vd2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof pm1) {
                    pm1 pm1Var = (pm1) view;
                    pm1Var.e0 = kw1Var.R7();
                    pm1Var.i0 = kw1Var.e8();
                    kw1Var.d8();
                    kw1Var.m7();
                    int n72 = kw1Var.n7();
                    if (pm1Var.j0 != n72) {
                        pm1Var.j0 = n72;
                        pm1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof ah2) {
                    ((ah2) view).getTextView().setTranslationX(kw1Var.n7() / 2.0f);
                    return;
                } else if (view instanceof wp0) {
                    view.invalidate();
                    return;
                } else if (view instanceof mr0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 6:
                Long l = (Long) obj;
                x9c x9cVar = kw1Var.g2;
                if (x9cVar != null) {
                    x9cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                ys2 ys2Var = kw1Var.f0;
                ys2Var.c.add(((t7) obj).getIconView());
                return;
            case 8:
                bd7 bd7Var = (bd7) obj;
                kw1 kw1Var2 = this.b;
                kw1Var2.y5 = bd7Var;
                kw1Var2.H5.k.suggested_post = bd7Var.c();
                kw1Var2.bc(true, null, kw1Var2.H5, null, null, null, false, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = kw1.Md;
                kw1Var.Ta(intValue);
                return;
        }
    }
}
