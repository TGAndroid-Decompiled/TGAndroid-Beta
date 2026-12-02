package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class b97 extends FrameLayout {
    public final f87 E;
    public final ArrayList F;
    public final x87 G;
    public final wl0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final ov1 c;
    public final d87 d;
    public final z87 e;
    public final g87 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public b97(Context context, ov1 ov1Var, wl0 wl0Var, d87 d87Var, TLRPC.User user, TLRPC.Chat chat, int i, x87 x87Var, int i2, final boolean z) {
        super(context);
        this.E = new f87(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = ov1Var;
        this.x = i;
        this.H = wl0Var;
        this.n = user;
        this.r = chat;
        this.d = d87Var;
        this.G = x87Var;
        this.f = new g87(this, context, x87Var);
        z87 z87Var = new z87(context, x87Var);
        this.e = z87Var;
        ul0 c = wl0Var.c(z87Var, null, false);
        c.q(izd.k(x87Var));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        z87Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && d87Var.a != null) {
                this.e.a(0, ue6.M0(2131748290, null));
            } else if (i4 == 1 && d87Var.b != null && !z) {
                this.e.a(1, ue6.M0(2131748294, null));
            } else {
                if (i4 == 2 && d87Var.c != null && !z) {
                    this.e.a(2, ue6.M0(2131748293, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new h87(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, vxe.e(-1, 66, 87));
        addView(this.f, vxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new dl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    b97.this.a(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.a(boolean):void");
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
                    v87 v87Var = (v87) view;
                    if (v87Var.a == 1) {
                        v87Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
