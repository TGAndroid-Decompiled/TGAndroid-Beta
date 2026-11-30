package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class il1 implements gfc {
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
                cv1Var.sa((String) obj, false);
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
                if (view instanceof ec2) {
                    ec2 ec2Var = (ec2) view;
                    ec2Var.W6 = cv1Var.R7();
                    ec2Var.X6 = cv1Var.e8();
                    boolean d8 = cv1Var.d8();
                    if (ec2Var.Y6 != d8) {
                        ec2Var.Y6 = d8;
                        cv1Var.A0.getClass();
                        int S = RecyclerView.S(view);
                        ec2Var.F6 = true;
                        ec2Var.forceLayout();
                        if (S >= 0) {
                            cv1Var.D0.g(S);
                        }
                    }
                    ec2Var.Z6 = cv1Var.m7();
                    int n7 = cv1Var.n7();
                    if (ec2Var.a7 != n7) {
                        ec2Var.a7 = n7;
                        ec2Var.d4();
                        ec2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof fl1) {
                    fl1 fl1Var = (fl1) view;
                    fl1Var.f0 = cv1Var.R7();
                    fl1Var.j0 = cv1Var.e8();
                    cv1Var.d8();
                    cv1Var.m7();
                    int n72 = cv1Var.n7();
                    if (fl1Var.k0 != n72) {
                        fl1Var.k0 = n72;
                        fl1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof kf2) {
                    ((kf2) view).getTextView().setTranslationX(cv1Var.n7() / 2.0f);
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
                c4c c4cVar = cv1Var.g2;
                if (c4cVar != null) {
                    c4cVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 6:
                hr2 hr2Var = cv1Var.f0;
                hr2Var.c.add(((r7) obj).getIconView());
                return;
            case 7:
                i87 i87Var = (i87) obj;
                cv1 cv1Var2 = this.b;
                cv1Var2.y5 = i87Var;
                cv1Var2.H5.k.suggested_post = i87Var.c();
                cv1Var2.Zb(true, null, cv1Var2.H5, null, null, true, 0, null, false, 0L, null, true);
                return;
            case 8:
            case 9:
                cv1Var.ec((i87) obj);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = cv1.Bd;
                cv1Var.Ta(intValue);
                return;
        }
    }
}
