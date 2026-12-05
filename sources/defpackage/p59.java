package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p59 extends yd9 {
    public final j69 c;

    public p59(j69 j69Var) {
        this.c = j69Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        j69 j69Var = this.c;
        t59 t59Var = (t59) j69Var.n.get(j69Var.f(i));
        if (t59Var.b != null && i == t59Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        String str;
        int i2;
        j69 j69Var = this.c;
        t59 t59Var = (t59) j69Var.n.get(j69Var.f(i));
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            s59 s59Var = (s59) view;
            String str2 = t59Var.b;
            if (j69Var.x || t59Var.a != 2) {
                i4 = 0;
            }
            TextView textView = s59Var.b;
            TextView textView2 = s59Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(s59Var.c.y);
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
        ArrayList arrayList = t59Var.c;
        int i7 = i - t59Var.d;
        if (t59Var.b == null) {
            i4 = 0;
        }
        ((q59) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View q59Var;
        j69 j69Var = this.c;
        if (i == 0) {
            q59Var = new s59(j69Var, viewGroup.getContext());
            q59Var.setLayoutParams(new ge9(-1, pl.M(44.0f)));
        } else {
            q59Var = new q59(viewGroup.getContext(), j69Var.a);
            q59Var.setLayoutParams(new ge9(-1, -2));
        }
        return new ue9(q59Var);
    }
}
