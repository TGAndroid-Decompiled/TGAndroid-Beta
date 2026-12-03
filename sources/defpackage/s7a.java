package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class s7a extends FrameLayout {
    public final int a;
    public final oc0 b;
    public final af0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public s7a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new oc0((rtb) null);
        af0 af0Var = new af0(activity);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(15.0f));
        addView(af0Var, sye.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, sye.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(wtb.p1(0.85f, -1));
        addView(textView2, sye.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(ol.G2(of6.M0(2131748550, null), false, ol.M(2.6666667f), ol.M(0.33f), 1.0f, 2131232249));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(j63.h).withEndAction(new q88((byte) 11, this, z)).setDuration(320L);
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
            m = xgc.h(i).e();
        } else {
            m = uh3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        af0 af0Var = this.c;
        oc0 oc0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(m));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
            textView.setText(lhc.r(X1));
            return;
        }
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-m));
        oc0Var.p(M0);
        af0Var.g(M0, oc0Var);
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        textView.setText(str);
    }
}
