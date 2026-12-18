package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class jt1 extends p3d {
    public final byte c0;
    public final Object d0;

    public jt1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    zw1 zw1Var = (zw1) this.d0;
                    if (zw1Var.K1) {
                        zw1Var.K1 = false;
                        zw1Var.I1.h.clear();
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
        switch (this.c0) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        switch (this.c0) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override
    public final boolean f(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt1.f(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean i(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 4:
                pz7 pz7Var = (pz7) this.d0;
                lz7[] lz7VarArr = pz7Var.b;
                int length = lz7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        kz7 kz7Var = lz7VarArr[i].g;
                        if (!wz8.B(kz7Var) || !kz7Var.y3) {
                            i++;
                        }
                    } else if (!pz7Var.i1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override
    public final boolean j(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.j(motionEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 8:
                urb urbVar = (urb) this.d0;
                if (urbVar.d) {
                    urbVar.A0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((ns2) this.d0).t1.d.k3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        mr9 mr9Var;
        switch (this.c0) {
            case 4:
                pz7 pz7Var = (pz7) this.d0;
                if (pz7Var.Q && TextUtils.isEmpty(pz7Var.U)) {
                    pz7Var.F0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof nr9) && (mr9Var = ((nr9) getCurrentView()).n) != null) {
                    cm.w1(mr9Var);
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
        jt1 jt1Var;
        int i;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((zw1) obj).D5();
                return;
            case 1:
                ((ns2) obj).b.invalidate();
                return;
            case 2:
                v24 v24Var = (v24) obj;
                jt1 jt1Var2 = v24Var.o1;
                u24 u24Var = v24Var.p1;
                if (u24Var != null) {
                    u24Var.J = jt1Var2.getPositionAnimated();
                    u24Var.invalidate();
                }
                v24Var.b.invalidate();
                invalidate();
                v24.B1 = jt1Var2.getCurrentPosition();
                return;
            case 3:
                ((mx7) obj).b.invalidate();
                return;
            case 4:
                pz7 pz7Var = (pz7) obj;
                dz7 dz7Var = pz7Var.y;
                if (dz7Var != null && (jt1Var = pz7Var.x) != null && !dz7Var.T) {
                    int currentPosition = jt1Var.getCurrentPosition();
                    float positionAnimated = pz7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    dz7 dz7Var2 = pz7Var.y;
                    if (i2 < 0) {
                        dz7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        dz7Var2.j(abs, i);
                    }
                }
                pz7Var.m2();
                int currentPosition2 = getCurrentPosition();
                pz7Var.L1(currentPosition2);
                if (currentPosition2 != pz7Var.i0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    pz7Var.i0 = currentPosition2;
                    if (!pz7Var.j0) {
                        pz7Var.k0 = true;
                        int g0 = pz7.g0(pz7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        h08 e = h08.e(g0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(g0);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(g0).sendRequest(tL_feed_setSelectedTab, new by0(g0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != pz7Var.h0) {
                    pz7Var.h0 = currentPosition2;
                    pz7Var.D1(currentPosition2);
                    pz7Var.d2(currentPosition2);
                    pz7Var.j2(currentPosition2, true);
                    pz7Var.h2(true);
                    return;
                }
                return;
            case 5:
                qj8 qj8Var = (qj8) obj;
                float positionAnimated2 = qj8Var.M.getPositionAnimated();
                qj8Var.Q.setSelected(positionAnimated2);
                qj8Var.e.setProgressToGradient(1.0f - dff.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                qj8Var.S0();
                jj8 N0 = qj8Var.N0();
                f71 f71Var = qj8Var.U;
                if (f71Var != null && N0 != null && N0 != qj8Var.V) {
                    qj8Var.V = N0;
                    bb4 bb4Var = N0.e;
                    f71Var.i((CharSequence) bb4Var.b, true, true);
                    qj8Var.U.g((SpannableStringBuilder) bb4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((xx8) obj).e();
                return;
            case 7:
                ((or9) obj).b.invalidate();
                return;
            case 8:
                ((urb) obj).b.invalidate();
                return;
            case 9:
                ((ecc) obj).e();
                return;
            default:
                vbd vbdVar = (vbd) obj;
                vbdVar.r1();
                zdd zddVar = vbdVar.s0;
                if (zddVar != null && zddVar.l1) {
                    zddVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        ped pedVar;
        switch (this.c0) {
            case 10:
                vbd vbdVar = (vbd) this.d0;
                vbdVar.n0 = i;
                if (i != 1 && (pedVar = vbdVar.r0) != null) {
                    pedVar.b(false);
                }
                if (i == 1) {
                    vbdVar.A0.post(new dad(vbdVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public jt1(e eVar, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
