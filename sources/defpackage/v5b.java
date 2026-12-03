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
public final class v5b extends ky0 implements zr7 {
    public final ib4 A1;
    public final s87 B1;
    public final ArrayList C1;
    public final ff0 D1;
    public int E1;
    public aa8 F1;
    public int G1;
    public xc6 H1;
    public final mo2[] I1;
    public boolean J1;
    public boolean K1;
    public bw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final rtb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final k5b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final af0 r1;
    public final a61 s1;
    public final u5b t1;
    public long u1;
    public long v1;
    public final md6 w1;
    public final hd6 x1;
    public final View y1;
    public final di2 z1;

    public v5b(android.content.Context r42, final int r43, final long r44, defpackage.bw1 r46, defpackage.s87 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.rtb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v5b.<init>(android.content.Context, int, long, bw1, s87, java.util.ArrayList, boolean, boolean, long, rtb):void");
    }

    public final boolean A0() {
        if (!this.j1) {
            iu0 g = iu0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && ne2.V((TLRPC.Chat) obj)) {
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
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        af0 af0Var = this.r1;
        if (i == 0) {
            oc0Var.f(21);
            int i2 = wtb.c8;
            rtb rtbVar = this.h1;
            oc0Var.h(wtb.v0(i2, rtbVar), wtb.v0(i2, rtbVar));
            af0Var.g(null, oc0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(this.u1));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
            return;
        }
        TLRPC.Chat M0 = yg7.s1(i4).M0(Long.valueOf(-this.u1));
        oc0Var.p(M0);
        af0Var.g(M0, oc0Var);
    }

    public final void D0(long j) {
        u5b u5bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (u5bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = xgc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = uh3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new xsa((byte) 4));
            u5bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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
        ff0 ff0Var = this.D1;
        if (f >= ff0Var.getX() && f <= ff0Var.getX() + ff0Var.getWidth() && f2 >= ff0Var.getY() && f2 <= ff0Var.getY() + ff0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.O3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long z1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            s87 s87Var = this.B1;
            if (s87Var != null && ((z1 = s87Var.z1()) == null || z1.longValue() != this.u1)) {
                s87Var.J5(this.u1);
                u2b b = u2b.b(s87Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                yg7 s1 = yg7.s1(i);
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
                    paidreactionprivacypeer.peer = yg7.s1(i).j1(this.u1);
                }
                ds7.f(i).k(ds7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new hv9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (v0 = wtb.v0(wtb.h5, this.h1)) != this.F0) {
                this.F0 = v0;
                this.E1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.i1).b(this, ds7.O3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.i1).n(this, ds7.O3);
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
        ff0 ff0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(ff0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ff0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ff0Var, property3, f3));
    }

    @Override
    public final boolean z() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final void z0(final x2b x2bVar) {
        ca9 ca9Var;
        View view;
        fa9 fa9Var;
        aa8 aa8Var;
        View view2;
        fa9 fa9Var2;
        ca9 ca9Var2;
        s87 s87Var;
        k5b k5bVar = this.o1;
        ib4 ib4Var = this.A1;
        s87 s87Var2 = this.B1;
        if (s87Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof ld2) {
                fa9Var2 = ((ld2) view3).O;
                fa9Var2.getClass();
                ca9Var2 = fa9Var2.l("stars");
            } else if (view3 instanceof em1) {
                fa9Var2 = ((em1) view3).F0;
                fa9Var2.getClass();
                ca9Var2 = fa9Var2.l("stars");
            } else {
                fa9Var2 = null;
                ca9Var2 = null;
            }
            if (ca9Var2 == null && fa9Var2 != null) {
                n87 u7 = this.L1.u7(s87Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            s87Var = (s87) obj;
                            k87 d = u7.d(s87Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            s87Var = null;
                            break;
                        }
                    }
                    if (s87Var != null) {
                        view3 = this.L1.L6(s87Var.e1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof ld2) {
                        fa9Var2 = ((ld2) view3).O;
                        fa9Var2.getClass();
                        ca9Var2 = fa9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (ca9Var2 != null) {
                fa9Var = fa9Var2;
                ca9Var = ca9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            ca9Var = null;
            view = null;
            fa9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        k5bVar.getLocationInWindow(iArr);
        rectF.set(k5bVar.H.getBounds());
        rectF.inset(-ol.M(3.5f), -ol.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        f5b f5bVar = new f5b(this, (byte) 2);
        ib4Var.b0 = f5bVar;
        if (ib4Var.a0) {
            ib4Var.b0 = null;
            f5bVar.run();
        }
        if (ca9Var != null) {
            ca9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        ca9 ca9Var3 = ca9Var;
        hd6[] hd6VarArr = new hd6[1];
        if (this.j1 && (aa8Var = this.F1) != null) {
            hd6VarArr[0] = aa8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final ue7 ue7Var = new ue7(this, hd6VarArr, iArr, rectF2, view, fa9Var, ca9Var3, (byte) 21);
        View view4 = view;
        ue7Var.run();
        ib4Var.setPaused(false);
        ib4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        ib4Var.setTranslationX(rectF3.centerX() - (ol.M(150.0f) / 2.0f));
        ib4Var.setTranslationY(rectF3.centerY() - (ol.M(150.0f) / 2.0f));
        ib4Var.setScaleX(rectF3.width() / ol.M(150.0f));
        ib4Var.setScaleY(rectF3.height() / ol.M(150.0f));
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
                ue7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                ol.W1(floatValue, rectF4, rectF5, rectF6);
                v5b v5bVar = v5b.this;
                ib4 ib4Var2 = v5bVar.A1;
                ib4Var2.setTranslationX(rectF6.centerX() - (ol.M(150.0f) / 2.0f));
                ib4Var2.setTranslationY(rectF6.centerY() - (ol.M(150.0f) / 2.0f));
                float S1 = ol.S1(Math.max(rectF6.width() / ol.M(150.0f), rectF6.height() / ol.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                ib4Var2.setScaleX(S1);
                ib4Var2.setScaleY(S1);
                pv4 pv4Var = ib4Var2.b;
                pv4Var.d = 360.0f * floatValue;
                pv4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        v5bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    x2b x2bVar2 = x2bVar;
                    if (x2bVar2 != null) {
                        x2bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new n5b(this, ca9Var3, view4, hd6VarArr, zArr, rectF2, x2bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new gh3((byte) 4));
        this.N1.start();
    }
}
