package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class gi4 extends pj5 {
    public final ri4 E;
    public final TextView r;
    public final fi4 s;
    public int w;
    public final tl x;
    public boolean y;

    public gi4(defpackage.ri4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi4.<init>(ri4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        ri4 ri4Var = this.E;
        if (ri4Var.getUserConfig().p()) {
            i2 = 2131750572;
        } else {
            i2 = 2131750571;
        }
        String M0 = ag6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = lvb.r8;
            i3 = ri4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        fi4 fi4Var = this.s;
        if (!z2) {
            fi4Var.setEmojiColor(i3);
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
            ViewPropertyAnimator animate2 = fi4Var.animate();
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
        fi4 fi4Var = this.s;
        CharSequence m = ux3.m(charSequence, fi4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ag6.a0) {
            z2 = true;
        }
        fi4Var.c(m, z2, true);
    }
}
