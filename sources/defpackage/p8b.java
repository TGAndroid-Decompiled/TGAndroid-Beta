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
public final class p8b extends vy0 implements zu7 {
    public final qb4 A1;
    public final pa7 B1;
    public final ArrayList C1;
    public final qf0 D1;
    public int E1;
    public wc8 F1;
    public int G1;
    public te6 H1;
    public final wo2[] I1;
    public boolean J1;
    public boolean K1;
    public kw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final iwb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final e8b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final lf0 r1;
    public final l61 s1;
    public final o8b t1;
    public long u1;
    public long v1;
    public final if6 w1;
    public final df6 x1;
    public final View y1;
    public final mi2 z1;

    public p8b(android.content.Context r42, final int r43, final long r44, defpackage.kw1 r46, defpackage.pa7 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.iwb r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p8b.<init>(android.content.Context, int, long, kw1, pa7, java.util.ArrayList, boolean, boolean, long, iwb):void");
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
                if ((obj instanceof TLRPC.Chat) && we2.V((TLRPC.Chat) obj)) {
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
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.p = 0.42f;
        long j = this.u1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        lf0 lf0Var = this.r1;
        if (i == 0) {
            zc0Var.f(21);
            int i2 = nwb.c8;
            iwb iwbVar = this.h1;
            zc0Var.h(nwb.w0(i2, iwbVar), nwb.w0(i2, iwbVar));
            lf0Var.g(null, zc0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.i1;
        if (i3 >= 0) {
            TLRPC.User X1 = xi7.s1(i4).X1(Long.valueOf(this.u1));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
            return;
        }
        TLRPC.Chat M0 = xi7.s1(i4).M0(Long.valueOf(-this.u1));
        zc0Var.p(M0);
        lf0Var.g(M0, zc0Var);
    }

    public final void D0(long j) {
        o8b o8bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (o8bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = njc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = gi3.n(messageReactor.peer_id);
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
            Collections.sort(arrayList, new hma((byte) 7));
            o8bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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
        qf0 qf0Var = this.D1;
        if (f >= qf0Var.getX() && f <= qf0Var.getX() + qf0Var.getWidth() && f2 >= qf0Var.getY() && f2 <= qf0Var.getY() + qf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.Q3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            pa7 pa7Var = this.B1;
            if (pa7Var != null && ((A1 = pa7Var.A1()) == null || A1.longValue() != this.u1)) {
                pa7Var.K5(this.u1);
                l5b b = l5b.b(pa7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                xi7 s1 = xi7.s1(i);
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
                    paidreactionprivacypeer.peer = xi7.s1(i).j1(this.u1);
                }
                dv7.f(i).k(dv7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new uu9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.E1 && (w0 = nwb.w0(nwb.h5, this.h1)) != this.F0) {
                this.F0 = w0;
                this.E1 = w0;
                t0(w0);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.i1).b(this, dv7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.i1).n(this, dv7.Q3);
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

    public final void z0(final o5b o5bVar) {
        zc9 zc9Var;
        View view;
        cd9 cd9Var;
        wc8 wc8Var;
        View view2;
        cd9 cd9Var2;
        zc9 zc9Var2;
        pa7 pa7Var;
        e8b e8bVar = this.o1;
        qb4 qb4Var = this.A1;
        pa7 pa7Var2 = this.B1;
        if (pa7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof vd2) {
                cd9Var2 = ((vd2) view3).N;
                cd9Var2.getClass();
                zc9Var2 = cd9Var2.l("stars");
            } else if (view3 instanceof pm1) {
                cd9Var2 = ((pm1) view3).E0;
                cd9Var2.getClass();
                zc9Var2 = cd9Var2.l("stars");
            } else {
                cd9Var2 = null;
                zc9Var2 = null;
            }
            if (zc9Var2 == null && cd9Var2 != null) {
                ka7 u7 = this.L1.u7(pa7Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            pa7Var = (pa7) obj;
                            ha7 d = u7.d(pa7Var);
                            if (d != null) {
                                int i2 = d.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            pa7Var = null;
                            break;
                        }
                    }
                    if (pa7Var != null) {
                        view3 = this.L1.L6(pa7Var.f1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof vd2) {
                        cd9Var2 = ((vd2) view3).N;
                        cd9Var2.getClass();
                        zc9Var2 = cd9Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (zc9Var2 != null) {
                cd9Var = cd9Var2;
                zc9Var = zc9Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.F1 == null) {
            return;
        } else {
            zc9Var = null;
            view = null;
            cd9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        e8bVar.getLocationInWindow(iArr);
        rectF.set(e8bVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        z7b z7bVar = new z7b(this, (byte) 2);
        qb4Var.b0 = z7bVar;
        if (qb4Var.a0) {
            qb4Var.b0 = null;
            z7bVar.run();
        }
        if (zc9Var != null) {
            zc9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        zc9 zc9Var3 = zc9Var;
        df6[] df6VarArr = new df6[1];
        if (this.j1 && (wc8Var = this.F1) != null) {
            df6VarArr[0] = wc8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final rg7 rg7Var = new rg7(this, df6VarArr, iArr, rectF2, view, cd9Var, zc9Var3, (byte) 21);
        View view4 = view;
        rg7Var.run();
        qb4Var.setPaused(false);
        qb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        qb4Var.setTranslationX(rectF3.centerX() - (bm.M(150.0f) / 2.0f));
        qb4Var.setTranslationY(rectF3.centerY() - (bm.M(150.0f) / 2.0f));
        qb4Var.setScaleX(rectF3.width() / bm.M(150.0f));
        qb4Var.setScaleY(rectF3.height() / bm.M(150.0f));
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
                rg7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Y1(floatValue, rectF4, rectF5, rectF6);
                p8b p8bVar = p8b.this;
                qb4 qb4Var2 = p8bVar.A1;
                qb4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                qb4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float U1 = bm.U1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                qb4Var2.setScaleX(U1);
                qb4Var2.setScaleY(U1);
                jw4 jw4Var = qb4Var2.b;
                jw4Var.d = 360.0f * floatValue;
                jw4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        p8bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    o5b o5bVar2 = o5bVar;
                    if (o5bVar2 != null) {
                        o5bVar2.run();
                    }
                }
            }
        });
        this.N1.addListener(new h8b(this, zc9Var3, view4, df6VarArr, zArr, rectF2, o5bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new sh3((byte) 4));
        this.N1.start();
    }
}
