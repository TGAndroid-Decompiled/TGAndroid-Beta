package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class uh4 extends fj5 {
    public final gi4 E;
    public final TextView r;
    public final th4 s;
    public int w;
    public final sl x;
    public boolean y;

    public uh4(defpackage.gi4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh4.<init>(gi4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        gi4 gi4Var = this.E;
        if (gi4Var.getUserConfig().p()) {
            i2 = 2131750572;
        } else {
            i2 = 2131750571;
        }
        String M0 = of6.M0(i2, null);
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
            i3 = gi4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        th4 th4Var = this.s;
        if (!z2) {
            th4Var.setEmojiColor(i3);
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
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            ViewPropertyAnimator animate2 = th4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(j63Var).start();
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
        th4 th4Var = this.s;
        CharSequence m = sx3.m(charSequence, th4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !of6.a0) {
            z2 = true;
        }
        th4Var.c(m, z2, true);
    }
}
