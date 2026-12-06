package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class lf0 extends LinearLayout implements ut7 {
    public final int a;
    public final nvb b;
    public final TextView c;
    public final db6 d;
    public dk e;
    public final ro2[] f;
    public boolean h;
    public boolean n;

    public lf0(Context context, int i, dk dkVar, nvb nvbVar) {
        super(context);
        this.f = new ro2[1];
        this.a = i;
        this.b = nvbVar;
        this.e = dkVar;
        setOrientation(1);
        setPadding(ul.M(18.0f), ul.M(9.0f), ul.M(18.0f), ul.M(9.0f));
        int M = ul.M(24.0f);
        int i2 = svb.uj;
        Drawable b0 = svb.b0(M, svb.w0(i2, nvbVar));
        mwb M2 = qwb.M(i2);
        setBackground(b0);
        qwb.j(this, b0, M2, null, nvbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        qwb.X(textView, svb.wj, nvbVar);
        textView.setGravity(17);
        addView(textView, n0f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        db6 db6Var = new db6(context, nvbVar);
        this.d = db6Var;
        db6Var.setTextSize(1, 12.0f);
        db6Var.setText(ul.G2(ul.P2(fg6.M0(2131750067, null), -1, 0, new kf0(context, nvbVar, (byte) 0), null), true, ul.M(2.6666667f), ul.M(1.0f)));
        db6Var.setGravity(17);
        addView(db6Var, n0f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = dk.b;
        setPadding(ul.M(14.0f), ul.M(7.0f), ul.M(12.0f), ul.M(7.0f));
        int M = ul.M(18.0f);
        int i = svb.h5;
        nvb nvbVar = this.b;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        setBackground(b0);
        qwb.j(this, b0, M2, null, nvbVar);
        setElevation(ul.M(2.0f));
        int i2 = svb.G6;
        TextView textView = this.c;
        qwb.X(textView, i2, nvbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        ck j;
        String b;
        dk dkVar = dk.b;
        if (!this.h && (!this.n || this.e != dkVar)) {
            j = x4b.u(this.a, this.e).p();
        } else {
            j = ck.j(c.D(this.a).A(), dkVar);
        }
        if (this.h) {
            this.c.setText(ul.G2(c7b.b1(true, fg6.a0(null, null, 2131749564, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, ul.M(2.0f), ul.M(0.5f)));
            return;
        }
        dk dkVar2 = this.e;
        if (dkVar2 == dk.a) {
            this.c.setText(c7b.b1(false, fg6.a0(null, null, 2131750068, fg6.E(j.a(), ',')), 0.6f, null));
            db6 db6Var = this.d;
            int i = svb.vj;
            qwb.X(db6Var, i, this.b);
            qwb.G(this.d, i, this.b);
            this.d.setText(ul.G2(ul.P2(fg6.M0(2131750067, null), -1, 0, new k00(this, (byte) 9), null), true, ul.M(2.6666667f), ul.M(1.0f)));
        } else if (dkVar2 == dkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(c7b.b1(true, ul.U2(fg6.a0(null, null, 2131750066, b)), 0.6f, this.f));
            this.f[0].a(svb.vj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            gj0.h();
            sb.append(gj0.f("USD", 2, (long) (j.c() * qh7.s1(this.a).n4.k.i * 100.0d), false));
            db6 db6Var2 = this.d;
            int i2 = svb.wj;
            int i3 = svb.uj;
            pwb pwbVar = qwb.a;
            qwb.m(db6Var2, i2, i3, 3, 0.33f, this.b);
            qwb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yt7.B3) {
            if (i == yt7.e4) {
                if (!this.h && !this.n) {
                    return;
                }
            } else {
                return;
            }
        }
        b();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        int i = this.a;
        yt7.f(i).b(this, yt7.B3);
        yt7.f(i).b(this, yt7.F3);
        yt7.f(i).b(this, yt7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yt7.f(i).n(this, yt7.B3);
        yt7.f(i).n(this, yt7.F3);
        yt7.f(i).n(this, yt7.e4);
    }

    public lf0(int i, nvb nvbVar, Context context) {
        this(context, i, dk.a, nvbVar);
    }
}
