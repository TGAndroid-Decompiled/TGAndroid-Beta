package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class bj4 extends vl5 {
    public final mj4 E;
    public final TextView r;
    public final aj4 s;
    public int w;
    public final fm x;
    public boolean y;

    public bj4(mj4 mj4Var, Context context) {
        super(context, cyb.F6, 22, 15, false, mj4.c0(mj4Var));
        int i;
        int i2;
        this.E = mj4Var;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        ezb.X(textView, cyb.t6, mj4Var.getResourceProvider());
        if (mj4Var.getUserConfig().p()) {
            i = 2131750574;
        } else {
            i = 2131750573;
        }
        textView.setText(hi6.M0(i, null));
        textView.setGravity(5);
        if (hi6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        float f = this.b;
        addView(textView, h3f.d(-1, -1.0f, i2 | 48, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        aj4 aj4Var = new aj4(this, getContext());
        this.s = aj4Var;
        this.x = new fm(aj4Var, 320L, f73.h, 0);
        aj4Var.setTextSize(bm.M(10.0f));
        aj4Var.setTypeface(bm.o());
        aj4Var.setGravity(5);
        aj4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = hi6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(aj4Var, h3f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        mj4 mj4Var = this.E;
        if (mj4Var.getUserConfig().p()) {
            i2 = 2131750574;
        } else {
            i2 = 2131750573;
        }
        String M0 = hi6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = cyb.l8;
            i3 = mj4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        aj4 aj4Var = this.s;
        if (!z2) {
            aj4Var.setEmojiColor(i3);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator animate = textView.animate();
            float f2 = 0.0f;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f).setDuration(320L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            ViewPropertyAnimator animate2 = aj4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(f73Var).start();
        }
    }

    public final void e(CharSequence charSequence, boolean z) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z2 = false;
        if (charSequence.length() > 12) {
            charSequence = charSequence.subSequence(0, 12);
        }
        aj4 aj4Var = this.s;
        CharSequence m = qy3.m(charSequence, aj4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !hi6.a0) {
            z2 = true;
        }
        aj4Var.c(m, z2, true);
    }
}
