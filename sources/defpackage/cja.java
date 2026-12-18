package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class cja extends FrameLayout {
    public final int a;
    public final ld0 b;
    public final xf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public cja(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new ld0((f6c) null);
        xf0 xf0Var = new xf0(activity);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(15.0f));
        addView(xf0Var, zdf.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(cm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, zdf.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(j6c.p1(0.85f, -1));
        addView(textView2, zdf.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(cm.I2(on6.M0(2131748489, null), false, cm.M(2.6666667f), cm.M(0.33f), 1.0f, 2131232255));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(i83.h).withEndAction(new lb8((byte) 11, this, z)).setDuration(320L);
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
            m = ztc.h(i).e();
        } else {
            m = gl3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        xf0 xf0Var = this.c;
        ld0 ld0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(m));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
            textView.setText(muc.r(X1));
            return;
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-m));
        ld0Var.p(M0);
        xf0Var.g(M0, ld0Var);
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        textView.setText(str);
    }
}
