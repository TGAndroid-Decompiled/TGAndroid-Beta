package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class kd9 extends gf9 {
    public final od9 c;

    public kd9(od9 od9Var) {
        this.c = od9Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 3) {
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
    public final void t(ig9 ig9Var, int i) {
        String str;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        od9 od9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) od9Var.P1.get(i - 3);
            cba cbaVar = (cba) view;
            cbaVar.setBoost(tL_myBoost);
            cbaVar.c(od9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            zk5 zk5Var = (zk5) view;
            zk5Var.setTextSize(15.0f);
            zk5Var.setPadding(0, 0, 0, bm.M(2.0f));
            zk5Var.setText(kh6.M0(2131753281, null));
        } else if (i2 == 0) {
            nd9 nd9Var = (nd9) view;
            od9Var.S1 = nd9Var;
            TLRPC.Chat chat = od9Var.Q1;
            ic6 ic6Var = nd9Var.e;
            try {
                int b = wo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder V2 = bm.V2(kh6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder Q2 = bm.Q2(kh6.M0(2131753306, "BoostingReassignBoostTextLink"), nwb.Xc, 2, new iy0(od9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(V2, "%3$s");
                V2.replace(indexOf, indexOf + 4, (CharSequence) Q2);
                ic6Var.setText(V2, TextView.BufferType.EDITABLE);
                ic6Var.post(new xh7(nd9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        od9 od9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new cba(context, true, false, od9Var.H0, true);
                    }
                } else {
                    view = new zk5(context, 22);
                }
            } else {
                int i2 = nwb.a7;
                view = new ska(context, nwb.x0(null, i2, false), 0);
                lxb.h(i2, null, view);
            }
        } else {
            nd9 nd9Var = new nd9(context);
            nd9Var.a(od9Var.O1, od9Var.Q1);
            view = nd9Var;
        }
        return j07.h(view, view, -1, -2);
    }
}
