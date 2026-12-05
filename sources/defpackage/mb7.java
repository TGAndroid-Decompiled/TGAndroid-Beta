package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mb7 extends LinearLayout {
    public static final int d = 0;
    public final TextView[] a;
    public final TextView[] b;
    public final nb7 c;

    public mb7(nb7 nb7Var, Context context) {
        super(context);
        float f;
        this.c = nb7Var;
        this.a = new TextView[4];
        this.b = new TextView[4];
        setOrientation(1);
        setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(16.0f));
        for (int i = 0; i < 2; i++) {
            LinearLayout i2 = io9.i(context, 0);
            for (int i3 = 0; i3 < 2; i3++) {
                LinearLayout i4 = io9.i(context, 1);
                LinearLayout i5 = io9.i(context, 0);
                int i6 = (i << 1) + i3;
                this.a[i6] = new TextView(context);
                this.b[i6] = new TextView(context);
                this.a[i6].setTypeface(pl.o());
                this.a[i6].setTextSize(1, 17.0f);
                this.b[i6].setTextSize(1, 13.0f);
                this.b[i6].setGravity(3);
                i5.addView(this.a[i6]);
                i4.addView(i5);
                i4.addView(this.b[i6]);
                i2.addView(i4, j0f.l(1.0f, -1, -2));
            }
            if (i == 0) {
                f = 16.0f;
            } else {
                f = 0.0f;
            }
            addView(i2, j0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, f));
        }
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            TextView textView = this.a[i];
            int i2 = lvb.G6;
            nb7 nb7Var = this.c;
            textView.setTextColor(lvb.v0(i2, nb7Var.getResourceProvider()));
            this.b[i].setTextColor(lvb.v0(lvb.z6, nb7Var.getResourceProvider()));
        }
    }
}
