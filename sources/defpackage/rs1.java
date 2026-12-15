package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class rs1 extends htc {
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
                pt7 pt7Var = (pt7) this.a0;
                lt7[] lt7VarArr = pt7Var.b;
                int length = lt7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        kt7 kt7Var = lt7VarArr[i].g;
                        if (!ft8.B(kt7Var) || !kt7Var.v3) {
                            i++;
                        }
                    } else if (!pt7Var.b1(false)) {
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
                dkb dkbVar = (dkb) this.a0;
                if (dkbVar.d) {
                    dkbVar.A0();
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
        pk9 pk9Var;
        switch (this.W) {
            case 4:
                pt7 pt7Var = (pt7) this.a0;
                if (pt7Var.N && TextUtils.isEmpty(pt7Var.R)) {
                    pt7Var.y0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof qk9) && (pk9Var = ((qk9) getCurrentView()).n) != null) {
                    bm.w1(pk9Var);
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
                ((jr7) obj).b.invalidate();
                return;
            case 4:
                pt7 pt7Var = (pt7) obj;
                dt7 dt7Var = pt7Var.y;
                if (dt7Var != null && (rs1Var = pt7Var.x) != null && !dt7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = pt7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    dt7 dt7Var2 = pt7Var.y;
                    if (i2 < 0) {
                        dt7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        dt7Var2.j(abs, i);
                    }
                }
                pt7Var.f2();
                int currentPosition2 = getCurrentPosition();
                pt7Var.E1(currentPosition2);
                if (currentPosition2 != pt7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    pt7Var.f0 = currentPosition2;
                    if (!pt7Var.g0) {
                        pt7Var.h0 = true;
                        int a0 = pt7.a0(pt7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        hu7 e = hu7.e(a0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(a0);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(a0).sendRequest(tL_feed_setSelectedTab, new nx0(a0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != pt7Var.e0) {
                    pt7Var.e0 = currentPosition2;
                    pt7Var.w1(currentPosition2);
                    pt7Var.W1(currentPosition2);
                    pt7Var.c2(currentPosition2, true);
                    pt7Var.a2(true);
                    return;
                }
                return;
            case 5:
                ad8 ad8Var = (ad8) obj;
                float positionAnimated2 = ad8Var.J.getPositionAnimated();
                ad8Var.N.setSelected(positionAnimated2);
                ad8Var.e.setProgressToGradient(1.0f - q4f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                ad8Var.L0();
                tc8 G0 = ad8Var.G0();
                o61 o61Var = ad8Var.R;
                if (o61Var != null && G0 != null && G0 != ad8Var.S) {
                    ad8Var.S = G0;
                    rq4 rq4Var = G0.e;
                    o61Var.i((CharSequence) rq4Var.b, true, true);
                    ad8Var.R.g((SpannableStringBuilder) rq4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((gr8) obj).e();
                return;
            case 7:
                ((rk9) obj).b.invalidate();
                return;
            case 8:
                ((dkb) obj).b.invalidate();
                return;
            case 9:
                ((w3c) obj).e();
                return;
            default:
                m1d m1dVar = (m1d) obj;
                m1dVar.k1();
                r3d r3dVar = m1dVar.p0;
                if (r3dVar != null && r3dVar.i1) {
                    r3dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        g4d g4dVar;
        switch (this.W) {
            case 10:
                m1d m1dVar = (m1d) this.a0;
                m1dVar.k0 = i;
                if (i != 1 && (g4dVar = m1dVar.o0) != null) {
                    g4dVar.b(false);
                }
                if (i == 1) {
                    m1dVar.x0.post(new tzc(m1dVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public rs1(e eVar, Context context, cyb cybVar, byte b) {
        super(context, cybVar);
        this.W = b;
        this.a0 = eVar;
    }
}
