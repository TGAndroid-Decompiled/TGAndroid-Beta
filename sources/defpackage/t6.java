package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class t6 implements View.OnClickListener {
    public final byte a;
    public final r7 b;

    public t6(r7 r7Var, byte b) {
        this.a = b;
        this.b = r7Var;
    }

    @Override
    public final void onClick(View view) {
        n7 n7Var;
        m8 m8Var;
        byte b = this.a;
        r7 r7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = r7Var.k0;
                if (r7Var.e.length() != 0) {
                    r7Var.e.setText("");
                } else if (r7Var.s()) {
                    r7Var.e.m();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (r7Var.L != null && ((km4) arrayList.get(i)).h) {
                            r7Var.L.j((km4) arrayList.get(i));
                        }
                    }
                    r7Var.n();
                } else {
                    TextView textView = r7Var.h;
                    if (textView != null && textView.getVisibility() == 0 && ((n7Var = r7Var.L) == null || n7Var.a())) {
                        r7Var.h.setVisibility(8);
                        n7 n7Var2 = r7Var.L;
                        if (n7Var2 != null) {
                            n7Var2.f();
                        }
                    }
                }
                r7Var.e.requestFocus();
                nm.J3(r7Var.e);
                return;
            case 1:
                if (r7Var.y()) {
                    if (!r7Var.a0) {
                        r7Var.a0 = true;
                        r7Var.r();
                    } else {
                        return;
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
                m7 m7Var = r7Var.T;
                if (m7Var != null) {
                    m7Var.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 2:
                if (r7Var.y()) {
                    if (!r7Var.a0) {
                        r7Var.a0 = true;
                        if (!r7Var.V && (m8Var = r7Var.d) != null) {
                            m8Var.setAnimationStyle(2131755191);
                        }
                        r7Var.r();
                    } else {
                        return;
                    }
                }
                r6 r6Var2 = r7Var.c;
                if (r6Var2 != null) {
                    r6Var2.n(((Integer) view.getTag()).intValue());
                    return;
                }
                m7 m7Var2 = r7Var.T;
                if (m7Var2 != null) {
                    m7Var2.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            default:
                r6 r6Var3 = r7Var.c;
                if (r6Var3 != null) {
                    r6Var3.n(((Integer) view.getTag()).intValue());
                    return;
                }
                m7 m7Var3 = r7Var.T;
                if (m7Var3 != null) {
                    m7Var3.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
        }
    }
}
