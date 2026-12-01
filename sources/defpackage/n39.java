package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class n39 extends bc9 {
    public final h49 c;

    public n39(h49 h49Var) {
        this.c = h49Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        h49 h49Var = this.c;
        r39 r39Var = (r39) h49Var.n.get(h49Var.f(i));
        if (r39Var.b != null && i == r39Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        String str;
        int i2;
        h49 h49Var = this.c;
        r39 r39Var = (r39) h49Var.n.get(h49Var.f(i));
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            q39 q39Var = (q39) view;
            String str2 = r39Var.b;
            if (h49Var.x || r39Var.a != 2) {
                i4 = 0;
            }
            TextView textView = q39Var.b;
            TextView textView2 = q39Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(q39Var.c.y);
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
        ArrayList arrayList = r39Var.c;
        int i7 = i - r39Var.d;
        if (r39Var.b == null) {
            i4 = 0;
        }
        ((o39) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View o39Var;
        h49 h49Var = this.c;
        if (i == 0) {
            o39Var = new q39(h49Var, viewGroup.getContext());
            o39Var.setLayoutParams(new kc9(-1, gl.M(44.0f)));
        } else {
            o39Var = new o39(viewGroup.getContext(), h49Var.a);
            o39Var.setLayoutParams(new kc9(-1, -2));
        }
        return new yc9(o39Var);
    }
}
