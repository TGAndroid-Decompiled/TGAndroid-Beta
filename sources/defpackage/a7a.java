package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class a7a extends FrameLayout {
    public final int a;
    public final bc0 b;
    public final ne0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public a7a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new bc0((vsb) null);
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(15.0f));
        addView(ne0Var, rxe.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, rxe.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(zsb.p1(0.85f, -1));
        addView(textView2, rxe.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(gl.G2(ue6.M0(2131748553, null), false, gl.M(2.6666667f), gl.M(0.33f), 1.0f, 2131232249));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(q53.h).withEndAction(new x78((byte) 11, this, z)).setDuration(320L);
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
            m = yfc.h(i).e();
        } else {
            m = bh3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        ne0 ne0Var = this.c;
        bc0 bc0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(m));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
            textView.setText(lgc.r(X1));
            return;
        }
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-m));
        bc0Var.p(M0);
        ne0Var.g(M0, bc0Var);
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        textView.setText(str);
    }
}
