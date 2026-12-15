package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c89 extends lg9 {
    public final w89 c;

    public c89(w89 w89Var) {
        this.c = w89Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        w89 w89Var = this.c;
        g89 g89Var = (g89) w89Var.n.get(w89Var.f(i));
        if (g89Var.b != null && i == g89Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        String str;
        int i2;
        w89 w89Var = this.c;
        g89 g89Var = (g89) w89Var.n.get(w89Var.f(i));
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            f89 f89Var = (f89) view;
            String str2 = g89Var.b;
            if (w89Var.x || g89Var.a != 2) {
                i4 = 0;
            }
            TextView textView = f89Var.b;
            TextView textView2 = f89Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(f89Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = bm.M(15.0f);
            if (i4 != 0) {
                i5 = bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = g89Var.c;
        int i7 = i - g89Var.d;
        if (g89Var.b == null) {
            i4 = 0;
        }
        ((d89) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View d89Var;
        w89 w89Var = this.c;
        if (i == 0) {
            d89Var = new f89(w89Var, viewGroup.getContext());
            d89Var.setLayoutParams(new tg9(-1, bm.M(44.0f)));
        } else {
            d89Var = new d89(viewGroup.getContext(), w89Var.a);
            d89Var.setLayoutParams(new tg9(-1, -2));
        }
        return new hh9(d89Var);
    }
}
