package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class vr1 extends unc {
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
                return !((dq7) this.a0).B0(false);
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
                veb vebVar = (veb) this.a0;
                if (vebVar.d) {
                    vebVar.A0();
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
        dg9 dg9Var;
        switch (this.W) {
            case 4:
                dq7 dq7Var = (dq7) this.a0;
                if (dq7Var.M && TextUtils.isEmpty(dq7Var.Q)) {
                    dq7Var.k0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof eg9) && (dg9Var = ((eg9) getCurrentView()).n) != null) {
                    gl.u1(dg9Var);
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
                ((eo7) obj).b.invalidate();
                return;
            case 4:
                dq7 dq7Var = (dq7) obj;
                tp7 tp7Var = dq7Var.x;
                if (tp7Var != null && (vr1Var = dq7Var.w) != null && !tp7Var.Q) {
                    int currentPosition = vr1Var.getCurrentPosition();
                    float positionAnimated = dq7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    tp7 tp7Var2 = dq7Var.x;
                    if (i2 < 0) {
                        tp7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        tp7Var2.j(abs, i);
                    }
                }
                dq7Var.e1();
                dq7Var.O0(getCurrentPosition());
                return;
            case 5:
                n88 n88Var = (n88) obj;
                float positionAnimated2 = n88Var.J.getPositionAnimated();
                n88Var.N.setSelected(positionAnimated2);
                n88Var.e.setProgressToGradient(1.0f - xye.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                n88Var.J0();
                g88 E0 = n88Var.E0();
                o51 o51Var = n88Var.R;
                if (o51Var != null && E0 != null && E0 != n88Var.S) {
                    n88Var.S = E0;
                    jl4 jl4Var = E0.e;
                    o51Var.i((CharSequence) jl4Var.b, true, true);
                    n88Var.R.g((SpannableStringBuilder) jl4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((wm8) obj).e();
                return;
            case 7:
                ((fg9) obj).b.invalidate();
                return;
            case 8:
                ((veb) obj).b.invalidate();
                return;
            case 9:
                ((lyb) obj).e();
                return;
            default:
                zvc zvcVar = (zvc) obj;
                zvcVar.i1();
                eyc eycVar = zvcVar.p0;
                if (eycVar != null && eycVar.i1) {
                    eycVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        tyc tycVar;
        switch (this.W) {
            case 10:
                zvc zvcVar = (zvc) this.a0;
                zvcVar.k0 = i;
                if (i != 1 && (tycVar = zvcVar.o0) != null) {
                    tycVar.b(false);
                }
                if (i == 1) {
                    zvcVar.x0.post(new guc(zvcVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public vr1(e eVar, Context context, vsb vsbVar, byte b) {
        super(context, vsbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
