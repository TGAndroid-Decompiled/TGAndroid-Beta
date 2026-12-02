package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class is1 extends woc {
    public final byte W;
    public final Object a0;

    public is1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final int G() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.G();
        }
    }

    @Override
    public final boolean c(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is1.c(android.view.MotionEvent):boolean");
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
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 4:
                return !((xq7) this.a0).K0(false);
            default:
                return super.d(motionEvent);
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
    public final void r(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                sfb sfbVar = (sfb) this.a0;
                if (sfbVar.d) {
                    sfbVar.A0();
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
                    ((nq2) this.a0).q1.d.g3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        wg9 wg9Var;
        switch (this.W) {
            case 4:
                xq7 xq7Var = (xq7) this.a0;
                if (xq7Var.N && TextUtils.isEmpty(xq7Var.R)) {
                    xq7Var.n0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof xg9) && (wg9Var = ((xg9) getCurrentView()).n) != null) {
                    ol.u1(wg9Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        is1 is1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                bw1Var.m1.getClass();
                bw1Var.m1.getClass();
                bw1Var.x5();
                return;
            case 1:
                ((nq2) obj).b.invalidate();
                return;
            case 2:
                cz3 cz3Var = (cz3) obj;
                is1 is1Var2 = cz3Var.l1;
                bz3 bz3Var = cz3Var.m1;
                if (bz3Var != null) {
                    bz3Var.G = is1Var2.getPositionAnimated();
                    bz3Var.invalidate();
                }
                cz3Var.b.invalidate();
                invalidate();
                cz3.y1 = is1Var2.getCurrentPosition();
                return;
            case 3:
                ((vo7) obj).b.invalidate();
                return;
            case 4:
                xq7 xq7Var = (xq7) obj;
                lq7 lq7Var = xq7Var.y;
                if (lq7Var != null && (is1Var = xq7Var.x) != null && !lq7Var.Q) {
                    int currentPosition = is1Var.getCurrentPosition();
                    float positionAnimated = xq7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    lq7 lq7Var2 = xq7Var.y;
                    if (i2 < 0) {
                        lq7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        lq7Var2.j(abs, i);
                    }
                }
                xq7Var.x1();
                int currentPosition2 = getCurrentPosition();
                xq7Var.b1(currentPosition2);
                if (currentPosition2 != xq7Var.e0) {
                    xq7Var.e0 = currentPosition2;
                    xq7Var.U0(currentPosition2);
                    xq7Var.p1(currentPosition2);
                    xq7Var.u1(currentPosition2, true);
                    xq7Var.s1(true);
                    return;
                }
                return;
            case 5:
                h98 h98Var = (h98) obj;
                float positionAnimated2 = h98Var.J.getPositionAnimated();
                h98Var.N.setSelected(positionAnimated2);
                h98Var.e.setProgressToGradient(1.0f - zze.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                h98Var.K0();
                a98 F0 = h98Var.F0();
                a61 a61Var = h98Var.R;
                if (a61Var != null && F0 != null && F0 != h98Var.S) {
                    h98Var.S = F0;
                    em4 em4Var = F0.e;
                    a61Var.i((CharSequence) em4Var.b, true, true);
                    h98Var.R.g((SpannableStringBuilder) em4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((pn8) obj).e();
                return;
            case 7:
                ((yg9) obj).b.invalidate();
                return;
            case 8:
                ((sfb) obj).b.invalidate();
                return;
            case 9:
                ((jzb) obj).e();
                return;
            default:
                ywc ywcVar = (ywc) obj;
                ywcVar.j1();
                ezc ezcVar = ywcVar.p0;
                if (ezcVar != null && ezcVar.i1) {
                    ezcVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(int i) {
        tzc tzcVar;
        switch (this.W) {
            case 10:
                ywc ywcVar = (ywc) this.a0;
                ywcVar.k0 = i;
                if (i != 1 && (tzcVar = ywcVar.o0) != null) {
                    tzcVar.b(false);
                }
                if (i == 1) {
                    ywcVar.x0.post(new gvc(ywcVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    bw1 bw1Var = (bw1) this.a0;
                    if (bw1Var.H1) {
                        bw1Var.H1 = false;
                        bw1Var.F1.h.clear();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public is1(e eVar, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
