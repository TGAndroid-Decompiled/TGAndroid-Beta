package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class eca extends FrameLayout {
    public final int a;
    public final sd0 b;
    public final cg0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public eca(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new sd0((ule) null);
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(15.0f));
        addView(cg0Var, euh.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, euh.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(yle.q1(0.85f, -1));
        addView(textView2, euh.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(nm.K2(fj6.M0(2131748443, null), false, nm.M(2.6666667f), nm.M(0.33f), 1.0f, 2131232256));
        set(null);
    }

    public final void a(boolean z, boolean z2) {
        ViewPropertyAnimator viewPropertyAnimator = this.e;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            this.e = null;
        }
        float f = 0.0f;
        int i = 0;
        if (z2) {
            setVisibility(0);
            ViewPropertyAnimator animate = animate();
            if (z) {
                f = 1.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(i63.h).withEndAction(new f18(this, z, (byte) 11)).setDuration(320L);
            this.e = duration;
            duration.start();
            return;
        }
        if (!z) {
            i = 8;
        }
        setVisibility(i);
        if (z) {
            f = 1.0f;
        }
        setAlpha(f);
    }

    public void set(g8c g8cVar) {
        long m;
        String str;
        int i = this.a;
        if (g8cVar == null) {
            m = t9f.h(i).e();
        } else {
            m = gj3.m(g8cVar);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        cg0 cg0Var = this.c;
        sd0 sd0Var = this.b;
        if (i2 >= 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(m));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            textView.setText(faf.r(b2));
            return;
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-m));
        sd0Var.o(O0);
        cg0Var.g(O0, sd0Var);
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        textView.setText(str);
    }
}
