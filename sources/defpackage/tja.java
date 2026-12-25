package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class tja extends FrameLayout {
    public final int a;
    public final le0 b;
    public final yg0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public tja(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new le0((z6c) null);
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(15.0f));
        addView(yg0Var, eff.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, eff.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(d7c.q1(0.85f, -1));
        addView(textView2, eff.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(cn.J2(uo6.M0(2131748446, null), false, cn.M(2.6666667f), cn.M(0.33f), 1.0f, 2131232256));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(k93.h).withEndAction(new mj8((byte) 9, this, z)).setDuration(320L);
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
            m = yuc.h(i).e();
        } else {
            m = im3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        yg0 yg0Var = this.c;
        le0 le0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(m));
            le0Var.q(b2);
            yg0Var.g(b2, le0Var);
            textView.setText(lvc.r(b2));
            return;
        }
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-m));
        le0Var.p(O0);
        yg0Var.g(O0, le0Var);
        if (O0 == null) {
            str = "";
        } else {
            str = O0.title;
        }
        textView.setText(str);
    }
}
