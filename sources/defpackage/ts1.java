package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class ts1 extends mrc {
    public final byte W;
    public final Object a0;

    public ts1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    kw1 kw1Var = (kw1) this.a0;
                    if (kw1Var.H1) {
                        kw1Var.H1 = false;
                        kw1Var.F1.h.clear();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts1.c(android.view.MotionEvent):boolean");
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
                zs7 zs7Var = (zs7) this.a0;
                vs7[] vs7VarArr = zs7Var.b;
                int length = vs7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        us7 us7Var = vs7VarArr[i].g;
                        if (!js8.A(us7Var) || !us7Var.v3) {
                            i++;
                        }
                    } else if (!zs7Var.a1(false)) {
                        return true;
                    }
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
                kib kibVar = (kib) this.a0;
                if (kibVar.d) {
                    kibVar.A0();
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
                    ((xq2) this.a0).q1.d.h3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        rj9 rj9Var;
        switch (this.W) {
            case 4:
                zs7 zs7Var = (zs7) this.a0;
                if (zs7Var.N && TextUtils.isEmpty(zs7Var.R)) {
                    zs7Var.x0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof sj9) && (rj9Var = ((sj9) getCurrentView()).n) != null) {
                    bm.w1(rj9Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        boolean z2;
        ts1 ts1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((kw1) obj).x5();
                return;
            case 1:
                ((xq2) obj).b.invalidate();
                return;
            case 2:
                mz3 mz3Var = (mz3) obj;
                ts1 ts1Var2 = mz3Var.l1;
                lz3 lz3Var = mz3Var.m1;
                if (lz3Var != null) {
                    lz3Var.G = ts1Var2.getPositionAnimated();
                    lz3Var.invalidate();
                }
                mz3Var.b.invalidate();
                invalidate();
                mz3.y1 = ts1Var2.getCurrentPosition();
                return;
            case 3:
                ((uq7) obj).b.invalidate();
                return;
            case 4:
                zs7 zs7Var = (zs7) obj;
                ns7 ns7Var = zs7Var.y;
                if (ns7Var != null && (ts1Var = zs7Var.x) != null && !ns7Var.Q) {
                    int currentPosition = ts1Var.getCurrentPosition();
                    float positionAnimated = zs7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    ns7 ns7Var2 = zs7Var.y;
                    if (i2 < 0) {
                        ns7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        ns7Var2.j(abs, i);
                    }
                }
                zs7Var.e2();
                int currentPosition2 = getCurrentPosition();
                zs7Var.D1(currentPosition2);
                if (currentPosition2 != zs7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    zs7Var.f0 = currentPosition2;
                    if (!zs7Var.g0) {
                        zs7Var.h0 = true;
                        int Z = zs7.Z(zs7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        qt7 e = qt7.e(Z);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(Z);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(Z).sendRequest(tL_feed_setSelectedTab, new nx0(Z, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != zs7Var.e0) {
                    zs7Var.e0 = currentPosition2;
                    zs7Var.v1(currentPosition2);
                    zs7Var.V1(currentPosition2);
                    zs7Var.b2(currentPosition2, true);
                    zs7Var.Z1(true);
                    return;
                }
                return;
            case 5:
                bc8 bc8Var = (bc8) obj;
                float positionAnimated2 = bc8Var.J.getPositionAnimated();
                bc8Var.N.setSelected(positionAnimated2);
                bc8Var.e.setProgressToGradient(1.0f - r2f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                bc8Var.K0();
                ub8 F0 = bc8Var.F0();
                l61 l61Var = bc8Var.R;
                if (l61Var != null && F0 != null && F0 != bc8Var.S) {
                    bc8Var.S = F0;
                    dq4 dq4Var = F0.e;
                    l61Var.i((CharSequence) dq4Var.b, true, true);
                    bc8Var.R.g((SpannableStringBuilder) dq4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((kq8) obj).e();
                return;
            case 7:
                ((tj9) obj).b.invalidate();
                return;
            case 8:
                ((kib) obj).b.invalidate();
                return;
            case 9:
                ((z1c) obj).e();
                return;
            default:
                ozc ozcVar = (ozc) obj;
                ozcVar.j1();
                t1d t1dVar = ozcVar.p0;
                if (t1dVar != null && t1dVar.i1) {
                    t1dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        i2d i2dVar;
        switch (this.W) {
            case 10:
                ozc ozcVar = (ozc) this.a0;
                ozcVar.k0 = i;
                if (i != 1 && (i2dVar = ozcVar.o0) != null) {
                    i2dVar.b(false);
                }
                if (i == 1) {
                    ozcVar.x0.post(new wxc(ozcVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ts1(e eVar, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
