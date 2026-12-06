package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class sb7 extends LinearLayout {
    public static final int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final tb7 c;

    public sb7(tb7 tb7Var, Context context) {
        super(context);
        float f;
        this.c = tb7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(16.0f));
        for (int i = 0; i < 2; i++) {
            LinearLayout j = to9.j(context, 0);
            for (int i2 = 0; i2 < 2; i2++) {
                LinearLayout j2 = to9.j(context, 1);
                LinearLayout j3 = to9.j(context, 0);
                int i3 = (i << 1) + i2;
                this.a[i3] = new TextView(context);
                this.b[i3] = new TextView(context);
                this.a[i3].setTypeface(ul.o());
                this.a[i3].setTextSize(1, 17.0f);
                this.b[i3].setTextSize(1, 13.0f);
                this.b[i3].setGravity(3);
                j3.addView(this.a[i3]);
                j2.addView(j3);
                j2.addView(this.b[i3]);
                j.addView(j2, n0f.l(1.0f, -1, -2));
            }
            if (i == 0) {
                f = 16.0f;
            } else {
                f = 0.0f;
            }
            addView(j, n0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, f));
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = svb.G6;
            tb7 tb7Var = this.c;
            textView.setTextColor(svb.w0(i2, tb7Var.getResourceProvider()));
            this.b[i].setTextColor(svb.w0(svb.z6, tb7Var.getResourceProvider()));
        }
    }
}
