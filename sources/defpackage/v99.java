package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class v99 extends sb9 {
    public final z99 c;

    public v99(z99 z99Var) {
        this.c = z99Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 3) {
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
    public final void t(yc9 yc9Var, int i) {
        String str;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        z99 z99Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) z99Var.P1.get(i - 3);
            z7a z7aVar = (z7a) view;
            z7aVar.setBoost(tL_myBoost);
            z7aVar.c(z99Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            mi5 mi5Var = (mi5) view;
            mi5Var.setTextSize(15.0f);
            mi5Var.setPadding(0, 0, 0, gl.M(2.0f));
            mi5Var.setText(ve6.M0(2131753280, null));
        } else if (i2 == 0) {
            y99 y99Var = (y99) view;
            z99Var.S1 = y99Var;
            TLRPC.Chat chat = z99Var.Q1;
            t96 t96Var = y99Var.e;
            try {
                int b = zn0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder T2 = gl.T2(ve6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder O2 = gl.O2(ve6.M0(2131753305, "BoostingReassignBoostTextLink"), ctb.Xc, 2, new lx0(z99Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                t96Var.setText(T2, TextView.BufferType.EDITABLE);
                t96Var.post(new zh7(y99Var, indexOf, (byte) 13));
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        z99 z99Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new z7a(context, true, false, z99Var.H0, true);
                    }
                } else {
                    view = new mi5(context, 22);
                }
            } else {
                int i2 = ctb.a7;
                view = new oha(context, ctb.w0(null, i2, false), 0);
                aub.h(i2, null, view);
            }
        } else {
            y99 y99Var = new y99(context);
            y99Var.a(z99Var.O1, z99Var.Q1);
            view = y99Var;
        }
        return sw6.h(view, view, -1, -2);
    }
}
