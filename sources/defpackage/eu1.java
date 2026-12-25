package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_feed_setSelectedTab;
import org.telegram.ui.ActionBar.e;
public final class eu1 extends o4d {
    public final byte c0;
    public final Object d0;

    public eu1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    wx1 wx1Var = (wx1) this.d0;
                    if (wx1Var.L1) {
                        wx1Var.L1 = false;
                        wx1Var.J1.h.clear();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu1.f(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 4:
                o08 o08Var = (o08) this.d0;
                k08[] k08VarArr = o08Var.b;
                int length = k08VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        j08 j08Var = k08VarArr[i].h;
                        if (!k09.B(j08Var) || !j08Var.x3) {
                            i++;
                        }
                    } else if (!o08Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.h(motionEvent);
        }
    }

    @Override
    public final boolean i(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.i(motionEvent);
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
                ysb ysbVar = (ysb) this.d0;
                if (ysbVar.d) {
                    ysbVar.B0();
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
                    ((ot2) this.d0).t1.d.j3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        es9 es9Var;
        switch (this.c0) {
            case 4:
                o08 o08Var = (o08) this.d0;
                if (o08Var.Q && TextUtils.isEmpty(o08Var.U)) {
                    o08Var.E0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof fs9) && (es9Var = ((fs9) getCurrentView()).n) != null) {
                    cn.x1(es9Var);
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
        eu1 eu1Var;
        int i;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((wx1) obj).D5();
                return;
            case 1:
                ((ot2) obj).b.invalidate();
                return;
            case 2:
                b44 b44Var = (b44) obj;
                eu1 eu1Var2 = b44Var.o1;
                a44 a44Var = b44Var.p1;
                if (a44Var != null) {
                    a44Var.J = eu1Var2.getPositionAnimated();
                    a44Var.invalidate();
                }
                b44Var.b.invalidate();
                invalidate();
                b44.B1 = eu1Var2.getCurrentPosition();
                return;
            case 3:
                ((jy7) obj).b.invalidate();
                return;
            case 4:
                o08 o08Var = (o08) obj;
                c08 c08Var = o08Var.y;
                if (c08Var != null && (eu1Var = o08Var.x) != null && !c08Var.T) {
                    int currentPosition = eu1Var.getCurrentPosition();
                    float positionAnimated = o08Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    c08 c08Var2 = o08Var.y;
                    if (i2 < 0) {
                        c08Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        c08Var2.j(abs, i);
                    }
                }
                o08Var.m2();
                int currentPosition2 = getCurrentPosition();
                o08Var.J1(currentPosition2);
                if (currentPosition2 != o08Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    o08Var.k0 = currentPosition2;
                    if (!o08Var.l0) {
                        o08Var.m0 = true;
                        int g0 = o08.g0(o08Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        g18 e = g18.e(g0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(g0);
                            TLMethod_feed_setSelectedTab tLMethod_feed_setSelectedTab = new TLMethod_feed_setSelectedTab();
                            tLMethod_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(g0).sendRequest(tLMethod_feed_setSelectedTab, new zy0(g0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != o08Var.h0) {
                    o08Var.h0 = currentPosition2;
                    o08Var.A1(currentPosition2);
                    o08Var.d2(currentPosition2);
                    o08Var.j2(currentPosition2, true);
                    o08Var.h2(true);
                    return;
                }
                return;
            case 5:
                ck8 ck8Var = (ck8) obj;
                float positionAnimated2 = ck8Var.M.getPositionAnimated();
                ck8Var.Q.setSelected(positionAnimated2);
                ck8Var.e.setProgressToGradient(1.0f - igf.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                ck8Var.S0();
                vj8 N0 = ck8Var.N0();
                d81 d81Var = ck8Var.U;
                if (d81Var != null && N0 != null && N0 != ck8Var.V) {
                    ck8Var.V = N0;
                    yi4 yi4Var = N0.e;
                    d81Var.i((CharSequence) yi4Var.b, true, true);
                    ck8Var.U.g((SpannableStringBuilder) yi4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((ky8) obj).e();
                return;
            case 7:
                ((gs9) obj).b.invalidate();
                return;
            case 8:
                ((ysb) obj).b.invalidate();
                return;
            case 9:
                ((adc) obj).e();
                return;
            default:
                ycd ycdVar = (ycd) obj;
                ycdVar.u1();
                dfd dfdVar = ycdVar.s0;
                if (dfdVar != null && dfdVar.l1) {
                    dfdVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        ufd ufdVar;
        switch (this.c0) {
            case 10:
                ycd ycdVar = (ycd) this.d0;
                ycdVar.n0 = i;
                if (i != 1 && (ufdVar = ycdVar.r0) != null) {
                    ufdVar.b(false);
                }
                if (i == 1) {
                    ycdVar.A0.post(new gbd(ycdVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public eu1(e eVar, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
