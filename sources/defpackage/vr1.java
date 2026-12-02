package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class vr1 extends boc {
    public final byte W;
    public final Object a0;

    public vr1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    ov1 ov1Var = (ov1) this.a0;
                    if (ov1Var.H1) {
                        ov1Var.H1 = false;
                        ov1Var.F1.h.clear();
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
    public final boolean c(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr1.c(android.view.MotionEvent):boolean");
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
                return !((hq7) this.a0).J0(false);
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
                zeb zebVar = (zeb) this.a0;
                if (zebVar.d) {
                    zebVar.A0();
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
                    ((aq2) this.a0).q1.d.g3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        gg9 gg9Var;
        switch (this.W) {
            case 4:
                hq7 hq7Var = (hq7) this.a0;
                if (hq7Var.N && TextUtils.isEmpty(hq7Var.R)) {
                    hq7Var.n0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof hg9) && (gg9Var = ((hg9) getCurrentView()).n) != null) {
                    gl.u1(gg9Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        vr1 vr1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj;
                ov1Var.m1.getClass();
                ov1Var.m1.getClass();
                ov1Var.x5();
                return;
            case 1:
                ((aq2) obj).b.invalidate();
                return;
            case 2:
                iy3 iy3Var = (iy3) obj;
                vr1 vr1Var2 = iy3Var.l1;
                hy3 hy3Var = iy3Var.m1;
                if (hy3Var != null) {
                    hy3Var.G = vr1Var2.getPositionAnimated();
                    hy3Var.invalidate();
                }
                iy3Var.b.invalidate();
                invalidate();
                iy3.y1 = vr1Var2.getCurrentPosition();
                return;
            case 3:
                ((fo7) obj).b.invalidate();
                return;
            case 4:
                hq7 hq7Var = (hq7) obj;
                vp7 vp7Var = hq7Var.y;
                if (vp7Var != null && (vr1Var = hq7Var.x) != null && !vp7Var.Q) {
                    int currentPosition = vr1Var.getCurrentPosition();
                    float positionAnimated = hq7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    vp7 vp7Var2 = hq7Var.y;
                    if (i2 < 0) {
                        vp7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        vp7Var2.j(abs, i);
                    }
                }
                hq7Var.w1();
                int currentPosition2 = getCurrentPosition();
                hq7Var.a1(currentPosition2);
                if (currentPosition2 != hq7Var.e0) {
                    hq7Var.e0 = currentPosition2;
                    hq7Var.T0(currentPosition2);
                    hq7Var.o1(currentPosition2);
                    hq7Var.t1(currentPosition2, true);
                    return;
                }
                return;
            case 5:
                r88 r88Var = (r88) obj;
                float positionAnimated2 = r88Var.J.getPositionAnimated();
                r88Var.N.setSelected(positionAnimated2);
                r88Var.e.setProgressToGradient(1.0f - bze.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                r88Var.K0();
                k88 F0 = r88Var.F0();
                o51 o51Var = r88Var.R;
                if (o51Var != null && F0 != null && F0 != r88Var.S) {
                    r88Var.S = F0;
                    jl4 jl4Var = F0.e;
                    o51Var.i((CharSequence) jl4Var.b, true, true);
                    r88Var.R.g((SpannableStringBuilder) jl4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((an8) obj).e();
                return;
            case 7:
                ((ig9) obj).b.invalidate();
                return;
            case 8:
                ((zeb) obj).b.invalidate();
                return;
            case 9:
                ((qyb) obj).e();
                return;
            default:
                dwc dwcVar = (dwc) obj;
                dwcVar.j1();
                iyc iycVar = dwcVar.p0;
                if (iycVar != null && iycVar.i1) {
                    iycVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        yyc yycVar;
        switch (this.W) {
            case 10:
                dwc dwcVar = (dwc) this.a0;
                dwcVar.k0 = i;
                if (i != 1 && (yycVar = dwcVar.o0) != null) {
                    yycVar.b(false);
                }
                if (i == 1) {
                    dwcVar.x0.post(new luc(dwcVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public vr1(e eVar, Context context, atb atbVar, byte b) {
        super(context, atbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
