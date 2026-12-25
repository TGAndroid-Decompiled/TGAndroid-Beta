package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
public final class go1 implements cxc {
    public final byte a;
    public final wx1 b;

    public go1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.ic(true, false);
                if (((Boolean) obj).booleanValue()) {
                    wx1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                wx1Var.Aa((String) obj, false);
                return;
            case 2:
            case 10:
                wx1Var.rc((fk7) obj);
                return;
            case 3:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    wx1Var.W1 = tL_premium_boostsStatus;
                    wx1Var.getMessagesController().I0().b(wx1Var.p6, tL_premium_boostsStatus, new go1(wx1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                wx1Var.X1 = (yj1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof dg2) {
                    dg2 dg2Var = (dg2) view;
                    dg2Var.e7 = wx1Var.X7();
                    dg2Var.f7 = wx1Var.m8();
                    boolean l8 = wx1Var.l8();
                    if (dg2Var.g7 != l8) {
                        dg2Var.g7 = l8;
                        wx1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        dg2Var.L6 = true;
                        dg2Var.forceLayout();
                        if (U >= 0) {
                            wx1Var.H0.g(U);
                        }
                    }
                    dg2Var.h7 = wx1Var.t7();
                    int u7 = wx1Var.u7();
                    if (dg2Var.i7 != u7) {
                        dg2Var.i7 = u7;
                        dg2Var.v4();
                        dg2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof do1) {
                    do1 do1Var = (do1) view;
                    do1Var.H = wx1Var.X7();
                    do1Var.L = wx1Var.m8();
                    int u72 = wx1Var.u7();
                    if (do1Var.M != u72) {
                        do1Var.M = u72;
                        do1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof oj2) {
                    ((oj2) view).getTextView().setTranslationX(wx1Var.u7() / 2.0f);
                    return;
                } else if (view instanceof mr0) {
                    view.invalidate();
                    return;
                } else if (view instanceof ct0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 6:
                Long l = (Long) obj;
                ykc ykcVar = wx1Var.k2;
                if (ykcVar != null) {
                    ykcVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                Uri uri = (Uri) obj;
                if (wx1Var.getParentActivity() != null && wx1Var.fragmentView != null) {
                    b61.b0(wx1Var).o(a61.h, wx1Var.Ma).j();
                    return;
                }
                return;
            case 8:
                pv2 pv2Var = wx1Var.j0;
                pv2Var.c.add(((t7) obj).getIconView());
                return;
            case 9:
                fk7 fk7Var = (fk7) obj;
                wx1 wx1Var2 = this.b;
                wx1Var2.C5 = fk7Var;
                wx1Var2.L5.k.suggested_post = fk7Var.c();
                wx1Var2.mc(true, null, wx1Var2.L5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = wx1.Xd;
                wx1Var.bb(intValue);
                return;
        }
    }
}
