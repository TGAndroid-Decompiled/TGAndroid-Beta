package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class u79 extends t99 {
    public final y79 c;

    public u79(y79 y79Var) {
        this.c = y79Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.T1.size() + 3;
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
    public final void t(xa9 xa9Var, int i) {
        String str;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        y79 y79Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) y79Var.T1.get(i - 3);
            w5a w5aVar = (w5a) view;
            w5aVar.setBoost(tL_myBoost);
            w5aVar.c(y79Var.S1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            fh5 fh5Var = (fh5) view;
            fh5Var.setTextSize(15.0f);
            fh5Var.setPadding(0, 0, 0, hm.L(2.0f));
            fh5Var.setText(nd6.M0(2131753256, null));
        } else if (i2 == 0) {
            x79 x79Var = (x79) view;
            y79Var.W1 = x79Var;
            TLRPC.Chat chat = y79Var.U1;
            n86 n86Var = x79Var.e;
            try {
                int b = oo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder S2 = hm.S2(nd6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder N2 = hm.N2(nd6.M0(2131753281, "BoostingReassignBoostTextLink"), brb.Xc, 2, new zx0(y79Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(S2, "%3$s");
                S2.replace(indexOf, indexOf + 4, (CharSequence) N2);
                n86Var.setText(S2, TextView.BufferType.EDITABLE);
                n86Var.post(new rg7(x79Var, indexOf, (byte) 13));
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        y79 y79Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new w5a(context, true, false, y79Var.J0, true);
                    }
                } else {
                    view = new fh5(context, 22);
                }
            } else {
                int i2 = brb.a7;
                view = new kfa(context, brb.w0(null, i2, false), 0);
                asb.h(i2, null, view);
            }
        } else {
            x79 x79Var = new x79(context);
            x79Var.a(y79Var.S1, y79Var.U1);
            view = x79Var;
        }
        return ow6.h(view, view, -1, -2);
    }
}
