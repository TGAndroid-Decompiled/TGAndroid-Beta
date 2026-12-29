package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class cd7 extends FrameLayout {
    public final hw6 H;
    public final ArrayList I;
    public final yc7 J;
    public final kn0 K;
    public ukc a;
    public final boolean b;
    public final yv1 c;
    public final hc7 d;
    public final ad7 e;
    public final os1 f;
    public ValueAnimator h;
    public final k2d n;
    public final bxb r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public cd7(Context context, yv1 yv1Var, kn0 kn0Var, hc7 hc7Var, k2d k2dVar, bxb bxbVar, int i, yc7 yc7Var, int i2, final boolean z) {
        super(context);
        this.H = new hw6(this, (byte) 3);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = yv1Var;
        this.x = i;
        this.K = kn0Var;
        this.n = k2dVar;
        this.r = bxbVar;
        this.d = hc7Var;
        this.J = yc7Var;
        this.f = new os1(this, context, yc7Var, (byte) 3);
        ad7 ad7Var = new ad7(context, yc7Var);
        this.e = ad7Var;
        in0 c = kn0Var.c(ad7Var, null, false);
        c.q(awg.k(yc7Var));
        c.V.e = true;
        c.r(nm.M(8.0f));
        c.s(nm.M(16.0f));
        ad7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && hc7Var.a != null) {
                this.e.a(0, fj6.M0(2131748153, null));
            } else if (i4 == 1 && hc7Var.b != null && !z) {
                this.e.a(1, fj6.M0(2131748157, null));
            } else {
                if (i4 == 2 && hc7Var.c != null && !z) {
                    this.e.a(2, fj6.M0(2131748156, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ap0((byte) 3, context, this));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, euh.e(-1, 66, 87));
        addView(this.f, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new fn3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    cd7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(rc2.V).scaleY(1.0f);
    }

    public final void a(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd7.a(boolean):void");
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(ukc ukcVar) {
        this.a = ukcVar;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    wc7 wc7Var = (wc7) view;
                    if (wc7Var.a == 1) {
                        wc7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
