package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qg9 extends zo9 {
    public final kh9 c;

    public qg9(kh9 kh9Var) {
        this.c = kh9Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        kh9 kh9Var = this.c;
        ug9 ug9Var = (ug9) kh9Var.n.get(kh9Var.f(i));
        if (ug9Var.b != null && i == ug9Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String str;
        int i2;
        kh9 kh9Var = this.c;
        ug9 ug9Var = (ug9) kh9Var.n.get(kh9Var.f(i));
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            tg9 tg9Var = (tg9) view;
            String str2 = ug9Var.b;
            if (kh9Var.x || ug9Var.a != 2) {
                i4 = 0;
            }
            TextView textView = tg9Var.b;
            TextView textView2 = tg9Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(tg9Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = cn.M(15.0f);
            if (i4 != 0) {
                i5 = cn.M(6.0f) + cn.M(20.0f) + cn.M(12.0f) + ((int) Math.ceil(j19.e(textView, textView.getPaint())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = ug9Var.c;
        int i7 = i - ug9Var.d;
        if (ug9Var.b == null) {
            i4 = 0;
        }
        ((rg9) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View rg9Var;
        kh9 kh9Var = this.c;
        if (i == 0) {
            rg9Var = new tg9(kh9Var, viewGroup.getContext());
            rg9Var.setLayoutParams(new hp9(-1, cn.M(44.0f)));
        } else {
            rg9Var = new rg9(viewGroup.getContext(), kh9Var.a);
            rg9Var.setLayoutParams(new hp9(-1, -2));
        }
        return new vp9(rg9Var);
    }
}
