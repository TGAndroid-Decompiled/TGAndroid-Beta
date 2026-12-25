package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class si7 extends FrameLayout {
    public final x04 H;
    public final ArrayList I;
    public final oi7 J;
    public final jo0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final wx1 c;
    public final uh7 d;
    public final qi7 e;
    public final wh7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public si7(Context context, wx1 wx1Var, jo0 jo0Var, uh7 uh7Var, TLRPC.User user, TLRPC.Chat chat, int i, oi7 oi7Var, int i2, final boolean z) {
        super(context);
        this.H = new x04(this, (byte) 29);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = wx1Var;
        this.x = i;
        this.K = jo0Var;
        this.n = user;
        this.r = chat;
        this.d = uh7Var;
        this.J = oi7Var;
        this.f = new wh7(this, context, oi7Var);
        qi7 qi7Var = new qi7(context, oi7Var);
        this.e = qi7Var;
        ho0 c = jo0Var.c(qi7Var, null, false);
        c.q(che.k(oi7Var));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        qi7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && uh7Var.a != null) {
                this.e.a(0, uo6.M0(2131748186, null));
            } else if (i4 == 1 && uh7Var.b != null && !z) {
                this.e.a(1, uo6.M0(2131748190, null));
            } else {
                if (i4 == 2 && uh7Var.c != null && !z) {
                    this.e.a(2, uo6.M0(2131748189, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new xh7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, eff.e(-1, 66, 87));
        addView(this.f, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new jq3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    si7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(ff2.V).scaleY(1.0f);
    }

    public final void a(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si7.a(boolean):void");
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
                    mi7 mi7Var = (mi7) view;
                    if (mi7Var.a == 1) {
                        mi7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
