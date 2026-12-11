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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class k8b extends vy0 implements nu7 {
    public final pb4 A1;
    public final ca7 B1;
    public final ArrayList C1;
    public final qf0 D1;
    public int E1;
    public nc8 F1;
    public int G1;
    public re6 H1;
    public final wo2[] I1;
    public boolean J1;
    public boolean K1;
    public hw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final ewb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final z7b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final lf0 r1;
    public final l61 s1;
    public final j8b t1;
    public long u1;
    public long v1;
    public final hf6 w1;
    public final cf6 x1;
    public final View y1;
    public final mi2 z1;

    public k8b(android.content.Context r42, final int r43, final long r44, defpackage.hw1 r46, defpackage.ca7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.ewb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k8b.<init>(android.content.Context, int, long, hw1, ca7, java.util.ArrayList, boolean, boolean, long, ewb):void");
    }

    @Override
    public final boolean A() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final boolean A0() {
        if (!this.j1) {
            tu0 g = tu0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && ve2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B0(boolean z) {
        boolean z2;
        FrameLayout frameLayout = this.p1;
        int i = 0;
        if (frameLayout.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != A0()) {
            if (!A0()) {
                i = 8;
            }
            frameLayout.setVisibility(i);
            if (z) {
                if (A0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.n1, changeBounds);
            }
        }
    }

    public final void C0() {
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        lf0 lf0Var = this.r1;
        if (i == 0) {
            zc0Var.f(21);
            int i2 = jwb.c8;
            ewb ewbVar = this.h1;
            zc0Var.h(jwb.w0(i2, ewbVar), jwb.w0(i2, ewbVar));
            lf0Var.g(null, zc0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = li7.s1(i4).X1(Long.valueOf(this.u1));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
            return;
        }
        TLRPC.Chat M0 = li7.s1(i4).M0(Long.valueOf(-this.u1));
        zc0Var.p(M0);
        lf0Var.g(M0, zc0Var);
    }

    public final void D0(long j) {
        j8b j8bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (j8bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = djc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = fi3.n(messageReactor.peer_id);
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
                if (this.u1 == 2666000) {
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
            Collections.sort(arrayList, new ama((byte) 7));
            j8bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.E();
    }

    @Override
    public final boolean R(float f, float f2) {
        qf0 qf0Var = this.D1;
        if (f >= qf0Var.getX() && f <= qf0Var.getX() + qf0Var.getWidth() && f2 >= qf0Var.getY() && f2 <= qf0Var.getY() + qf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.Q3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            ca7 ca7Var = this.B1;
            if (ca7Var != null && ((A1 = ca7Var.A1()) == null || A1.longValue() != this.u1)) {
                ca7Var.L5(this.u1);
                h5b b = h5b.b(ca7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                li7 s1 = li7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.u1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = li7.s1(i).j1(this.u1);
                }
                ru7.f(i).k(ru7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new lu9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (w0 = jwb.w0(jwb.h5, this.h1)) != this.F0) {
                this.F0 = w0;
                this.E1 = w0;
                t0(w0);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.i1).b(this, ru7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.i1).n(this, ru7.Q3);
    }

    @Override
    public final void z(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        Property property = View.ALPHA;
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qf0 qf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(qf0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(qf0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(qf0Var, property3, f3));
    }

    public final void z0(final k5b k5bVar) {
        qc9 qc9Var;
        View view;
        tc9 tc9Var;
        nc8 nc8Var;
        View view2;
        tc9 tc9Var2;
        qc9 qc9Var2;
        ca7 ca7Var;
        z7b z7bVar = this.o1;
        pb4 pb4Var = this.A1;
        ca7 ca7Var2 = this.B1;
        if (ca7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof td2) {
                tc9Var2 = ((td2) view3).N;
                tc9Var2.getClass();
                qc9Var2 = tc9Var2.l("stars");
            } else if (view3 instanceof mm1) {
                tc9Var2 = ((mm1) view3).E0;
                tc9Var2.getClass();
                qc9Var2 = tc9Var2.l("stars");
            } else {
                tc9Var2 = null;
                qc9Var2 = null;
            }
            if (qc9Var2 == null && tc9Var2 != null) {
                x97 v7 = this.L1.v7(ca7Var2);
                if (v7 != null && !v7.e.isEmpty()) {
                    ArrayList arrayList = v7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ca7Var = (ca7) obj;
                            u97 d = v7.d(ca7Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            ca7Var = null;
                            break;
                        }
                    }
                    if (ca7Var != null) {
                        view3 = this.L1.M6(ca7Var.f1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof td2) {
                        tc9Var2 = ((td2) view3).N;
                        tc9Var2.getClass();
                        qc9Var2 = tc9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (qc9Var2 != null) {
                tc9Var = tc9Var2;
                qc9Var = qc9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            qc9Var = null;
            view = null;
            tc9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        z7bVar.getLocationInWindow(iArr);
        rectF.set(z7bVar.H.getBounds());
        rectF.inset(-am.M(3.5f), -am.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        u7b u7bVar = new u7b(this, (byte) 2);
        pb4Var.b0 = u7bVar;
        if (pb4Var.a0) {
            pb4Var.b0 = null;
            u7bVar.run();
        }
        if (qc9Var != null) {
            qc9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        qc9 qc9Var3 = qc9Var;
        cf6[] cf6VarArr = new cf6[1];
        if (this.j1 && (nc8Var = this.F1) != null) {
            cf6VarArr[0] = nc8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final eg7 eg7Var = new eg7(this, cf6VarArr, iArr, rectF2, view, tc9Var, qc9Var3, (byte) 21);
        View view4 = view;
        eg7Var.run();
        pb4Var.setPaused(false);
        pb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        pb4Var.setTranslationX(rectF3.centerX() - (am.M(150.0f) / 2.0f));
        pb4Var.setTranslationY(rectF3.centerY() - (am.M(150.0f) / 2.0f));
        pb4Var.setScaleX(rectF3.width() / am.M(150.0f));
        pb4Var.setScaleY(rectF3.height() / am.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                eg7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                am.Y1(floatValue, rectF4, rectF5, rectF6);
                k8b k8bVar = k8b.this;
                pb4 pb4Var2 = k8bVar.A1;
                pb4Var2.setTranslationX(rectF6.centerX() - (am.M(150.0f) / 2.0f));
                pb4Var2.setTranslationY(rectF6.centerY() - (am.M(150.0f) / 2.0f));
                float U1 = am.U1(Math.max(rectF6.width() / am.M(150.0f), rectF6.height() / am.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                pb4Var2.setScaleX(U1);
                pb4Var2.setScaleY(U1);
                hw4 hw4Var = pb4Var2.b;
                hw4Var.d = 360.0f * floatValue;
                hw4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        k8bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    k5b k5bVar2 = k5bVar;
                    if (k5bVar2 != null) {
                        k5bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new c8b(this, qc9Var3, view4, cf6VarArr, zArr, rectF2, k5bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new rh3((byte) 4));
        this.N1.start();
    }
}
