package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f99 extends gh9 {
    public final z99 c;

    public f99(z99 z99Var) {
        this.c = z99Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        z99 z99Var = this.c;
        j99 j99Var = (j99) z99Var.n.get(z99Var.f(i));
        if (j99Var.b != null && i == j99Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        String str;
        int i2;
        z99 z99Var = this.c;
        j99 j99Var = (j99) z99Var.n.get(z99Var.f(i));
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            i99 i99Var = (i99) view;
            String str2 = j99Var.b;
            if (z99Var.x || j99Var.a != 2) {
                i4 = 0;
            }
            TextView textView = i99Var.b;
            TextView textView2 = i99Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(i99Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = nm.M(15.0f);
            if (i4 != 0) {
                i5 = nm.M(6.0f) + nm.M(20.0f) + nm.M(12.0f) + ((int) Math.ceil(nu8.e(textView, textView.getPaint())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = j99Var.c;
        int i7 = i - j99Var.d;
        if (j99Var.b == null) {
            i4 = 0;
        }
        ((g99) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View g99Var;
        z99 z99Var = this.c;
        if (i == 0) {
            g99Var = new i99(z99Var, viewGroup.getContext());
            g99Var.setLayoutParams(new oh9(-1, nm.M(44.0f)));
        } else {
            g99Var = new g99(viewGroup.getContext(), z99Var.a);
            g99Var.setLayoutParams(new oh9(-1, -2));
        }
        return new ci9(g99Var);
    }
}
