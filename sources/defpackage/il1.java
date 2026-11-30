package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class il1 implements ngc {
    public final byte a;
    public final cv1 b;

    public il1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.Vb(true, false);
                if (((Boolean) obj).booleanValue()) {
                    cv1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                cv1Var.ra((String) obj, false);
                return;
            case 2:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    cv1Var.S1 = tL_premium_boostsStatus;
                    cv1Var.getMessagesController().G0().b(cv1Var.l6, tL_premium_boostsStatus, new il1(cv1Var, (byte) 3));
                    return;
                }
                return;
            case 3:
                cv1Var.T1 = (yg1) obj;
                return;
            case 4:
                View view = (View) obj;
                if (view instanceof fc2) {
                    fc2 fc2Var = (fc2) view;
                    fc2Var.W6 = cv1Var.Q7();
                    fc2Var.X6 = cv1Var.d8();
                    boolean c8 = cv1Var.c8();
                    if (fc2Var.Y6 != c8) {
                        fc2Var.Y6 = c8;
                        cv1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        fc2Var.F6 = true;
                        fc2Var.forceLayout();
                        if (S >= 0) {
                            cv1Var.D0.g(S);
                        }
                    }
                    fc2Var.Z6 = cv1Var.l7();
                    int m7 = cv1Var.m7();
                    if (fc2Var.a7 != m7) {
                        fc2Var.a7 = m7;
                        fc2Var.d4();
                        fc2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof fl1) {
                    fl1 fl1Var = (fl1) view;
                    fl1Var.f0 = cv1Var.Q7();
                    fl1Var.j0 = cv1Var.d8();
                    cv1Var.c8();
                    cv1Var.l7();
                    int m72 = cv1Var.m7();
                    if (fl1Var.k0 != m72) {
                        fl1Var.k0 = m72;
                        fl1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof lf2) {
                    ((lf2) view).getTextView().setTranslationX(cv1Var.m7() / 2.0f);
                    return;
                } else if (view instanceof oo0) {
                    view.invalidate();
                    return;
                } else if (view instanceof eq0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 5:
                Long l = (Long) obj;
                j5c j5cVar = cv1Var.g2;
                if (j5cVar != null) {
                    j5cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 6:
                ir2 ir2Var = cv1Var.f0;
                ir2Var.c.add(((r7) obj).getIconView());
                return;
            case 7:
                k97 k97Var = (k97) obj;
                cv1 cv1Var2 = this.b;
                cv1Var2.y5 = k97Var;
                cv1Var2.H5.k.suggested_post = k97Var.c();
                cv1Var2.Zb(true, null, cv1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            case 8:
            case 9:
                cv1Var.ec((k97) obj);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = cv1.Ed;
                cv1Var.Sa(intValue);
                return;
        }
    }
}
