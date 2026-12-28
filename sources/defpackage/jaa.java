package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class jaa extends FrameLayout {
    public final int a;
    public final sd0 b;
    public final cg0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public jaa(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new sd0((wie) null);
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(15.0f));
        addView(cg0Var, nqh.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, nqh.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(aje.q1(0.85f, -1));
        addView(textView2, nqh.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(nm.K2(ki6.M0(2131748446, null), false, nm.M(2.6666667f), nm.M(0.33f), 1.0f, 2131232256));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(h63.h).withEndAction(new dc8(this, z, (byte) 9)).setDuration(320L);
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

    public void set(p5c p5cVar) {
        long m;
        String str;
        int i = this.a;
        if (p5cVar == null) {
            m = b6f.h(i).e();
        } else {
            m = fj3.m(p5cVar);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        cg0 cg0Var = this.c;
        sd0 sd0Var = this.b;
        if (i2 >= 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(m));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            textView.setText(n6f.r(b2));
            return;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-m));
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
