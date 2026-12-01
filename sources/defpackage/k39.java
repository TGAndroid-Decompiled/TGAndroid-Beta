package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k39 extends yb9 {
    public final e49 c;

    public k39(e49 e49Var) {
        this.c = e49Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        e49 e49Var = this.c;
        o39 o39Var = (o39) e49Var.n.get(e49Var.f(i));
        if (o39Var.b != null && i == o39Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        String str;
        int i2;
        e49 e49Var = this.c;
        o39 o39Var = (o39) e49Var.n.get(e49Var.f(i));
        int i3 = vc9Var.f;
        View view = vc9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            n39 n39Var = (n39) view;
            String str2 = o39Var.b;
            if (e49Var.x || o39Var.a != 2) {
                i4 = 0;
            }
            TextView textView = n39Var.b;
            TextView textView2 = n39Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(n39Var.c.y);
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
        ArrayList arrayList = o39Var.c;
        int i7 = i - o39Var.d;
        if (o39Var.b == null) {
            i4 = 0;
        }
        ((l39) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View l39Var;
        e49 e49Var = this.c;
        if (i == 0) {
            l39Var = new n39(e49Var, viewGroup.getContext());
            l39Var.setLayoutParams(new hc9(-1, gl.M(44.0f)));
        } else {
            l39Var = new l39(viewGroup.getContext(), e49Var.a);
            l39Var.setLayoutParams(new hc9(-1, -2));
        }
        return new vc9(l39Var);
    }
}
