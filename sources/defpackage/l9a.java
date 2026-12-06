package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class l9a extends FrameLayout {
    public final int a;
    public final uc0 b;
    public final gf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public l9a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new uc0((nvb) null);
        gf0 gf0Var = new gf0(activity);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(15.0f));
        addView(gf0Var, n0f.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(ul.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, n0f.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(svb.r1(0.85f, -1));
        addView(textView2, n0f.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(ul.H2(fg6.M0(2131748551, null), false, ul.M(2.6666667f), ul.M(0.33f), 1.0f, 2131232249));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(n63.h).withEndAction(new ga8((byte) 11, this, z)).setDuration(320L);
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

    public void set(TLRPC.InputPeer inputPeer) {
        long m;
        String str;
        int i = this.a;
        if (inputPeer == null) {
            m = uic.h(i).e();
        } else {
            m = ai3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        gf0 gf0Var = this.c;
        uc0 uc0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(m));
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
            textView.setText(ijc.r(X1));
            return;
        }
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-m));
        uc0Var.p(M0);
        gf0Var.g(M0, uc0Var);
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        textView.setText(str);
    }
}
