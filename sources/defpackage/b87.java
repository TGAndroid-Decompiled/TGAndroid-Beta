package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class b87 extends FrameLayout {
    public final l04 E;
    public final ArrayList F;
    public final x77 G;
    public final ll0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final cv1 c;
    public final e77 d;
    public final z77 e;
    public final g77 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public b87(Context context, cv1 cv1Var, ll0 ll0Var, e77 e77Var, TLRPC.User user, TLRPC.Chat chat, int i, x77 x77Var, int i2, final boolean z) {
        super(context);
        this.E = new l04(this, (byte) 28);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = cv1Var;
        this.x = i;
        this.H = ll0Var;
        this.n = user;
        this.r = chat;
        this.d = e77Var;
        this.G = x77Var;
        this.f = new g77(this, context, x77Var);
        z77 z77Var = new z77(context, x77Var);
        this.e = z77Var;
        jl0 c = ll0Var.c(z77Var, null, false);
        c.q(cyd.k(x77Var));
        c.S.e = true;
        c.r(hl.M(8.0f));
        c.s(hl.M(16.0f));
        z77Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && e77Var.a != null) {
                this.e.a(0, xd6.M0(2131748293, null));
            } else if (i4 == 1 && e77Var.b != null && !z) {
                this.e.a(1, xd6.M0(2131748297, null));
            } else {
                if (i4 == 2 && e77Var.c != null && !z) {
                    this.e.a(2, xd6.M0(2131748296, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new h77(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, rwe.e(-1, 66, 87));
        addView(this.f, rwe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new lk3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    b87.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(jb2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b87.a(boolean):void");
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
                    v77 v77Var = (v77) view;
                    if (v77Var.a == 1) {
                        v77Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
