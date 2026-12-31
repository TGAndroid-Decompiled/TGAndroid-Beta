package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class tr1 extends urf {
    public final byte c0;
    public final Object d0;

    public tr1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override
    public final void D(View view, float f) {
        View view2;
        r15 r15Var;
        r15 r15Var2;
        lwa lwaVar;
        lwa lwaVar2;
        lwa lwaVar3;
        switch (this.c0) {
            case 9:
                zxa zxaVar = (zxa) this.d0;
                if (getMeasuredWidth() <= 0) {
                    view.setTranslationX(f);
                    return;
                }
                float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
                view.setTranslationX(((-i) * 2.0f * zxaVar.v0) + f);
                float f2 = 0.0f;
                if (i <= 0.0f) {
                    f2 = view.getMeasuredWidth();
                }
                view.setPivotX(f2);
                view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
                view.setScaleX(1.0f - Math.abs(0.25f * i));
                view.setRotationY(i * 10.0f);
                if (view instanceof FrameLayout) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() > 0) {
                        view2 = frameLayout.getChildAt(0);
                        r15Var = zxaVar.W1;
                        if (r15Var != null && view2 == r15Var.S1 && (lwaVar3 = r15Var.Y1) != null) {
                            lwaVar3.invalidate();
                        }
                        if (view2 == zxaVar.S1 && (lwaVar2 = zxaVar.Y1) != null) {
                            lwaVar2.invalidate();
                        }
                        r15Var2 = zxaVar.X1;
                        if (r15Var2 == null && view2 == r15Var2.S1 && (lwaVar = r15Var2.Y1) != null) {
                            lwaVar.invalidate();
                            return;
                        }
                        return;
                    }
                }
                view2 = null;
                r15Var = zxaVar.W1;
                if (r15Var != null) {
                    lwaVar3.invalidate();
                }
                if (view2 == zxaVar.S1) {
                    lwaVar2.invalidate();
                }
                r15Var2 = zxaVar.X1;
                if (r15Var2 == null) {
                    return;
                }
                return;
            default:
                super.D(view, f);
                return;
        }
    }

    @Override
    public final void E() {
        switch (this.c0) {
            case 9:
                super.E();
                int i = this.b;
                zxa zxaVar = (zxa) this.d0;
                boolean z = false;
                if (i != zxaVar.C1(false)) {
                    if (this.b > zxaVar.C1(false)) {
                        z = true;
                    }
                    pm.h3(new xw7(this, z, (byte) 17));
                    return;
                }
                return;
            default:
                super.E();
                return;
        }
    }

    @Override
    public final int F() {
        switch (this.c0) {
            case 12:
                return 12;
            default:
                return super.F();
        }
    }

    @Override
    public final boolean c(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr1.c(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        switch (this.c0) {
            case 5:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 5:
                rq7 rq7Var = (rq7) this.d0;
                nq7[] nq7VarArr = rq7Var.b;
                int length = nq7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        mq7 mq7Var = nq7VarArr[i].h;
                        if (!qp8.B(mq7Var) || !mq7Var.x3) {
                            i++;
                        }
                    } else if (!rq7Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.d(motionEvent);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.c0) {
            case 9:
                canvas.save();
                zxa zxaVar = (zxa) this.d0;
                canvas.clipRect(zxaVar.v0, -getHeight(), getWidth() - zxaVar.v0, getHeight() << 1);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 5:
            case 8:
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override
    public final float getAvailableTranslationX() {
        switch (this.c0) {
            case 9:
                return Math.max(1, getMeasuredWidth() - (((zxa) this.d0).v0 << 1));
            default:
                return super.getAvailableTranslationX();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        switch (this.c0) {
            case 0:
                return false;
            case 3:
                y87 y87Var = (y87) this.d0;
                int i = 0;
                while (true) {
                    View[] viewArr = y87Var.f.e;
                    if (i < viewArr.length) {
                        View view = viewArr[i];
                        if (view != null) {
                            s87 s87Var = (s87) view;
                            if (s87Var.a == 0) {
                                z = s87Var.e.i;
                            }
                        }
                        i++;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    return false;
                }
                return z(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void r(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 10:
                tcb tcbVar = (tcb) this.d0;
                if (tcbVar.d) {
                    tcbVar.A0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void s() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((fp2) this.d0).t1.d.j3.O(false);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                View view = this.e[0];
                if (view instanceof s87) {
                    ((s87) view).e.U();
                    return;
                }
                return;
        }
    }

    @Override
    public final void t() {
        kf1 kf1Var;
        switch (this.c0) {
            case 5:
                rq7 rq7Var = (rq7) this.d0;
                if (rq7Var.Q && TextUtils.isEmpty(rq7Var.U)) {
                    rq7Var.D0();
                    return;
                }
                return;
            case 8:
                if ((getCurrentView() instanceof ag9) && (kf1Var = ((ag9) getCurrentView()).n) != null) {
                    pm.x1(kf1Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u(boolean z) {
        tr1 tr1Var;
        int i;
        byte b = this.c0;
        boolean z2 = false;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((wu1) obj).E5();
                return;
            case 1:
                ((fp2) obj).b.invalidate();
                return;
            case 2:
                fz3 fz3Var = (fz3) obj;
                tr1 tr1Var2 = fz3Var.o1;
                ez3 ez3Var = fz3Var.p1;
                if (ez3Var != null) {
                    ez3Var.J = tr1Var2.getPositionAnimated();
                    ez3Var.invalidate();
                }
                fz3Var.b.invalidate();
                invalidate();
                fz3.B1 = tr1Var2.getCurrentPosition();
                return;
            case 3:
                y87 y87Var = (y87) obj;
                y87Var.e.setSelectedTab(y87Var.f.getPositionAnimated());
                View[] viewArr = this.e;
                View view = viewArr[0];
                if (view instanceof s87) {
                    ((s87) view).e.F();
                }
                View view2 = viewArr[1];
                if (view2 instanceof s87) {
                    ((s87) view2).e.F();
                    return;
                }
                return;
            case 4:
                ((no7) obj).b.invalidate();
                return;
            case 5:
                rq7 rq7Var = (rq7) obj;
                fq7 fq7Var = rq7Var.y;
                if (fq7Var != null && (tr1Var = rq7Var.x) != null && !fq7Var.T) {
                    int currentPosition = tr1Var.getCurrentPosition();
                    float positionAnimated = rq7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    fq7 fq7Var2 = rq7Var.y;
                    if (i2 < 0) {
                        fq7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        fq7Var2.j(abs, i);
                    }
                }
                rq7Var.m2();
                int currentPosition2 = getCurrentPosition();
                rq7Var.J1(currentPosition2);
                if (currentPosition2 != rq7Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    rq7Var.k0 = currentPosition2;
                    if (!rq7Var.l0) {
                        rq7Var.m0 = true;
                        int e0 = rq7.e0(rq7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        }
                        ir7 e = ir7.e(e0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(e0);
                            ?? tLMethod = new TLMethod();
                            tLMethod.open_added = z2;
                            ConnectionsManager.getInstance(e0).sendRequest(tLMethod, new kx0(e0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != rq7Var.h0) {
                    rq7Var.h0 = currentPosition2;
                    rq7Var.A1(currentPosition2);
                    rq7Var.d2(currentPosition2);
                    rq7Var.j2(currentPosition2, true);
                    rq7Var.h2(true);
                    return;
                }
                return;
            case 6:
                w98 w98Var = (w98) obj;
                float positionAnimated2 = w98Var.M.getPositionAnimated();
                w98Var.Q.setSelected(positionAnimated2);
                w98Var.e.setProgressToGradient(1.0f - o3i.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                w98Var.S0();
                o98 N0 = w98Var.N0();
                k61 k61Var = w98Var.U;
                if (k61Var != null && N0 != null && N0 != w98Var.V) {
                    w98Var.V = N0;
                    nw3 nw3Var = N0.e;
                    k61Var.i((CharSequence) nw3Var.b, true, true);
                    w98Var.U.g((SpannableStringBuilder) nw3Var.c, true);
                    return;
                }
                return;
            case 7:
                ((sn8) obj).e();
                return;
            case 8:
                ((bg9) obj).b.invalidate();
                return;
            case 9:
            default:
                return;
            case 10:
                ((tcb) obj).b.invalidate();
                return;
            case 11:
                ((l0f) obj).e();
                return;
            case 12:
                wzf wzfVar = (wzf) obj;
                wzfVar.u1();
                y1g y1gVar = wzfVar.s0;
                if (y1gVar != null && y1gVar.l1) {
                    y1gVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(int i) {
        o2g o2gVar;
        switch (this.c0) {
            case 12:
                wzf wzfVar = (wzf) this.d0;
                wzfVar.n0 = i;
                if (i != 1 && (o2gVar = wzfVar.r0) != null) {
                    o2gVar.b(false);
                }
                if (i == 1) {
                    wzfVar.A0.post(new hyf(wzfVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    wu1 wu1Var = (wu1) this.d0;
                    if (wu1Var.L1) {
                        wu1Var.L1 = false;
                        wu1Var.J1.h.clear();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public tr1(Object obj, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.c0 = b;
        this.d0 = obj;
    }
}
