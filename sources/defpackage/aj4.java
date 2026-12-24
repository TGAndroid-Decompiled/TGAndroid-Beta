package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class aj4 extends jm5 {
    public final kj4 E;
    public final TextView r;
    public final zi4 s;
    public int w;
    public final fm x;
    public boolean y;

    public aj4(kj4 kj4Var, Context context) {
        super(context, p0c.F6, 22, 15, false, ((e) kj4Var).resourceProvider);
        int i;
        int i2;
        this.E = kj4Var;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, p0c.t6, kj4Var.getResourceProvider());
        if (kj4Var.getUserConfig().p()) {
            i = 2131750571;
        } else {
            i = 2131750570;
        }
        textView.setText(wi6.M0(i, null));
        textView.setGravity(5);
        if (wi6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        float f = this.b;
        addView(textView, o6f.d(-1, -1.0f, i2 | 48, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        zi4 zi4Var = new zi4(this, getContext());
        this.s = zi4Var;
        this.x = new fm(zi4Var, 320L, a73.h, 0);
        zi4Var.setTextSize(bm.M(10.0f));
        zi4Var.setTypeface(bm.o());
        zi4Var.setGravity(5);
        zi4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = wi6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(zi4Var, o6f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        kj4 kj4Var = this.E;
        if (kj4Var.getUserConfig().p()) {
            i2 = 2131750571;
        } else {
            i2 = 2131750570;
        }
        String M0 = wi6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = p0c.l8;
            i3 = kj4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        zi4 zi4Var = this.s;
        if (!z2) {
            zi4Var.setEmojiColor(i3);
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
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).start();
            ViewPropertyAnimator animate2 = zi4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(a73Var).start();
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
        zi4 zi4Var = this.s;
        CharSequence m = sy3.m(charSequence, zi4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !wi6.a0) {
            z2 = true;
        }
        zi4Var.c(m, z2, true);
    }
}
