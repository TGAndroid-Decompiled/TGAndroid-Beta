package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class he9 extends dg9 {
    public final le9 c;

    public he9(le9 le9Var) {
        this.c = le9Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 3) {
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
    public final void t(fh9 fh9Var, int i) {
        String str;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        le9 le9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) le9Var.P1.get(i - 3);
            dca dcaVar = (dca) view;
            dcaVar.setBoost(tL_myBoost);
            dcaVar.c(le9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            wl5 wl5Var = (wl5) view;
            wl5Var.setTextSize(15.0f);
            wl5Var.setPadding(0, 0, 0, bm.M(2.0f));
            wl5Var.setText(ii6.M0(2131753282, null));
        } else if (i2 == 0) {
            ke9 ke9Var = (ke9) view;
            le9Var.S1 = ke9Var;
            TLRPC.Chat chat = le9Var.Q1;
            gd6 gd6Var = ke9Var.e;
            try {
                int b = xo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder V2 = bm.V2(ii6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder Q2 = bm.Q2(ii6.M0(2131753307, "BoostingReassignBoostTextLink"), eyb.Rc, 2, new iy0(le9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(V2, "%3$s");
                V2.replace(indexOf, indexOf + 4, (CharSequence) Q2);
                gd6Var.setText(V2, TextView.BufferType.EDITABLE);
                gd6Var.post(new ki7(ke9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        le9 le9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new dca(context, true, false, le9Var.H0, true);
                    }
                } else {
                    view = new wl5(context, 22);
                }
            } else {
                int i2 = eyb.U6;
                view = new ama(context, eyb.v0(null, i2, false), 0);
                gzb.h(i2, null, view);
            }
        } else {
            ke9 ke9Var = new ke9(context);
            ke9Var.a(le9Var.O1, le9Var.Q1);
            view = ke9Var;
        }
        return e37.h(view, view, -1, -2);
    }
}
