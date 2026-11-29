package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class t77 extends FrameLayout {
    public final e14 E;
    public final ArrayList F;
    public final p77 G;
    public final lm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final zv1 c;
    public final w67 d;
    public final r77 e;
    public final y67 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public t77(Context context, zv1 zv1Var, lm0 lm0Var, w67 w67Var, TLRPC.User user, TLRPC.Chat chat, int i, p77 p77Var, int i2, final boolean z) {
        super(context);
        this.E = new e14(this, (byte) 28);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = zv1Var;
        this.x = i;
        this.H = lm0Var;
        this.n = user;
        this.r = chat;
        this.d = w67Var;
        this.G = p77Var;
        this.f = new y67(this, context, p77Var);
        r77 r77Var = new r77(context, p77Var);
        this.e = r77Var;
        jm0 c = lm0Var.c(r77Var, null, false);
        c.q(swd.k(p77Var));
        c.S.e = true;
        c.r(hm.L(8.0f));
        c.s(hm.L(16.0f));
        r77Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && w67Var.a != null) {
                this.e.a(0, nd6.M0(2131748269, null));
            } else if (i4 == 1 && w67Var.b != null && !z) {
                this.e.a(1, nd6.M0(2131748273, null));
            } else {
                if (i4 == 2 && w67Var.c != null && !z) {
                    this.e.a(2, nd6.M0(2131748272, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new z67(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, dve.e(-1, 66, 87));
        addView(this.f, dve.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new gl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    t77.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(fc2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t77.a(boolean):void");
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
                    n77 n77Var = (n77) view;
                    if (n77Var.a == 1) {
                        n77Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
