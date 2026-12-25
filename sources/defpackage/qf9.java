package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qf9 extends zn9 {
    public final lg9 c;

    public qf9(lg9 lg9Var) {
        this.c = lg9Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        lg9 lg9Var = this.c;
        uf9 uf9Var = (uf9) lg9Var.n.get(lg9Var.f(i));
        if (uf9Var.b != null && i == uf9Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        String str;
        int i2;
        lg9 lg9Var = this.c;
        uf9 uf9Var = (uf9) lg9Var.n.get(lg9Var.f(i));
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            tf9 tf9Var = (tf9) view;
            String str2 = uf9Var.b;
            if (lg9Var.x || uf9Var.a != 2) {
                i4 = 0;
            }
            TextView textView = tf9Var.b;
            TextView textView2 = tf9Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(tf9Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = cn.M(15.0f);
            if (i4 != 0) {
                i5 = cn.M(6.0f) + cn.M(20.0f) + cn.M(12.0f) + ((int) Math.ceil(k09.e(textView, textView.getPaint())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = uf9Var.c;
        int i7 = i - uf9Var.d;
        if (uf9Var.b == null) {
            i4 = 0;
        }
        ((rf9) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View rf9Var;
        lg9 lg9Var = this.c;
        if (i == 0) {
            rf9Var = new tf9(lg9Var, viewGroup.getContext());
            rf9Var.setLayoutParams(new ho9(-1, cn.M(44.0f)));
        } else {
            rf9Var = new rf9(viewGroup.getContext(), lg9Var.a);
            rf9Var.setLayoutParams(new ho9(-1, -2));
        }
        return new vo9(rf9Var);
    }
}
