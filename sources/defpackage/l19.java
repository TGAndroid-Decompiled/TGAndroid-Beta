package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class l19 extends aa9 {
    public final g29 c;

    public l19(g29 g29Var) {
        this.c = g29Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        g29 g29Var = this.c;
        p19 p19Var = (p19) g29Var.n.get(g29Var.f(i));
        if (p19Var.b != null && i == p19Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        String str;
        int i2;
        g29 g29Var = this.c;
        p19 p19Var = (p19) g29Var.n.get(g29Var.f(i));
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            o19 o19Var = (o19) view;
            String str2 = p19Var.b;
            if (g29Var.x || p19Var.a != 2) {
                i4 = 0;
            }
            TextView textView = o19Var.b;
            TextView textView2 = o19Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(o19Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int L = hm.L(15.0f);
            if (i4 != 0) {
                i5 = hm.L(6.0f) + hm.L(20.0f) + hm.L(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = L + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = p19Var.c;
        int i7 = i - p19Var.d;
        if (p19Var.b == null) {
            i4 = 0;
        }
        ((m19) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View m19Var;
        g29 g29Var = this.c;
        if (i == 0) {
            m19Var = new o19(g29Var, viewGroup.getContext());
            m19Var.setLayoutParams(new ja9(-1, hm.L(44.0f)));
        } else {
            m19Var = new m19(viewGroup.getContext(), g29Var.a);
            m19Var.setLayoutParams(new ja9(-1, -2));
        }
        return new xa9(m19Var);
    }
}
