package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class hd7 extends FrameLayout {
    public final gx3 E;
    public final ArrayList F;
    public final dd7 G;
    public final sm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final zv1 c;
    public final jc7 d;
    public final fd7 e;
    public final lc7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public hd7(Context context, zv1 zv1Var, sm0 sm0Var, jc7 jc7Var, TLRPC.User user, TLRPC.Chat chat, int i, dd7 dd7Var, int i2, final boolean z) {
        super(context);
        this.E = new gx3(this, (byte) 29);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = zv1Var;
        this.x = i;
        this.H = sm0Var;
        this.n = user;
        this.r = chat;
        this.d = jc7Var;
        this.G = dd7Var;
        this.f = new lc7(this, context, dd7Var);
        fd7 fd7Var = new fd7(context, dd7Var);
        this.e = fd7Var;
        qm0 c = sm0Var.c(fd7Var, null, false);
        c.q(v7e.k(dd7Var));
        c.S.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        fd7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && jc7Var.a != null) {
                this.e.a(0, wi6.M0(2131748216, null));
            } else if (i4 == 1 && jc7Var.b != null && !z) {
                this.e.a(1, wi6.M0(2131748220, null));
            } else {
                if (i4 == 2 && jc7Var.c != null && !z) {
                    this.e.a(2, wi6.M0(2131748219, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new mc7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, n6f.e(-1, 66, 87));
        addView(this.f, n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new zh3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    hd7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(bd2.V).scaleY(1.0f);
    }

    public final void a(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd7.a(boolean):void");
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
                    bd7 bd7Var = (bd7) view;
                    if (bd7Var.a == 1) {
                        bd7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
