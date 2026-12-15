package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class rs1 extends vsc {
    public final byte W;
    public final Object a0;

    public rs1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    gw1 gw1Var = (gw1) this.a0;
                    if (gw1Var.H1) {
                        gw1Var.H1 = false;
                        gw1Var.F1.h.clear();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override
    public final boolean d(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs1.d(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 4:
                jt7 jt7Var = (jt7) this.a0;
                ft7[] ft7VarArr = jt7Var.b;
                int length = ft7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        et7 et7Var = ft7VarArr[i].g;
                        if (!zs8.B(et7Var) || !et7Var.v3) {
                            i++;
                        }
                    } else if (!jt7Var.b1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override
    public final boolean g(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.g(motionEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                rjb rjbVar = (rjb) this.a0;
                if (rjbVar.d) {
                    rjbVar.A0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void t() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((ir2) this.a0).q1.d.h3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        jk9 jk9Var;
        switch (this.W) {
            case 4:
                jt7 jt7Var = (jt7) this.a0;
                if (jt7Var.N && TextUtils.isEmpty(jt7Var.R)) {
                    jt7Var.y0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof kk9) && (jk9Var = ((kk9) getCurrentView()).n) != null) {
                    bm.w1(jk9Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void w(boolean z) {
        boolean z2;
        rs1 rs1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((gw1) obj).w5();
                return;
            case 1:
                ((ir2) obj).b.invalidate();
                return;
            case 2:
                yz3 yz3Var = (yz3) obj;
                rs1 rs1Var2 = yz3Var.l1;
                xz3 xz3Var = yz3Var.m1;
                if (xz3Var != null) {
                    xz3Var.G = rs1Var2.getPositionAnimated();
                    xz3Var.invalidate();
                }
                yz3Var.b.invalidate();
                invalidate();
                yz3.y1 = rs1Var2.getCurrentPosition();
                return;
            case 3:
                ((dr7) obj).b.invalidate();
                return;
            case 4:
                jt7 jt7Var = (jt7) obj;
                xs7 xs7Var = jt7Var.y;
                if (xs7Var != null && (rs1Var = jt7Var.x) != null && !xs7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = jt7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    xs7 xs7Var2 = jt7Var.y;
                    if (i2 < 0) {
                        xs7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        xs7Var2.j(abs, i);
                    }
                }
                jt7Var.f2();
                int currentPosition2 = getCurrentPosition();
                jt7Var.E1(currentPosition2);
                if (currentPosition2 != jt7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    jt7Var.f0 = currentPosition2;
                    if (!jt7Var.g0) {
                        jt7Var.h0 = true;
                        int a0 = jt7.a0(jt7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bu7 e = bu7.e(a0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(a0);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(a0).sendRequest(tL_feed_setSelectedTab, new nx0(a0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != jt7Var.e0) {
                    jt7Var.e0 = currentPosition2;
                    jt7Var.w1(currentPosition2);
                    jt7Var.W1(currentPosition2);
                    jt7Var.c2(currentPosition2, true);
                    jt7Var.a2(true);
                    return;
                }
                return;
            case 5:
                uc8 uc8Var = (uc8) obj;
                float positionAnimated2 = uc8Var.J.getPositionAnimated();
                uc8Var.N.setSelected(positionAnimated2);
                uc8Var.e.setProgressToGradient(1.0f - c4f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                uc8Var.L0();
                nc8 G0 = uc8Var.G0();
                o61 o61Var = uc8Var.R;
                if (o61Var != null && G0 != null && G0 != uc8Var.S) {
                    uc8Var.S = G0;
                    oq4 oq4Var = G0.e;
                    o61Var.i((CharSequence) oq4Var.b, true, true);
                    uc8Var.R.g((SpannableStringBuilder) oq4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((ar8) obj).e();
                return;
            case 7:
                ((lk9) obj).b.invalidate();
                return;
            case 8:
                ((rjb) obj).b.invalidate();
                return;
            case 9:
                ((l3c) obj).e();
                return;
            default:
                z0d z0dVar = (z0d) obj;
                z0dVar.k1();
                e3d e3dVar = z0dVar.p0;
                if (e3dVar != null && e3dVar.i1) {
                    e3dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        s3d s3dVar;
        switch (this.W) {
            case 10:
                z0d z0dVar = (z0d) this.a0;
                z0dVar.k0 = i;
                if (i != 1 && (s3dVar = z0dVar.o0) != null) {
                    s3dVar.b(false);
                }
                if (i == 1) {
                    z0dVar.x0.post(new gzc(z0dVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public rs1(e eVar, Context context, rxb rxbVar, byte b) {
        super(context, rxbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
