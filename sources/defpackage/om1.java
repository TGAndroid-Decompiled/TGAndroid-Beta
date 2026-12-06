package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class om1 implements mkc {
    public final byte a;
    public final gw1 b;

    public om1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.Xb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    gw1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                gw1Var.sa((String) obj, false);
                return;
            case 2:
            case 9:
                gw1Var.gc((wb7) obj);
                return;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    gw1Var.S1 = tL_premium_boostsStatus;
                    gw1Var.getMessagesController().G0().b(gw1Var.l6, tL_premium_boostsStatus, new om1(gw1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                gw1Var.T1 = (di1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof qd2) {
                    qd2 qd2Var = (qd2) view;
                    qd2Var.Y6 = gw1Var.R7();
                    qd2Var.Z6 = gw1Var.e8();
                    boolean d8 = gw1Var.d8();
                    if (qd2Var.a7 != d8) {
                        qd2Var.a7 = d8;
                        gw1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        qd2Var.H6 = true;
                        qd2Var.forceLayout();
                        if (S >= 0) {
                            gw1Var.D0.g(S);
                        }
                    }
                    qd2Var.b7 = gw1Var.m7();
                    int n7 = gw1Var.n7();
                    if (qd2Var.c7 != n7) {
                        qd2Var.c7 = n7;
                        qd2Var.b4();
                        qd2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof km1) {
                    km1 km1Var = (km1) view;
                    km1Var.e0 = gw1Var.R7();
                    km1Var.i0 = gw1Var.e8();
                    gw1Var.d8();
                    gw1Var.m7();
                    int n72 = gw1Var.n7();
                    if (km1Var.j0 != n72) {
                        km1Var.j0 = n72;
                        km1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof wg2) {
                    ((wg2) view).getTextView().setTranslationX(gw1Var.n7() / 2.0f);
                    return;
                } else if (view instanceof rp0) {
                    view.invalidate();
                    return;
                } else if (view instanceof hr0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 6:
                Long l = (Long) obj;
                d9c d9cVar = gw1Var.g2;
                if (d9cVar != null) {
                    d9cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                ts2 ts2Var = gw1Var.f0;
                ts2Var.c.add(((t7) obj).getIconView());
                return;
            case 8:
                wb7 wb7Var = (wb7) obj;
                gw1 gw1Var2 = this.b;
                gw1Var2.y5 = wb7Var;
                gw1Var2.H5.k.suggested_post = wb7Var.c();
                gw1Var2.bc(true, null, gw1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = gw1.Md;
                gw1Var.Ta(intValue);
                return;
        }
    }
}
