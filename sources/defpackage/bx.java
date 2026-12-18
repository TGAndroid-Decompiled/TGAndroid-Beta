package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bx extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final xf0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final f71 h;
    public ValueAnimator n;
    public boolean r;

    public bx(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(cm.M(32.0f), cm.M(24.0f), cm.M(32.0f), cm.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, zdf.e(-2, -2, 17));
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        linearLayout.addView(xf0Var, zdf.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(cm.o());
        textView.setTextColor(-1);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 15.0f);
        m.setTextColor(-1);
        m.setSingleLine(false);
        m.setMaxLines(3);
        TextView m2 = wz8.m(linearLayout, m, zdf.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = m2;
        m2.setTextSize(1, 12.0f);
        m2.setTextColor(-1);
        m2.setAlpha(0.4f);
        linearLayout.addView(m2, zdf.r(-2, -2, 3));
        f71 f71Var = new f71(null, context, true);
        this.h = f71Var;
        f71Var.setMinWidth(cm.M(140.0f));
        f71Var.i(on6.M0(2131745946, null), false, true);
        linearLayout.addView(f71Var, zdf.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(on6.M0(2131742341, null));
        le9.r(null, null, 2131742343, new Object[]{str}, this.e);
        this.f.setText(str2);
    }

    public final void b(boolean z, boolean z2) {
        int i;
        int i2;
        if (this.r == z) {
            return;
        }
        this.r = z;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            float f = 1.0f;
            float f2 = 0.0f;
            if (!z) {
                f2 = 1.0f;
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new f0(this, (byte) 8));
            this.n.start();
            return;
        }
        int i3 = -1;
        if (!z) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d.setTextColor(i);
        if (!z) {
            i2 = -16777216;
        } else {
            i2 = -1;
        }
        this.e.setTextColor(i2);
        if (!z) {
            i3 = -16777216;
        }
        this.f.setTextColor(i3);
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0 && !this.b) {
            this.b = true;
            l47.d0(ztc.w0).f2(this.c, "tg_placeholders_android", "🧐", "100_100");
        }
    }
}
