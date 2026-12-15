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
public final class bab extends vy0 implements ov7 {
    public final gc4 A1;
    public final bb7 B1;
    public final ArrayList C1;
    public final rf0 D1;
    public int E1;
    public td8 F1;
    public int G1;
    public qf6 H1;
    public final ip2[] I1;
    public boolean J1;
    public boolean K1;
    public gw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final ayb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final q9b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final mf0 r1;
    public final o61 s1;
    public final aab t1;
    public long u1;
    public long v1;
    public final gg6 w1;
    public final bg6 x1;
    public final View y1;
    public final yi2 z1;

    public bab(android.content.Context r42, final int r43, final long r44, defpackage.gw1 r46, defpackage.bb7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.ayb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bab.<init>(android.content.Context, int, long, gw1, bb7, java.util.ArrayList, boolean, boolean, long, ayb):void");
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
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        mf0 mf0Var = this.r1;
        if (i == 0) {
            ad0Var.f(21);
            int i2 = eyb.W7;
            ayb aybVar = this.h1;
            ad0Var.h(eyb.u0(i2, aybVar), eyb.u0(i2, aybVar));
            mf0Var.g(null, ad0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = mj7.s1(i4).X1(Long.valueOf(this.u1));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            return;
        }
        TLRPC.Chat M0 = mj7.s1(i4).M0(Long.valueOf(-this.u1));
        ad0Var.p(M0);
        mf0Var.g(M0, ad0Var);
    }

    public final void D0(long j) {
        aab aabVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (aabVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = glc.h(this.i1).e();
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
            Collections.sort(arrayList, new ona((byte) 7));
            aabVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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
        if (i == sv7.Q3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            bb7 bb7Var = this.B1;
            if (bb7Var != null && ((A1 = bb7Var.A1()) == null || A1.longValue() != this.u1)) {
                bb7Var.N5(this.u1);
                x6b b = x6b.b(bb7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                mj7 s1 = mj7.s1(i);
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
                    paidreactionprivacypeer.peer = mj7.s1(i).j1(this.u1);
                }
                sv7.f(i).k(sv7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new vv9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (u0 = eyb.u0(eyb.b5, this.h1)) != this.F0) {
                this.F0 = u0;
                this.E1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.i1).b(this, sv7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.i1).n(this, sv7.Q3);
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

    public final void z0(final a7b a7bVar) {
        wd9 wd9Var;
        View view;
        zd9 zd9Var;
        td8 td8Var;
        View view2;
        zd9 zd9Var2;
        wd9 wd9Var2;
        bb7 bb7Var;
        q9b q9bVar = this.o1;
        gc4 gc4Var = this.A1;
        bb7 bb7Var2 = this.B1;
        if (bb7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yd2) {
                zd9Var2 = ((yd2) view3).O;
                zd9Var2.getClass();
                wd9Var2 = zd9Var2.l("stars");
            } else if (view3 instanceof lm1) {
                zd9Var2 = ((lm1) view3).a0;
                zd9Var2.getClass();
                wd9Var2 = zd9Var2.l("stars");
            } else {
                zd9Var2 = null;
                wd9Var2 = null;
            }
            if (wd9Var2 == null && zd9Var2 != null) {
                wa7 r7 = this.L1.r7(bb7Var2);
                if (r7 != null && !r7.e.isEmpty()) {
                    ArrayList arrayList = r7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            bb7Var = (bb7) obj;
                            ta7 d = r7.d(bb7Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            bb7Var = null;
                            break;
                        }
                    }
                    if (bb7Var != null) {
                        view3 = this.L1.K6(bb7Var.f1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof yd2) {
                        zd9Var2 = ((yd2) view3).O;
                        zd9Var2.getClass();
                        wd9Var2 = zd9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (wd9Var2 != null) {
                zd9Var = zd9Var2;
                wd9Var = wd9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            wd9Var = null;
            view = null;
            zd9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        q9bVar.getLocationInWindow(iArr);
        rectF.set(q9bVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        l9b l9bVar = new l9b(this, (byte) 2);
        gc4Var.b0 = l9bVar;
        if (gc4Var.a0) {
            gc4Var.b0 = null;
            l9bVar.run();
        }
        if (wd9Var != null) {
            wd9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        wd9 wd9Var3 = wd9Var;
        bg6[] bg6VarArr = new bg6[1];
        if (this.j1 && (td8Var = this.F1) != null) {
            bg6VarArr[0] = td8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final fh7 fh7Var = new fh7(this, bg6VarArr, iArr, rectF2, view, zd9Var, wd9Var3, (byte) 21);
        View view4 = view;
        fh7Var.run();
        gc4Var.setPaused(false);
        gc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        gc4Var.setTranslationX(rectF3.centerX() - (bm.M(150.0f) / 2.0f));
        gc4Var.setTranslationY(rectF3.centerY() - (bm.M(150.0f) / 2.0f));
        gc4Var.setScaleX(rectF3.width() / bm.M(150.0f));
        gc4Var.setScaleY(rectF3.height() / bm.M(150.0f));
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
                fh7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Y1(floatValue, rectF4, rectF5, rectF6);
                bab babVar = bab.this;
                gc4 gc4Var2 = babVar.A1;
                gc4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                gc4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float U1 = bm.U1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                gc4Var2.setScaleX(U1);
                gc4Var2.setScaleY(U1);
                xw4 xw4Var = gc4Var2.b;
                xw4Var.d = 360.0f * floatValue;
                xw4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        babVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    a7b a7bVar2 = a7bVar;
                    if (a7bVar2 != null) {
                        a7bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new t9b(this, wd9Var3, view4, bg6VarArr, zArr, rectF2, a7bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ei3((byte) 4));
        this.N1.start();
    }
}
