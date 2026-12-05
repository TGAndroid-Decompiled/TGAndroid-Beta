package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ga7 extends FrameLayout {
    public final k97 E;
    public final ArrayList F;
    public final ca7 G;
    public final jm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final bw1 c;
    public final i97 d;
    public final ea7 e;
    public final l97 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public ga7(Context context, bw1 bw1Var, jm0 jm0Var, i97 i97Var, TLRPC.User user, TLRPC.Chat chat, int i, ca7 ca7Var, int i2, final boolean z) {
        super(context);
        this.E = new k97(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = bw1Var;
        this.x = i;
        this.H = jm0Var;
        this.n = user;
        this.r = chat;
        this.d = i97Var;
        this.G = ca7Var;
        this.f = new l97(this, context, ca7Var);
        ea7 ea7Var = new ea7(context, ca7Var);
        this.e = ea7Var;
        hm0 c = jm0Var.c(ea7Var, null, false);
        c.q(x1e.k(ca7Var));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        ea7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && i97Var.a != null) {
                this.e.a(0, ag6.M0(2131748290, null));
            } else if (i4 == 1 && i97Var.b != null && !z) {
                this.e.a(1, ag6.M0(2131748294, null));
            } else {
                if (i4 == 2 && i97Var.c != null && !z) {
                    this.e.a(2, ag6.M0(2131748293, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new m97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, j0f.e(-1, 66, 87));
        addView(this.f, j0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new wl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    ga7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(pc2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga7.a(boolean):void");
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
                    aa7 aa7Var = (aa7) view;
                    if (aa7Var.a == 1) {
                        aa7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
