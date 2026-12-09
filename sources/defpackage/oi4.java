package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class oi4 extends zk5 {
    public final zi4 E;
    public final TextView r;
    public final ni4 s;
    public int w;
    public final fm x;
    public boolean y;

    public oi4(zi4 zi4Var, Context context) {
        super(context, nwb.L6, 22, 15, false, zi4.b0(zi4Var));
        int i;
        int i2;
        this.E = zi4Var;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        lxb.X(textView, nwb.z6, zi4Var.getResourceProvider());
        if (zi4Var.getUserConfig().p()) {
            i = 2131750573;
        } else {
            i = 2131750572;
        }
        textView.setText(kh6.M0(i, null));
        textView.setGravity(5);
        if (kh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        float f = this.b;
        addView(textView, k1f.d(-1, -1.0f, i2 | 48, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        ni4 ni4Var = new ni4(this, getContext());
        this.s = ni4Var;
        this.x = new fm(ni4Var, 320L, t63.h, 0);
        ni4Var.setTextSize(bm.M(10.0f));
        ni4Var.setTypeface(bm.o());
        ni4Var.setGravity(5);
        ni4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = kh6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(ni4Var, k1f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        zi4 zi4Var = this.E;
        if (zi4Var.getUserConfig().p()) {
            i2 = 2131750573;
        } else {
            i2 = 2131750572;
        }
        String M0 = kh6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = nwb.r8;
            i3 = zi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        ni4 ni4Var = this.s;
        if (!z2) {
            ni4Var.setEmojiColor(i3);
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
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).start();
            ViewPropertyAnimator animate2 = ni4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(t63Var).start();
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
        ni4 ni4Var = this.s;
        CharSequence m = dy3.m(charSequence, ni4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !kh6.a0) {
            z2 = true;
        }
        ni4Var.c(m, z2, true);
    }
}
