package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class eg9 extends ai9 {
    public final ig9 c;

    public eg9(ig9 ig9Var) {
        this.c = ig9Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 3) {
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
    public final void t(cj9 cj9Var, int i) {
        String str;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        ig9 ig9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ig9Var.P1.get(i - 3);
            aea aeaVar = (aea) view;
            aeaVar.setBoost(tL_myBoost);
            aeaVar.c(ig9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            jm5 jm5Var = (jm5) view;
            jm5Var.setTextSize(15.0f);
            jm5Var.setPadding(0, 0, 0, bm.M(2.0f));
            jm5Var.setText(wi6.M0(2131753282, null));
        } else if (i2 == 0) {
            hg9 hg9Var = (hg9) view;
            ig9Var.S1 = hg9Var;
            TLRPC.Chat chat = ig9Var.Q1;
            ud6 ud6Var = hg9Var.e;
            try {
                int b = vo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder W2 = bm.W2(wi6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder R2 = bm.R2(wi6.M0(2131753307, "BoostingReassignBoostTextLink"), p0c.Rc, 2, new ey0(ig9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(W2, "%3$s");
                W2.replace(indexOf, indexOf + 4, (CharSequence) R2);
                ud6Var.setText(W2, TextView.BufferType.EDITABLE);
                ud6Var.post(new cm7(hg9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ig9 ig9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new aea(context, true, false, ig9Var.H0, true);
                    }
                } else {
                    view = new jm5(context, 22);
                }
            } else {
                int i2 = p0c.U6;
                view = new aoa(context, p0c.v0(null, i2, false), 0);
                r1c.h(i2, null, view);
            }
        } else {
            hg9 hg9Var = new hg9(context);
            hg9Var.a(ig9Var.O1, ig9Var.Q1);
            view = hg9Var;
        }
        return j47.h(view, view, -1, -2);
    }
}
