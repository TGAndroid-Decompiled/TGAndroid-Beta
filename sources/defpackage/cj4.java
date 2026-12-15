package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class cj4 extends wl5 {
    public final nj4 E;
    public final TextView r;
    public final bj4 s;
    public int w;
    public final fm x;
    public boolean y;

    public cj4(nj4 nj4Var, Context context) {
        super(context, eyb.F6, 22, 15, false, nj4.c0(nj4Var));
        int i;
        int i2;
        this.E = nj4Var;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        gzb.X(textView, eyb.t6, nj4Var.getResourceProvider());
        if (nj4Var.getUserConfig().p()) {
            i = 2131750574;
        } else {
            i = 2131750573;
        }
        textView.setText(ii6.M0(i, null));
        textView.setGravity(5);
        if (ii6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        float f = this.b;
        addView(textView, j3f.d(-1, -1.0f, i2 | 48, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        bj4 bj4Var = new bj4(this, getContext());
        this.s = bj4Var;
        this.x = new fm(bj4Var, 320L, f73.h, 0);
        bj4Var.setTextSize(bm.M(10.0f));
        bj4Var.setTypeface(bm.o());
        bj4Var.setGravity(5);
        bj4Var.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        int i3 = ii6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(bj4Var, j3f.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        nj4 nj4Var = this.E;
        if (nj4Var.getUserConfig().p()) {
            i2 = 2131750574;
        } else {
            i2 = 2131750573;
        }
        String M0 = ii6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = eyb.l8;
            i3 = nj4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        bj4 bj4Var = this.s;
        if (!z2) {
            bj4Var.setEmojiColor(i3);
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
            ViewPropertyAnimator animate2 = bj4Var.animate();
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
        bj4 bj4Var = this.s;
        CharSequence m = ry3.m(charSequence, bj4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ii6.a0) {
            z2 = true;
        }
        bj4Var.c(m, z2, true);
    }
}
