package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class os1 extends tqc {
    public final byte W;
    public final Object a0;

    public os1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    gw1 gw1Var = (gw1) this.a0;
                    if (gw1Var.H1) {
                        gw1Var.H1 = false;
                        gw1Var.F1.h.clear();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os1.c(android.view.MotionEvent):boolean");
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
                rr7 rr7Var = (rr7) this.a0;
                if (!rr7Var.W0() && !rr7Var.Y0(false)) {
                    return true;
                }
                return false;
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
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                ohb ohbVar = (ohb) this.a0;
                if (ohbVar.d) {
                    ohbVar.A0();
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
                    ((sq2) this.a0).q1.d.h3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        mi9 mi9Var;
        switch (this.W) {
            case 4:
                rr7 rr7Var = (rr7) this.a0;
                if (rr7Var.N && TextUtils.isEmpty(rr7Var.R)) {
                    rr7Var.v0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof ni9) && (mi9Var = ((ni9) getCurrentView()).n) != null) {
                    ul.v1(mi9Var);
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
        os1 os1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((gw1) obj).x5();
                return;
            case 1:
                ((sq2) obj).b.invalidate();
                return;
            case 2:
                iz3 iz3Var = (iz3) obj;
                os1 os1Var2 = iz3Var.l1;
                hz3 hz3Var = iz3Var.m1;
                if (hz3Var != null) {
                    hz3Var.G = os1Var2.getPositionAnimated();
                    hz3Var.invalidate();
                }
                iz3Var.b.invalidate();
                invalidate();
                iz3.y1 = os1Var2.getCurrentPosition();
                return;
            case 3:
                ((mp7) obj).b.invalidate();
                return;
            case 4:
                rr7 rr7Var = (rr7) obj;
                er7 er7Var = rr7Var.y;
                if (er7Var != null && (os1Var = rr7Var.x) != null && !er7Var.Q) {
                    int currentPosition = os1Var.getCurrentPosition();
                    float positionAnimated = rr7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    er7 er7Var2 = rr7Var.y;
                    if (i2 < 0) {
                        er7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        er7Var2.j(abs, i);
                    }
                }
                rr7Var.b2();
                int currentPosition2 = getCurrentPosition();
                rr7Var.A1(currentPosition2);
                if (currentPosition2 != rr7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    rr7Var.f0 = currentPosition2;
                    if (!rr7Var.g0) {
                        rr7Var.h0 = true;
                        int Z = rr7.Z(rr7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ks7 e = ks7.e(Z);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(Z);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(Z).sendRequest(tL_feed_setSelectedTab, new ix0(Z, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != rr7Var.e0) {
                    rr7Var.e0 = currentPosition2;
                    rr7Var.s1(currentPosition2);
                    rr7Var.S1(currentPosition2);
                    rr7Var.Y1(currentPosition2, true);
                    rr7Var.W1(true);
                    return;
                }
                return;
            case 5:
                wa8 wa8Var = (wa8) obj;
                float positionAnimated2 = wa8Var.J.getPositionAnimated();
                wa8Var.N.setSelected(positionAnimated2);
                wa8Var.e.setProgressToGradient(1.0f - t1f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                wa8Var.K0();
                pa8 F0 = wa8Var.F0();
                g61 g61Var = wa8Var.R;
                if (g61Var != null && F0 != null && F0 != wa8Var.S) {
                    wa8Var.S = F0;
                    xp4 xp4Var = F0.e;
                    g61Var.i((CharSequence) xp4Var.b, true, true);
                    wa8Var.R.g((SpannableStringBuilder) xp4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((fp8) obj).e();
                return;
            case 7:
                ((oi9) obj).b.invalidate();
                return;
            case 8:
                ((ohb) obj).b.invalidate();
                return;
            case 9:
                ((f1c) obj).e();
                return;
            default:
                wyc wycVar = (wyc) obj;
                wycVar.j1();
                a1d a1dVar = wycVar.p0;
                if (a1dVar != null && a1dVar.i1) {
                    a1dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        o1d o1dVar;
        switch (this.W) {
            case 10:
                wyc wycVar = (wyc) this.a0;
                wycVar.k0 = i;
                if (i != 1 && (o1dVar = wycVar.o0) != null) {
                    o1dVar.b(false);
                }
                if (i == 1) {
                    wycVar.x0.post(new dxc(wycVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public os1(e eVar, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
