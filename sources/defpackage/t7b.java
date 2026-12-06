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
public final class t7b extends qy0 implements ut7 {
    public final mb4 A1;
    public final k97 B1;
    public final ArrayList C1;
    public final lf0 D1;
    public int E1;
    public rb8 F1;
    public int G1;
    public nd6 H1;
    public final ro2[] I1;
    public boolean J1;
    public boolean K1;
    public gw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final nvb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final i7b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final gf0 r1;
    public final g61 s1;
    public final s7b t1;
    public long u1;
    public long v1;
    public final de6 w1;
    public final yd6 x1;
    public final View y1;
    public final ii2 z1;

    public t7b(android.content.Context r42, final int r43, final long r44, defpackage.gw1 r46, defpackage.k97 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.nvb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.<init>(android.content.Context, int, long, gw1, k97, java.util.ArrayList, boolean, boolean, long, nvb):void");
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
            ou0 g = ou0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && se2.V((TLRPC.Chat) obj)) {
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
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        gf0 gf0Var = this.r1;
        if (i == 0) {
            uc0Var.f(21);
            int i2 = svb.c8;
            nvb nvbVar = this.h1;
            uc0Var.h(svb.w0(i2, nvbVar), svb.w0(i2, nvbVar));
            gf0Var.g(null, uc0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(this.u1));
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
            return;
        }
        TLRPC.Chat M0 = qh7.s1(i4).M0(Long.valueOf(-this.u1));
        uc0Var.p(M0);
        gf0Var.g(M0, uc0Var);
    }

    public final void D0(long j) {
        s7b s7bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (s7bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = uic.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = ai3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new ena((byte) 5));
            s7bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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
        lf0 lf0Var = this.D1;
        if (f >= lf0Var.getX() && f <= lf0Var.getX() + lf0Var.getWidth() && f2 >= lf0Var.getY() && f2 <= lf0Var.getY() + lf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.Q3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            k97 k97Var = this.B1;
            if (k97Var != null && ((A1 = k97Var.A1()) == null || A1.longValue() != this.u1)) {
                k97Var.K5(this.u1);
                q4b b = q4b.b(k97Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                qh7 s1 = qh7.s1(i);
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
                    paidreactionprivacypeer.peer = qh7.s1(i).j1(this.u1);
                }
                yt7.f(i).k(yt7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new yt9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (w0 = svb.w0(svb.h5, this.h1)) != this.F0) {
                this.F0 = w0;
                this.E1 = w0;
                t0(w0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.i1).b(this, yt7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.i1).n(this, yt7.Q3);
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
        lf0 lf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(lf0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(lf0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(lf0Var, property3, f3));
    }

    public final void z0(final t4b t4bVar) {
        ub9 ub9Var;
        View view;
        xb9 xb9Var;
        rb8 rb8Var;
        View view2;
        xb9 xb9Var2;
        ub9 ub9Var2;
        k97 k97Var;
        i7b i7bVar = this.o1;
        mb4 mb4Var = this.A1;
        k97 k97Var2 = this.B1;
        if (k97Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof qd2) {
                xb9Var2 = ((qd2) view3).N;
                xb9Var2.getClass();
                ub9Var2 = xb9Var2.l("stars");
            } else if (view3 instanceof km1) {
                xb9Var2 = ((km1) view3).E0;
                xb9Var2.getClass();
                ub9Var2 = xb9Var2.l("stars");
            } else {
                xb9Var2 = null;
                ub9Var2 = null;
            }
            if (ub9Var2 == null && xb9Var2 != null) {
                f97 u7 = this.L1.u7(k97Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            k97Var = (k97) obj;
                            c97 d = u7.d(k97Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            k97Var = null;
                            break;
                        }
                    }
                    if (k97Var != null) {
                        view3 = this.L1.L6(k97Var.f1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof qd2) {
                        xb9Var2 = ((qd2) view3).N;
                        xb9Var2.getClass();
                        ub9Var2 = xb9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (ub9Var2 != null) {
                xb9Var = xb9Var2;
                ub9Var = ub9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            ub9Var = null;
            view = null;
            xb9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        i7bVar.getLocationInWindow(iArr);
        rectF.set(i7bVar.H.getBounds());
        rectF.inset(-ul.M(3.5f), -ul.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        d7b d7bVar = new d7b(this, (byte) 2);
        mb4Var.b0 = d7bVar;
        if (mb4Var.a0) {
            mb4Var.b0 = null;
            d7bVar.run();
        }
        if (ub9Var != null) {
            ub9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        ub9 ub9Var3 = ub9Var;
        yd6[] yd6VarArr = new yd6[1];
        if (this.j1 && (rb8Var = this.F1) != null) {
            yd6VarArr[0] = rb8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final lf7 lf7Var = new lf7(this, yd6VarArr, iArr, rectF2, view, xb9Var, ub9Var3, (byte) 21);
        View view4 = view;
        lf7Var.run();
        mb4Var.setPaused(false);
        mb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        mb4Var.setTranslationX(rectF3.centerX() - (ul.M(150.0f) / 2.0f));
        mb4Var.setTranslationY(rectF3.centerY() - (ul.M(150.0f) / 2.0f));
        mb4Var.setScaleX(rectF3.width() / ul.M(150.0f));
        mb4Var.setScaleY(rectF3.height() / ul.M(150.0f));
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
                lf7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                ul.X1(floatValue, rectF4, rectF5, rectF6);
                t7b t7bVar = t7b.this;
                mb4 mb4Var2 = t7bVar.A1;
                mb4Var2.setTranslationX(rectF6.centerX() - (ul.M(150.0f) / 2.0f));
                mb4Var2.setTranslationY(rectF6.centerY() - (ul.M(150.0f) / 2.0f));
                float T1 = ul.T1(Math.max(rectF6.width() / ul.M(150.0f), rectF6.height() / ul.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                mb4Var2.setScaleX(T1);
                mb4Var2.setScaleY(T1);
                ew4 ew4Var = mb4Var2.b;
                ew4Var.d = 360.0f * floatValue;
                ew4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        t7bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    t4b t4bVar2 = t4bVar;
                    if (t4bVar2 != null) {
                        t4bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new l7b(this, ub9Var3, view4, yd6VarArr, zArr, rectF2, t4bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new mh3((byte) 4));
        this.N1.start();
    }
}
