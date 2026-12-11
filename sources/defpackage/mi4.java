package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class mi4 extends yk5 {
    public final yi4 E;
    public final TextView r;
    public final li4 s;
    public int w;
    public final em x;
    public boolean y;

    public mi4(yi4 yi4Var, Context context) {
        super(context, jwb.L6, 22, 15, false, yi4.c0(yi4Var));
        int i;
        int i2;
        this.E = yi4Var;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, jwb.z6, yi4Var.getResourceProvider());
        if (yi4Var.getUserConfig().p()) {
            i = 2131750574;
        } else {
            i = 2131750573;
        }
        textView.setText(jh6.M0(i, null));
        textView.setGravity(5);
        if (jh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        float f = this.b;
        addView(textView, b1f.d(-1, -1.0f, i2 | 48, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        li4 li4Var = new li4(this, getContext());
        this.s = li4Var;
        this.x = new em(li4Var, 320L, r63.h, 0);
        li4Var.setTextSize(am.M(10.0f));
        li4Var.setTypeface(am.o());
        li4Var.setGravity(5);
        li4Var.setPadding(am.M(4.66f), 0, am.M(4.66f), 0);
        int i3 = jh6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(li4Var, b1f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        yi4 yi4Var = this.E;
        if (yi4Var.getUserConfig().p()) {
            i2 = 2131750574;
        } else {
            i2 = 2131750573;
        }
        String M0 = jh6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = jwb.r8;
            i3 = yi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        li4 li4Var = this.s;
        if (!z2) {
            li4Var.setEmojiColor(i3);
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
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).start();
            ViewPropertyAnimator animate2 = li4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(r63Var).start();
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
        li4 li4Var = this.s;
        CharSequence m = ay3.m(charSequence, li4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !jh6.a0) {
            z2 = true;
        }
        li4Var.c(m, z2, true);
    }
}
