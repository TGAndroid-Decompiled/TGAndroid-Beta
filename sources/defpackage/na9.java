package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class na9 extends kc9 {
    public final ra9 c;

    public na9(ra9 ra9Var) {
        this.c = ra9Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 3) {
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
    public final void t(od9 od9Var, int i) {
        String str;
        int i2 = od9Var.f;
        View view = od9Var.a;
        ra9 ra9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ra9Var.P1.get(i - 3);
            o8a o8aVar = (o8a) view;
            o8aVar.setBoost(tL_myBoost);
            o8aVar.c(ra9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            fj5 fj5Var = (fj5) view;
            fj5Var.setTextSize(15.0f);
            fj5Var.setPadding(0, 0, 0, ol.M(2.0f));
            fj5Var.setText(of6.M0(2131753280, null));
        } else if (i2 == 0) {
            qa9 qa9Var = (qa9) view;
            ra9Var.S1 = qa9Var;
            TLRPC.Chat chat = ra9Var.Q1;
            ma6 ma6Var = qa9Var.e;
            try {
                int b = lo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder T2 = ol.T2(of6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder O2 = ol.O2(of6.M0(2131753305, "BoostingReassignBoostTextLink"), wtb.Xc, 2, new xx0(ra9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                ma6Var.setText(T2, TextView.BufferType.EDITABLE);
                ma6Var.post(new mi7(qa9Var, indexOf, (byte) 14));
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ra9 ra9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new o8a(context, true, false, ra9Var.H0, true);
                    }
                } else {
                    view = new fj5(context, 22);
                }
            } else {
                int i2 = wtb.a7;
                view = new eia(context, wtb.w0(null, i2, false), 0);
                uub.h(i2, null, view);
            }
        } else {
            qa9 qa9Var = new qa9(context);
            qa9Var.a(ra9Var.O1, ra9Var.Q1);
            view = qa9Var;
        }
        return my6.h(view, view, -1, -2);
    }
}
