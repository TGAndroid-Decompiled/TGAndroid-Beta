package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class rm4 extends qq5 {
    public final bn4 H;
    public final TextView r;
    public final qm4 s;
    public int w;
    public final gm x;
    public boolean y;

    public rm4(defpackage.bn4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm4.<init>(bn4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        bn4 bn4Var = this.H;
        if (bn4Var.getUserConfig().p()) {
            i2 = 2131750574;
        } else {
            i2 = 2131750573;
        }
        String M0 = on6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = j6c.l8;
            i3 = bn4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        qm4 qm4Var = this.s;
        if (!z2) {
            qm4Var.setEmojiColor(i3);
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
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).start();
            ViewPropertyAnimator animate2 = qm4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(i83Var).start();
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
        qm4 qm4Var = this.s;
        CharSequence m = m14.m(charSequence, qm4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !on6.a0) {
            z2 = true;
        }
        qm4Var.c(m, z2, true);
    }
}
