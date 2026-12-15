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
public final class aab extends vy0 implements nv7 {
    public final fc4 A1;
    public final ab7 B1;
    public final ArrayList C1;
    public final rf0 D1;
    public int E1;
    public sd8 F1;
    public int G1;
    public pf6 H1;
    public final ip2[] I1;
    public boolean J1;
    public boolean K1;
    public gw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final yxb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final p9b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final mf0 r1;
    public final o61 s1;
    public final z9b t1;
    public long u1;
    public long v1;
    public final fg6 w1;
    public final ag6 x1;
    public final View y1;
    public final yi2 z1;

    public aab(android.content.Context r42, final int r43, final long r44, defpackage.gw1 r46, defpackage.ab7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.yxb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aab.<init>(android.content.Context, int, long, gw1, ab7, java.util.ArrayList, boolean, boolean, long, yxb):void");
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
                if ((obj instanceof TLRPC.Chat) && bf2.V((TLRPC.Chat) obj)) {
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
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        mf0 mf0Var = this.r1;
        if (i == 0) {
            ad0Var.f(21);
            int i2 = cyb.W7;
            yxb yxbVar = this.h1;
            ad0Var.h(cyb.u0(i2, yxbVar), cyb.u0(i2, yxbVar));
            mf0Var.g(null, ad0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = lj7.s1(i4).X1(Long.valueOf(this.u1));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            return;
        }
        TLRPC.Chat M0 = lj7.s1(i4).M0(Long.valueOf(-this.u1));
        ad0Var.p(M0);
        mf0Var.g(M0, ad0Var);
    }

    public final void D0(long j) {
        z9b z9bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (z9bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = dlc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = si3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new nna((byte) 7));
            z9bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final void F() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.F();
    }

    @Override
    public final boolean R(float f, float f2) {
        rf0 rf0Var = this.D1;
        if (f >= rf0Var.getX() && f <= rf0Var.getX() + rf0Var.getWidth() && f2 >= rf0Var.getY() && f2 <= rf0Var.getY() + rf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.Q3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            ab7 ab7Var = this.B1;
            if (ab7Var != null && ((A1 = ab7Var.A1()) == null || A1.longValue() != this.u1)) {
                ab7Var.N5(this.u1);
                w6b b = w6b.b(ab7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                lj7 s1 = lj7.s1(i);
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
                    paidreactionprivacypeer.peer = lj7.s1(i).j1(this.u1);
                }
                rv7.f(i).k(rv7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new uv9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (u0 = cyb.u0(cyb.b5, this.h1)) != this.F0) {
                this.F0 = u0;
                this.E1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.i1).b(this, rv7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.i1).n(this, rv7.Q3);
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
        rf0 rf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, property3, f3));
    }

    public final void z0(final z6b z6bVar) {
        vd9 vd9Var;
        View view;
        yd9 yd9Var;
        sd8 sd8Var;
        View view2;
        yd9 yd9Var2;
        vd9 vd9Var2;
        ab7 ab7Var;
        p9b p9bVar = this.o1;
        fc4 fc4Var = this.A1;
        ab7 ab7Var2 = this.B1;
        if (ab7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yd2) {
                yd9Var2 = ((yd2) view3).O;
                yd9Var2.getClass();
                vd9Var2 = yd9Var2.l("stars");
            } else if (view3 instanceof lm1) {
                yd9Var2 = ((lm1) view3).a0;
                yd9Var2.getClass();
                vd9Var2 = yd9Var2.l("stars");
            } else {
                yd9Var2 = null;
                vd9Var2 = null;
            }
            if (vd9Var2 == null && yd9Var2 != null) {
                va7 r7 = this.L1.r7(ab7Var2);
                if (r7 != null && !r7.e.isEmpty()) {
                    ArrayList arrayList = r7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ab7Var = (ab7) obj;
                            sa7 d = r7.d(ab7Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            ab7Var = null;
                            break;
                        }
                    }
                    if (ab7Var != null) {
                        view3 = this.L1.K6(ab7Var.f1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof yd2) {
                        yd9Var2 = ((yd2) view3).O;
                        yd9Var2.getClass();
                        vd9Var2 = yd9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (vd9Var2 != null) {
                yd9Var = yd9Var2;
                vd9Var = vd9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            vd9Var = null;
            view = null;
            yd9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        p9bVar.getLocationInWindow(iArr);
        rectF.set(p9bVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        k9b k9bVar = new k9b(this, (byte) 2);
        fc4Var.b0 = k9bVar;
        if (fc4Var.a0) {
            fc4Var.b0 = null;
            k9bVar.run();
        }
        if (vd9Var != null) {
            vd9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        vd9 vd9Var3 = vd9Var;
        ag6[] ag6VarArr = new ag6[1];
        if (this.j1 && (sd8Var = this.F1) != null) {
            ag6VarArr[0] = sd8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final eh7 eh7Var = new eh7(this, ag6VarArr, iArr, rectF2, view, yd9Var, vd9Var3, (byte) 21);
        View view4 = view;
        eh7Var.run();
        fc4Var.setPaused(false);
        fc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        fc4Var.setTranslationX(rectF3.centerX() - (bm.M(150.0f) / 2.0f));
        fc4Var.setTranslationY(rectF3.centerY() - (bm.M(150.0f) / 2.0f));
        fc4Var.setScaleX(rectF3.width() / bm.M(150.0f));
        fc4Var.setScaleY(rectF3.height() / bm.M(150.0f));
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
                eh7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Y1(floatValue, rectF4, rectF5, rectF6);
                aab aabVar = aab.this;
                fc4 fc4Var2 = aabVar.A1;
                fc4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                fc4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float U1 = bm.U1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                fc4Var2.setScaleX(U1);
                fc4Var2.setScaleY(U1);
                ww4 ww4Var = fc4Var2.b;
                ww4Var.d = 360.0f * floatValue;
                ww4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        aabVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    z6b z6bVar2 = z6bVar;
                    if (z6bVar2 != null) {
                        z6bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new s9b(this, vd9Var3, view4, ag6VarArr, zArr, rectF2, z6bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ei3((byte) 4));
        this.N1.start();
    }
}
