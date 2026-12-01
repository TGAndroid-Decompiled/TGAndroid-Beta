package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class t99 extends pb9 {
    public final x99 c;

    public t99(x99 x99Var) {
        this.c = x99Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 3) {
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
    public final void t(vc9 vc9Var, int i) {
        String str;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        x99 x99Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) x99Var.P1.get(i - 3);
            w7a w7aVar = (w7a) view;
            w7aVar.setBoost(tL_myBoost);
            w7aVar.c(x99Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            li5 li5Var = (li5) view;
            li5Var.setTextSize(15.0f);
            li5Var.setPadding(0, 0, 0, gl.M(2.0f));
            li5Var.setText(ue6.M0(2131753280, null));
        } else if (i2 == 0) {
            w99 w99Var = (w99) view;
            x99Var.S1 = w99Var;
            TLRPC.Chat chat = x99Var.Q1;
            t96 t96Var = w99Var.e;
            try {
                int b = zn0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder T2 = gl.T2(ue6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder O2 = gl.O2(ue6.M0(2131753305, "BoostingReassignBoostTextLink"), zsb.Xc, 2, new lx0(x99Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                t96Var.setText(T2, TextView.BufferType.EDITABLE);
                t96Var.post(new yh7(w99Var, indexOf, (byte) 13));
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        x99 x99Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new w7a(context, true, false, x99Var.H0, true);
                    }
                } else {
                    view = new li5(context, 22);
                }
            } else {
                int i2 = zsb.a7;
                view = new lha(context, zsb.w0(null, i2, false), 0);
                xtb.h(i2, null, view);
            }
        } else {
            w99 w99Var = new w99(context);
            w99Var.a(x99Var.O1, x99Var.Q1);
            view = w99Var;
        }
        return rw6.h(view, view, -1, -2);
    }
}
