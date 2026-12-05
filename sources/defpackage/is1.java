package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class is1 extends mqc {
    public final byte W;
    public final Object a0;

    public is1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override
    public final int G() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.G();
        }
    }

    @Override
    public final boolean c(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is1.c(android.view.MotionEvent):boolean");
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
                lr7 lr7Var = (lr7) this.a0;
                hr7[] hr7VarArr = lr7Var.b;
                int length = hr7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        gr7 gr7Var = hr7VarArr[i].g;
                        if (!xq8.A(gr7Var) || !gr7Var.u3) {
                            i++;
                        }
                    } else if (!lr7Var.X0(false)) {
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
                fhb fhbVar = (fhb) this.a0;
                if (fhbVar.d) {
                    fhbVar.A0();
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
                    ((oq2) this.a0).q1.d.g3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        bi9 bi9Var;
        switch (this.W) {
            case 4:
                lr7 lr7Var = (lr7) this.a0;
                if (lr7Var.N && TextUtils.isEmpty(lr7Var.R)) {
                    lr7Var.v0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof ci9) && (bi9Var = ((ci9) getCurrentView()).n) != null) {
                    pl.v1(bi9Var);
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
        is1 is1Var;
        int i;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                bw1Var.m1.getClass();
                bw1Var.m1.getClass();
                bw1Var.x5();
                return;
            case 1:
                ((oq2) obj).b.invalidate();
                return;
            case 2:
                ez3 ez3Var = (ez3) obj;
                is1 is1Var2 = ez3Var.l1;
                dz3 dz3Var = ez3Var.m1;
                if (dz3Var != null) {
                    dz3Var.G = is1Var2.getPositionAnimated();
                    dz3Var.invalidate();
                }
                ez3Var.b.invalidate();
                invalidate();
                ez3.y1 = is1Var2.getCurrentPosition();
                return;
            case 3:
                ((gp7) obj).b.invalidate();
                return;
            case 4:
                lr7 lr7Var = (lr7) obj;
                yq7 yq7Var = lr7Var.y;
                if (yq7Var != null && (is1Var = lr7Var.x) != null && !yq7Var.Q) {
                    int currentPosition = is1Var.getCurrentPosition();
                    float positionAnimated = lr7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    yq7 yq7Var2 = lr7Var.y;
                    if (i2 < 0) {
                        yq7Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        yq7Var2.j(abs, i);
                    }
                }
                lr7Var.Z1();
                int currentPosition2 = getCurrentPosition();
                lr7Var.x1(currentPosition2);
                if (currentPosition2 != lr7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    lr7Var.f0 = currentPosition2;
                    if (!lr7Var.g0) {
                        lr7Var.h0 = true;
                        int Z = lr7.Z(lr7Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        es7 e = es7.e(Z);
                        if (e.c != z2) {
                            e.c = z2;
                            e.o(Z);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(Z).sendRequest(tL_feed_setSelectedTab, new dx0(Z, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != lr7Var.e0) {
                    lr7Var.e0 = currentPosition2;
                    lr7Var.p1(currentPosition2);
                    lr7Var.P1(currentPosition2);
                    lr7Var.W1(currentPosition2, true);
                    lr7Var.U1(true);
                    return;
                }
                return;
            case 5:
                pa8 pa8Var = (pa8) obj;
                float positionAnimated2 = pa8Var.J.getPositionAnimated();
                pa8Var.N.setSelected(positionAnimated2);
                pa8Var.e.setProgressToGradient(1.0f - p1f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                pa8Var.K0();
                ia8 F0 = pa8Var.F0();
                b61 b61Var = pa8Var.R;
                if (b61Var != null && F0 != null && F0 != pa8Var.S) {
                    pa8Var.S = F0;
                    nm4 nm4Var = F0.e;
                    b61Var.i((CharSequence) nm4Var.b, true, true);
                    pa8Var.R.g((SpannableStringBuilder) nm4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((xo8) obj).e();
                return;
            case 7:
                ((di9) obj).b.invalidate();
                return;
            case 8:
                ((fhb) obj).b.invalidate();
                return;
            case 9:
                ((y0c) obj).e();
                return;
            default:
                pyc pycVar = (pyc) obj;
                pycVar.j1();
                t0d t0dVar = pycVar.p0;
                if (t0dVar != null && t0dVar.i1) {
                    t0dVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(int i) {
        h1d h1dVar;
        switch (this.W) {
            case 10:
                pyc pycVar = (pyc) this.a0;
                pycVar.k0 = i;
                if (i != 1 && (h1dVar = pycVar.o0) != null) {
                    h1dVar.b(false);
                }
                if (i == 1) {
                    pycVar.x0.post(new wwc(pycVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    bw1 bw1Var = (bw1) this.a0;
                    if (bw1Var.H1) {
                        bw1Var.H1 = false;
                        bw1Var.F1.h.clear();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public is1(e eVar, Context context, hvb hvbVar, byte b) {
        super(context, hvbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
