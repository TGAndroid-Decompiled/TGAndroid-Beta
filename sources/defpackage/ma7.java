package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ma7 extends FrameLayout {
    public final q97 E;
    public final ArrayList F;
    public final ia7 G;
    public final nm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final gw1 c;
    public final o97 d;
    public final ka7 e;
    public final r97 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public ma7(Context context, gw1 gw1Var, nm0 nm0Var, o97 o97Var, TLRPC.User user, TLRPC.Chat chat, int i, ia7 ia7Var, int i2, final boolean z) {
        super(context);
        this.E = new q97(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = gw1Var;
        this.x = i;
        this.H = nm0Var;
        this.n = user;
        this.r = chat;
        this.d = o97Var;
        this.G = ia7Var;
        this.f = new r97(this, context, ia7Var);
        ka7 ka7Var = new ka7(context, ia7Var);
        this.e = ka7Var;
        lm0 c = nm0Var.c(ka7Var, null, false);
        c.q(c2e.k(ia7Var));
        c.T.e = true;
        c.r(ul.M(8.0f));
        c.s(ul.M(16.0f));
        ka7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && o97Var.a != null) {
                this.e.a(0, fg6.M0(2131748291, null));
            } else if (i4 == 1 && o97Var.b != null && !z) {
                this.e.a(1, fg6.M0(2131748295, null));
            } else {
                if (i4 == 2 && o97Var.c != null && !z) {
                    this.e.a(2, fg6.M0(2131748294, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new s97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, n0f.e(-1, 66, 87));
        addView(this.f, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new cm3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    ma7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(uc2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma7.a(boolean):void");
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
                    ga7 ga7Var = (ga7) view;
                    if (ga7Var.a == 1) {
                        ga7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
