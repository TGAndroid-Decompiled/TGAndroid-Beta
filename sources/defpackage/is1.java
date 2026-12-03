package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class is1 extends voc {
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
                return !((wq7) this.a0).K0(false);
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
                rfb rfbVar = (rfb) this.a0;
                if (rfbVar.d) {
                    rfbVar.A0();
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
        vg9 vg9Var;
        switch (this.W) {
            case 4:
                wq7 wq7Var = (wq7) this.a0;
                if (wq7Var.N && TextUtils.isEmpty(wq7Var.R)) {
                    wq7Var.n0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof wg9) && (vg9Var = ((wg9) getCurrentView()).n) != null) {
                    ol.u1(vg9Var);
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
                ((uo7) obj).b.invalidate();
                return;
            case 4:
                wq7 wq7Var = (wq7) obj;
                kq7 kq7Var = wq7Var.y;
                if (kq7Var != null && (is1Var = wq7Var.x) != null && !kq7Var.Q) {
                    int currentPosition = is1Var.getCurrentPosition();
                    float positionAnimated = wq7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    kq7 kq7Var2 = wq7Var.y;
                    if (i2 < 0) {
                        kq7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        kq7Var2.j(abs, i);
                    }
                }
                wq7Var.x1();
                int currentPosition2 = getCurrentPosition();
                wq7Var.b1(currentPosition2);
                if (currentPosition2 != wq7Var.e0) {
                    wq7Var.e0 = currentPosition2;
                    wq7Var.U0(currentPosition2);
                    wq7Var.p1(currentPosition2);
                    wq7Var.u1(currentPosition2, true);
                    wq7Var.s1(true);
                    return;
                }
                return;
            case 5:
                g98 g98Var = (g98) obj;
                float positionAnimated2 = g98Var.J.getPositionAnimated();
                g98Var.N.setSelected(positionAnimated2);
                g98Var.e.setProgressToGradient(1.0f - yze.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                g98Var.K0();
                z88 F0 = g98Var.F0();
                a61 a61Var = g98Var.R;
                if (a61Var != null && F0 != null && F0 != g98Var.S) {
                    g98Var.S = F0;
                    dm4 dm4Var = F0.e;
                    a61Var.i((CharSequence) dm4Var.b, true, true);
                    g98Var.R.g((SpannableStringBuilder) dm4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((on8) obj).e();
                return;
            case 7:
                ((xg9) obj).b.invalidate();
                return;
            case 8:
                ((rfb) obj).b.invalidate();
                return;
            case 9:
                ((izb) obj).e();
                return;
            default:
                xwc xwcVar = (xwc) obj;
                xwcVar.j1();
                dzc dzcVar = xwcVar.p0;
                if (dzcVar != null && dzcVar.i1) {
                    dzcVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(int i) {
        szc szcVar;
        switch (this.W) {
            case 10:
                xwc xwcVar = (xwc) this.a0;
                xwcVar.k0 = i;
                if (i != 1 && (szcVar = xwcVar.o0) != null) {
                    szcVar.b(false);
                }
                if (i == 1) {
                    xwcVar.x0.post(new fvc(xwcVar, (byte) 9));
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

    public is1(e eVar, Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
