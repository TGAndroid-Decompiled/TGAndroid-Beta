package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class je9 extends fg9 {
    public final ne9 c;

    public je9(ne9 ne9Var) {
        this.c = ne9Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 3) {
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
    public final void t(hh9 hh9Var, int i) {
        String str;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        ne9 ne9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ne9Var.P1.get(i - 3);
            fca fcaVar = (fca) view;
            fcaVar.setBoost(tL_myBoost);
            fcaVar.c(ne9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            yl5 yl5Var = (yl5) view;
            yl5Var.setTextSize(15.0f);
            yl5Var.setPadding(0, 0, 0, bm.M(2.0f));
            yl5Var.setText(ki6.M0(2131753282, null));
        } else if (i2 == 0) {
            me9 me9Var = (me9) view;
            ne9Var.S1 = me9Var;
            TLRPC.Chat chat = ne9Var.Q1;
            id6 id6Var = me9Var.e;
            try {
                int b = xo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder V2 = bm.V2(ki6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder Q2 = bm.Q2(ki6.M0(2131753307, "BoostingReassignBoostTextLink"), gyb.Rc, 2, new iy0(ne9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(V2, "%3$s");
                V2.replace(indexOf, indexOf + 4, (CharSequence) Q2);
                id6Var.setText(V2, TextView.BufferType.EDITABLE);
                id6Var.post(new mi7(me9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ne9 ne9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new fca(context, true, false, ne9Var.H0, true);
                    }
                } else {
                    view = new yl5(context, 22);
                }
            } else {
                int i2 = gyb.U6;
                view = new cma(context, gyb.v0(null, i2, false), 0);
                izb.h(i2, null, view);
            }
        } else {
            me9 me9Var = new me9(context);
            me9Var.a(ne9Var.O1, ne9Var.Q1);
            view = me9Var;
        }
        return g37.h(view, view, -1, -2);
    }
}
