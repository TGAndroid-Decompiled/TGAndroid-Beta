package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class el9 extends an9 {
    public final il9 c;

    public el9(il9 il9Var) {
        this.c = il9Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.S1.size() + 3;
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
    public final void t(co9 co9Var, int i) {
        String str;
        int i2 = co9Var.f;
        View view = co9Var.a;
        il9 il9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) il9Var.S1.get(i - 3);
            yja yjaVar = (yja) view;
            yjaVar.setBoost(tL_myBoost);
            yjaVar.c(il9Var.R1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            qq5 qq5Var = (qq5) view;
            qq5Var.setTextSize(15.0f);
            qq5Var.setPadding(0, 0, 0, cm.M(2.0f));
            qq5Var.setText(on6.M0(2131753282, null));
        } else if (i2 == 0) {
            hl9 hl9Var = (hl9) view;
            il9Var.V1 = hl9Var;
            TLRPC.Chat chat = il9Var.T1;
            mi6 mi6Var = hl9Var.e;
            try {
                int b = np0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder V2 = cm.V2(on6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder Q2 = cm.Q2(on6.M0(2131753307, "BoostingReassignBoostTextLink"), j6c.Rc, 2, new wy0(il9Var, (byte) 5), null);
                int indexOf = TextUtils.indexOf(V2, "%3$s");
                V2.replace(indexOf, indexOf + 4, (CharSequence) Q2);
                mi6Var.setText(V2, TextView.BufferType.EDITABLE);
                mi6Var.post(new do7(hl9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        il9 il9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new yja(context, true, false, il9Var.K0, true);
                    }
                } else {
                    view = new qq5(context, 22);
                }
            } else {
                int i2 = j6c.U6;
                view = new aua(context, j6c.v0(null, i2, false), 0);
                m7c.h(i2, null, view);
            }
        } else {
            hl9 hl9Var = new hl9(context);
            hl9Var.a(il9Var.R1, il9Var.T1);
            view = hl9Var;
        }
        return ny6.g(view, view, -1, -2);
    }
}
