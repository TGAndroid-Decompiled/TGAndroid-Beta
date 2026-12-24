package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class u6 implements View.OnClickListener {
    public final byte a;
    public final t7 b;

    public u6(t7 t7Var, byte b) {
        this.a = b;
        this.b = t7Var;
    }

    @Override
    public final void onClick(View view) {
        p7 p7Var;
        o8 o8Var;
        byte b = this.a;
        t7 t7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = t7Var.k0;
                if (t7Var.e.length() != 0) {
                    t7Var.e.setText("");
                } else if (t7Var.s()) {
                    t7Var.e.m();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (t7Var.L != null && ((nq4) arrayList.get(i)).h) {
                            t7Var.L.j((nq4) arrayList.get(i));
                        }
                    }
                    t7Var.n();
                } else {
                    TextView textView = t7Var.h;
                    if (textView != null && textView.getVisibility() == 0 && ((p7Var = t7Var.L) == null || p7Var.a())) {
                        t7Var.h.setVisibility(8);
                        p7 p7Var2 = t7Var.L;
                        if (p7Var2 != null) {
                            p7Var2.f();
                        }
                    }
                }
                t7Var.e.requestFocus();
                cn.I3(t7Var.e);
                return;
            case 1:
                if (t7Var.y()) {
                    if (!t7Var.a0) {
                        t7Var.a0 = true;
                        t7Var.r();
                    } else {
                        return;
                    }
                }
                s6 s6Var = t7Var.c;
                if (s6Var != null) {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
                o7 o7Var = t7Var.T;
                if (o7Var != null) {
                    o7Var.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 2:
                if (t7Var.y()) {
                    if (!t7Var.a0) {
                        t7Var.a0 = true;
                        if (!t7Var.V && (o8Var = t7Var.d) != null) {
                            o8Var.setAnimationStyle(2131755191);
                        }
                        t7Var.r();
                    } else {
                        return;
                    }
                }
                s6 s6Var2 = t7Var.c;
                if (s6Var2 != null) {
                    s6Var2.n(((Integer) view.getTag()).intValue());
                    return;
                }
                o7 o7Var2 = t7Var.T;
                if (o7Var2 != null) {
                    o7Var2.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            default:
                s6 s6Var3 = t7Var.c;
                if (s6Var3 != null) {
                    s6Var3.n(((Integer) view.getTag()).intValue());
                    return;
                }
                o7 o7Var3 = t7Var.T;
                if (o7Var3 != null) {
                    o7Var3.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
        }
    }
}
