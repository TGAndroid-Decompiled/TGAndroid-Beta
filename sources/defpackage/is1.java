package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class is1 extends xlc {
    public final byte W;
    public final Object a0;

    public is1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final void B(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    zv1 zv1Var = (zv1) this.a0;
                    if (zv1Var.H1) {
                        zv1Var.H1 = false;
                        zv1Var.F1.h.clear();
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
    public final int I() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.I();
        }
    }

    @Override
    public final boolean c(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is1.c(android.view.MotionEvent):boolean");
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
                return !((qo7) this.a0).u0(false);
            default:
                return super.f(motionEvent);
        }
    }

    @Override
    public final boolean i(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return false;
            case 4:
                return !((qo7) this.a0).u0(true);
            case 7:
                return false;
            default:
                return super.i(motionEvent);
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
    public final void t(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                wcb wcbVar = (wcb) this.a0;
                if (wcbVar.d) {
                    wcbVar.G0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((dq2) this.a0).u1.d.g3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void w() {
        fe9 fe9Var;
        switch (this.W) {
            case 4:
                qo7 qo7Var = (qo7) this.a0;
                if (qo7Var.M && TextUtils.isEmpty(qo7Var.Q)) {
                    qo7Var.j0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof ge9) && (fe9Var = ((ge9) getCurrentView()).n) != null) {
                    hm.t1(fe9Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void x(boolean z) {
        is1 is1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj;
                zv1Var.m1.getClass();
                zv1Var.m1.getClass();
                zv1Var.x5();
                return;
            case 1:
                ((dq2) obj).b.invalidate();
                return;
            case 2:
                fy3 fy3Var = (fy3) obj;
                is1 is1Var2 = fy3Var.p1;
                ey3 ey3Var = fy3Var.q1;
                if (ey3Var != null) {
                    ey3Var.G = is1Var2.getPositionAnimated();
                    ey3Var.invalidate();
                }
                fy3Var.b.invalidate();
                invalidate();
                fy3.C1 = is1Var2.getCurrentPosition();
                return;
            case 3:
                ((ym7) obj).b.invalidate();
                return;
            case 4:
                qo7 qo7Var = (qo7) obj;
                go7 go7Var = qo7Var.x;
                if (go7Var != null && (is1Var = qo7Var.w) != null && !go7Var.Q) {
                    int currentPosition = is1Var.getCurrentPosition();
                    float positionAnimated = qo7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    go7 go7Var2 = qo7Var.x;
                    if (i2 < 0) {
                        go7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        go7Var2.j(abs, i);
                    }
                }
                qo7Var.N0();
                return;
            case 5:
                p68 p68Var = (p68) obj;
                float positionAnimated2 = p68Var.J.getPositionAnimated();
                p68Var.N.setSelected(positionAnimated2);
                p68Var.e.setProgressToGradient(1.0f - owe.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                p68Var.K0();
                i68 F0 = p68Var.F0();
                c61 c61Var = p68Var.R;
                if (c61Var != null && F0 != null && F0 != p68Var.S) {
                    p68Var.S = F0;
                    pk4 pk4Var = F0.e;
                    c61Var.i((CharSequence) pk4Var.b, true, true);
                    p68Var.R.g((SpannableStringBuilder) pk4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((vk8) obj).e();
                return;
            case 7:
                ((he9) obj).b.invalidate();
                return;
            case 8:
                ((wcb) obj).b.invalidate();
                return;
            case 9:
                ((lwb) obj).e();
                return;
            default:
                ytc ytcVar = (ytc) obj;
                ytcVar.f1();
                cwc cwcVar = ytcVar.k0;
                if (cwcVar != null && cwcVar.i1) {
                    cwcVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(int i) {
        twc twcVar;
        switch (this.W) {
            case 10:
                ytc ytcVar = (ytc) this.a0;
                ytcVar.f0 = i;
                if (i != 1 && (twcVar = ytcVar.j0) != null) {
                    twcVar.b(false);
                }
                if (i == 1) {
                    ytcVar.s0.post(new gsc(ytcVar, (byte) 3));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public is1(e eVar, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
