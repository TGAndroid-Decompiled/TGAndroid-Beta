package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class u97 extends FrameLayout {
    public final y87 E;
    public final ArrayList F;
    public final q97 G;
    public final im0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final bw1 c;
    public final w87 d;
    public final s97 e;
    public final z87 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public u97(Context context, bw1 bw1Var, im0 im0Var, w87 w87Var, TLRPC.User user, TLRPC.Chat chat, int i, q97 q97Var, int i2, final boolean z) {
        super(context);
        this.E = new y87(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = bw1Var;
        this.x = i;
        this.H = im0Var;
        this.n = user;
        this.r = chat;
        this.d = w87Var;
        this.G = q97Var;
        this.f = new z87(this, context, q97Var);
        s97 s97Var = new s97(context, q97Var);
        this.e = s97Var;
        gm0 c = im0Var.c(s97Var, null, false);
        c.q(h0e.k(q97Var));
        c.S.e = true;
        c.r(ol.M(8.0f));
        c.s(ol.M(16.0f));
        s97Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && w87Var.a != null) {
                this.e.a(0, of6.M0(2131748290, null));
            } else if (i4 == 1 && w87Var.b != null && !z) {
                this.e.a(1, of6.M0(2131748294, null));
            } else {
                if (i4 == 2 && w87Var.c != null && !z) {
                    this.e.a(2, of6.M0(2131748293, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new a97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, sye.e(-1, 66, 87));
        addView(this.f, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new wl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    u97.this.a(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u97.a(boolean):void");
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
                    o97 o97Var = (o97) view;
                    if (o97Var.a == 1) {
                        o97Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
