package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class gj7 extends FrameLayout {
    public final z04 H;
    public final ArrayList I;
    public final cj7 J;
    public final ko0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final yx1 c;
    public final ji7 d;
    public final ej7 e;
    public final li7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public gj7(Context context, yx1 yx1Var, ko0 ko0Var, ji7 ji7Var, TLRPC.User user, TLRPC.Chat chat, int i, cj7 cj7Var, int i2, final boolean z) {
        super(context);
        this.H = new z04(this, (byte) 29);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = yx1Var;
        this.x = i;
        this.K = ko0Var;
        this.n = user;
        this.r = chat;
        this.d = ji7Var;
        this.J = cj7Var;
        this.f = new li7(this, context, cj7Var);
        ej7 ej7Var = new ej7(context, cj7Var);
        this.e = ej7Var;
        io0 c = ko0Var.c(ej7Var, null, false);
        c.q(fie.k(cj7Var));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        ej7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && ji7Var.a != null) {
                this.e.a(0, xo6.M0(2131748183, null));
            } else if (i4 == 1 && ji7Var.b != null && !z) {
                this.e.a(1, xo6.M0(2131748187, null));
            } else {
                if (i4 == 2 && ji7Var.c != null && !z) {
                    this.e.a(2, xo6.M0(2131748186, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new mi7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, mgf.e(-1, 66, 87));
        addView(this.f, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new lq3(this, (byte) 28));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    gj7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(gf2.V).scaleY(1.0f);
    }

    public final void a(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj7.a(boolean):void");
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(TLRPC.Peer peer) {
        this.a = peer;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    aj7 aj7Var = (aj7) view;
                    if (aj7Var.a == 1) {
                        aj7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
