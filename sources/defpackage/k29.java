package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k29 extends xa9 {
    public final f39 c;

    public k29(f39 f39Var) {
        this.c = f39Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        f39 f39Var = this.c;
        o29 o29Var = (o29) f39Var.n.get(f39Var.f(i));
        if (o29Var.b != null && i == o29Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        String str;
        int i2;
        f39 f39Var = this.c;
        o29 o29Var = (o29) f39Var.n.get(f39Var.f(i));
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            n29 n29Var = (n29) view;
            String str2 = o29Var.b;
            if (f39Var.x || o29Var.a != 2) {
                i4 = 0;
            }
            TextView textView = n29Var.b;
            TextView textView2 = n29Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(n29Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = hl.M(15.0f);
            if (i4 != 0) {
                i5 = hl.M(6.0f) + hl.M(20.0f) + hl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = o29Var.c;
        int i7 = i - o29Var.d;
        if (o29Var.b == null) {
            i4 = 0;
        }
        ((l29) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View l29Var;
        f39 f39Var = this.c;
        if (i == 0) {
            l29Var = new n29(f39Var, viewGroup.getContext());
            l29Var.setLayoutParams(new gb9(-1, hl.M(44.0f)));
        } else {
            l29Var = new l29(viewGroup.getContext(), f39Var.a);
            l29Var.setLayoutParams(new gb9(-1, -2));
        }
        return new ub9(l29Var);
    }
}
