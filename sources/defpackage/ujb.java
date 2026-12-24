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
import org.telegram.tlgen.TLMethod_messages_togglePaidReactionPrivacy;
import org.telegram.ui.LaunchActivity;
public final class ujb extends i01 implements f38 {
    public final qm6 A1;
    public final View B1;
    public final fl2 C1;
    public final xg4 D1;
    public final fi7 E1;
    public final ArrayList F1;
    public final dh0 G1;
    public int H1;
    public yl8 I1;
    public int J1;
    public gm6 K1;
    public final pr2[] L1;
    public boolean M1;
    public boolean N1;
    public yx1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final h8c k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final jjb r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final yg0 u1;
    public final f81 v1;
    public final tjb w1;
    public long x1;
    public long y1;
    public final vm6 z1;

    public ujb(android.content.Context r42, final int r43, final long r44, defpackage.yx1 r46, defpackage.fi7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.h8c r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujb.<init>(android.content.Context, int, long, yx1, fi7, java.util.ArrayList, boolean, boolean, long, h8c):void");
    }

    @Override
    public final boolean A() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }

    public final void A0(final ugb ugbVar) {
        nm9 nm9Var;
        View view;
        qm9 qm9Var;
        yl8 yl8Var;
        View view2;
        qm9 qm9Var2;
        nm9 nm9Var2;
        fi7 fi7Var;
        jjb jjbVar = this.r1;
        xg4 xg4Var = this.D1;
        fi7 fi7Var2 = this.E1;
        if (fi7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof eg2) {
                qm9Var2 = ((eg2) view3).R;
                qm9Var2.getClass();
                nm9Var2 = qm9Var2.l("stars");
            } else if (view3 instanceof fo1) {
                qm9Var2 = ((fo1) view3).d0;
                qm9Var2.getClass();
                nm9Var2 = qm9Var2.l("stars");
            } else {
                qm9Var2 = null;
                nm9Var2 = null;
            }
            if (nm9Var2 == null && qm9Var2 != null) {
                ai7 A7 = this.O1.A7(fi7Var2);
                if (A7 != null && !A7.e.isEmpty()) {
                    ArrayList arrayList = A7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            fi7Var = (fi7) obj;
                            xh7 e = A7.e(fi7Var);
                            if (e != null) {
                                int i2 = e.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            fi7Var = null;
                            break;
                        }
                    }
                    if (fi7Var != null) {
                        view3 = this.O1.S6(fi7Var.i1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof eg2) {
                        qm9Var2 = ((eg2) view3).R;
                        qm9Var2.getClass();
                        nm9Var2 = qm9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (nm9Var2 != null) {
                qm9Var = qm9Var2;
                nm9Var = nm9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.I1 == null) {
            return;
        } else {
            nm9Var = null;
            view = null;
            qm9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        jjbVar.getLocationInWindow(iArr);
        rectF.set(jjbVar.K.getBounds());
        rectF.inset(-cn.M(3.5f), -cn.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        ejb ejbVar = new ejb(this, (byte) 2);
        xg4Var.e0 = ejbVar;
        if (xg4Var.d0) {
            xg4Var.e0 = null;
            ejbVar.run();
        }
        if (nm9Var != null) {
            nm9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        nm9 nm9Var3 = nm9Var;
        qm6[] qm6VarArr = new qm6[1];
        if (this.m1 && (yl8Var = this.I1) != null) {
            qm6VarArr[0] = yl8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final lo7 lo7Var = new lo7(this, qm6VarArr, iArr, rectF2, view, qm9Var, nm9Var3, (byte) 20);
        View view4 = view;
        lo7Var.run();
        xg4Var.setPaused(false);
        xg4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        xg4Var.setTranslationX(rectF3.centerX() - (cn.M(150.0f) / 2.0f));
        xg4Var.setTranslationY(rectF3.centerY() - (cn.M(150.0f) / 2.0f));
        xg4Var.setScaleX(rectF3.width() / cn.M(150.0f));
        xg4Var.setScaleY(rectF3.height() / cn.M(150.0f));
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
                lo7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                cn.Z1(floatValue, rectF4, rectF5, rectF6);
                ujb ujbVar = ujb.this;
                xg4 xg4Var2 = ujbVar.D1;
                xg4Var2.setTranslationX(rectF6.centerX() - (cn.M(150.0f) / 2.0f));
                xg4Var2.setTranslationY(rectF6.centerY() - (cn.M(150.0f) / 2.0f));
                float V1 = cn.V1(Math.max(rectF6.width() / cn.M(150.0f), rectF6.height() / cn.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                xg4Var2.setScaleX(V1);
                xg4Var2.setScaleY(V1);
                g25 g25Var = xg4Var2.b;
                g25Var.d = 360.0f * floatValue;
                g25Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        ujbVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    ugb ugbVar2 = ugbVar;
                    if (ugbVar2 != null) {
                        ugbVar2.run();
                    }
                }
            }
        });
        this.Q1.addListener(new mjb(this, nm9Var3, view4, qm6VarArr, zArr, rectF2, ugbVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new wl3((byte) 4));
        this.Q1.start();
    }

    public final boolean B0() {
        if (!this.m1) {
            gw0 g = gw0.g(this.l1);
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
                if ((obj instanceof TLRPC.Chat) && hh2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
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

    @Override
    public final void D() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.D();
    }

    public final void D0() {
        le0 le0Var = new le0((h8c) null);
        le0Var.p = 0.42f;
        long j = this.x1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        yg0 yg0Var = this.u1;
        if (i == 0) {
            le0Var.f(21);
            int i2 = l8c.W7;
            h8c h8cVar = this.k1;
            le0Var.h(l8c.u0(i2, h8cVar), l8c.u0(i2, h8cVar));
            yg0Var.g(null, le0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.l1;
        if (i3 >= 0) {
            TLRPC.User a2 = pq7.v1(i4).a2(Long.valueOf(this.x1));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
            return;
        }
        TLRPC.Chat N0 = pq7.v1(i4).N0(Long.valueOf(-this.x1));
        le0Var.p(N0);
        yg0Var.g(N0, le0Var);
    }

    public final void E0(long j) {
        tjb tjbVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (tjbVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = hwc.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = km3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new zfa((byte) 13));
            tjbVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean Q(float f, float f2) {
        dh0 dh0Var = this.G1;
        if (f >= dh0Var.getX() && f <= dh0Var.getX() + dh0Var.getWidth() && f2 >= dh0Var.getY() && f2 <= dh0Var.getY() + dh0Var.getHeight()) {
            return false;
        }
        return super.Q(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.T3) {
            C0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long D1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            fi7 fi7Var = this.E1;
            if (fi7Var != null && ((D1 = fi7Var.D1()) == null || D1.longValue() != this.x1)) {
                fi7Var.X5(this.x1);
                rgb b = rgb.b(fi7Var);
                TLMethod_messages_togglePaidReactionPrivacy tLMethod_messages_togglePaidReactionPrivacy = new TLMethod_messages_togglePaidReactionPrivacy();
                int i = this.l1;
                pq7 v1 = pq7.v1(i);
                long j = b.a;
                int i2 = b.b;
                tLMethod_messages_togglePaidReactionPrivacy.peer = v1.m1(j);
                tLMethod_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = pq7.v1(i).m1(this.x1);
                }
                j38.f(i).k(j38.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_togglePaidReactionPrivacy, new aka(this, (byte) 4));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 < 0 && this.I0 == this.H1 && (u0 = l8c.u0(l8c.b5, this.k1)) != this.I0) {
                this.I0 = u0;
                this.H1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.l1).b(this, j38.T3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.l1).n(this, j38.T3);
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
        dh0 dh0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, property3, f3));
    }
}
