package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class cab extends dz0 implements ax7 {
    public final hg6 A1;
    public final View B1;
    public final ki2 C1;
    public final zc4 D1;
    public final dc7 E1;
    public final ArrayList F1;
    public final hg0 G1;
    public int H1;
    public if8 I1;
    public int J1;
    public yf6 K1;
    public final to2[] L1;
    public boolean M1;
    public boolean N1;
    public yv1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final ule k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final r9b r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final cg0 u1;
    public final w61 v1;
    public final bab w1;
    public long x1;
    public long y1;
    public final mg6 z1;

    public cab(android.content.Context r42, final int r43, final long r44, defpackage.yv1 r46, defpackage.dc7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.ule r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cab.<init>(android.content.Context, int, long, yv1, dc7, java.util.ArrayList, boolean, boolean, long, ule):void");
    }

    public final void A0(final d7b d7bVar) {
        ye9 ye9Var;
        View view;
        bf9 bf9Var;
        if8 if8Var;
        View view2;
        bf9 bf9Var2;
        ye9 ye9Var2;
        dc7 dc7Var;
        r9b r9bVar = this.r1;
        zc4 zc4Var = this.D1;
        dc7 dc7Var2 = this.E1;
        if (dc7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof pd2) {
                bf9Var2 = ((pd2) view3).R;
                bf9Var2.getClass();
                ye9Var2 = bf9Var2.l("stars");
            } else if (view3 instanceof pm1) {
                bf9Var2 = ((pm1) view3).d0;
                bf9Var2.getClass();
                ye9Var2 = bf9Var2.l("stars");
            } else {
                bf9Var2 = null;
                ye9Var2 = null;
            }
            if (ye9Var2 == null && bf9Var2 != null) {
                xb7 D7 = this.O1.D7(dc7Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            dc7Var = (dc7) obj;
                            ub7 e = D7.e(dc7Var);
                            if (e != null) {
                                int i2 = e.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            dc7Var = null;
                            break;
                        }
                    }
                    if (dc7Var != null) {
                        view3 = this.O1.U6(dc7Var.j1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof pd2) {
                        bf9Var2 = ((pd2) view3).R;
                        bf9Var2.getClass();
                        ye9Var2 = bf9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (ye9Var2 != null) {
                bf9Var = bf9Var2;
                ye9Var = ye9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.I1 == null) {
            return;
        } else {
            ye9Var = null;
            view = null;
            bf9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        r9bVar.getLocationInWindow(iArr);
        rectF.set(r9bVar.K.getBounds());
        rectF.inset(-nm.M(3.5f), -nm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        m9b m9bVar = new m9b(this, (byte) 2);
        zc4Var.e0 = m9bVar;
        if (zc4Var.d0) {
            zc4Var.e0 = null;
            m9bVar.run();
        }
        if (ye9Var != null) {
            ye9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        ye9 ye9Var3 = ye9Var;
        hg6[] hg6VarArr = new hg6[1];
        if (this.m1 && (if8Var = this.I1) != null) {
            hg6VarArr[0] = if8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final di7 di7Var = new di7(this, hg6VarArr, iArr, rectF2, view, bf9Var, ye9Var3, (byte) 20);
        View view4 = view;
        di7Var.run();
        zc4Var.setPaused(false);
        zc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        zc4Var.setTranslationX(rectF3.centerX() - (nm.M(150.0f) / 2.0f));
        zc4Var.setTranslationY(rectF3.centerY() - (nm.M(150.0f) / 2.0f));
        zc4Var.setScaleX(rectF3.width() / nm.M(150.0f));
        zc4Var.setScaleY(rectF3.height() / nm.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                di7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                nm.Z1(floatValue, rectF4, rectF5, rectF6);
                cab cabVar = cab.this;
                zc4 zc4Var2 = cabVar.D1;
                zc4Var2.setTranslationX(rectF6.centerX() - (nm.M(150.0f) / 2.0f));
                zc4Var2.setTranslationY(rectF6.centerY() - (nm.M(150.0f) / 2.0f));
                float V1 = nm.V1(Math.max(rectF6.width() / nm.M(150.0f), rectF6.height() / nm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                zc4Var2.setScaleX(V1);
                zc4Var2.setScaleY(V1);
                by4 by4Var = zc4Var2.b;
                by4Var.d = 360.0f * floatValue;
                by4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        cabVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    d7b d7bVar2 = d7bVar;
                    if (d7bVar2 != null) {
                        d7bVar2.run();
                    }
                }
            }
        });
        this.Q1.addListener(new u9b(this, ye9Var3, view4, hg6VarArr, zArr, rectF2, d7bVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new si3((byte) 4));
        this.Q1.start();
    }

    public final boolean B0() {
        if (!this.m1) {
            bv0 g = bv0.g(this.l1);
            g.o();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = g.l;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if ((obj instanceof bxb) && qe2.V((bxb) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void C() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.C();
    }

    public final void C0(boolean z) {
        boolean z2;
        FrameLayout frameLayout = this.s1;
        int i = 0;
        if (frameLayout.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != B0()) {
            if (!B0()) {
                i = 8;
            }
            frameLayout.setVisibility(i);
            if (z) {
                if (B0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.q1, changeBounds);
            }
        }
    }

    public final void D0() {
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p = 0.42f;
        long j = this.x1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        cg0 cg0Var = this.u1;
        if (i == 0) {
            sd0Var.f(21);
            int i2 = yle.W7;
            ule uleVar = this.k1;
            sd0Var.h(yle.u0(i2, uleVar), yle.u0(i2, uleVar));
            cg0Var.g(null, sd0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.l1;
        if (i3 >= 0) {
            k2d b2 = mk7.w1(i4).b2(Long.valueOf(this.x1));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            return;
        }
        bxb O0 = mk7.w1(i4).O0(Long.valueOf(-this.x1));
        sd0Var.o(O0);
        cg0Var.g(O0, sd0Var);
    }

    public final void E0(long j) {
        bab babVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (babVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = t9f.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    lic licVar = (lic) arrayList2.get(i2);
                    long n = gj3.n(licVar.peer_id);
                    long j5 = j4;
                    boolean z2 = licVar.anonymous;
                    if (z2) {
                        if (licVar.my) {
                            n = e;
                        } else {
                            n = (-i2) - i;
                        }
                    }
                    if (!licVar.my && n != e) {
                        long j6 = licVar.count;
                        ?? obj = new Object();
                        obj.a = z2;
                        obj.b = false;
                        obj.c = n;
                        obj.d = j6;
                        arrayList.add(obj);
                    } else {
                        j3 = licVar.count;
                    }
                    i2++;
                    j4 = j5;
                    i = 1;
                }
                j2 = j4;
            } else {
                j2 = 0;
                j3 = 0;
            }
            long j7 = j3 + j;
            if (j7 > j2) {
                if (this.x1 == 2666000) {
                    z = true;
                } else {
                    z = false;
                }
                ?? obj2 = new Object();
                obj2.a = z;
                obj2.b = true;
                obj2.c = e;
                obj2.d = j7;
                arrayList.add(obj2);
            }
            Collections.sort(arrayList, new k3a((byte) 17));
            babVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean Q(float f, float f2) {
        hg0 hg0Var = this.G1;
        if (f >= hg0Var.getX() && f <= hg0Var.getX() + hg0Var.getWidth() && f2 >= hg0Var.getY() && f2 <= hg0Var.getY() + hg0Var.getHeight()) {
            return false;
        }
        return super.Q(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.T3) {
            C0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long E1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            dc7 dc7Var = this.E1;
            if (dc7Var != null && ((E1 = dc7Var.E1()) == null || E1.longValue() != this.x1)) {
                dc7Var.Z5(this.x1);
                a7b b = a7b.b(dc7Var);
                ?? tLMethod = new TLMethod();
                int i = this.l1;
                mk7 w1 = mk7.w1(i);
                long j = b.a;
                int i2 = b.b;
                tLMethod.peer = w1.n1(j);
                tLMethod.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    tLMethod.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tLMethod.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tLMethod.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = mk7.w1(i).n1(this.x1);
                }
                ex7.f(i).k(ex7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new dra(this, (byte) 3));
            }
        }
        super.dismiss();
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 < 0 && this.I0 == this.H1 && (u0 = yle.u0(yle.b5, this.k1)) != this.I0) {
                this.I0 = u0;
                this.H1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.l1).b(this, ex7.T3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.l1).n(this, ex7.T3);
    }

    @Override
    public final void y(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        Property property = View.ALPHA;
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        hg0 hg0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(hg0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(hg0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(hg0Var, property3, f3));
    }

    @Override
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }
}
