package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class rs1 extends ftc {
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
                nt7 nt7Var = (nt7) this.a0;
                jt7[] jt7VarArr = nt7Var.b;
                int length = jt7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        it7 it7Var = jt7VarArr[i].g;
                        if (!dt8.B(it7Var) || !it7Var.v3) {
                            i++;
                        }
                    } else if (!nt7Var.b1(false)) {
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
                bkb bkbVar = (bkb) this.a0;
                if (bkbVar.d) {
                    bkbVar.A0();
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
        nk9 nk9Var;
        switch (this.W) {
            case 4:
                nt7 nt7Var = (nt7) this.a0;
                if (nt7Var.N && TextUtils.isEmpty(nt7Var.R)) {
                    nt7Var.y0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof ok9) && (nk9Var = ((ok9) getCurrentView()).n) != null) {
                    bm.w1(nk9Var);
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
                b04 b04Var = (b04) obj;
                rs1 rs1Var2 = b04Var.l1;
                a04 a04Var = b04Var.m1;
                if (a04Var != null) {
                    a04Var.G = rs1Var2.getPositionAnimated();
                    a04Var.invalidate();
                }
                b04Var.b.invalidate();
                invalidate();
                b04.y1 = rs1Var2.getCurrentPosition();
                return;
            case 3:
                ((hr7) obj).b.invalidate();
                return;
            case 4:
                nt7 nt7Var = (nt7) obj;
                bt7 bt7Var = nt7Var.y;
                if (bt7Var != null && (rs1Var = nt7Var.x) != null && !bt7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = nt7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    bt7 bt7Var2 = nt7Var.y;
                    if (i2 < 0) {
                        bt7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        bt7Var2.j(abs, i);
                    }
                }
                nt7Var.f2();
                int currentPosition2 = getCurrentPosition();
                nt7Var.E1(currentPosition2);
                if (currentPosition2 != nt7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    nt7Var.f0 = currentPosition2;
                    if (!nt7Var.g0) {
                        nt7Var.h0 = true;
                        int a0 = nt7.a0(nt7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fu7 e = fu7.e(a0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(a0);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(a0).sendRequest(tL_feed_setSelectedTab, new nx0(a0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != nt7Var.e0) {
                    nt7Var.e0 = currentPosition2;
                    nt7Var.w1(currentPosition2);
                    nt7Var.W1(currentPosition2);
                    nt7Var.c2(currentPosition2, true);
                    nt7Var.a2(true);
                    return;
                }
                return;
            case 5:
                yc8 yc8Var = (yc8) obj;
                float positionAnimated2 = yc8Var.J.getPositionAnimated();
                yc8Var.N.setSelected(positionAnimated2);
                yc8Var.e.setProgressToGradient(1.0f - o4f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                yc8Var.L0();
                rc8 G0 = yc8Var.G0();
                o61 o61Var = yc8Var.R;
                if (o61Var != null && G0 != null && G0 != yc8Var.S) {
                    yc8Var.S = G0;
                    rq4 rq4Var = G0.e;
                    o61Var.i((CharSequence) rq4Var.b, true, true);
                    yc8Var.R.g((SpannableStringBuilder) rq4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((er8) obj).e();
                return;
            case 7:
                ((pk9) obj).b.invalidate();
                return;
            case 8:
                ((bkb) obj).b.invalidate();
                return;
            case 9:
                ((u3c) obj).e();
                return;
            default:
                k1d k1dVar = (k1d) obj;
                k1dVar.k1();
                p3d p3dVar = k1dVar.p0;
                if (p3dVar != null && p3dVar.i1) {
                    p3dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        e4d e4dVar;
        switch (this.W) {
            case 10:
                k1d k1dVar = (k1d) this.a0;
                k1dVar.k0 = i;
                if (i != 1 && (e4dVar = k1dVar.o0) != null) {
                    e4dVar.b(false);
                }
                if (i == 1) {
                    k1dVar.x0.post(new rzc(k1dVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public rs1(e eVar, Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.W = b;
        this.a0 = eVar;
    }
}
