package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e49 extends rc9 {
    public final z49 c;

    public e49(z49 z49Var) {
        this.c = z49Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        z49 z49Var = this.c;
        i49 i49Var = (i49) z49Var.n.get(z49Var.f(i));
        if (i49Var.b != null && i == i49Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        String str;
        int i2;
        z49 z49Var = this.c;
        i49 i49Var = (i49) z49Var.n.get(z49Var.f(i));
        int i3 = od9Var.f;
        View view = od9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            h49 h49Var = (h49) view;
            String str2 = i49Var.b;
            if (z49Var.x || i49Var.a != 2) {
                i4 = 0;
            }
            TextView textView = h49Var.b;
            TextView textView2 = h49Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(h49Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = ol.M(15.0f);
            if (i4 != 0) {
                i5 = ol.M(6.0f) + ol.M(20.0f) + ol.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = i49Var.c;
        int i7 = i - i49Var.d;
        if (i49Var.b == null) {
            i4 = 0;
        }
        ((f49) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View f49Var;
        z49 z49Var = this.c;
        if (i == 0) {
            f49Var = new h49(z49Var, viewGroup.getContext());
            f49Var.setLayoutParams(new ad9(-1, ol.M(44.0f)));
        } else {
            f49Var = new f49(viewGroup.getContext(), z49Var.a);
            f49Var.setLayoutParams(new ad9(-1, -2));
        }
        return new od9(f49Var);
    }
}
