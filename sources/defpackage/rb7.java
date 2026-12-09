package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class rb7 extends FrameLayout {
    public final va7 E;
    public final ArrayList F;
    public final nb7 G;
    public final sm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final kw1 c;
    public final ta7 d;
    public final pb7 e;
    public final wa7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public rb7(Context context, kw1 kw1Var, sm0 sm0Var, ta7 ta7Var, TLRPC.User user, TLRPC.Chat chat, int i, nb7 nb7Var, int i2, final boolean z) {
        super(context);
        this.E = new va7(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = kw1Var;
        this.x = i;
        this.H = sm0Var;
        this.n = user;
        this.r = chat;
        this.d = ta7Var;
        this.G = nb7Var;
        this.f = new wa7(this, context, nb7Var);
        pb7 pb7Var = new pb7(context, nb7Var);
        this.e = pb7Var;
        qm0 c = sm0Var.c(pb7Var, null, false);
        c.q(v2e.k(nb7Var));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        pb7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && ta7Var.a != null) {
                this.e.a(0, kh6.M0(2131748282, null));
            } else if (i4 == 1 && ta7Var.b != null && !z) {
                this.e.a(1, kh6.M0(2131748286, null));
            } else {
                if (i4 == 2 && ta7Var.c != null && !z) {
                    this.e.a(2, kh6.M0(2131748285, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new xa7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, k1f.e(-1, 66, 87));
        addView(this.f, k1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new gm3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    rb7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(zc2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb7.a(boolean):void");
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
                    lb7 lb7Var = (lb7) view;
                    if (lb7Var.a == 1) {
                        lb7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
