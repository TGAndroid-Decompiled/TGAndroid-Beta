package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class pk7 extends LinearLayout {
    public static final int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final qk7 c;

    public pk7(qk7 qk7Var, Context context) {
        super(context);
        float f;
        this.c = qk7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(16.0f));
        for (int i = 0; i < 2; i++) {
            LinearLayout j = dg9.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = dg9.j(context, 1);
                LinearLayout j3 = dg9.j(context, 0);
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
                j.addView(j2, mgf.l(1.0f, -1, -2));
            }
            if (i == 0) {
                f = 16.0f;
            } else {
                f = 0.0f;
            }
            addView(j, mgf.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, f));
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = l8c.A6;
            qk7 qk7Var = this.c;
            textView.setTextColor(l8c.u0(i2, qk7Var.getResourceProvider()));
            this.b[i].setTextColor(l8c.u0(l8c.t6, qk7Var.getResourceProvider()));
        }
    }
}
