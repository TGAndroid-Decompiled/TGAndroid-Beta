package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lg9 extends to9 {
    public final fh9 c;

    public lg9(fh9 fh9Var) {
        this.c = fh9Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        fh9 fh9Var = this.c;
        pg9 pg9Var = (pg9) fh9Var.n.get(fh9Var.f(i));
        if (pg9Var.b != null && i == pg9Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        String str;
        int i2;
        fh9 fh9Var = this.c;
        pg9 pg9Var = (pg9) fh9Var.n.get(fh9Var.f(i));
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            og9 og9Var = (og9) view;
            String str2 = pg9Var.b;
            if (fh9Var.x || pg9Var.a != 2) {
                i4 = 0;
            }
            TextView textView = og9Var.b;
            TextView textView2 = og9Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(og9Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = an.M(15.0f);
            if (i4 != 0) {
                i5 = an.M(6.0f) + an.M(20.0f) + an.M(12.0f) + ((int) Math.ceil(g19.e(textView, textView.getPaint())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = pg9Var.c;
        int i7 = i - pg9Var.d;
        if (pg9Var.b == null) {
            i4 = 0;
        }
        ((mg9) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View mg9Var;
        fh9 fh9Var = this.c;
        if (i == 0) {
            mg9Var = new og9(fh9Var, viewGroup.getContext());
            mg9Var.setLayoutParams(new bp9(-1, an.M(44.0f)));
        } else {
            mg9Var = new mg9(viewGroup.getContext(), fh9Var.a);
            mg9Var.setLayoutParams(new bp9(-1, -2));
        }
        return new pp9(mg9Var);
    }
}
