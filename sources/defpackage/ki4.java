package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class ki4 extends vj5 {
    public final vi4 E;
    public final TextView r;
    public final ji4 s;
    public int w;
    public final yl x;
    public boolean y;

    public ki4(defpackage.vi4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki4.<init>(vi4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        vi4 vi4Var = this.E;
        if (vi4Var.getUserConfig().p()) {
            i2 = 2131750573;
        } else {
            i2 = 2131750572;
        }
        String M0 = fg6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = svb.r8;
            i3 = vi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        ji4 ji4Var = this.s;
        if (!z2) {
            ji4Var.setEmojiColor(i3);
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
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).start();
            ViewPropertyAnimator animate2 = ji4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(n63Var).start();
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
        ji4 ji4Var = this.s;
        CharSequence m = yx3.m(charSequence, ji4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !fg6.a0) {
            z2 = true;
        }
        ji4Var.c(m, z2, true);
    }
}
