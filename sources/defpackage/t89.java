package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class t89 extends qa9 {
    public final x89 c;

    public t89(x89 x89Var) {
        this.c = x89Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 3) {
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
    public final void t(ub9 ub9Var, int i) {
        String str;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        x89 x89Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) x89Var.T1.get(i - 3);
            w6a w6aVar = (w6a) view;
            w6aVar.setBoost(tL_myBoost);
            w6aVar.c(x89Var.S1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            oh5 oh5Var = (oh5) view;
            oh5Var.setTextSize(15.0f);
            oh5Var.setPadding(0, 0, 0, hl.M(2.0f));
            oh5Var.setText(xd6.M0(2131753280, null));
        } else if (i2 == 0) {
            w89 w89Var = (w89) view;
            x89Var.W1 = w89Var;
            TLRPC.Chat chat = x89Var.U1;
            v86 v86Var = w89Var.e;
            try {
                int b = on0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder T2 = hl.T2(xd6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder O2 = hl.O2(xd6.M0(2131753305, "BoostingReassignBoostTextLink"), xrb.Xc, 2, new ax0(x89Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                v86Var.setText(T2, TextView.BufferType.EDITABLE);
                v86Var.post(new yg7(w89Var, indexOf, (byte) 13));
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        x89 x89Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new w6a(context, true, false, x89Var.J0, true);
                    }
                } else {
                    view = new oh5(context, 22);
                }
            } else {
                int i2 = xrb.a7;
                view = new kga(context, xrb.w0(null, i2, false), 0);
                vsb.h(i2, null, view);
            }
        } else {
            w89 w89Var = new w89(context);
            w89Var.a(x89Var.S1, x89Var.U1);
            view = w89Var;
        }
        return uv6.h(view, view, -1, -2);
    }
}
