package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class ms1 extends tff {
    public final byte c0;
    public final Object d0;

    public ms1(byte b, Context context, Object obj) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms1.d(android.view.MotionEvent):boolean");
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
                st7 st7Var = (st7) this.d0;
                ot7[] ot7VarArr = st7Var.b;
                int length = ot7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        nt7 nt7Var = ot7VarArr[i].h;
                        if (!vs8.B(nt7Var) || !nt7Var.x3) {
                            i++;
                        }
                    } else if (!st7Var.f1(false)) {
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
                wb7 wb7Var = (wb7) this.d0;
                int i = 0;
                while (true) {
                    View[] viewArr = wb7Var.f.e;
                    if (i < viewArr.length) {
                        View view = viewArr[i];
                        if (view != null) {
                            qb7 qb7Var = (qb7) view;
                            if (qb7Var.a == 0) {
                                z = qb7Var.e.i;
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
                cib cibVar = (cib) this.d0;
                if (cibVar.d) {
                    cibVar.B0();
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
                    ((tq2) this.d0).t1.d.j3.O(false);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                View view = this.e[0];
                if (view instanceof qb7) {
                    ((qb7) view).e.U();
                    return;
                }
                return;
        }
    }

    @Override
    public final void v() {
        yf1 yf1Var;
        switch (this.c0) {
            case 5:
                st7 st7Var = (st7) this.d0;
                if (st7Var.Q && TextUtils.isEmpty(st7Var.U)) {
                    st7Var.E0();
                    return;
                }
                return;
            case 8:
                if ((getCurrentView() instanceof tj9) && (yf1Var = ((tj9) getCurrentView()).n) != null) {
                    nm.x1(yf1Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void w(boolean z) {
        ms1 ms1Var;
        int i;
        byte b = this.c0;
        boolean z2 = false;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((yv1) obj).E5();
                return;
            case 1:
                ((tq2) obj).b.invalidate();
                return;
            case 2:
                v04 v04Var = (v04) obj;
                ms1 ms1Var2 = v04Var.o1;
                u04 u04Var = v04Var.p1;
                if (u04Var != null) {
                    u04Var.J = ms1Var2.getPositionAnimated();
                    u04Var.invalidate();
                }
                v04Var.b.invalidate();
                invalidate();
                v04.B1 = ms1Var2.getCurrentPosition();
                return;
            case 3:
                wb7 wb7Var = (wb7) obj;
                wb7Var.e.setSelectedTab(wb7Var.f.getPositionAnimated());
                View[] viewArr = this.e;
                View view = viewArr[0];
                if (view instanceof qb7) {
                    ((qb7) view).e.F();
                }
                View view2 = viewArr[1];
                if (view2 instanceof qb7) {
                    ((qb7) view2).e.F();
                    return;
                }
                return;
            case 4:
                ((or7) obj).b.invalidate();
                return;
            case 5:
                st7 st7Var = (st7) obj;
                gt7 gt7Var = st7Var.y;
                if (gt7Var != null && (ms1Var = st7Var.x) != null && !gt7Var.T) {
                    int currentPosition = ms1Var.getCurrentPosition();
                    float positionAnimated = st7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    gt7 gt7Var2 = st7Var.y;
                    if (i2 < 0) {
                        gt7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        gt7Var2.j(abs, i);
                    }
                }
                st7Var.m2();
                int currentPosition2 = getCurrentPosition();
                st7Var.J1(currentPosition2);
                if (currentPosition2 != st7Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    st7Var.k0 = currentPosition2;
                    if (!st7Var.l0) {
                        st7Var.m0 = true;
                        int h0 = st7.h0(st7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        }
                        ju7 e = ju7.e(h0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(h0);
                            ?? tLMethod = new TLMethod();
                            tLMethod.open_added = z2;
                            ConnectionsManager.getInstance(h0).sendRequest(tLMethod, new vx0(h0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != st7Var.h0) {
                    st7Var.h0 = currentPosition2;
                    st7Var.A1(currentPosition2);
                    st7Var.d2(currentPosition2);
                    st7Var.j2(currentPosition2, true);
                    st7Var.h2(true);
                    return;
                }
                return;
            case 6:
                uc8 uc8Var = (uc8) obj;
                float positionAnimated2 = uc8Var.M.getPositionAnimated();
                uc8Var.Q.setSelected(positionAnimated2);
                uc8Var.e.setProgressToGradient(1.0f - trh.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                uc8Var.S0();
                mc8 N0 = uc8Var.N0();
                v61 v61Var = uc8Var.U;
                if (v61Var != null && N0 != null && N0 != uc8Var.V) {
                    uc8Var.V = N0;
                    jf4 jf4Var = N0.e;
                    v61Var.i((CharSequence) jf4Var.b, true, true);
                    uc8Var.U.g((SpannableStringBuilder) jf4Var.c, true);
                    return;
                }
                return;
            case 7:
                ((vq8) obj).e();
                return;
            case 8:
                ((uj9) obj).b.invalidate();
                return;
            case 9:
                ((cib) obj).b.invalidate();
                return;
            case 10:
                ((ooe) obj).e();
                return;
            default:
                cof cofVar = (cof) obj;
                cofVar.u1();
                hqf hqfVar = cofVar.s0;
                if (hqfVar != null && hqfVar.l1) {
                    hqfVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        xqf xqfVar;
        switch (this.c0) {
            case 11:
                cof cofVar = (cof) this.d0;
                cofVar.n0 = i;
                if (i != 1 && (xqfVar = cofVar.r0) != null) {
                    xqfVar.b(false);
                }
                if (i == 1) {
                    cofVar.A0.post(new kmf(cofVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ms1(Object obj, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.c0 = b;
        this.d0 = obj;
    }
}
