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
public final class s2b extends nx0 implements ap7 {
    public final qa6 A1;
    public final la6 B1;
    public final View C1;
    public final xg2 D1;
    public final r94 E1;
    public final y57 F1;
    public final ArrayList G1;
    public final ie0 H1;
    public int I1;
    public a78 J1;
    public int K1;
    public ca6 L1;
    public final fn2[] M1;
    public boolean N1;
    public boolean O1;
    public cv1 P1;
    public View Q1;
    public ValueAnimator R1;
    public final kqb l1;
    public final int m1;
    public final boolean n1;
    public final boolean o1;
    public final LinearLayout p1;
    public final FrameLayout q1;
    public final LinearLayout r1;
    public final h2b s1;
    public final FrameLayout t1;
    public final FrameLayout u1;
    public final de0 v1;
    public final d51 w1;
    public final r2b x1;
    public long y1;
    public long z1;

    public s2b(android.content.Context r42, final int r43, final long r44, defpackage.cv1 r46, defpackage.y57 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.kqb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s2b.<init>(android.content.Context, int, long, cv1, y57, java.util.ArrayList, boolean, boolean, long, kqb):void");
    }

    @Override
    public final void C(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        Property property = View.ALPHA;
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ie0 ie0Var = this.H1;
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, property3, f3));
    }

    @Override
    public final boolean D() {
        if (this.s1.l0) {
            return false;
        }
        return this.c0;
    }

    public final void F0(final sza szaVar) {
        c79 c79Var;
        View view;
        f79 f79Var;
        a78 a78Var;
        View view2;
        f79 f79Var2;
        c79 c79Var2;
        y57 y57Var;
        h2b h2bVar = this.s1;
        r94 r94Var = this.E1;
        y57 y57Var2 = this.F1;
        if (y57Var2 != null && (view2 = this.P1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.Q1;
            if (view3 instanceof ec2) {
                f79Var2 = ((ec2) view3).O;
                f79Var2.getClass();
                c79Var2 = f79Var2.l("stars");
            } else if (view3 instanceof fl1) {
                f79Var2 = ((fl1) view3).F0;
                f79Var2.getClass();
                c79Var2 = f79Var2.l("stars");
            } else {
                f79Var2 = null;
                c79Var2 = null;
            }
            if (c79Var2 == null && f79Var2 != null) {
                t57 u7 = this.P1.u7(y57Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            y57Var = (y57) obj;
                            q57 d = u7.d(y57Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            y57Var = null;
                            break;
                        }
                    }
                    if (y57Var != null) {
                        view3 = this.P1.K6(y57Var.e1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof ec2) {
                        f79Var2 = ((ec2) view3).O;
                        f79Var2.getClass();
                        c79Var2 = f79Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (c79Var2 != null) {
                f79Var = f79Var2;
                c79Var = c79Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.J1 == null) {
            return;
        } else {
            c79Var = null;
            view = null;
            f79Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        h2bVar.getLocationInWindow(iArr);
        rectF.set(h2bVar.H.getBounds());
        rectF.inset(-gl.M(3.5f), -gl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        c2b c2bVar = new c2b(this, (byte) 2);
        r94Var.b0 = c2bVar;
        if (r94Var.a0) {
            r94Var.b0 = null;
            c2bVar.run();
        }
        if (c79Var != null) {
            c79Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        c79 c79Var3 = c79Var;
        la6[] la6VarArr = new la6[1];
        if (this.n1 && (a78Var = this.J1) != null) {
            la6VarArr[0] = a78Var.c(this.K1);
        }
        final RectF rectF2 = new RectF();
        final zb7 zb7Var = new zb7(this, la6VarArr, iArr, rectF2, view, f79Var, c79Var3, (byte) 21);
        View view4 = view;
        zb7Var.run();
        r94Var.setPaused(false);
        r94Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        r94Var.setTranslationX(rectF3.centerX() - (gl.M(150.0f) / 2.0f));
        r94Var.setTranslationY(rectF3.centerY() - (gl.M(150.0f) / 2.0f));
        r94Var.setScaleX(rectF3.width() / gl.M(150.0f));
        r94Var.setScaleY(rectF3.height() / gl.M(150.0f));
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                zb7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                gl.W1(floatValue, rectF4, rectF5, rectF6);
                s2b s2bVar = s2b.this;
                r94 r94Var2 = s2bVar.E1;
                r94Var2.setTranslationX(rectF6.centerX() - (gl.M(150.0f) / 2.0f));
                r94Var2.setTranslationY(rectF6.centerY() - (gl.M(150.0f) / 2.0f));
                float S1 = gl.S1(Math.max(rectF6.width() / gl.M(150.0f), rectF6.height() / gl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                r94Var2.setScaleX(S1);
                r94Var2.setScaleY(S1);
                vt4 vt4Var = r94Var2.b;
                vt4Var.d = 360.0f * floatValue;
                vt4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        s2bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    sza szaVar2 = szaVar;
                    if (szaVar2 != null) {
                        szaVar2.run();
                    }
                }
            }
        });
        this.R1.addListener(new k2b(this, c79Var3, view4, la6VarArr, zArr, rectF2, szaVar));
        this.R1.setDuration(800L);
        this.R1.setInterpolator(new rf3((byte) 4));
        this.R1.start();
    }

    public final boolean G0() {
        if (!this.n1) {
            kt0 g = kt0.g(this.m1);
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
                if ((obj instanceof TLRPC.Chat) && fd2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void H() {
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.H();
    }

    public final void H0(boolean z) {
        boolean z2;
        FrameLayout frameLayout = this.t1;
        int i = 0;
        if (frameLayout.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != G0()) {
            if (!G0()) {
                i = 8;
            }
            frameLayout.setVisibility(i);
            if (z) {
                if (G0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.r1, changeBounds);
            }
        }
    }

    public final void I0() {
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.p = 0.42f;
        long j = this.y1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        de0 de0Var = this.v1;
        if (i == 0) {
            rb0Var.f(21);
            int i2 = pqb.c8;
            kqb kqbVar = this.l1;
            rb0Var.h(pqb.v0(i2, kqbVar), pqb.v0(i2, kqbVar));
            de0Var.g(null, rb0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.m1;
        if (i3 >= 0) {
            TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(this.y1));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
            return;
        }
        TLRPC.Chat M0 = ce7.s1(i4).M0(Long.valueOf(-this.y1));
        rb0Var.p(M0);
        de0Var.g(M0, rb0Var);
    }

    public final void J0(long j) {
        r2b r2bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.n1 || this.o1 || j <= 0) && (r2bVar = this.x1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = pdc.h(this.m1).e();
            int i = 1;
            ArrayList arrayList2 = this.G1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = fg3.n(messageReactor.peer_id);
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
                if (this.y1 == 2666000) {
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
            Collections.sort(arrayList, new spa((byte) 4));
            r2bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean U(float f, float f2) {
        ie0 ie0Var = this.H1;
        if (f >= ie0Var.getX() && f <= ie0Var.getX() + ie0Var.getWidth() && f2 >= ie0Var.getY() && f2 <= ie0Var.getY() + ie0Var.getHeight()) {
            return false;
        }
        return super.U(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.P3) {
            H0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long z1;
        if (!this.N1 && !this.O1) {
            this.O1 = true;
            y57 y57Var = this.F1;
            if (y57Var != null && ((z1 = y57Var.z1()) == null || z1.longValue() != this.y1)) {
                y57Var.I5(this.y1);
                pza b = pza.b(y57Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.m1;
                ce7 s1 = ce7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.y1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ce7.s1(i).j1(this.y1);
                }
                ep7.f(i).k(ep7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.y1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new is9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.m1).b(this, ep7.P3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.m1).n(this, ep7.P3);
    }

    @Override
    public final void p0() {
        int v0;
        super.p0();
        try {
            if (this.G0 < 0 && this.H0 == this.I1 && (v0 = pqb.v0(pqb.h5, this.l1)) != this.H0) {
                this.H0 = v0;
                this.I1 = v0;
                y0(v0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
