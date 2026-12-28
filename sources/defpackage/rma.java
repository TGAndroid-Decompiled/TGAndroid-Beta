package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public class rma extends dz0 implements uv7 {
    public static final int S2 = 0;
    public final sla A1;
    public dx5 A2;
    public final nd5 B1;
    public int B2;
    public final nd5 C1;
    public boolean C2;
    public final li4 D1;
    public m8 D2;
    public final kma E1;
    public int E2;
    public final pma F1;
    public boolean F2;
    public final oma G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final iu3 I2;
    public final byte J1;
    public final z65 J2;
    public final zab K1;
    public final kn0 K2;
    public final Drawable L1;
    public final kn0 L2;
    public final View[] M1;
    public final kn0 M2;
    public final AnimatorSet[] N1;
    public final cd0 N2;
    public final xo6 O1;
    public final in0 O2;
    public final HashMap P1;
    public final rn0 P2;
    public final fma Q1;
    public final in0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ji2 Y1;
    public final yv1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public c0c e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final vla l1;
    public boolean l2;
    public final wla m1;
    public hma m2;
    public final ll3 n1;
    public float n2;
    public final vla o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final cu8 r1;
    public final pe9 r2;
    public final FrameLayout s1;
    public final iv4 s2;
    public final hua t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public xxa v2;
    public final LinearLayout w1;
    public yxb w2;
    public AnimatorSet x1;
    public final dma x2;
    public final kf9 y1;
    public ArrayList y2;
    public final sla z1;
    public TL_stories.StoryItem z2;

    public rma(android.content.Context r34, defpackage.yv1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.wie r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rma.<init>(android.content.Context, yv1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, wie):void");
    }

    public static rma C0(Context context, xa7 xa7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (xa7Var != null) {
            arrayList = ss6.t(xa7Var);
        } else {
            arrayList = null;
        }
        return new rma(context, arrayList, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, wie wieVar) {
        int i2;
        int u0 = aje.u0(i, wieVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        for (int i3 = 0; i3 < itemsCount; i3++) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
            int i4 = 6;
            if (i3 == 0) {
                i2 = 6;
            } else {
                i2 = 0;
            }
            if (i3 != itemsCount - 1) {
                i4 = 0;
            }
            cke.R(childAt, aje.W(u0, i2, i4), null, cke.M(i), wieVar);
        }
    }

    public final void A0() {
        float f;
        yxb yxbVar = this.w2;
        if (yxbVar != null) {
            uma umaVar = null;
            this.w2 = null;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof uma) && ((uma) childAt).getCurrentDialog() == yxbVar.id) {
                    umaVar = childAt;
                }
            }
            if (umaVar == null) {
                return;
            }
            xxa xxaVar = this.v2;
            if (xxaVar != null) {
                xxaVar.d();
            }
            F0().setVisibility(0);
            iv4 iv4Var = this.s2;
            iv4Var.setVisibility(0);
            l7 l7Var = iv4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                l7Var.requestFocus();
                nm.J3(l7Var);
            }
            int[] iArr = new int[2];
            xxa xxaVar2 = new xxa(new op4(1000.0f));
            yxa yxaVar = new yxa(0.0f);
            yv1 yv1Var = this.Z1;
            if (yv1Var != null && yv1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            yxaVar.b(f);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            this.v2 = xxaVar2;
            xxaVar2.b(new kla(this, umaVar, iArr, (byte) 0));
            this.v2.a(new yx0(this, (byte) 11));
            this.v2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.e2 != null || this.i2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
                hma hmaVar = this.m2;
                if ((hmaVar == null || !hmaVar.n0()) && (this.a2 instanceof LaunchActivity)) {
                    c0c c0cVar = this.e2;
                    if (c0cVar != null && c0cVar.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.a2).I0(new v94((byte) 7, z));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public void C() {
        super.C();
        wla wlaVar = this.m1;
        if (wlaVar != null) {
            wlaVar.q();
        }
    }

    public final int D0() {
        sla slaVar = this.z1;
        if (slaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = slaVar.getChildAt(0);
            ue9 ue9Var = (ue9) slaVar.J(childAt);
            if (ue9Var != null) {
                int paddingTop = slaVar.getPaddingTop();
                if (ue9Var.c() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    public final String E0() {
        String str;
        String str2;
        String[] strArr = this.i2;
        fma fmaVar = this.Q1;
        if (fmaVar != null) {
            str2 = strArr[fmaVar.e ? 1 : 0];
        } else {
            c0c c0cVar = this.e2;
            if (c0cVar != null) {
                str = c0cVar.link;
            } else {
                str = null;
            }
            if (str == null) {
                str2 = strArr[0];
            } else {
                str2 = str;
            }
        }
        ji2 ji2Var = this.Y1;
        if (ji2Var != null && ji2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", nm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final kf9 F0() {
        if (!this.F2 && !this.G2) {
            return this.z1;
        }
        return this.A1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        kf9 kf9Var = this.y1;
        kf9Var.setPivotX(width);
        kf9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        kf9Var.setScaleX(f3);
        kf9Var.setScaleY(f3);
        kf9Var.setAlpha(f);
        kf9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        iv4 iv4Var = this.s2;
        iv4Var.setPivotX(iv4Var.getWidth() / 2.0f);
        iv4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        iv4Var.setScaleX(f6);
        iv4Var.setScaleY(f6);
        iv4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-nm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(nm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(nm.M(16.0f) * f5);
        aVar.setAlpha(f);
        kf9Var.getLocationInWindow(iArr);
        float interpolation = h63.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof uma) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < kf9Var.getChildCount(); i2++) {
            View childAt2 = kf9Var.getChildAt(i2);
            if (childAt2 instanceof bna) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((kf9Var.getTranslationY() + y) - view.getY()))));
            }
        }
        this.b.requestLayout();
        F0.invalidate();
    }

    public final void J0(boolean z) {
        Integer num;
        float f;
        View[] viewArr = this.M1;
        if (z) {
            if (viewArr[0].getTag() == null) {
                return;
            }
        } else if (viewArr[0].getTag() != null) {
            return;
        }
        View view = viewArr[0];
        if (z) {
            num = null;
        } else {
            num = 1;
        }
        view.setTag(num);
        if (z) {
            viewArr[0].setVisibility(0);
        }
        AnimatorSet[] animatorSetArr = this.N1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        View view2 = viewArr[0];
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view2, property, f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new bma(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void K0(View view, yxb yxbVar) {
        Activity activity;
        ArrayList m;
        nma nmaVar;
        if (yxbVar instanceof jma) {
            I0(view);
        } else if (((view instanceof uma) && ((uma) view).J) || ((view instanceof t39) && ((t39) view).r0)) {
            O0(yxbVar.id, view);
        } else {
            kf9 kf9Var = this.y1;
            if (kf9Var.getVisibility() == 8 && (activity = this.a2) != null) {
                boolean y = fj3.y(yxbVar.id);
                byte b = this.J1;
                if (y) {
                    tub O0 = gj7.w1(this.a).O0(Long.valueOf(-yxbVar.id));
                    if (pe2.T(O0) && !O0.megagroup) {
                        tub O02 = gj7.w1(this.a).O0(Long.valueOf(-yxbVar.id));
                        if ((!pe2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M0 = ki6.M0(2131745152, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (b == 3) {
                                if (pe2.P(10, O0)) {
                                    zeVar.X = ki6.M0(2131751007, null);
                                } else {
                                    zeVar.X = ki6.M0(2131751008, null);
                                }
                            } else if (b == 2) {
                                if (this.h2) {
                                    zeVar.X = ki6.M0(2131746151, null);
                                } else if (pe2.P(10, O0)) {
                                    zeVar.X = ki6.M0(2131751015, null);
                                } else {
                                    zeVar.X = ki6.M0(2131751016, null);
                                }
                            } else {
                                zeVar.X = ki6.M0(2131752376, null);
                            }
                            vs8.z(null, 2131747396, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (fj3.B(yxbVar.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M02 = ki6.M0(2131745152, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    if (b == 3) {
                        zeVar2.X = ki6.M0(2131743537, null);
                    } else if (b != 0) {
                        zeVar2.X = ki6.M0(2131746740, null);
                    } else {
                        zeVar2.X = ki6.M0(2131748746, null);
                    }
                    vs8.z(null, 2131747396, alertDialog$Builder2, null);
                    return;
                }
                long j = yxbVar.id;
                xo6 xo6Var = this.O1;
                if (xo6Var.h(j) >= 0) {
                    xo6Var.l(yxbVar.id);
                    this.P1.remove(yxbVar);
                    if (view instanceof t39) {
                        ((t39) view).v(false, true);
                    } else if (view instanceof uma) {
                        ((uma) view).b(false, true);
                    }
                    S0(1);
                } else {
                    qzc b2 = gj7.w1(this.a).b2(Long.valueOf(yxbVar.id));
                    tub O03 = gj7.w1(this.a).O0(Long.valueOf(-yxbVar.id));
                    if ((n6f.w(b2) && (((m = gj7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !gj7.w1(this.a).m4.f(-b2.id))) || (fj3.y(yxbVar.id) && (pe2.c0(O03) || (pe2.p0(O03) && pe2.A(this.a, O03, 24))))) {
                        this.w2 = yxbVar;
                        this.C1.g1(0, this.j2 - kf9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        zla zlaVar = new zla(this, yxbVar, atomicReference, view);
                        atomicReference.set(new xx8(this, atomicReference, zlaVar, yxbVar, (byte) 24));
                        yv7 f = yv7.f(this.a);
                        int i = yv7.z5;
                        f.a(zlaVar, i);
                        ArrayList m2 = gj7.w1(this.a).m4.m(-yxbVar.id);
                        int i2 = this.a;
                        if (m2 != null) {
                            zlaVar.didReceivedNotification(i, i2, Long.valueOf(-yxbVar.id));
                            return;
                        }
                        gj7.w1(i2).m4.p(-yxbVar.id);
                        nm.i3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    xo6Var.k(yxbVar.id, yxbVar);
                    if (view instanceof t39) {
                        ((t39) view).v(true, true);
                    } else if (view instanceof uma) {
                        ((uma) view).b(true, true);
                    }
                    S0(2);
                    long j2 = b6f.h(this.a).n;
                    if (this.F2) {
                        kma kmaVar = this.E1;
                        xo6 xo6Var2 = kmaVar.e;
                        ArrayList arrayList = kmaVar.d;
                        yxb yxbVar2 = (yxb) xo6Var2.f(yxbVar.id);
                        if (yxbVar2 == null) {
                            kmaVar.e.k(yxbVar.id, yxbVar);
                            arrayList.add(!arrayList.isEmpty(), yxbVar);
                        } else if (yxbVar2.id != j2) {
                            arrayList.remove(yxbVar2);
                            arrayList.add(!arrayList.isEmpty(), yxbVar2);
                        }
                        kmaVar.f();
                        this.u2 = false;
                        iv4 iv4Var = this.s2;
                        iv4Var.r.setText("");
                        z0(false);
                        nm.x1(iv4Var.r);
                    }
                }
                oma omaVar = this.G1;
                if (omaVar != null && (nmaVar = omaVar.L) != null) {
                    nmaVar.m(0, nmaVar.b());
                }
            }
        }
    }

    @Override
    public final int L() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    public final void L0(final boolean z) {
        int i;
        ?? r9;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            xo6 xo6Var = this.O1;
            int m = xo6Var.m();
            vla vlaVar = this.l1;
            wla wlaVar = this.m1;
            boolean z2 = true;
            if (i4 < m) {
                long j = xo6Var.j(i4);
                if (qk.h(getContext(), this.a, j, (vlaVar.getTag() == null || wlaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = wlaVar.getText();
                tx3 tx3Var = wlaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = sy6.e0(this.a).Z(charSequenceArr, true, true);
                ji2 ji2Var = this.Y1;
                if (ji2Var != null && ji2Var.a.q) {
                    i = this.V1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i2 = 0;
                    while (i3 < xo6Var.m()) {
                        long j2 = xo6Var.j(i3);
                        long Q1 = gj7.w1(this.a).Q1(j2);
                        if (Q1 <= 0) {
                            Q1 = fj3.j(gj7.w1(this.a).T2(j2));
                        }
                        if (vlaVar.getTag() != null && tx3Var.length() > 0 && Q1 > 0) {
                            i2++;
                        }
                        int i5 = (Q1 > 0L ? 1 : (Q1 == 0L ? 0 : -1));
                        if (i5 > 0) {
                            i2++;
                        }
                        if (i5 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                            arrayList.add(Long.valueOf(j2));
                        }
                        i3++;
                    }
                } else {
                    fma fmaVar = this.Q1;
                    if (fmaVar != null) {
                        r9 = fmaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.z2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < xo6Var.m()) {
                            long j3 = xo6Var.j(i6);
                            long Q12 = gj7.w1(this.a).Q1(j3);
                            if (Q12 <= 0) {
                                Q12 = fj3.j(gj7.w1(this.a).T2(j3));
                            }
                            int i8 = i3;
                            if (this.z2 != null && vlaVar.getTag() != null && tx3Var.length() > 0 && charSequenceArr[i8] != null && Q12 > 0) {
                                i7++;
                            }
                            int i9 = (Q12 > 0L ? 1 : (Q12 == 0L ? 0 : -1));
                            if (i9 > 0) {
                                i7++;
                            }
                            if (i9 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                arrayList.add(Long.valueOf(j3));
                            }
                            i6++;
                            i3 = i8;
                        }
                        i2 = i7;
                    } else {
                        int i10 = 0;
                        if (this.I1[r9] != null) {
                            for (int i11 = 0; i11 < xo6Var.m(); i11++) {
                                long j4 = xo6Var.j(i11);
                                long Q13 = gj7.w1(this.a).Q1(j4);
                                if (Q13 <= 0) {
                                    Q13 = fj3.j(gj7.w1(this.a).T2(j4));
                                }
                                if (vlaVar.getTag() != null && tx3Var.length() > 0 && Q13 > 0) {
                                    i10++;
                                }
                                int i12 = (Q13 > 0L ? 1 : (Q13 == 0L ? 0 : -1));
                                if (i12 > 0) {
                                    i10++;
                                }
                                if (i12 > 0 && !arrayList.contains(Long.valueOf(j4))) {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        }
                        i2 = i10;
                    }
                }
                final int i13 = i;
                qk.Z(this.a, arrayList, i2, new d8f() {
                    @Override
                    public final void a(Object obj) {
                        ?? r12;
                        int i14;
                        boolean z3;
                        Long l;
                        int i15;
                        HashMap hashMap;
                        long j5;
                        boolean z4;
                        char c;
                        xa7 xa7Var;
                        wla wlaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        xa7 xa7Var2;
                        tfa c2;
                        long longValue3;
                        String charSequence2;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        TLRPC.TL_forumTopic tL_forumTopic2;
                        Long l4;
                        boolean z6;
                        int i17;
                        boolean z7;
                        long j7;
                        Long l5;
                        CharSequence[] charSequenceArr2;
                        xa7 xa7Var3;
                        xa7 xa7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        rma rmaVar = rma.this;
                        String[] strArr2 = rmaVar.I1;
                        vla vlaVar2 = rmaVar.l1;
                        wla wlaVar3 = rmaVar.m1;
                        HashMap hashMap3 = rmaVar.P1;
                        Long l6 = 0L;
                        xo6 xo6Var2 = rmaVar.O1;
                        ArrayList arrayList4 = rmaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < xo6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = xo6Var2.j(i18);
                                    boolean F2 = gj7.w1(rmaVar.a).F2(j8);
                                    vla vlaVar3 = vlaVar2;
                                    if (hashMap2 == null) {
                                        l4 = l6;
                                    } else {
                                        l4 = (Long) hashMap2.get(Long.valueOf(j8));
                                    }
                                    if (l4 != null && l4.longValue() > 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z9;
                                    }
                                    Long l7 = l4;
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.f(j8));
                                    if (tL_forumTopic3 != null && F2) {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = fj3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        xa7Var3 = new xa7(rmaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        xa7Var3 = null;
                                    }
                                    if (xa7Var3 != null) {
                                        xa7Var3.p = true;
                                    }
                                    if (vlaVar3.getTag() != null && wlaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        xa7Var4 = xa7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        tfa c3 = tfa.c(charSequence3, j8, xa7Var4, xa7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        c3.S = longValue5;
                                        c3.T = j7;
                                        vfa.B(rmaVar.a).q0(c3);
                                    } else {
                                        xa7Var4 = xa7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    vfa B = vfa.B(rmaVar.a);
                                    xa7 xa7Var5 = xa7Var4;
                                    ArrayList arrayList8 = rmaVar.H1;
                                    boolean z11 = !rmaVar.C2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, xa7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (xo6Var2.m() == 1) {
                                        qk.q0(p0, r11, rmaVar.Z1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    vlaVar2 = vlaVar3;
                                    z9 = z6;
                                    l6 = l5;
                                    arrayList4 = arrayList2;
                                    charSequenceArr3 = charSequenceArr2;
                                } else {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                            }
                            int size = arrayList6.size();
                            int i19 = 0;
                            while (i19 < size) {
                                Object obj2 = arrayList6.get(i19);
                                i19++;
                                long longValue6 = ((Long) obj2).longValue();
                                yxb yxbVar = (yxb) xo6Var2.f(longValue6);
                                xo6Var2.l(longValue6);
                                if (yxbVar != null) {
                                    hashMap3.remove(yxbVar);
                                }
                            }
                            if (!xo6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (xo6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                rmaVar.H0(xo6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            fma fmaVar2 = rmaVar.Q1;
                            if (fmaVar2 != null) {
                                r12 = fmaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (rmaVar.z2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < xo6Var2.m()) {
                                    long j9 = xo6Var2.j(i20);
                                    boolean F22 = gj7.w1(rmaVar.a).F2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.f(j9));
                                    if (tL_forumTopic4 != null && F22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = fj3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !F22) {
                                        i16 = i20;
                                        l3 = l2;
                                        xa7Var2 = new xa7(rmaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        xa7Var2 = null;
                                    }
                                    if (rmaVar.z2 == null) {
                                        if (vlaVar2.getTag() != null && wlaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            c2 = tfa.c(charSequence2, j9, xa7Var2, xa7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            c2 = tfa.c(strArr[r12], j9, xa7Var2, xa7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (vlaVar2.getTag() != null && wlaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            xa7 xa7Var6 = xa7Var2;
                                            xa7Var2 = xa7Var6;
                                            vfa.B(rmaVar.a).q0(tfa.c(charSequenceArr3[0].toString(), j9, null, xa7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        c2 = tfa.c(null, j9, xa7Var2, xa7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        c2.I = rmaVar.z2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    c2.S = longValue3;
                                    c2.T = j6;
                                    vfa.B(rmaVar.a).q0(c2);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < xo6Var2.m()) {
                                    long j10 = xo6Var2.j(i21);
                                    boolean F23 = gj7.w1(rmaVar.a).F2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.f(j10));
                                    if (tL_forumTopic5 != null && F23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = fj3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !F23) {
                                        z4 = z16;
                                        c = 0;
                                        xa7Var = new xa7(rmaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        xa7Var = null;
                                    }
                                    if (vlaVar2.getTag() != null && wlaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        tfa c4 = tfa.c(charSequence, j10, xa7Var, xa7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            wlaVar2 = wlaVar3;
                                            longValue2 = 0;
                                        } else {
                                            wlaVar2 = wlaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        c4.S = longValue2;
                                        c4.T = j5;
                                        vfa.B(rmaVar.a).q0(c4);
                                    } else {
                                        wlaVar2 = wlaVar3;
                                    }
                                    xa7 xa7Var7 = xa7Var;
                                    tfa c5 = tfa.c(strArr2[r12], j10, xa7Var7, xa7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    c5.S = longValue;
                                    c5.T = j5;
                                    vfa.B(rmaVar.a).q0(c5);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    wlaVar3 = wlaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                rmaVar.H0(xo6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            rmaVar.H0(xo6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.n(i14)), !z3);
                        }
                        hma hmaVar = rmaVar.m2;
                        if (hmaVar != null) {
                            hmaVar.G();
                        }
                        rmaVar.dismiss();
                    }
                });
                return;
            }
        }
    }

    public final void N0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        vla vlaVar = this.l1;
        if (vlaVar.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        vlaVar.setTag(num);
        wla wlaVar = this.m1;
        if (wlaVar.getEditText().isFocused()) {
            nm.x1(wlaVar.getEditText());
        }
        wlaVar.m(true);
        FrameLayout frameLayout = this.W1;
        vla vlaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            vlaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            vlaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        int i2 = 4;
        if (frameLayout2 != null) {
            if (z) {
                i = 4;
            } else {
                i = 1;
            }
            WeakHashMap weakHashMap = fef.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = fef.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f6 = 0.0f;
        float f7 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(vlaVar, property, f));
        if (frameLayout != null && frameLayout2 == null) {
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, property, f5));
        }
        Property property2 = View.SCALE_X;
        float f8 = 0.2f;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        arrayList.add(ObjectAnimator.ofFloat(vlaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(vlaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(vlaVar2, property, f3));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            View view = this.M1[1];
            if (!z) {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(view, property, f7));
        }
        FrameLayout frameLayout3 = this.s1;
        if (frameLayout3 != null) {
            Property property4 = View.TRANSLATION_Y;
            if (this.b2 && z) {
                if (this.X1 != null) {
                    f4 = 5.0f;
                } else {
                    f4 = 16.0f;
                }
                f6 = nm.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new bma(this, z, (byte) 1));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        String str;
        n41 K;
        int i = -this.B2;
        this.B2 = i;
        nm.F3(i, view, null);
        oy0.APP_ERROR.a();
        if (j >= 0) {
            str = n6f.r(gj7.w1(this.a).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean T3 = gj7.w1(this.a).T3();
        wie wieVar = this.K0;
        FrameLayout frameLayout = this.u1;
        if (T3) {
            K = new u41(frameLayout, wieVar).Q(2131624228, 36, nm.X2(ki6.a0(null, null, 2131743209, str)));
        } else {
            K = new u41(frameLayout, wieVar).K(2131624228, nm.X2(ki6.a0(null, null, 2131743209, str)), ki6.M0(2131743208, null), new nla(this, (byte) 1));
        }
        K.j();
    }

    public final void P0() {
        ib ibVar;
        vla vlaVar = this.l1;
        if (vlaVar == null) {
            return;
        }
        wla wlaVar = this.m1;
        if (wlaVar != null && wlaVar.o()) {
            wlaVar.getEmojiPaddingShown();
        } else {
            dma dmaVar = this.x2;
            if (dmaVar != null && (ibVar = dmaVar.L) != null && !ibVar.f) {
                Typeface typeface = nm.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + nm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        vlaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        sla slaVar;
        int i;
        int i2;
        if (!this.l2) {
            boolean z = this.F2;
            sla slaVar2 = this.z1;
            sla slaVar3 = this.A1;
            if (z) {
                slaVar = slaVar3;
            } else {
                slaVar = slaVar2;
            }
            if (slaVar.getChildCount() > 0) {
                View childAt = slaVar.getChildAt(0);
                for (int i3 = 0; i3 < slaVar.getChildCount(); i3++) {
                    if (slaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = slaVar.getChildAt(i3);
                    }
                }
                ue9 ue9Var = (ue9) slaVar.J(childAt);
                int top = childAt.getTop() - nm.M(8.0f);
                if (top > 0 && ue9Var != null && ue9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && ue9Var != null && ue9Var.b() == 0) {
                    this.E2 = childAt.getTop();
                    J0(false);
                } else {
                    this.E2 = Integer.MAX_VALUE;
                    J0(true);
                    top = i;
                }
                kf9 kf9Var = this.y1;
                if (kf9Var.getVisibility() == 0) {
                    if (kf9Var.getChildCount() > 0) {
                        View childAt2 = kf9Var.getChildAt(0);
                        for (int i4 = 0; i4 < kf9Var.getChildCount(); i4++) {
                            if (kf9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = kf9Var.getChildAt(i4);
                            }
                        }
                        ue9 ue9Var2 = (ue9) kf9Var.J(childAt2);
                        int top2 = childAt2.getTop() - nm.M(8.0f);
                        if (top2 > 0 && ue9Var2 != null && ue9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && ue9Var2 != null && ue9Var2.b() == 0) {
                            this.E2 = childAt2.getTop();
                            J0(false);
                        } else {
                            this.E2 = Integer.MAX_VALUE;
                            J0(true);
                            top2 = i2;
                        }
                        top = nm.Y1(kf9Var.getAlpha(), top, top2);
                    } else {
                        return;
                    }
                }
                int i5 = this.j2;
                if (i5 != top) {
                    this.k2 = i5;
                    float f = top;
                    int i6 = (int) (this.n2 + f);
                    this.j2 = i6;
                    slaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.n2 + f);
                    this.j2 = i7;
                    slaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.n2);
                    this.j2 = i8;
                    kf9Var.setTopGlowOffset(i8);
                    this.k1.setTranslationY(this.j2 + this.n2);
                    this.K1.setTranslationY(this.j2 + this.n2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void R0() {
        hua huaVar = this.t1;
        if (huaVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            huaVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        int size;
        boolean z;
        boolean z2;
        xo6 xo6Var = this.O1;
        if (xo6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        if (arrayList == null) {
            size = 1;
        } else {
            size = arrayList.size();
        }
        Object tag = this.l1.getTag();
        wla wlaVar = this.m1;
        if (tag != null && wlaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < xo6Var.m(); i2++) {
            long j2 = ((yxb) xo6Var.n(i2)).id;
            long Q1 = gj7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = fj3.j(gj7.w1(this.a).T2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, xo6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        ll3 ll3Var = this.n1;
        ll3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ll3Var.i(size, j, z2);
        N0(true);
        wlaVar.setPadding(0, 0, Math.max(nm.M(84.0f), ll3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.r;
        if (i == i3) {
            kma kmaVar = this.E1;
            if (kmaVar != null) {
                kmaVar.E();
            }
            yv7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        wla wlaVar = this.m1;
        if (wlaVar != null) {
            nm.x1(wlaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        yv7.f(this.a).n(this, yv7.r);
    }

    @Override
    public final void m0() {
        boolean z;
        try {
            super.m0();
            z65 z65Var = this.J2;
            if (z65Var != null) {
                z65Var.a(aje.u0(aje.X5, this.K0));
            }
            uy0 uy0Var = this.c;
            if (uy0Var != null) {
                if (nm.B(aje.u0(aje.b5, this.K0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.R2) {
                    this.R2 = z;
                    nm.o3(uy0Var, z);
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        wla wlaVar = this.m1;
        if (wlaVar != null && wlaVar.e) {
            wlaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        iv4 iv4Var = this.s2;
        l7 l7Var = iv4Var.r;
        l7 l7Var2 = iv4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        sla slaVar = this.z1;
        sla slaVar2 = this.A1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !l7Var2.hasFocus()) && !this.G2)) {
            if (this.w2 == null) {
                nm.Y3(slaVar, true, 0.98f, true, true);
                nm.W3(slaVar2, false);
            }
            z2 = false;
        } else {
            this.u2 = true;
            if (this.w2 == null) {
                nm.Y3(slaVar, false, 0.98f, true, true);
                nm.W3(slaVar2, true);
            }
        }
        if (this.F2 == z2 && !z) {
            return;
        }
        this.F2 = z2;
        oma omaVar = this.G1;
        omaVar.f();
        this.E1.f();
        boolean z3 = this.F2;
        int i = this.E2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((tb6) slaVar2.getLayoutManager()).g1(0, -slaVar2.getPaddingTop());
            } else {
                ((tb6) slaVar2.getLayoutManager()).g1(0, this.E2 - slaVar2.getPaddingTop());
            }
            omaVar.E(l7Var2.getText().toString());
            return;
        }
        nd5 nd5Var = this.B1;
        if (i == Integer.MAX_VALUE) {
            nd5Var.g1(0, 0);
        } else {
            nd5Var.g1(0, 0);
        }
    }

    public void I0(View view) {
    }

    public void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public rma(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public rma(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, wie wieVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, wieVar);
    }
}
