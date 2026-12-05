package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class im1 implements fkc {
    public final byte a;
    public final bw1 b;

    public im1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.Xb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    bw1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                bw1Var.sa((String) obj, false);
                return;
            case 2:
            case 9:
                bw1Var.fc((qb7) obj);
                return;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    bw1Var.S1 = tL_premium_boostsStatus;
                    bw1Var.getMessagesController().G0().b(bw1Var.l6, tL_premium_boostsStatus, new im1(bw1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                bw1Var.T1 = (xh1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof ld2) {
                    ld2 ld2Var = (ld2) view;
                    ld2Var.Z6 = bw1Var.R7();
                    ld2Var.a7 = bw1Var.e8();
                    boolean d8 = bw1Var.d8();
                    if (ld2Var.b7 != d8) {
                        ld2Var.b7 = d8;
                        bw1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        ld2Var.I6 = true;
                        ld2Var.forceLayout();
                        if (S >= 0) {
                            bw1Var.D0.g(S);
                        }
                    }
                    ld2Var.c7 = bw1Var.m7();
                    int n7 = bw1Var.n7();
                    if (ld2Var.d7 != n7) {
                        ld2Var.d7 = n7;
                        ld2Var.e4();
                        ld2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof em1) {
                    em1 em1Var = (em1) view;
                    em1Var.f0 = bw1Var.R7();
                    em1Var.j0 = bw1Var.e8();
                    bw1Var.d8();
                    bw1Var.m7();
                    int n72 = bw1Var.n7();
                    if (em1Var.k0 != n72) {
                        em1Var.k0 = n72;
                        em1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof rg2) {
                    ((rg2) view).getTextView().setTranslationX(bw1Var.n7() / 2.0f);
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
            case 6:
                Long l = (Long) obj;
                x8c x8cVar = bw1Var.g2;
                if (x8cVar != null) {
                    x8cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                ps2 ps2Var = bw1Var.f0;
                ps2Var.c.add(((s7) obj).getIconView());
                return;
            case 8:
                qb7 qb7Var = (qb7) obj;
                bw1 bw1Var2 = this.b;
                bw1Var2.y5 = qb7Var;
                bw1Var2.H5.k.suggested_post = qb7Var.c();
                bw1Var2.bc(true, null, bw1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = bw1.Md;
                bw1Var.Ta(intValue);
                return;
        }
    }
}
