package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class n79 extends k99 {
    public final r79 c;

    public n79(r79 r79Var) {
        this.c = r79Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 3) {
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
    public final void t(na9 na9Var, int i) {
        String str;
        int i2 = na9Var.f;
        View view = na9Var.a;
        r79 r79Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) r79Var.T1.get(i - 3);
            p5a p5aVar = (p5a) view;
            p5aVar.setBoost(tL_myBoost);
            p5aVar.c(r79Var.S1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            kg5 kg5Var = (kg5) view;
            kg5Var.setTextSize(15.0f);
            kg5Var.setPadding(0, 0, 0, gl.M(2.0f));
            kg5Var.setText(sc6.M0(2131753280, null));
        } else if (i2 == 0) {
            q79 q79Var = (q79) view;
            r79Var.W1 = q79Var;
            TLRPC.Chat chat = r79Var.U1;
            s76 s76Var = q79Var.e;
            try {
                int b = on0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder T2 = gl.T2(sc6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder O2 = gl.O2(sc6.M0(2131753305, "BoostingReassignBoostTextLink"), pqb.Xc, 2, new ax0(r79Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                s76Var.setText(T2, TextView.BufferType.EDITABLE);
                s76Var.post(new vf7(q79Var, indexOf, (byte) 14));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        r79 r79Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new p5a(context, true, false, r79Var.J0, true);
                    }
                } else {
                    view = new kg5(context, 22);
                }
            } else {
                int i2 = pqb.a7;
                view = new efa(context, pqb.w0(null, i2, false), 0);
                nrb.h(i2, null, view);
            }
        } else {
            q79 q79Var = new q79(context);
            q79Var.a(r79Var.S1, r79Var.U1);
            view = q79Var;
        }
        return uv6.h(view, view, -1, -2);
    }
}
