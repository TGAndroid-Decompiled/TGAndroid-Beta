package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ge9 extends cg9 {
    public final ke9 c;

    public ge9(ke9 ke9Var) {
        this.c = ke9Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 3) {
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
    public final void t(eh9 eh9Var, int i) {
        String str;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        ke9 ke9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ke9Var.P1.get(i - 3);
            cca ccaVar = (cca) view;
            ccaVar.setBoost(tL_myBoost);
            ccaVar.c(ke9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            vl5 vl5Var = (vl5) view;
            vl5Var.setTextSize(15.0f);
            vl5Var.setPadding(0, 0, 0, bm.M(2.0f));
            vl5Var.setText(hi6.M0(2131753282, null));
        } else if (i2 == 0) {
            je9 je9Var = (je9) view;
            ke9Var.S1 = je9Var;
            TLRPC.Chat chat = ke9Var.Q1;
            fd6 fd6Var = je9Var.e;
            try {
                int b = xo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder V2 = bm.V2(hi6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder Q2 = bm.Q2(hi6.M0(2131753307, "BoostingReassignBoostTextLink"), cyb.Rc, 2, new iy0(ke9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(V2, "%3$s");
                V2.replace(indexOf, indexOf + 4, (CharSequence) Q2);
                fd6Var.setText(V2, TextView.BufferType.EDITABLE);
                fd6Var.post(new ji7(je9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ke9 ke9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new cca(context, true, false, ke9Var.H0, true);
                    }
                } else {
                    view = new vl5(context, 22);
                }
            } else {
                int i2 = cyb.U6;
                view = new zla(context, cyb.v0(null, i2, false), 0);
                ezb.h(i2, null, view);
            }
        } else {
            je9 je9Var = new je9(context);
            je9Var.a(ke9Var.O1, ke9Var.Q1);
            view = je9Var;
        }
        return d37.h(view, view, -1, -2);
    }
}
