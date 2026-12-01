package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class c97 extends FrameLayout {
    public final g87 E;
    public final ArrayList F;
    public final y87 G;
    public final wl0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final ov1 c;
    public final e87 d;
    public final a97 e;
    public final h87 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public c97(Context context, ov1 ov1Var, wl0 wl0Var, e87 e87Var, TLRPC.User user, TLRPC.Chat chat, int i, y87 y87Var, int i2, final boolean z) {
        super(context);
        this.E = new g87(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = ov1Var;
        this.x = i;
        this.H = wl0Var;
        this.n = user;
        this.r = chat;
        this.d = e87Var;
        this.G = y87Var;
        this.f = new h87(this, context, y87Var);
        a97 a97Var = new a97(context, y87Var);
        this.e = a97Var;
        ul0 c = wl0Var.c(a97Var, null, false);
        c.q(hzd.k(y87Var));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        a97Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && e87Var.a != null) {
                this.e.a(0, ve6.M0(2131748293, null));
            } else if (i4 == 1 && e87Var.b != null && !z) {
                this.e.a(1, ve6.M0(2131748297, null));
            } else {
                if (i4 == 2 && e87Var.c != null && !z) {
                    this.e.a(2, ve6.M0(2131748296, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new i87(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, uxe.e(-1, 66, 87));
        addView(this.f, uxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new dl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    c97.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(cc2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c97.a(boolean):void");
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
                    w87 w87Var = (w87) view;
                    if (w87Var.a == 1) {
                        w87Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
