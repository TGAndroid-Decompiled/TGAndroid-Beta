package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d19 extends r99 {
    public final x19 c;

    public d19(x19 x19Var) {
        this.c = x19Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        x19 x19Var = this.c;
        h19 h19Var = (h19) x19Var.n.get(x19Var.f(i));
        if (h19Var.b != null && i == h19Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        String str;
        int i2;
        x19 x19Var = this.c;
        h19 h19Var = (h19) x19Var.n.get(x19Var.f(i));
        int i3 = na9Var.f;
        View view = na9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            g19 g19Var = (g19) view;
            String str2 = h19Var.b;
            if (x19Var.x || h19Var.a != 2) {
                i4 = 0;
            }
            TextView textView = g19Var.b;
            TextView textView2 = g19Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(g19Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = gl.M(15.0f);
            if (i4 != 0) {
                i5 = gl.M(6.0f) + gl.M(20.0f) + gl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = h19Var.c;
        int i7 = i - h19Var.d;
        if (h19Var.b == null) {
            i4 = 0;
        }
        ((e19) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View e19Var;
        x19 x19Var = this.c;
        if (i == 0) {
            e19Var = new g19(x19Var, viewGroup.getContext());
            e19Var.setLayoutParams(new z99(-1, gl.M(44.0f)));
        } else {
            e19Var = new e19(viewGroup.getContext(), x19Var.a);
            e19Var.setLayoutParams(new z99(-1, -2));
        }
        return new na9(e19Var);
    }
}
