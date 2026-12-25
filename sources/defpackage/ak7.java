package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ak7 extends LinearLayout {
    public static final int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final bk7 c;

    public ak7(bk7 bk7Var, Context context) {
        super(context);
        float f;
        this.c = bk7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(16.0f));
        for (int i = 0; i < 2; i++) {
            LinearLayout j = hd9.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = hd9.j(context, 1);
                LinearLayout j3 = hd9.j(context, 0);
                int i3 = (i << 1) + i2;
                this.a[i3] = new TextView(context);
                this.b[i3] = new TextView(context);
                this.a[i3].setTypeface(cn.o());
                this.a[i3].setTextSize(1, 17.0f);
                this.b[i3].setTextSize(1, 13.0f);
                this.b[i3].setGravity(3);
                j3.addView(this.a[i3]);
                j2.addView(j3);
                j2.addView(this.b[i3]);
                j.addView(j2, eff.l(1.0f, -1, -2));
            }
            if (i == 0) {
                f = 16.0f;
            } else {
                f = 0.0f;
            }
            addView(j, eff.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, f));
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = d7c.A6;
            bk7 bk7Var = this.c;
            textView.setTextColor(d7c.u0(i2, bk7Var.getResourceProvider()));
            this.b[i].setTextColor(d7c.u0(d7c.t6, bk7Var.getResourceProvider()));
        }
    }
}
