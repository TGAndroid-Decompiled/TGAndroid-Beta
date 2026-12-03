package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class vh4 extends hj5 {
    public final hi4 E;
    public final TextView r;
    public final uh4 s;
    public int w;
    public final tl x;
    public boolean y;

    public vh4(defpackage.hi4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.<init>(hi4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        hi4 hi4Var = this.E;
        if (hi4Var.getUserConfig().p()) {
            i2 = 2131750572;
        } else {
            i2 = 2131750571;
        }
        String M0 = qf6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = wtb.r8;
            i3 = hi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        uh4 uh4Var = this.s;
        if (!z2) {
            uh4Var.setEmojiColor(i3);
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
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).start();
            ViewPropertyAnimator animate2 = uh4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(k63Var).start();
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
        uh4 uh4Var = this.s;
        CharSequence m = tx3.m(charSequence, uh4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !qf6.a0) {
            z2 = true;
        }
        uh4Var.c(m, z2, true);
    }
}
