package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class rs1 extends dtc {
    public final byte W;
    public final Object a0;

    public rs1(byte b, Context context, Object obj) {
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
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override
    public final boolean d(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs1.d(android.view.MotionEvent):boolean");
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
                mt7 mt7Var = (mt7) this.a0;
                it7[] it7VarArr = mt7Var.b;
                int length = it7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        ht7 ht7Var = it7VarArr[i].g;
                        if (!ct8.B(ht7Var) || !ht7Var.v3) {
                            i++;
                        }
                    } else if (!mt7Var.b1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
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
                yjb yjbVar = (yjb) this.a0;
                if (yjbVar.d) {
                    yjbVar.A0();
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
                    ((ir2) this.a0).q1.d.h3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v() {
        mk9 mk9Var;
        switch (this.W) {
            case 4:
                mt7 mt7Var = (mt7) this.a0;
                if (mt7Var.N && TextUtils.isEmpty(mt7Var.R)) {
                    mt7Var.y0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof nk9) && (mk9Var = ((nk9) getCurrentView()).n) != null) {
                    bm.w1(mk9Var);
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
        rs1 rs1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((gw1) obj).w5();
                return;
            case 1:
                ((ir2) obj).b.invalidate();
                return;
            case 2:
                a04 a04Var = (a04) obj;
                rs1 rs1Var2 = a04Var.l1;
                zz3 zz3Var = a04Var.m1;
                if (zz3Var != null) {
                    zz3Var.G = rs1Var2.getPositionAnimated();
                    zz3Var.invalidate();
                }
                a04Var.b.invalidate();
                invalidate();
                a04.y1 = rs1Var2.getCurrentPosition();
                return;
            case 3:
                ((gr7) obj).b.invalidate();
                return;
            case 4:
                mt7 mt7Var = (mt7) obj;
                at7 at7Var = mt7Var.y;
                if (at7Var != null && (rs1Var = mt7Var.x) != null && !at7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = mt7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    at7 at7Var2 = mt7Var.y;
                    if (i2 < 0) {
                        at7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        at7Var2.j(abs, i);
                    }
                }
                mt7Var.f2();
                int currentPosition2 = getCurrentPosition();
                mt7Var.E1(currentPosition2);
                if (currentPosition2 != mt7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    mt7Var.f0 = currentPosition2;
                    if (!mt7Var.g0) {
                        mt7Var.h0 = true;
                        int a0 = mt7.a0(mt7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        eu7 e = eu7.e(a0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(a0);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(a0).sendRequest(tL_feed_setSelectedTab, new nx0(a0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != mt7Var.e0) {
                    mt7Var.e0 = currentPosition2;
                    mt7Var.w1(currentPosition2);
                    mt7Var.W1(currentPosition2);
                    mt7Var.c2(currentPosition2, true);
                    mt7Var.a2(true);
                    return;
                }
                return;
            case 5:
                xc8 xc8Var = (xc8) obj;
                float positionAnimated2 = xc8Var.J.getPositionAnimated();
                xc8Var.N.setSelected(positionAnimated2);
                xc8Var.e.setProgressToGradient(1.0f - m4f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                xc8Var.L0();
                qc8 G0 = xc8Var.G0();
                o61 o61Var = xc8Var.R;
                if (o61Var != null && G0 != null && G0 != xc8Var.S) {
                    xc8Var.S = G0;
                    qq4 qq4Var = G0.e;
                    o61Var.i((CharSequence) qq4Var.b, true, true);
                    xc8Var.R.g((SpannableStringBuilder) qq4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((dr8) obj).e();
                return;
            case 7:
                ((ok9) obj).b.invalidate();
                return;
            case 8:
                ((yjb) obj).b.invalidate();
                return;
            case 9:
                ((s3c) obj).e();
                return;
            default:
                i1d i1dVar = (i1d) obj;
                i1dVar.k1();
                n3d n3dVar = i1dVar.p0;
                if (n3dVar != null && n3dVar.i1) {
                    n3dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i) {
        c4d c4dVar;
        switch (this.W) {
            case 10:
                i1d i1dVar = (i1d) this.a0;
                i1dVar.k0 = i;
                if (i != 1 && (c4dVar = i1dVar.o0) != null) {
                    c4dVar.b(false);
                }
                if (i == 1) {
                    i1dVar.x0.post(new pzc(i1dVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public rs1(e eVar, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
