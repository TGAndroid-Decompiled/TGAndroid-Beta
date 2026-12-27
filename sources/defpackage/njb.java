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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class njb extends d01 implements a38 {
    public final jm6 A1;
    public final View B1;
    public final wk2 C1;
    public final qg4 D1;
    public final vh7 E1;
    public final ArrayList F1;
    public final ah0 G1;
    public int H1;
    public tl8 I1;
    public int J1;
    public zl6 K1;
    public final hr2[] L1;
    public boolean M1;
    public boolean N1;
    public rx1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final krd k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final cjb r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final vg0 u1;
    public final z71 v1;
    public final mjb w1;
    public long x1;
    public long y1;
    public final om6 z1;

    public njb(android.content.Context r42, final int r43, final long r44, defpackage.rx1 r46, defpackage.vh7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.krd r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.njb.<init>(android.content.Context, int, long, rx1, vh7, java.util.ArrayList, boolean, boolean, long, krd):void");
    }

    public final void A0(final ogb ogbVar) {
        hm9 hm9Var;
        View view;
        km9 km9Var;
        tl8 tl8Var;
        View view2;
        km9 km9Var2;
        hm9 hm9Var2;
        vh7 vh7Var;
        cjb cjbVar = this.r1;
        qg4 qg4Var = this.D1;
        vh7 vh7Var2 = this.E1;
        if (vh7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof wf2) {
                km9Var2 = ((wf2) view3).R;
                km9Var2.getClass();
                hm9Var2 = km9Var2.l("stars");
            } else if (view3 instanceof zn1) {
                km9Var2 = ((zn1) view3).d0;
                km9Var2.getClass();
                hm9Var2 = km9Var2.l("stars");
            } else {
                km9Var2 = null;
                hm9Var2 = null;
            }
            if (hm9Var2 == null && km9Var2 != null) {
                qh7 D7 = this.O1.D7(vh7Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            vh7Var = (vh7) obj;
                            nh7 e = D7.e(vh7Var);
                            if (e != null) {
                                int i2 = e.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            vh7Var = null;
                            break;
                        }
                    }
                    if (vh7Var != null) {
                        view3 = this.O1.U6(vh7Var.i1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof wf2) {
                        km9Var2 = ((wf2) view3).R;
                        km9Var2.getClass();
                        hm9Var2 = km9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (hm9Var2 != null) {
                km9Var = km9Var2;
                hm9Var = hm9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.I1 == null) {
            return;
        } else {
            hm9Var = null;
            view = null;
            km9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        cjbVar.getLocationInWindow(iArr);
        rectF.set(cjbVar.K.getBounds());
        rectF.inset(-an.M(3.5f), -an.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        xib xibVar = new xib(this, (byte) 2);
        qg4Var.e0 = xibVar;
        if (qg4Var.d0) {
            qg4Var.e0 = null;
            xibVar.run();
        }
        if (hm9Var != null) {
            hm9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        hm9 hm9Var3 = hm9Var;
        jm6[] jm6VarArr = new jm6[1];
        if (this.m1 && (tl8Var = this.I1) != null) {
            jm6VarArr[0] = tl8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final bo7 bo7Var = new bo7(this, jm6VarArr, iArr, rectF2, view, km9Var, hm9Var3, (byte) 20);
        View view4 = view;
        bo7Var.run();
        qg4Var.setPaused(false);
        qg4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        qg4Var.setTranslationX(rectF3.centerX() - (an.M(150.0f) / 2.0f));
        qg4Var.setTranslationY(rectF3.centerY() - (an.M(150.0f) / 2.0f));
        qg4Var.setScaleX(rectF3.width() / an.M(150.0f));
        qg4Var.setScaleY(rectF3.height() / an.M(150.0f));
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
                bo7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                an.Z1(floatValue, rectF4, rectF5, rectF6);
                njb njbVar = njb.this;
                qg4 qg4Var2 = njbVar.D1;
                qg4Var2.setTranslationX(rectF6.centerX() - (an.M(150.0f) / 2.0f));
                qg4Var2.setTranslationY(rectF6.centerY() - (an.M(150.0f) / 2.0f));
                float V1 = an.V1(Math.max(rectF6.width() / an.M(150.0f), rectF6.height() / an.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                qg4Var2.setScaleX(V1);
                qg4Var2.setScaleY(V1);
                a25 a25Var = qg4Var2.b;
                a25Var.d = 360.0f * floatValue;
                a25Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        njbVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    ogb ogbVar2 = ogbVar;
                    if (ogbVar2 != null) {
                        ogbVar2.run();
                    }
                }
            }
        });
        this.Q1.addListener(new fjb(this, hm9Var3, view4, jm6VarArr, zArr, rectF2, ogbVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new pl3((byte) 4));
        this.Q1.start();
    }

    public final boolean B0() {
        if (!this.m1) {
            bw0 g = bw0.g(this.l1);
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
                if ((obj instanceof TLRPC.Chat) && yg2.V((TLRPC.Chat) obj)) {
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
        je0 je0Var = new je0((krd) null);
        je0Var.p = 0.42f;
        long j = this.x1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        vg0 vg0Var = this.u1;
        if (i == 0) {
            je0Var.f(21);
            int i2 = ord.W7;
            krd krdVar = this.k1;
            je0Var.h(ord.u0(i2, krdVar), ord.u0(i2, krdVar));
            vg0Var.g(null, je0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.l1;
        if (i3 >= 0) {
            TLRPC.User b2 = kq7.w1(i4).b2(Long.valueOf(this.x1));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
            return;
        }
        TLRPC.Chat O0 = kq7.w1(i4).O0(Long.valueOf(-this.x1));
        je0Var.p(O0);
        vg0Var.g(O0, je0Var);
    }

    public final void E0(long j) {
        mjb mjbVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (mjbVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = mfe.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = dm3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z2 = messageReactor.anonymous;
                    if (z2) {
                        if (messageReactor.my) {
                            n = e;
                        } else {
                            n = (-i2) - i;
                        }
                    }
                    if (!messageReactor.my && n != e) {
                        long j6 = messageReactor.count;
                        ?? obj = new Object();
                        obj.a = z2;
                        obj.b = false;
                        obj.c = n;
                        obj.d = j6;
                        arrayList.add(obj);
                    } else {
                        j3 = messageReactor.count;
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
            Collections.sort(arrayList, new rfa((byte) 13));
            mjbVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean Q(float f, float f2) {
        ah0 ah0Var = this.G1;
        if (f >= ah0Var.getX() && f <= ah0Var.getX() + ah0Var.getWidth() && f2 >= ah0Var.getY() && f2 <= ah0Var.getY() + ah0Var.getHeight()) {
            return false;
        }
        return super.Q(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.T3) {
            C0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long D1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            vh7 vh7Var = this.E1;
            if (vh7Var != null && ((D1 = vh7Var.D1()) == null || D1.longValue() != this.x1)) {
                vh7Var.X5(this.x1);
                lgb b = lgb.b(vh7Var);
                ?? tLMethod = new TLMethod();
                int i = this.l1;
                kq7 w1 = kq7.w1(i);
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
                    paidreactionprivacypeer.peer = kq7.w1(i).n1(this.x1);
                }
                e38.f(i).k(e38.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sja(this, (byte) 4));
            }
        }
        super.dismiss();
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 < 0 && this.I0 == this.H1 && (u0 = ord.u0(ord.b5, this.k1)) != this.I0) {
                this.I0 = u0;
                this.H1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.l1).b(this, e38.T3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.l1).n(this, e38.T3);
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
        ah0 ah0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(ah0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ah0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ah0Var, property3, f3));
    }

    @Override
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }
}
