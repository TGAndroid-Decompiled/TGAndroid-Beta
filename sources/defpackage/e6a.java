package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class e6a extends FrameLayout {
    public final int a;
    public final nd0 b;
    public final wf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public e6a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new nd0((wue) null);
        wf0 wf0Var = new wf0(activity);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(15.0f));
        addView(wf0Var, g2i.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, g2i.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(ave.q1(0.85f, -1));
        addView(textView2, g2i.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(pm.K2(rf6.M0(2131748443, null), false, pm.M(2.6666667f), pm.M(0.33f), 1.0f, 2131232256));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(t43.h).withEndAction(new xw7(this, z, (byte) 11)).setDuration(320L);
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

    public void set(h4c h4cVar) {
        long m;
        String str;
        int i = this.a;
        if (h4cVar == null) {
            m = zhf.h(i).e();
        } else {
            m = nth.m(h4cVar);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        wf0 wf0Var = this.c;
        nd0 nd0Var = this.b;
        if (i2 >= 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(m));
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
            textView.setText(iif.r(b2));
            return;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-m));
        nd0Var.o(O0);
        wf0Var.g(O0, nd0Var);
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        textView.setText(str);
    }
}
