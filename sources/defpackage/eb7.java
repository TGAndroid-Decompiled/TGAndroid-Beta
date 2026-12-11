package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class eb7 extends FrameLayout {
    public final ow3 E;
    public final ArrayList F;
    public final ab7 G;
    public final tm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final hw1 c;
    public final ga7 d;
    public final cb7 e;
    public final ia7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public eb7(Context context, hw1 hw1Var, tm0 tm0Var, ga7 ga7Var, TLRPC.User user, TLRPC.Chat chat, int i, ab7 ab7Var, int i2, final boolean z) {
        super(context);
        this.E = new ow3(this, (byte) 29);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = hw1Var;
        this.x = i;
        this.H = tm0Var;
        this.n = user;
        this.r = chat;
        this.d = ga7Var;
        this.G = ab7Var;
        this.f = new ia7(this, context, ab7Var);
        cb7 cb7Var = new cb7(context, ab7Var);
        this.e = cb7Var;
        rm0 c = tm0Var.c(cb7Var, null, false);
        c.q(o2e.k(ab7Var));
        c.T.e = true;
        c.r(am.M(8.0f));
        c.s(am.M(16.0f));
        cb7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && ga7Var.a != null) {
                this.e.a(0, jh6.M0(2131748274, null));
            } else if (i4 == 1 && ga7Var.b != null && !z) {
                this.e.a(1, jh6.M0(2131748278, null));
            } else {
                if (i4 == 2 && ga7Var.c != null && !z) {
                    this.e.a(2, jh6.M0(2131748277, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ja7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, b1f.e(-1, 66, 87));
        addView(this.f, b1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new fm3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    eb7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(xc2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb7.a(boolean):void");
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
                    ya7 ya7Var = (ya7) view;
                    if (ya7Var.a == 1) {
                        ya7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
