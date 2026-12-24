package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class uka extends FrameLayout {
    public final int a;
    public final le0 b;
    public final yg0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public uka(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new le0((h8c) null);
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(15.0f));
        addView(yg0Var, mgf.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, mgf.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(l8c.q1(0.85f, -1));
        addView(textView2, mgf.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(cn.J2(xo6.M0(2131748443, null), false, cn.M(2.6666667f), cn.M(0.33f), 1.0f, 2131232256));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(m93.h).withEndAction(new ad8((byte) 10, this, z)).setDuration(320L);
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
            m = hwc.h(i).e();
        } else {
            m = km3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        yg0 yg0Var = this.c;
        le0 le0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(m));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
            textView.setText(uwc.r(a2));
            return;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-m));
        le0Var.p(N0);
        yg0Var.g(N0, le0Var);
        if (N0 == null) {
            str = "";
        } else {
            str = N0.title;
        }
        textView.setText(str);
    }
}
