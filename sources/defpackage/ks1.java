package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_feed_setSelectedTab;
import org.telegram.ui.ActionBar.e;
public final class ks1 extends owc {
    public final byte W;
    public final Object a0;

    public ks1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    zv1 zv1Var = (zv1) this.a0;
                    if (zv1Var.I1) {
                        zv1Var.I1 = false;
                        zv1Var.G1.h.clear();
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
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override
    public final boolean g(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks1.g(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean i(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 4:
                su7 su7Var = (su7) this.a0;
                ou7[] ou7VarArr = su7Var.b;
                int length = ou7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        nu7 nu7Var = ou7VarArr[i].h;
                        if (!vu8.B(nu7Var) || !nu7Var.u3) {
                            i++;
                        }
                    } else if (!su7Var.Y0(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override
    public final boolean j(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.j(motionEvent);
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
                bmb bmbVar = (bmb) this.a0;
                if (bmbVar.d) {
                    bmbVar.B0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((gr2) this.a0).q1.d.g3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        km9 km9Var;
        switch (this.W) {
            case 4:
                su7 su7Var = (su7) this.a0;
                if (su7Var.N && TextUtils.isEmpty(su7Var.R)) {
                    su7Var.x0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof lm9) && (km9Var = ((lm9) getCurrentView()).n) != null) {
                    bm.x1(km9Var);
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
        ks1 ks1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((zv1) obj).w5();
                return;
            case 1:
                ((gr2) obj).b.invalidate();
                return;
            case 2:
                b04 b04Var = (b04) obj;
                ks1 ks1Var2 = b04Var.l1;
                a04 a04Var = b04Var.m1;
                if (a04Var != null) {
                    a04Var.G = ks1Var2.getPositionAnimated();
                    a04Var.invalidate();
                }
                b04Var.b.invalidate();
                invalidate();
                b04.y1 = ks1Var2.getCurrentPosition();
                return;
            case 3:
                ((ls7) obj).b.invalidate();
                return;
            case 4:
                su7 su7Var = (su7) obj;
                gu7 gu7Var = su7Var.y;
                if (gu7Var != null && (ks1Var = su7Var.x) != null && !gu7Var.Q) {
                    int currentPosition = ks1Var.getCurrentPosition();
                    float positionAnimated = su7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    gu7 gu7Var2 = su7Var.y;
                    if (i2 < 0) {
                        gu7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        gu7Var2.j(abs, i);
                    }
                }
                su7Var.f2();
                int currentPosition2 = getCurrentPosition();
                su7Var.C1(currentPosition2);
                if (currentPosition2 != su7Var.h0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    su7Var.h0 = currentPosition2;
                    if (!su7Var.i0) {
                        su7Var.j0 = true;
                        int Z = su7.Z(su7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        kv7 e = kv7.e(Z);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(Z);
                            TLMethod_feed_setSelectedTab tLMethod_feed_setSelectedTab = new TLMethod_feed_setSelectedTab();
                            tLMethod_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(Z).sendRequest(tLMethod_feed_setSelectedTab, new jx0(Z, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != su7Var.e0) {
                    su7Var.e0 = currentPosition2;
                    su7Var.t1(currentPosition2);
                    su7Var.W1(currentPosition2);
                    su7Var.c2(currentPosition2, true);
                    su7Var.a2(true);
                    return;
                }
                return;
            case 5:
                oe8 oe8Var = (oe8) obj;
                float positionAnimated2 = oe8Var.J.getPositionAnimated();
                oe8Var.N.setSelected(positionAnimated2);
                oe8Var.e.setProgressToGradient(1.0f - u7f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                oe8Var.L0();
                he8 G0 = oe8Var.G0();
                l61 l61Var = oe8Var.R;
                if (l61Var != null && G0 != null && G0 != oe8Var.S) {
                    oe8Var.S = G0;
                    fn4 fn4Var = G0.e;
                    l61Var.i((CharSequence) fn4Var.b, true, true);
                    oe8Var.R.g((SpannableStringBuilder) fn4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((ws8) obj).e();
                return;
            case 7:
                ((mm9) obj).b.invalidate();
                return;
            case 8:
                ((bmb) obj).b.invalidate();
                return;
            case 9:
                ((m6c) obj).e();
                return;
            default:
                s4d s4dVar = (s4d) obj;
                s4dVar.k1();
                x6d x6dVar = s4dVar.p0;
                if (x6dVar != null && x6dVar.i1) {
                    x6dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        m7d m7dVar;
        switch (this.W) {
            case 10:
                s4d s4dVar = (s4d) this.a0;
                s4dVar.k0 = i;
                if (i != 1 && (m7dVar = s4dVar.o0) != null) {
                    m7dVar.b(false);
                }
                if (i == 1) {
                    s4dVar.x0.post(new a3d(s4dVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ks1(e eVar, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.W = b;
        this.a0 = eVar;
    }
}
