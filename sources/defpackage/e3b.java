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
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class e3b extends sy0 implements ss7 {
    public final tc6 A1;
    public final View B1;
    public final xg2 C1;
    public final ya4 D1;
    public final z77 E1;
    public final ArrayList F1;
    public final bg0 G1;
    public int H1;
    public ra8 I1;
    public int J1;
    public kc6 K1;
    public final fn2[] L1;
    public boolean M1;
    public boolean N1;
    public wu1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final wue k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final t2b r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final wf0 u1;
    public final k61 v1;
    public final d3b w1;
    public long x1;
    public long y1;
    public final yc6 z1;

    public e3b(android.content.Context r42, final int r43, final long r44, defpackage.wu1 r46, defpackage.z77 r47, java.util.ArrayList r48, boolean r49, final boolean r50, long r51, final defpackage.wue r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e3b.<init>(android.content.Context, int, long, wu1, z77, java.util.ArrayList, boolean, boolean, long, wue):void");
    }

    public final boolean A0() {
        if (!this.m1) {
            qu0 g = qu0.g(this.l1);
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
                if ((obj instanceof iqb) && gd2.V((iqb) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B0(boolean z) {
        boolean z2;
        FrameLayout frameLayout = this.s1;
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
                TransitionManager.beginDelayedTransition(this.q1, changeBounds);
            }
        }
    }

    @Override
    public final void C() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.C();
    }

    public final void C0() {
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p = 0.42f;
        long j = this.x1;
        int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        wf0 wf0Var = this.u1;
        if (i == 0) {
            nd0Var.f(21);
            int i2 = ave.W7;
            wue wueVar = this.k1;
            nd0Var.h(ave.u0(i2, wueVar), ave.u0(i2, wueVar));
            wf0Var.g(null, nd0Var);
            return;
        }
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.l1;
        if (i3 >= 0) {
            s8d b2 = gg7.w1(i4).b2(Long.valueOf(this.x1));
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
            return;
        }
        iqb O0 = gg7.w1(i4).O0(Long.valueOf(-this.x1));
        nd0Var.o(O0);
        wf0Var.g(O0, nd0Var);
    }

    public final void D0(long j) {
        d3b d3bVar;
        long j2;
        long j3;
        boolean z;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (d3bVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = zhf.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    dhc dhcVar = (dhc) arrayList2.get(i2);
                    long n = nth.n(dhcVar.peer_id);
                    long j5 = j4;
                    boolean z2 = dhcVar.anonymous;
                    if (z2) {
                        if (dhcVar.my) {
                            n = e;
                        } else {
                            n = (-i2) - i;
                        }
                    }
                    if (!dhcVar.my && n != e) {
                        long j6 = dhcVar.count;
                        ?? obj = new Object();
                        obj.a = z2;
                        obj.b = false;
                        obj.c = n;
                        obj.d = j6;
                        arrayList.add(obj);
                    } else {
                        j3 = dhcVar.count;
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
            Collections.sort(arrayList, new mx9((byte) 17));
            d3bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override
    public final boolean P(float f, float f2) {
        bg0 bg0Var = this.G1;
        if (f >= bg0Var.getX() && f <= bg0Var.getX() + bg0Var.getWidth() && f2 >= bg0Var.getY() && f2 <= bg0Var.getY() + bg0Var.getHeight()) {
            return false;
        }
        return super.P(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.T3) {
            B0(true);
        }
    }

    @Override
    public final void dismiss() {
        Long E1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            z77 z77Var = this.E1;
            if (z77Var != null && ((E1 = z77Var.E1()) == null || E1.longValue() != this.x1)) {
                z77Var.Z5(this.x1);
                e0b b = e0b.b(z77Var);
                ?? tLMethod = new TLMethod();
                int i = this.l1;
                gg7 w1 = gg7.w1(i);
                long j = b.a;
                int i2 = b.b;
                tLMethod.peer = w1.n1(j);
                tLMethod.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    tLMethod.isPrivate = new TLObject();
                } else if (j2 == 2666000) {
                    tLMethod.isPrivate = new TLObject();
                } else {
                    ?? tLObject = new TLObject();
                    tLMethod.isPrivate = tLObject;
                    tLObject.peer = gg7.w1(i).n1(this.x1);
                }
                ws7.f(i).k(ws7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new oka(this, (byte) 3));
            }
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 < 0 && this.I0 == this.H1 && (u0 = ave.u0(ave.b5, this.k1)) != this.I0) {
                this.I0 = u0;
                this.H1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.l1).b(this, ws7.T3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.l1).n(this, ws7.T3);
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
        bg0 bg0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(bg0Var, property, f));
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(bg0Var, property2, f2));
        Property property3 = View.SCALE_Y;
        if (!z) {
            f3 = 0.6f;
        }
        arrayList.add(ObjectAnimator.ofFloat(bg0Var, property3, f3));
    }

    @Override
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }

    public final void z0(final h0b h0bVar) {
        n99 n99Var;
        View view;
        q99 q99Var;
        ra8 ra8Var;
        View view2;
        q99 q99Var2;
        n99 n99Var2;
        z77 z77Var;
        t2b t2bVar = this.r1;
        ya4 ya4Var = this.D1;
        z77 z77Var2 = this.E1;
        if (z77Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof hc2) {
                q99Var2 = ((hc2) view3).R;
                q99Var2.getClass();
                n99Var2 = q99Var2.l("stars");
            } else if (view3 instanceof wl1) {
                q99Var2 = ((wl1) view3).d0;
                q99Var2.getClass();
                n99Var2 = q99Var2.l("stars");
            } else {
                q99Var2 = null;
                n99Var2 = null;
            }
            if (n99Var2 == null && q99Var2 != null) {
                u77 D7 = this.O1.D7(z77Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            z77Var = (z77) obj;
                            r77 e = D7.e(z77Var);
                            if (e != null) {
                                int i2 = e.l;
                                if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                    break;
                                }
                            }
                        } else {
                            z77Var = null;
                            break;
                        }
                    }
                    if (z77Var != null) {
                        view3 = this.O1.U6(z77Var.j1(), false);
                    }
                }
                if (view3 != null) {
                    if (view3 instanceof hc2) {
                        q99Var2 = ((hc2) view3).R;
                        q99Var2.getClass();
                        n99Var2 = q99Var2.l("stars");
                    }
                } else {
                    return;
                }
            }
            if (n99Var2 != null) {
                q99Var = q99Var2;
                n99Var = n99Var2;
                view = view3;
            } else {
                return;
            }
        } else if (this.I1 == null) {
            return;
        } else {
            n99Var = null;
            view = null;
            q99Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        t2bVar.getLocationInWindow(iArr);
        rectF.set(t2bVar.K.getBounds());
        rectF.inset(-pm.M(3.5f), -pm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        o2b o2bVar = new o2b(this, (byte) 2);
        ya4Var.e0 = o2bVar;
        if (ya4Var.d0) {
            ya4Var.e0 = null;
            o2bVar.run();
        }
        if (n99Var != null) {
            n99Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        n99 n99Var3 = n99Var;
        tc6[] tc6VarArr = new tc6[1];
        if (this.m1 && (ra8Var = this.I1) != null) {
            tc6VarArr[0] = ra8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final yd7 yd7Var = new yd7(this, tc6VarArr, iArr, rectF2, view, q99Var, n99Var3, (byte) 20);
        View view4 = view;
        yd7Var.run();
        ya4Var.setPaused(false);
        ya4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        ya4Var.setTranslationX(rectF3.centerX() - (pm.M(150.0f) / 2.0f));
        ya4Var.setTranslationY(rectF3.centerY() - (pm.M(150.0f) / 2.0f));
        ya4Var.setScaleX(rectF3.width() / pm.M(150.0f));
        ya4Var.setScaleY(rectF3.height() / pm.M(150.0f));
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
                yd7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                pm.Z1(floatValue, rectF4, rectF5, rectF6);
                e3b e3bVar = e3b.this;
                ya4 ya4Var2 = e3bVar.D1;
                ya4Var2.setTranslationX(rectF6.centerX() - (pm.M(150.0f) / 2.0f));
                ya4Var2.setTranslationY(rectF6.centerY() - (pm.M(150.0f) / 2.0f));
                float V1 = pm.V1(Math.max(rectF6.width() / pm.M(150.0f), rectF6.height() / pm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                ya4Var2.setScaleX(V1);
                ya4Var2.setScaleY(V1);
                lv4 lv4Var = ya4Var2.b;
                lv4Var.d = 360.0f * floatValue;
                lv4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (!zArr2[0] && floatValue > 0.95f) {
                    zArr2[0] = true;
                    LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                    try {
                        e3bVar.c.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    h0b h0bVar2 = h0bVar;
                    if (h0bVar2 != null) {
                        h0bVar2.run();
                    }
                }
            }
        });
        this.Q1.addListener(new w2b(this, n99Var3, view4, tc6VarArr, zArr, rectF2, h0bVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new bh3((byte) 4));
        this.Q1.start();
    }
}
