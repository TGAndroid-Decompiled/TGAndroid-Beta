package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class oa9 extends lc9 {
    public final sa9 c;

    public oa9(sa9 sa9Var) {
        this.c = sa9Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.P1.size() + 3;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String str;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        sa9 sa9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) sa9Var.P1.get(i - 3);
            p8a p8aVar = (p8a) view;
            p8aVar.setBoost(tL_myBoost);
            p8aVar.c(sa9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            gj5 gj5Var = (gj5) view;
            gj5Var.setTextSize(15.0f);
            gj5Var.setPadding(0, 0, 0, ol.M(2.0f));
            gj5Var.setText(pf6.M0(2131753280, null));
        } else if (i2 == 0) {
            ra9 ra9Var = (ra9) view;
            sa9Var.S1 = ra9Var;
            TLRPC.Chat chat = sa9Var.Q1;
            na6 na6Var = ra9Var.e;
            try {
                int b = lo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder T2 = ol.T2(pf6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder O2 = ol.O2(pf6.M0(2131753305, "BoostingReassignBoostTextLink"), xtb.Xc, 2, new xx0(sa9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                na6Var.setText(T2, TextView.BufferType.EDITABLE);
                na6Var.post(new ni7(ra9Var, indexOf, (byte) 14));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        sa9 sa9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new p8a(context, true, false, sa9Var.H0, true);
                    }
                } else {
                    view = new gj5(context, 22);
                }
            } else {
                int i2 = xtb.a7;
                view = new fia(context, xtb.w0(null, i2, false), 0);
                vub.h(i2, null, view);
            }
        } else {
            ra9 ra9Var = new ra9(context);
            ra9Var.a(sa9Var.O1, sa9Var.Q1);
            view = ra9Var;
        }
        return ny6.h(view, view, -1, -2);
    }
}
