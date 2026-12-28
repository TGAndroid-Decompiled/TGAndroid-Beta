package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class l79 extends of9 {
    public final g89 c;

    public l79(g89 g89Var) {
        this.c = g89Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        g89 g89Var = this.c;
        p79 p79Var = (p79) g89Var.n.get(g89Var.f(i));
        if (p79Var.b != null && i == p79Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        String str;
        int i2;
        g89 g89Var = this.c;
        p79 p79Var = (p79) g89Var.n.get(g89Var.f(i));
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            o79 o79Var = (o79) view;
            String str2 = p79Var.b;
            if (g89Var.x || p79Var.a != 2) {
                i4 = 0;
            }
            TextView textView = o79Var.b;
            TextView textView2 = o79Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(o79Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = nm.M(15.0f);
            if (i4 != 0) {
                i5 = nm.M(6.0f) + nm.M(20.0f) + nm.M(12.0f) + ((int) Math.ceil(vs8.e(textView, textView.getPaint())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = p79Var.c;
        int i7 = i - p79Var.d;
        if (p79Var.b == null) {
            i4 = 0;
        }
        ((m79) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View m79Var;
        g89 g89Var = this.c;
        if (i == 0) {
            m79Var = new o79(g89Var, viewGroup.getContext());
            m79Var.setLayoutParams(new wf9(-1, nm.M(44.0f)));
        } else {
            m79Var = new m79(viewGroup.getContext(), g89Var.a);
            m79Var.setLayoutParams(new wf9(-1, -2));
        }
        return new kg9(m79Var);
    }
}
