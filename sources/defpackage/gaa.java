package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class gaa extends FrameLayout {
    public final int a;
    public final zc0 b;
    public final lf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public gaa(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new zc0((iwb) null);
        lf0 lf0Var = new lf0(activity);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(15.0f));
        addView(lf0Var, k1f.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, k1f.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(nwb.r1(0.85f, -1));
        addView(textView2, k1f.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(bm.I2(kh6.M0(2131748542, null), false, bm.M(2.6666667f), bm.M(0.33f), 1.0f, 2131232251));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(t63.h).withEndAction(new lb8((byte) 11, this, z)).setDuration(320L);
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
            m = njc.h(i).e();
        } else {
            m = gi3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        lf0 lf0Var = this.c;
        zc0 zc0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(m));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
            textView.setText(bkc.r(X1));
            return;
        }
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-m));
        zc0Var.p(M0);
        lf0Var.g(M0, zc0Var);
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        textView.setText(str);
    }
}
