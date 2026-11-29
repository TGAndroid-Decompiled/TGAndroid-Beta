package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class gm1 implements rfc {
    public final byte a;
    public final zv1 b;

    public gm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Xb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    zv1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                zv1Var.ta((String) obj, false);
                return;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    zv1Var.S1 = tL_premium_boostsStatus;
                    zv1Var.getMessagesController().H0().b(zv1Var.l6, tL_premium_boostsStatus, new gm1(zv1Var, (byte) 3));
                    return;
                }
                return;
            case 3:
                zv1Var.T1 = (wh1) obj;
                return;
            case 4:
                View view = (View) obj;
                if (view instanceof bd2) {
                    bd2 bd2Var = (bd2) view;
                    bd2Var.W6 = zv1Var.S7();
                    bd2Var.X6 = zv1Var.f8();
                    boolean e8 = zv1Var.e8();
                    if (bd2Var.Y6 != e8) {
                        bd2Var.Y6 = e8;
                        zv1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        bd2Var.F6 = true;
                        bd2Var.forceLayout();
                        if (S >= 0) {
                            zv1Var.D0.g(S);
                        }
                    }
                    bd2Var.Z6 = zv1Var.n7();
                    int o7 = zv1Var.o7();
                    if (bd2Var.a7 != o7) {
                        bd2Var.a7 = o7;
                        bd2Var.d4();
                        bd2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof dm1) {
                    dm1 dm1Var = (dm1) view;
                    dm1Var.f0 = zv1Var.S7();
                    dm1Var.j0 = zv1Var.f8();
                    zv1Var.e8();
                    zv1Var.n7();
                    int o72 = zv1Var.o7();
                    if (dm1Var.k0 != o72) {
                        dm1Var.k0 = o72;
                        dm1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof hg2) {
                    ((hg2) view).getTextView().setTranslationX(zv1Var.o7() / 2.0f);
                    return;
                } else if (view instanceof op0) {
                    view.invalidate();
                    return;
                } else if (view instanceof er0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 5:
                Long l = (Long) obj;
                m4c m4cVar = zv1Var.g2;
                if (m4cVar != null) {
                    m4cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 6:
                es2 es2Var = zv1Var.f0;
                es2Var.c.add(((r7) obj).getIconView());
                return;
            case 7:
                e97 e97Var = (e97) obj;
                zv1 zv1Var2 = this.b;
                zv1Var2.y5 = e97Var;
                zv1Var2.H5.k.suggested_post = e97Var.c();
                zv1Var2.bc(true, null, zv1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            case 8:
            case 9:
                zv1Var.gc((e97) obj);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = zv1.Dd;
                zv1Var.Ua(intValue);
                return;
        }
    }
}
