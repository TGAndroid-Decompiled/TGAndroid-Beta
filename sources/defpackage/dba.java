package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class dba extends FrameLayout {
    public final int a;
    public final ad0 b;
    public final mf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public dba(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new ad0((rxb) null);
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(15.0f));
        addView(mf0Var, x2f.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, x2f.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(vxb.p1(0.85f, -1));
        addView(textView2, x2f.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(bm.I2(fi6.M0(2131748525, null), false, bm.M(2.6666667f), bm.M(0.33f), 1.0f, 2131232251));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(f73.h).withEndAction(new ec8((byte) 11, this, z)).setDuration(320L);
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
            m = wkc.h(i).e();
        } else {
            m = ri3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        mf0 mf0Var = this.c;
        ad0 ad0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(m));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            textView.setText(klc.r(X1));
            return;
        }
        TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-m));
        ad0Var.p(M0);
        mf0Var.g(M0, ad0Var);
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        textView.setText(str);
    }
}
