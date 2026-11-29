package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class a5a extends FrameLayout {
    public final int a;
    public final rc0 b;
    public final df0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public a5a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new rc0((wqb) null);
        df0 df0Var = new df0(activity);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(15.0f));
        addView(df0Var, dve.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, dve.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(brb.p1(0.85f, -1));
        addView(textView2, dve.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(hm.F2(nd6.M0(2131748529, null), false, hm.L(2.6666667f), hm.L(0.33f), 1.0f, 2131232247));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(r53.h).withEndAction(new z58((byte) 11, this, z)).setDuration(320L);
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
            m = aec.h(i).e();
        } else {
            m = fh3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        df0 df0Var = this.c;
        rc0 rc0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(m));
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
            textView.setText(nec.r(Y1));
            return;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-m));
        rc0Var.p(N0);
        df0Var.g(N0, rc0Var);
        if (N0 == null) {
            str = "";
        } else {
            str = N0.title;
        }
        textView.setText(str);
    }
}
