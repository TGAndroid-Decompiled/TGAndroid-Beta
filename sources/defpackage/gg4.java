package defpackage;

import android.content.Context;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class gg4 extends fh5 {
    public final rg4 E;
    public final TextView r;
    public final fg4 s;
    public int w;
    public final lm x;
    public boolean y;

    public gg4(rg4 rg4Var, Context context) {
        super(context, brb.L6, 22, 15, false, rg4.b0(rg4Var));
        int i;
        int i2;
        this.E = rg4Var;
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setTextSize(1, 14.0f);
        asb.X(textView, brb.z6, rg4Var.getResourceProvider());
        if (rg4Var.getUserConfig().p()) {
            i = 2131750548;
        } else {
            i = 2131750547;
        }
        textView.setText(nd6.M0(i, null));
        textView.setGravity(5);
        if (nd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        float f = this.b;
        addView(textView, dve.d(-1, -1.0f, i2 | 48, f, 16.66f, f, this.c));
        textView.setAlpha(0.0f);
        fg4 fg4Var = new fg4(this, getContext());
        this.s = fg4Var;
        this.x = new lm(fg4Var, 320L, r53.h, 0);
        fg4Var.setTextSize(hm.L(10.0f));
        fg4Var.setTypeface(hm.o());
        fg4Var.setGravity(5);
        fg4Var.setPadding(hm.L(4.66f), 0, hm.L(4.66f), 0);
        int i3 = nd6.a0 ? 3 : 5;
        float f2 = this.b;
        addView(fg4Var, dve.d(-1, -1.0f, i3 | 48, f2, 16.66f, f2, this.c));
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        rg4 rg4Var = this.E;
        if (rg4Var.getUserConfig().p()) {
            i2 = 2131750548;
        } else {
            i2 = 2131750547;
        }
        String M0 = nd6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = brb.r8;
            i3 = rg4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        fg4 fg4Var = this.s;
        if (!z2) {
            fg4Var.setEmojiColor(i3);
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
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).start();
            ViewPropertyAnimator animate2 = fg4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(r53Var).start();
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
        fg4 fg4Var = this.s;
        CharSequence m = uw3.m(charSequence, fg4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !nd6.a0) {
            z2 = true;
        }
        fg4Var.c(m, z2, true);
    }
}
