package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bd9 extends xe9 {
    public final fd9 c;

    public bd9(fd9 fd9Var) {
        this.c = fd9Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 3) {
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
    public final void t(zf9 zf9Var, int i) {
        String str;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        fd9 fd9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) fd9Var.P1.get(i - 3);
            vaa vaaVar = (vaa) view;
            vaaVar.setBoost(tL_myBoost);
            vaaVar.c(fd9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            yk5 yk5Var = (yk5) view;
            yk5Var.setTextSize(15.0f);
            yk5Var.setPadding(0, 0, 0, am.M(2.0f));
            yk5Var.setText(jh6.M0(2131753282, null));
        } else if (i2 == 0) {
            ed9 ed9Var = (ed9) view;
            fd9Var.S1 = ed9Var;
            TLRPC.Chat chat = fd9Var.Q1;
            hc6 hc6Var = ed9Var.e;
            try {
                int b = xo0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder V2 = am.V2(jh6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder Q2 = am.Q2(jh6.M0(2131753307, "BoostingReassignBoostTextLink"), jwb.Xc, 2, new iy0(fd9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(V2, "%3$s");
                V2.replace(indexOf, indexOf + 4, (CharSequence) Q2);
                hc6Var.setText(V2, TextView.BufferType.EDITABLE);
                hc6Var.post(new jh7(ed9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        fd9 fd9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new vaa(context, true, false, fd9Var.H0, true);
                    }
                } else {
                    view = new yk5(context, 22);
                }
            } else {
                int i2 = jwb.a7;
                view = new mka(context, jwb.x0(null, i2, false), 0);
                hxb.h(i2, null, view);
            }
        } else {
            ed9 ed9Var = new ed9(context);
            ed9Var.a(fd9Var.O1, fd9Var.Q1);
            view = ed9Var;
        }
        return xz6.h(view, view, -1, -2);
    }
}
