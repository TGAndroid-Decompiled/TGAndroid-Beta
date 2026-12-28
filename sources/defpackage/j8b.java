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
public final class j8b extends dz0 implements uv7 {
    public final dg6 A1;
    public final View B1;
    public final ji2 C1;
    public final yc4 D1;
    public final xa7 E1;
    public final ArrayList F1;
    public final hg0 G1;
    public int H1;
    public qd8 I1;
    public int J1;
    public tf6 K1;
    public final so2[] L1;
    public boolean M1;
    public boolean N1;
    public yv1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final wie k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final y7b r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final cg0 u1;
    public final v61 v1;
    public final i8b w1;
    public long x1;
    public long y1;
    public final ig6 z1;

    public j8b(android.content.Context r42, final int r43, final long r44, defpackage.yv1 r46, defpackage.xa7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.wie r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8b.<init>(android.content.Context, int, long, yv1, xa7, java.util.ArrayList, boolean, boolean, long, wie):void");
    }

    public final void A0(final k5b k5bVar) {
        gd9 gd9Var;
        View view;
        jd9 jd9Var;
        qd8 qd8Var;
        View view2;
        jd9 jd9Var2;
        gd9 gd9Var2;
        xa7 xa7Var;
        y7b y7bVar = this.r1;
        yc4 yc4Var = this.D1;
        xa7 xa7Var2 = this.E1;
        if (xa7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof od2) {
                jd9Var2 = ((od2) view3).R;
                jd9Var2.getClass();
                gd9Var2 = jd9Var2.l("stars");
            } else if (view3 instanceof om1) {
                jd9Var2 = ((om1) view3).d0;
                jd9Var2.getClass();
                gd9Var2 = jd9Var2.l("stars");
            } else {
                jd9Var2 = null;
                gd9Var2 = null;
            }
            if (gd9Var2 == null && jd9Var2 != null) {
                ra7 D7 = this.O1.D7(xa7Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            xa7Var = (xa7) obj;
                            oa7 e = D7.e(xa7Var);
                            if (e != null) {
                                int i2 = e.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            xa7Var = null;
                            break;
                        }
                    }
                    if (xa7Var != null) {
                        view3 = this.O1.U6(xa7Var.j1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof od2) {
                        jd9Var2 = ((od2) view3).R;
                        jd9Var2.getClass();
                        gd9Var2 = jd9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (gd9Var2 != null) {
                jd9Var = jd9Var2;
                gd9Var = gd9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.I1 == null) {
            return;
        } else {
            gd9Var = null;
            view = null;
            jd9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        y7bVar.getLocationInWindow(iArr);
        rectF.set(y7bVar.K.getBounds());
        rectF.inset(-nm.M(3.5f), -nm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        t7b t7bVar = new t7b(this, (byte) 2);
        yc4Var.e0 = t7bVar;
        if (yc4Var.d0) {
            yc4Var.e0 = null;
            t7bVar.run();
        }
        if (gd9Var != null) {
            gd9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        gd9 gd9Var3 = gd9Var;
        dg6[] dg6VarArr = new dg6[1];
        if (this.m1 && (qd8Var = this.I1) != null) {
            dg6VarArr[0] = qd8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final xg7 xg7Var = new xg7(this, dg6VarArr, iArr, rectF2, view, jd9Var, gd9Var3, (byte) 20);
        View view4 = view;
        xg7Var.run();
        yc4Var.setPaused(false);
        yc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        yc4Var.setTranslationX(rectF3.centerX() - (nm.M(150.0f) / 2.0f));
        yc4Var.setTranslationY(rectF3.centerY() - (nm.M(150.0f) / 2.0f));
        yc4Var.setScaleX(rectF3.width() / nm.M(150.0f));
        yc4Var.setScaleY(rectF3.height() / nm.M(150.0f));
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
                xg7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                nm.Z1(floatValue, rectF4, rectF5, rectF6);
                j8b j8bVar = j8b.this;
                yc4 yc4Var2 = j8bVar.D1;
                yc4Var2.setTranslationX(rectF6.centerX() - (nm.M(150.0f) / 2.0f));
                yc4Var2.setTranslationY(rectF6.centerY() - (nm.M(150.0f) / 2.0f));
                float V1 = nm.V1(Math.max(rectF6.width() / nm.M(150.0f), rectF6.height() / nm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                yc4Var2.setScaleX(V1);
                yc4Var2.setScaleY(V1);
                ay4 ay4Var = yc4Var2.b;
                ay4Var.d = 360.0f * floatValue;
                ay4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        j8bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    k5b k5bVar2 = k5bVar;
                    if (k5bVar2 != null) {
                        k5bVar2.run();
                    }
                }
            }
        });
        this.Q1.addListener(new b8b(this, gd9Var3, view4, dg6VarArr, zArr, rectF2, k5bVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new ri3((byte) 4));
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
                if ((obj instanceof tub) && pe2.V((tub) obj)) {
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
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p = 0.42f;
        long j = this.x1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        cg0 cg0Var = this.u1;
        if (i == 0) {
            sd0Var.f(21);
            int i2 = aje.W7;
            wie wieVar = this.k1;
            sd0Var.h(aje.u0(i2, wieVar), aje.u0(i2, wieVar));
            cg0Var.g(null, sd0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.l1;
        if (i3 >= 0) {
            qzc b2 = gj7.w1(i4).b2(Long.valueOf(this.x1));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            return;
        }
        tub O0 = gj7.w1(i4).O0(Long.valueOf(-this.x1));
        sd0Var.o(O0);
        cg0Var.g(O0, sd0Var);
    }

    public final void E0(long j) {
        i8b i8bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (i8bVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = b6f.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    tfc tfcVar = (tfc) arrayList2.get(i2);
                    long n = fj3.n(tfcVar.peer_id);
                    long j5 = j4;
                    boolean z2 = tfcVar.anonymous;
                    if (z2) {
                        if (tfcVar.my) {
                            n = e;
                        } else {
                            n = (-i2) - i;
                        }
                    }
                    if (!tfcVar.my && n != e) {
                        long j6 = tfcVar.count;
                        ?? obj = new Object();
                        obj.a = z2;
                        obj.b = false;
                        obj.c = n;
                        obj.d = j6;
                        arrayList.add(obj);
                    } else {
                        j3 = tfcVar.count;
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
            Collections.sort(arrayList, new v5a((byte) 14));
            i8bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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
        if (i == yv7.T3) {
            C0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long E1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            xa7 xa7Var = this.E1;
            if (xa7Var != null && ((E1 = xa7Var.E1()) == null || E1.longValue() != this.x1)) {
                xa7Var.Y5(this.x1);
                h5b b = h5b.b(xa7Var);
                ?? tLMethod = new TLMethod();
                int i = this.l1;
                gj7 w1 = gj7.w1(i);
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
                    paidreactionprivacypeer.peer = gj7.w1(i).n1(this.x1);
                }
                yv7.f(i).k(yv7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new kpa(this, (byte) 3));
            }
        }
        super.dismiss();
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 < 0 && this.I0 == this.H1 && (u0 = aje.u0(aje.b5, this.k1)) != this.I0) {
                this.I0 = u0;
                this.H1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.l1).b(this, yv7.T3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.l1).n(this, yv7.T3);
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
