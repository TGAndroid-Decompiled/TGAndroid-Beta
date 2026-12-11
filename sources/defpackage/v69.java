package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v69 extends df9 {
    public final o79 c;

    public v69(o79 o79Var) {
        this.c = o79Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        o79 o79Var = this.c;
        z69 z69Var = (z69) o79Var.n.get(o79Var.f(i));
        if (z69Var.b != null && i == z69Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        String str;
        int i2;
        o79 o79Var = this.c;
        z69 z69Var = (z69) o79Var.n.get(o79Var.f(i));
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            y69 y69Var = (y69) view;
            String str2 = z69Var.b;
            if (o79Var.x || z69Var.a != 2) {
                i4 = 0;
            }
            TextView textView = y69Var.b;
            TextView textView2 = y69Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(y69Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = am.M(15.0f);
            if (i4 != 0) {
                i5 = am.M(6.0f) + am.M(20.0f) + am.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = z69Var.c;
        int i7 = i - z69Var.d;
        if (z69Var.b == null) {
            i4 = 0;
        }
        ((w69) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View w69Var;
        o79 o79Var = this.c;
        if (i == 0) {
            w69Var = new y69(o79Var, viewGroup.getContext());
            w69Var.setLayoutParams(new lf9(-1, am.M(44.0f)));
        } else {
            w69Var = new w69(viewGroup.getContext(), o79Var.a);
            w69Var.setLayoutParams(new lf9(-1, -2));
        }
        return new zf9(w69Var);
    }
}
