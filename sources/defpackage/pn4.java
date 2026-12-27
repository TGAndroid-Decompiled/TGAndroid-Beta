package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class pn4 extends or5 {
    public final zn4 H;
    public final TextView r;
    public final on4 s;
    public int w;
    public final en x;
    public boolean y;

    public pn4(zn4 zn4Var, Context context) {
        super(context, ord.F6, 22, 15, false, zn4.j0(zn4Var));
        int i;
        int i2;
        this.H = zn4Var;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.t6, zn4Var.getResourceProvider());
        if (zn4Var.getUserConfig().p()) {
            i = 2131750538;
        } else {
            i = 2131750537;
        }
        textView.setText(qo6.M0(i, null));
        textView.setGravity(5);
        if (qo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        float f = this.b;
        addView(textView, tzg.d(-1, -1.0f, i2 | 48, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        on4 on4Var = new on4(this, getContext());
        this.s = on4Var;
        this.x = new en(on4Var, 320L, d93.h, 0);
        on4Var.setTextSize(an.M(10.0f));
        on4Var.setTypeface(an.o());
        on4Var.setGravity(5);
        on4Var.setPadding(an.M(4.66f), 0, an.M(4.66f), 0);
        int i3 = qo6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(on4Var, tzg.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        zn4 zn4Var = this.H;
        if (zn4Var.getUserConfig().p()) {
            i2 = 2131750538;
        } else {
            i2 = 2131750537;
        }
        String M0 = qo6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = ord.l8;
            i3 = zn4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        on4 on4Var = this.s;
        if (!z2) {
            on4Var.setEmojiColor(i3);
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
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).start();
            ViewPropertyAnimator animate2 = on4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(d93Var).start();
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
        on4 on4Var = this.s;
        CharSequence m = p24.m(charSequence, on4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !qo6.a0) {
            z2 = true;
        }
        on4Var.c(m, z2, true);
    }
}
