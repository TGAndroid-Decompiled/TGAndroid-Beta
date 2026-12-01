package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class vr1 extends xnc {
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
                return !((gq7) this.a0).C0(false);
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
                yeb yebVar = (yeb) this.a0;
                if (yebVar.d) {
                    yebVar.A0();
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
                gq7 gq7Var = (gq7) this.a0;
                if (gq7Var.M && TextUtils.isEmpty(gq7Var.Q)) {
                    gq7Var.k0();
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
                ov1Var.w5();
                return;
            case 1:
                ((aq2) obj).b.invalidate();
                return;
            case 2:
                jy3 jy3Var = (jy3) obj;
                vr1 vr1Var2 = jy3Var.l1;
                iy3 iy3Var = jy3Var.m1;
                if (iy3Var != null) {
                    iy3Var.G = vr1Var2.getPositionAnimated();
                    iy3Var.invalidate();
                }
                jy3Var.b.invalidate();
                invalidate();
                jy3.y1 = vr1Var2.getCurrentPosition();
                return;
            case 3:
                ((fo7) obj).b.invalidate();
                return;
            case 4:
                gq7 gq7Var = (gq7) obj;
                up7 up7Var = gq7Var.x;
                if (up7Var != null && (vr1Var = gq7Var.w) != null && !up7Var.Q) {
                    int currentPosition = vr1Var.getCurrentPosition();
                    float positionAnimated = gq7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    up7 up7Var2 = gq7Var.x;
                    if (i2 < 0) {
                        up7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        up7Var2.j(abs, i);
                    }
                }
                gq7Var.g1();
                gq7Var.Q0(getCurrentPosition());
                return;
            case 5:
                q88 q88Var = (q88) obj;
                float positionAnimated2 = q88Var.J.getPositionAnimated();
                q88Var.N.setSelected(positionAnimated2);
                q88Var.e.setProgressToGradient(1.0f - aze.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                q88Var.J0();
                j88 E0 = q88Var.E0();
                o51 o51Var = q88Var.R;
                if (o51Var != null && E0 != null && E0 != q88Var.S) {
                    q88Var.S = E0;
                    jl4 jl4Var = E0.e;
                    o51Var.i((CharSequence) jl4Var.b, true, true);
                    q88Var.R.g((SpannableStringBuilder) jl4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((zm8) obj).e();
                return;
            case 7:
                ((ig9) obj).b.invalidate();
                return;
            case 8:
                ((yeb) obj).b.invalidate();
                return;
            case 9:
                ((oyb) obj).e();
                return;
            default:
                cwc cwcVar = (cwc) obj;
                cwcVar.i1();
                hyc hycVar = cwcVar.p0;
                if (hycVar != null && hycVar.i1) {
                    hycVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        wyc wycVar;
        switch (this.W) {
            case 10:
                cwc cwcVar = (cwc) this.a0;
                cwcVar.k0 = i;
                if (i != 1 && (wycVar = cwcVar.o0) != null) {
                    wycVar.b(false);
                }
                if (i == 1) {
                    cwcVar.x0.post(new juc(cwcVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public vr1(e eVar, Context context, ysb ysbVar, byte b) {
        super(context, ysbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
