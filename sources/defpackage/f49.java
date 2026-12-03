package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f49 extends sc9 {
    public final a59 c;

    public f49(a59 a59Var) {
        this.c = a59Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        a59 a59Var = this.c;
        j49 j49Var = (j49) a59Var.n.get(a59Var.f(i));
        if (j49Var.b != null && i == j49Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String str;
        int i2;
        a59 a59Var = this.c;
        j49 j49Var = (j49) a59Var.n.get(a59Var.f(i));
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            i49 i49Var = (i49) view;
            String str2 = j49Var.b;
            if (a59Var.x || j49Var.a != 2) {
                i4 = 0;
            }
            TextView textView = i49Var.b;
            TextView textView2 = i49Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(i49Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = pl.M(15.0f);
            if (i4 != 0) {
                i5 = pl.M(6.0f) + pl.M(20.0f) + pl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = j49Var.c;
        int i7 = i - j49Var.d;
        if (j49Var.b == null) {
            i4 = 0;
        }
        ((g49) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View g49Var;
        a59 a59Var = this.c;
        if (i == 0) {
            g49Var = new i49(a59Var, viewGroup.getContext());
            g49Var.setLayoutParams(new bd9(-1, pl.M(44.0f)));
        } else {
            g49Var = new g49(viewGroup.getContext(), a59Var.a);
            g49Var.setLayoutParams(new bd9(-1, -2));
        }
        return new pd9(g49Var);
    }
}
