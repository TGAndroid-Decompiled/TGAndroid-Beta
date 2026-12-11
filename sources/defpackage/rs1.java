package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class rs1 extends crc {
    public final byte W;
    public final Object a0;

    public rs1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final int F() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.F();
        }
    }

    @Override
    public final boolean c(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs1.c(android.view.MotionEvent):boolean");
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
                ms7 ms7Var = (ms7) this.a0;
                if (!ms7Var.a1() && !ms7Var.c1(false)) {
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
    public final void q(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                eib eibVar = (eib) this.a0;
                if (eibVar.d) {
                    eibVar.A0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void s() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((wq2) this.a0).q1.d.h3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void t() {
        ij9 ij9Var;
        switch (this.W) {
            case 4:
                ms7 ms7Var = (ms7) this.a0;
                if (ms7Var.N && TextUtils.isEmpty(ms7Var.R)) {
                    ms7Var.y0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof jj9) && (ij9Var = ((jj9) getCurrentView()).n) != null) {
                    am.w1(ij9Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u(boolean z) {
        boolean z2;
        rs1 rs1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((hw1) obj).y5();
                return;
            case 1:
                ((wq2) obj).b.invalidate();
                return;
            case 2:
                kz3 kz3Var = (kz3) obj;
                rs1 rs1Var2 = kz3Var.l1;
                jz3 jz3Var = kz3Var.m1;
                if (jz3Var != null) {
                    jz3Var.G = rs1Var2.getPositionAnimated();
                    jz3Var.invalidate();
                }
                kz3Var.b.invalidate();
                invalidate();
                kz3.y1 = rs1Var2.getCurrentPosition();
                return;
            case 3:
                ((hq7) obj).b.invalidate();
                return;
            case 4:
                ms7 ms7Var = (ms7) obj;
                as7 as7Var = ms7Var.y;
                if (as7Var != null && (rs1Var = ms7Var.x) != null && !as7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = ms7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    as7 as7Var2 = ms7Var.y;
                    if (i2 < 0) {
                        as7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        as7Var2.j(abs, i);
                    }
                }
                ms7Var.g2();
                int currentPosition2 = getCurrentPosition();
                ms7Var.F1(currentPosition2);
                if (currentPosition2 != ms7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    ms7Var.f0 = currentPosition2;
                    if (!ms7Var.g0) {
                        ms7Var.h0 = true;
                        int a0 = ms7.a0(ms7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        et7 e = et7.e(a0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(a0);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(a0).sendRequest(tL_feed_setSelectedTab, new nx0(a0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != ms7Var.e0) {
                    ms7Var.e0 = currentPosition2;
                    ms7Var.x1(currentPosition2);
                    ms7Var.X1(currentPosition2);
                    ms7Var.d2(currentPosition2, true);
                    ms7Var.b2(true);
                    return;
                }
                return;
            case 5:
                sb8 sb8Var = (sb8) obj;
                float positionAnimated2 = sb8Var.J.getPositionAnimated();
                sb8Var.N.setSelected(positionAnimated2);
                sb8Var.e.setProgressToGradient(1.0f - i2f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                sb8Var.L0();
                lb8 G0 = sb8Var.G0();
                l61 l61Var = sb8Var.R;
                if (l61Var != null && G0 != null && G0 != sb8Var.S) {
                    sb8Var.S = G0;
                    bq4 bq4Var = G0.e;
                    l61Var.i((CharSequence) bq4Var.b, true, true);
                    sb8Var.R.g((SpannableStringBuilder) bq4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((aq8) obj).e();
                return;
            case 7:
                ((kj9) obj).b.invalidate();
                return;
            case 8:
                ((eib) obj).b.invalidate();
                return;
            case 9:
                ((t1c) obj).e();
                return;
            default:
                hzc hzcVar = (hzc) obj;
                hzcVar.k1();
                k1d k1dVar = hzcVar.p0;
                if (k1dVar != null && k1dVar.i1) {
                    k1dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(int i) {
        y1d y1dVar;
        switch (this.W) {
            case 10:
                hzc hzcVar = (hzc) this.a0;
                hzcVar.k0 = i;
                if (i != 1 && (y1dVar = hzcVar.o0) != null) {
                    y1dVar.b(false);
                }
                if (i == 1) {
                    hzcVar.x0.post(new nxc(hzcVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void y(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    hw1 hw1Var = (hw1) this.a0;
                    if (hw1Var.H1) {
                        hw1Var.H1 = false;
                        hw1Var.F1.h.clear();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public rs1(e eVar, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
