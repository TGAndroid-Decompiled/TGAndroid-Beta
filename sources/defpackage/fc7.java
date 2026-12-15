package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class fc7 extends FrameLayout {
    public final ex3 E;
    public final ArrayList F;
    public final bc7 G;
    public final tm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final gw1 c;
    public final hb7 d;
    public final dc7 e;
    public final jb7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public fc7(Context context, gw1 gw1Var, tm0 tm0Var, hb7 hb7Var, TLRPC.User user, TLRPC.Chat chat, int i, bc7 bc7Var, int i2, final boolean z) {
        super(context);
        this.E = new ex3(this, (byte) 29);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = gw1Var;
        this.x = i;
        this.H = tm0Var;
        this.n = user;
        this.r = chat;
        this.d = hb7Var;
        this.G = bc7Var;
        this.f = new jb7(this, context, bc7Var);
        dc7 dc7Var = new dc7(context, bc7Var);
        this.e = dc7Var;
        rm0 c = tm0Var.c(dc7Var, null, false);
        c.q(u4e.k(bc7Var));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        dc7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && hb7Var.a != null) {
                this.e.a(0, ki6.M0(2131748265, null));
            } else if (i4 == 1 && hb7Var.b != null && !z) {
                this.e.a(1, ki6.M0(2131748269, null));
            } else {
                if (i4 == 2 && hb7Var.c != null && !z) {
                    this.e.a(2, ki6.M0(2131748268, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new kb7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, l3f.e(-1, 66, 87));
        addView(this.f, l3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new bi3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    fc7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(cd2.V).scaleY(1.0f);
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc7.a(boolean):void");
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
                    zb7 zb7Var = (zb7) view;
                    if (zb7Var.a == 1) {
                        zb7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
