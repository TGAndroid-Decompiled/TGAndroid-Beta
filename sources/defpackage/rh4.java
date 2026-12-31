package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class rh4 extends xi5 {
    public final yh4 H;
    public final TextView r;
    public final qh4 s;
    public int w;
    public final tm x;
    public boolean y;

    public rh4(defpackage.yh4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh4.<init>(yh4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        yh4 yh4Var = this.H;
        if (yh4Var.getUserConfig().p()) {
            i2 = 2131750538;
        } else {
            i2 = 2131750537;
        }
        String M0 = rf6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = ave.l8;
            i3 = yh4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        qh4 qh4Var = this.s;
        if (!z2) {
            qh4Var.setEmojiColor(i3);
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
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            ViewPropertyAnimator animate2 = qh4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(t43Var).start();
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
        qh4 qh4Var = this.s;
        CharSequence m = wx3.m(charSequence, qh4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !rf6.a0) {
            z2 = true;
        }
        qh4Var.c(m, z2, true);
    }
}
