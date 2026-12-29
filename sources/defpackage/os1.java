package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class os1 extends qjf {
    public final byte c0;
    public final Object d0;

    public os1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    yv1 yv1Var = (yv1) this.d0;
                    if (yv1Var.L1) {
                        yv1Var.L1 = false;
                        yv1Var.J1.h.clear();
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
            case 11:
                return 12;
            default:
                return super.H();
        }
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
    public final boolean d(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os1.d(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 5:
                xu7 xu7Var = (xu7) this.d0;
                tu7[] tu7VarArr = xu7Var.b;
                int length = tu7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        su7 su7Var = tu7VarArr[i].h;
                        if (!nu8.B(su7Var) || !su7Var.x3) {
                            i++;
                        }
                    } else if (!xu7Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 5:
            case 8:
                return false;
            default:
                return super.h(motionEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        switch (this.c0) {
            case 0:
                return false;
            case 3:
                cd7 cd7Var = (cd7) this.d0;
                int i = 0;
                while (true) {
                    View[] viewArr = cd7Var.f.e;
                    if (i < viewArr.length) {
                        View view = viewArr[i];
                        if (view != null) {
                            wc7 wc7Var = (wc7) view;
                            if (wc7Var.a == 0) {
                                z = wc7Var.e.i;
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
                return B(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 9:
                xjb xjbVar = (xjb) this.d0;
                if (xjbVar.d) {
                    xjbVar.B0();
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
                    ((uq2) this.d0).t1.d.j3.O(false);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                View view = this.e[0];
                if (view instanceof wc7) {
                    ((wc7) view).e.U();
                    return;
                }
                return;
        }
    }

    @Override
    public final void v() {
        zf1 zf1Var;
        switch (this.c0) {
            case 5:
                xu7 xu7Var = (xu7) this.d0;
                if (xu7Var.Q && TextUtils.isEmpty(xu7Var.U)) {
                    xu7Var.E0();
                    return;
                }
                return;
            case 8:
                if ((getCurrentView() instanceof ll9) && (zf1Var = ((ll9) getCurrentView()).n) != null) {
                    nm.x1(zf1Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void w(boolean z) {
        os1 os1Var;
        int i;
        byte b = this.c0;
        boolean z2 = false;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((yv1) obj).E5();
                return;
            case 1:
                ((uq2) obj).b.invalidate();
                return;
            case 2:
                w04 w04Var = (w04) obj;
                os1 os1Var2 = w04Var.o1;
                v04 v04Var = w04Var.p1;
                if (v04Var != null) {
                    v04Var.J = os1Var2.getPositionAnimated();
                    v04Var.invalidate();
                }
                w04Var.b.invalidate();
                invalidate();
                w04.B1 = os1Var2.getCurrentPosition();
                return;
            case 3:
                cd7 cd7Var = (cd7) obj;
                cd7Var.e.setSelectedTab(cd7Var.f.getPositionAnimated());
                View[] viewArr = this.e;
                View view = viewArr[0];
                if (view instanceof wc7) {
                    ((wc7) view).e.F();
                }
                View view2 = viewArr[1];
                if (view2 instanceof wc7) {
                    ((wc7) view2).e.F();
                    return;
                }
                return;
            case 4:
                ((ts7) obj).b.invalidate();
                return;
            case 5:
                xu7 xu7Var = (xu7) obj;
                lu7 lu7Var = xu7Var.y;
                if (lu7Var != null && (os1Var = xu7Var.x) != null && !lu7Var.T) {
                    int currentPosition = os1Var.getCurrentPosition();
                    float positionAnimated = xu7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    lu7 lu7Var2 = xu7Var.y;
                    if (i2 < 0) {
                        lu7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        lu7Var2.j(abs, i);
                    }
                }
                xu7Var.m2();
                int currentPosition2 = getCurrentPosition();
                xu7Var.J1(currentPosition2);
                if (currentPosition2 != xu7Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    xu7Var.k0 = currentPosition2;
                    if (!xu7Var.l0) {
                        xu7Var.m0 = true;
                        int h0 = xu7.h0(xu7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        }
                        rv7 e = rv7.e(h0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(h0);
                            ?? tLMethod = new TLMethod();
                            tLMethod.open_added = z2;
                            ConnectionsManager.getInstance(h0).sendRequest(tLMethod, new vx0(h0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != xu7Var.h0) {
                    xu7Var.h0 = currentPosition2;
                    xu7Var.A1(currentPosition2);
                    xu7Var.d2(currentPosition2);
                    xu7Var.j2(currentPosition2, true);
                    xu7Var.h2(true);
                    return;
                }
                return;
            case 6:
                ne8 ne8Var = (ne8) obj;
                float positionAnimated2 = ne8Var.M.getPositionAnimated();
                ne8Var.Q.setSelected(positionAnimated2);
                ne8Var.e.setProgressToGradient(1.0f - mvh.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                ne8Var.S0();
                fe8 N0 = ne8Var.N0();
                w61 w61Var = ne8Var.U;
                if (w61Var != null && N0 != null && N0 != ne8Var.V) {
                    ne8Var.V = N0;
                    kf4 kf4Var = N0.e;
                    w61Var.i((CharSequence) kf4Var.b, true, true);
                    ne8Var.U.g((SpannableStringBuilder) kf4Var.c, true);
                    return;
                }
                return;
            case 7:
                ((ns8) obj).e();
                return;
            case 8:
                ((ml9) obj).b.invalidate();
                return;
            case 9:
                ((xjb) obj).b.invalidate();
                return;
            case 10:
                ((pre) obj).e();
                return;
            default:
                wrf wrfVar = (wrf) obj;
                wrfVar.u1();
                auf aufVar = wrfVar.s0;
                if (aufVar != null && aufVar.l1) {
                    aufVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        quf qufVar;
        switch (this.c0) {
            case 11:
                wrf wrfVar = (wrf) this.d0;
                wrfVar.n0 = i;
                if (i != 1 && (qufVar = wrfVar.r0) != null) {
                    qufVar.b(false);
                }
                if (i == 1) {
                    wrfVar.A0.post(new eqf(wrfVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public os1(Object obj, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.c0 = b;
        this.d0 = obj;
    }
}
