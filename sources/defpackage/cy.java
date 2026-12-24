package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cy extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final yg0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final f81 h;
    public ValueAnimator n;
    public boolean r;

    public cy(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(cn.M(32.0f), cn.M(24.0f), cn.M(32.0f), cn.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, mgf.e(-2, -2, 17));
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        linearLayout.addView(yg0Var, mgf.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(-1);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 15.0f);
        l.setTextColor(-1);
        l.setSingleLine(false);
        l.setMaxLines(3);
        TextView l2 = dg9.l(linearLayout, l, mgf.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = l2;
        l2.setTextSize(1, 12.0f);
        l2.setTextColor(-1);
        l2.setAlpha(0.4f);
        linearLayout.addView(l2, mgf.r(-2, -2, 3));
        f81 f81Var = new f81(null, context, true);
        this.h = f81Var;
        f81Var.setMinWidth(cn.M(140.0f));
        f81Var.i(xo6.M0(2131745901, null), false, true);
        linearLayout.addView(f81Var, mgf.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(xo6.M0(2131742265, null));
        dg9.r(null, null, 2131742267, new Object[]{str}, this.e);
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
            ofFloat.addUpdateListener(new f0(this, (byte) 9));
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
            x57.e0(hwc.w0).g2(this.c, "tg_placeholders_android", "🧐", "100_100");
        }
    }
}
