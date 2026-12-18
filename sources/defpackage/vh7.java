package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class vh7 extends FrameLayout {
    public final rz3 H;
    public final ArrayList I;
    public final rh7 J;
    public final jn0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final zw1 c;
    public final yg7 d;
    public final th7 e;
    public final ah7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public vh7(Context context, zw1 zw1Var, jn0 jn0Var, yg7 yg7Var, TLRPC.User user, TLRPC.Chat chat, int i, rh7 rh7Var, int i2, final boolean z) {
        super(context);
        this.H = new rz3(this, (byte) 29);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = zw1Var;
        this.x = i;
        this.K = jn0Var;
        this.n = user;
        this.r = chat;
        this.d = yg7Var;
        this.J = rh7Var;
        this.f = new ah7(this, context, rh7Var);
        th7 th7Var = new th7(context, rh7Var);
        this.e = th7Var;
        hn0 c = jn0Var.c(th7Var, null, false);
        c.q(pfe.k(rh7Var));
        c.W.e = true;
        c.r(cm.M(8.0f));
        c.s(cm.M(16.0f));
        th7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && yg7Var.a != null) {
                this.e.a(0, on6.M0(2131748229, null));
            } else if (i4 == 1 && yg7Var.b != null && !z) {
                this.e.a(1, on6.M0(2131748233, null));
            } else {
                if (i4 == 2 && yg7Var.c != null && !z) {
                    this.e.a(2, on6.M0(2131748232, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new bh7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, zdf.e(-1, 66, 87));
        addView(this.f, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new gp3(this, (byte) 28));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    vh7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(fe2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh7.a(boolean):void");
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
                    ph7 ph7Var = (ph7) view;
                    if (ph7Var.a == 1) {
                        ph7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
