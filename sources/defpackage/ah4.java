package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class ah4 extends mi5 {
    public final mh4 E;
    public final TextView r;
    public final zg4 s;
    public int w;
    public final kl x;
    public boolean y;

    public ah4(mh4 mh4Var, Context context) {
        super(context, ctb.L6, 22, 15, false, mh4.a0(mh4Var));
        int i;
        int i2;
        this.E = mh4Var;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        aub.X(textView, ctb.z6, mh4Var.getResourceProvider());
        if (mh4Var.getUserConfig().p()) {
            i = 2131750572;
        } else {
            i = 2131750571;
        }
        textView.setText(ve6.M0(i, null));
        textView.setGravity(5);
        if (ve6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        float f = this.b;
        addView(textView, uxe.d(-1, -1.0f, i2 | 48, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        zg4 zg4Var = new zg4(this, getContext());
        this.s = zg4Var;
        this.x = new kl(zg4Var, 320L, q53.h, 0);
        zg4Var.setTextSize(gl.M(10.0f));
        zg4Var.setTypeface(gl.o());
        zg4Var.setGravity(5);
        zg4Var.setPadding(gl.M(4.66f), 0, gl.M(4.66f), 0);
        int i3 = ve6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(zg4Var, uxe.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        mh4 mh4Var = this.E;
        if (mh4Var.getUserConfig().p()) {
            i2 = 2131750572;
        } else {
            i2 = 2131750571;
        }
        String M0 = ve6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = ctb.r8;
            i3 = mh4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        zg4 zg4Var = this.s;
        if (!z2) {
            zg4Var.setEmojiColor(i3);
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
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            ViewPropertyAnimator animate2 = zg4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(q53Var).start();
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
        zg4 zg4Var = this.s;
        CharSequence m = zw3.m(charSequence, zg4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ve6.a0) {
            z2 = true;
        }
        zg4Var.c(m, z2, true);
    }
}
