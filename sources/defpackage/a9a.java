package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class a9a extends FrameLayout {
    public final int a;
    public final pc0 b;
    public final bf0 c;
    public final TextView d;
    public ViewPropertyAnimator e;

    public a9a(Activity activity, int i) {
        super(activity);
        this.a = i;
        this.b = new pc0((hvb) null);
        bf0 bf0Var = new bf0(activity);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(15.0f));
        addView(bf0Var, j0f.d(30, 30.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, j0f.d(-1, -2.0f, 51, 53.0f, 11.33f, 12.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(lvb.p1(0.85f, -1));
        addView(textView2, j0f.d(-1, -2.0f, 51, 53.0f, 29.33f, 12.0f, 0.0f));
        textView2.setText(pl.H2(ag6.M0(2131748550, null), false, pl.M(2.6666667f), pl.M(0.33f), 1.0f, 2131232249));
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
            ViewPropertyAnimator duration = animate.alpha(f).setInterpolator(j63.h).withEndAction(new z98((byte) 11, this, z)).setDuration(320L);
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
            m = nic.h(i).e();
        } else {
            m = uh3.m(inputPeer);
        }
        int i2 = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        TextView textView = this.d;
        bf0 bf0Var = this.c;
        pc0 pc0Var = this.b;
        if (i2 >= 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(m));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
            textView.setText(bjc.r(X1));
            return;
        }
        TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-m));
        pc0Var.p(M0);
        bf0Var.g(M0, pc0Var);
        if (M0 == null) {
            str = "";
        } else {
            str = M0.title;
        }
        textView.setText(str);
    }
}
