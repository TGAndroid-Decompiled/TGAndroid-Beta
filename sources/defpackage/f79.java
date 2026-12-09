package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f79 extends mf9 {
    public final y79 c;

    public f79(y79 y79Var) {
        this.c = y79Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        y79 y79Var = this.c;
        j79 j79Var = (j79) y79Var.n.get(y79Var.f(i));
        if (j79Var.b != null && i == j79Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        String str;
        int i2;
        y79 y79Var = this.c;
        j79 j79Var = (j79) y79Var.n.get(y79Var.f(i));
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            i79 i79Var = (i79) view;
            String str2 = j79Var.b;
            if (y79Var.x || j79Var.a != 2) {
                i4 = 0;
            }
            TextView textView = i79Var.b;
            TextView textView2 = i79Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(i79Var.c.y);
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
        ArrayList arrayList = j79Var.c;
        int i7 = i - j79Var.d;
        if (j79Var.b == null) {
            i4 = 0;
        }
        ((g79) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View g79Var;
        y79 y79Var = this.c;
        if (i == 0) {
            g79Var = new i79(y79Var, viewGroup.getContext());
            g79Var.setLayoutParams(new uf9(-1, bm.M(44.0f)));
        } else {
            g79Var = new g79(viewGroup.getContext(), y79Var.a);
            g79Var.setLayoutParams(new uf9(-1, -2));
        }
        return new ig9(g79Var);
    }
}
