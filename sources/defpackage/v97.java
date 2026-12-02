package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class v97 extends FrameLayout {
    public final z87 E;
    public final ArrayList F;
    public final r97 G;
    public final im0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final bw1 c;
    public final x87 d;
    public final t97 e;
    public final a97 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public v97(Context context, bw1 bw1Var, im0 im0Var, x87 x87Var, TLRPC.User user, TLRPC.Chat chat, int i, r97 r97Var, int i2, final boolean z) {
        super(context);
        this.E = new z87(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = bw1Var;
        this.x = i;
        this.H = im0Var;
        this.n = user;
        this.r = chat;
        this.d = x87Var;
        this.G = r97Var;
        this.f = new a97(this, context, r97Var);
        t97 t97Var = new t97(context, r97Var);
        this.e = t97Var;
        gm0 c = im0Var.c(t97Var, null, false);
        c.q(i0e.k(r97Var));
        c.S.e = true;
        c.r(ol.M(8.0f));
        c.s(ol.M(16.0f));
        t97Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && x87Var.a != null) {
                this.e.a(0, pf6.M0(2131748290, null));
            } else if (i4 == 1 && x87Var.b != null && !z) {
                this.e.a(1, pf6.M0(2131748294, null));
            } else {
                if (i4 == 2 && x87Var.c != null && !z) {
                    this.e.a(2, pf6.M0(2131748293, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new b97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, tye.e(-1, 66, 87));
        addView(this.f, tye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new wl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    v97.this.a(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v97.a(boolean):void");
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
                    p97 p97Var = (p97) view;
                    if (p97Var.a == 1) {
                        p97Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
