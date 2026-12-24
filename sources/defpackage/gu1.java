package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_feed_setSelectedTab;
import org.telegram.ui.ActionBar.e;
public final class gu1 extends z5d {
    public final byte c0;
    public final Object d0;

    public gu1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    yx1 yx1Var = (yx1) this.d0;
                    if (yx1Var.L1) {
                        yx1Var.L1 = false;
                        yx1Var.J1.h.clear();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu1.f(android.view.MotionEvent):boolean");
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
                c18 c18Var = (c18) this.d0;
                y08[] y08VarArr = c18Var.b;
                int length = y08VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        x08 x08Var = y08VarArr[i].h;
                        if (!j19.B(x08Var) || !x08Var.x3) {
                            i++;
                        }
                    } else if (!c18Var.f1(false)) {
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
                wtb wtbVar = (wtb) this.d0;
                if (wtbVar.d) {
                    wtbVar.B0();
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
                    ((qt2) this.d0).t1.d.j3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        et9 et9Var;
        switch (this.c0) {
            case 4:
                c18 c18Var = (c18) this.d0;
                if (c18Var.Q && TextUtils.isEmpty(c18Var.U)) {
                    c18Var.E0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof ft9) && (et9Var = ((ft9) getCurrentView()).n) != null) {
                    cn.x1(et9Var);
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
        gu1 gu1Var;
        int i;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((yx1) obj).D5();
                return;
            case 1:
                ((qt2) obj).b.invalidate();
                return;
            case 2:
                d44 d44Var = (d44) obj;
                gu1 gu1Var2 = d44Var.o1;
                c44 c44Var = d44Var.p1;
                if (c44Var != null) {
                    c44Var.J = gu1Var2.getPositionAnimated();
                    c44Var.invalidate();
                }
                d44Var.b.invalidate();
                invalidate();
                d44.B1 = gu1Var2.getCurrentPosition();
                return;
            case 3:
                ((xy7) obj).b.invalidate();
                return;
            case 4:
                c18 c18Var = (c18) obj;
                q08 q08Var = c18Var.y;
                if (q08Var != null && (gu1Var = c18Var.x) != null && !q08Var.T) {
                    int currentPosition = gu1Var.getCurrentPosition();
                    float positionAnimated = c18Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    q08 q08Var2 = c18Var.y;
                    if (i2 < 0) {
                        q08Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        q08Var2.j(abs, i);
                    }
                }
                c18Var.m2();
                int currentPosition2 = getCurrentPosition();
                c18Var.J1(currentPosition2);
                if (currentPosition2 != c18Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    c18Var.k0 = currentPosition2;
                    if (!c18Var.l0) {
                        c18Var.m0 = true;
                        int g0 = c18.g0(c18Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        u18 e = u18.e(g0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(g0);
                            TLMethod_feed_setSelectedTab tLMethod_feed_setSelectedTab = new TLMethod_feed_setSelectedTab();
                            tLMethod_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(g0).sendRequest(tLMethod_feed_setSelectedTab, new az0(g0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != c18Var.h0) {
                    c18Var.h0 = currentPosition2;
                    c18Var.A1(currentPosition2);
                    c18Var.d2(currentPosition2);
                    c18Var.j2(currentPosition2, true);
                    c18Var.h2(true);
                    return;
                }
                return;
            case 5:
                dl8 dl8Var = (dl8) obj;
                float positionAnimated2 = dl8Var.M.getPositionAnimated();
                dl8Var.Q.setSelected(positionAnimated2);
                dl8Var.e.setProgressToGradient(1.0f - qhf.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                dl8Var.S0();
                wk8 N0 = dl8Var.N0();
                f81 f81Var = dl8Var.U;
                if (f81Var != null && N0 != null && N0 != dl8Var.V) {
                    dl8Var.V = N0;
                    aj4 aj4Var = N0.e;
                    f81Var.i((CharSequence) aj4Var.b, true, true);
                    dl8Var.U.g((SpannableStringBuilder) aj4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((kz8) obj).e();
                return;
            case 7:
                ((gt9) obj).b.invalidate();
                return;
            case 8:
                ((wtb) obj).b.invalidate();
                return;
            case 9:
                ((kec) obj).e();
                return;
            default:
                ied iedVar = (ied) obj;
                iedVar.r1();
                mgd mgdVar = iedVar.s0;
                if (mgdVar != null && mgdVar.l1) {
                    mgdVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        chd chdVar;
        switch (this.c0) {
            case 10:
                ied iedVar = (ied) this.d0;
                iedVar.n0 = i;
                if (i != 1 && (chdVar = iedVar.r0) != null) {
                    chdVar.b(false);
                }
                if (i == 1) {
                    iedVar.A0.post(new pcd(iedVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public gu1(e eVar, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
