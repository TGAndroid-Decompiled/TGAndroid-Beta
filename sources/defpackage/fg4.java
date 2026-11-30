package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class fg4 extends oh5 {
    public final qg4 E;
    public final TextView r;
    public final eg4 s;
    public int w;
    public final ll x;
    public boolean y;

    public fg4(defpackage.qg4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg4.<init>(qg4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        qg4 qg4Var = this.E;
        if (qg4Var.getUserConfig().p()) {
            i2 = 2131750572;
        } else {
            i2 = 2131750571;
        }
        String M0 = xd6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = xrb.r8;
            i3 = qg4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        eg4 eg4Var = this.s;
        if (!z2) {
            eg4Var.setEmojiColor(i3);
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
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).start();
            ViewPropertyAnimator animate2 = eg4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(v43Var).start();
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
        eg4 eg4Var = this.s;
        CharSequence m = bw3.m(charSequence, eg4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !xd6.a0) {
            z2 = true;
        }
        eg4Var.c(m, z2, true);
    }
}
