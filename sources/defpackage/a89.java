package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a89 extends jg9 {
    public final u89 c;

    public a89(u89 u89Var) {
        this.c = u89Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        u89 u89Var = this.c;
        e89 e89Var = (e89) u89Var.n.get(u89Var.f(i));
        if (e89Var.b != null && i == e89Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        String str;
        int i2;
        u89 u89Var = this.c;
        e89 e89Var = (e89) u89Var.n.get(u89Var.f(i));
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            d89 d89Var = (d89) view;
            String str2 = e89Var.b;
            if (u89Var.x || e89Var.a != 2) {
                i4 = 0;
            }
            TextView textView = d89Var.b;
            TextView textView2 = d89Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(d89Var.c.y);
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
        ArrayList arrayList = e89Var.c;
        int i7 = i - e89Var.d;
        if (e89Var.b == null) {
            i4 = 0;
        }
        ((b89) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View b89Var;
        u89 u89Var = this.c;
        if (i == 0) {
            b89Var = new d89(u89Var, viewGroup.getContext());
            b89Var.setLayoutParams(new rg9(-1, bm.M(44.0f)));
        } else {
            b89Var = new b89(viewGroup.getContext(), u89Var.a);
            b89Var.setLayoutParams(new rg9(-1, -2));
        }
        return new fh9(b89Var);
    }
}
