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
public final class c5b extends yx0 implements jr7 {
    public final pa4 A1;
    public final a87 B1;
    public final ArrayList C1;
    public final se0 D1;
    public int E1;
    public k98 F1;
    public int G1;
    public ec6 H1;
    public final zn2[] I1;
    public boolean J1;
    public boolean K1;
    public ov1 L1;
    public View M1;
    public ValueAnimator N1;
    public final ysb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final r4b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final ne0 r1;
    public final o51 s1;
    public final b5b t1;
    public long u1;
    public long v1;
    public final tc6 w1;
    public final oc6 x1;
    public final View y1;
    public final qh2 z1;

    public c5b(android.content.Context r42, final int r43, final long r44, defpackage.ov1 r46, defpackage.a87 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.ysb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c5b.<init>(android.content.Context, int, long, ov1, a87, java.util.ArrayList, boolean, boolean, long, ysb):void");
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
            wt0 g = wt0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && ae2.V((TLRPC.Chat) obj)) {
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
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ne0 ne0Var = this.r1;
        if (i == 0) {
            bc0Var.f(21);
            int i2 = ctb.c8;
            ysb ysbVar = this.h1;
            bc0Var.h(ctb.v0(i2, ysbVar), ctb.v0(i2, ysbVar));
            ne0Var.g(null, bc0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(this.u1));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
            return;
        }
        TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(-this.u1));
        bc0Var.p(M0);
        ne0Var.g(M0, bc0Var);
    }

    public final void D0(long j) {
        b5b b5bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (b5bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = bgc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = bh3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new esa((byte) 4));
            b5bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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
        se0 se0Var = this.D1;
        if (f >= se0Var.getX() && f <= se0Var.getX() + se0Var.getWidth() && f2 >= se0Var.getY() && f2 <= se0Var.getY() + se0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.O3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long z1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            a87 a87Var = this.B1;
            if (a87Var != null && ((z1 = a87Var.z1()) == null || z1.longValue() != this.u1)) {
                a87Var.I5(this.u1);
                b2b b = b2b.b(a87Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                fg7 s1 = fg7.s1(i);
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
                    paidreactionprivacypeer.peer = fg7.s1(i).j1(this.u1);
                }
                nr7.f(i).k(nr7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new ru9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (v0 = ctb.v0(ctb.h5, this.h1)) != this.F0) {
                this.F0 = v0;
                this.E1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.i1).b(this, nr7.O3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.i1).n(this, nr7.O3);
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
        se0 se0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(se0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(se0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(se0Var, property3, f3));
    }

    public final void z0(final e2b e2bVar) {
        k99 k99Var;
        View view;
        n99 n99Var;
        k98 k98Var;
        View view2;
        n99 n99Var2;
        k99 k99Var2;
        a87 a87Var;
        r4b r4bVar = this.o1;
        pa4 pa4Var = this.A1;
        a87 a87Var2 = this.B1;
        if (a87Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yc2) {
                n99Var2 = ((yc2) view3).O;
                n99Var2.getClass();
                k99Var2 = n99Var2.l("stars");
            } else if (view3 instanceof rl1) {
                n99Var2 = ((rl1) view3).F0;
                n99Var2.getClass();
                k99Var2 = n99Var2.l("stars");
            } else {
                n99Var2 = null;
                k99Var2 = null;
            }
            if (k99Var2 == null && n99Var2 != null) {
                v77 t7 = this.L1.t7(a87Var2);
                if (t7 != null && !t7.e.isEmpty()) {
                    ArrayList arrayList = t7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            a87Var = (a87) obj;
                            s77 d = t7.d(a87Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            a87Var = null;
                            break;
                        }
                    }
                    if (a87Var != null) {
                        view3 = this.L1.K6(a87Var.e1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof yc2) {
                        n99Var2 = ((yc2) view3).O;
                        n99Var2.getClass();
                        k99Var2 = n99Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (k99Var2 != null) {
                n99Var = n99Var2;
                k99Var = k99Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            k99Var = null;
            view = null;
            n99Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        r4bVar.getLocationInWindow(iArr);
        rectF.set(r4bVar.H.getBounds());
        rectF.inset(-gl.M(3.5f), -gl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        m4b m4bVar = new m4b(this, (byte) 2);
        pa4Var.b0 = m4bVar;
        if (pa4Var.a0) {
            pa4Var.b0 = null;
            m4bVar.run();
        }
        if (k99Var != null) {
            k99Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        k99 k99Var3 = k99Var;
        oc6[] oc6VarArr = new oc6[1];
        if (this.j1 && (k98Var = this.F1) != null) {
            oc6VarArr[0] = k98Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final ce7 ce7Var = new ce7(this, oc6VarArr, iArr, rectF2, view, n99Var, k99Var3, (byte) 21);
        View view4 = view;
        ce7Var.run();
        pa4Var.setPaused(false);
        pa4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        pa4Var.setTranslationX(rectF3.centerX() - (gl.M(150.0f) / 2.0f));
        pa4Var.setTranslationY(rectF3.centerY() - (gl.M(150.0f) / 2.0f));
        pa4Var.setScaleX(rectF3.width() / gl.M(150.0f));
        pa4Var.setScaleY(rectF3.height() / gl.M(150.0f));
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
                ce7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                gl.W1(floatValue, rectF4, rectF5, rectF6);
                c5b c5bVar = c5b.this;
                pa4 pa4Var2 = c5bVar.A1;
                pa4Var2.setTranslationX(rectF6.centerX() - (gl.M(150.0f) / 2.0f));
                pa4Var2.setTranslationY(rectF6.centerY() - (gl.M(150.0f) / 2.0f));
                float S1 = gl.S1(Math.max(rectF6.width() / gl.M(150.0f), rectF6.height() / gl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                pa4Var2.setScaleX(S1);
                pa4Var2.setScaleY(S1);
                xu4 xu4Var = pa4Var2.b;
                xu4Var.d = 360.0f * floatValue;
                xu4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        c5bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    e2b e2bVar2 = e2bVar;
                    if (e2bVar2 != null) {
                        e2bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new u4b(this, k99Var3, view4, oc6VarArr, zArr, rectF2, e2bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ng3((byte) 4));
        this.N1.start();
    }
}
