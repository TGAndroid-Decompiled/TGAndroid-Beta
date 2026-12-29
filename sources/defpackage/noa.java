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
public class noa extends dz0 implements ax7 {
    public static final int S2 = 0;
    public final ona A1;
    public ex5 A2;
    public final pd5 B1;
    public int B2;
    public final pd5 C1;
    public boolean C2;
    public final mi4 D1;
    public m8 D2;
    public final goa E1;
    public int E2;
    public final loa F1;
    public boolean F2;
    public final koa G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final ju3 I2;
    public final byte J1;
    public final a75 J2;
    public final scb K1;
    public final kn0 K2;
    public final Drawable L1;
    public final kn0 L2;
    public final View[] M1;
    public final kn0 M2;
    public final AnimatorSet[] N1;
    public final cd0 N2;
    public final sp6 O1;
    public final in0 O2;
    public final HashMap P1;
    public final rn0 P2;
    public final boa Q1;
    public final in0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ki2 Y1;
    public final yv1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public t2c e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final rna l1;
    public boolean l2;
    public final sna m1;
    public doa m2;
    public final ml3 n1;
    public float n2;
    public final rna o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final vv8 r1;
    public final hg9 r2;
    public final FrameLayout s1;
    public final jv4 s2;
    public final bwa t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public sza v2;
    public final LinearLayout w1;
    public g0c w2;
    public AnimatorSet x1;
    public final zna x2;
    public final ch9 y1;
    public ArrayList y2;
    public final ona z1;
    public TL_stories.StoryItem z2;

    public noa(android.content.Context r34, defpackage.yv1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.ule r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.noa.<init>(android.content.Context, yv1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, ule):void");
    }

    public static noa C0(Context context, dc7 dc7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (dc7Var != null) {
            arrayList = zt6.t(dc7Var);
        } else {
            arrayList = null;
        }
        return new noa(context, arrayList, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, ule uleVar) {
        int i2;
        int u0 = yle.u0(i, uleVar);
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
            ane.R(childAt, yle.W(u0, i2, i4), null, ane.M(i), uleVar);
        }
    }

    public final void A0() {
        float f;
        g0c g0cVar = this.w2;
        if (g0cVar != null) {
            qoa qoaVar = null;
            this.w2 = null;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof qoa) && ((qoa) childAt).getCurrentDialog() == g0cVar.id) {
                    qoaVar = childAt;
                }
            }
            if (qoaVar == null) {
                return;
            }
            sza szaVar = this.v2;
            if (szaVar != null) {
                szaVar.d();
            }
            F0().setVisibility(0);
            jv4 jv4Var = this.s2;
            jv4Var.setVisibility(0);
            l7 l7Var = jv4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                l7Var.requestFocus();
                nm.J3(l7Var);
            }
            int[] iArr = new int[2];
            sza szaVar2 = new sza(new pp4(1000.0f));
            tza tzaVar = new tza(0.0f);
            yv1 yv1Var = this.Z1;
            if (yv1Var != null && yv1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            tzaVar.b(f);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            this.v2 = szaVar2;
            szaVar2.b(new gna(this, qoaVar, iArr, (byte) 0));
            this.v2.a(new yx0(this, (byte) 11));
            this.v2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.e2 != null || this.i2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
                doa doaVar = this.m2;
                if ((doaVar == null || !doaVar.m0()) && (this.a2 instanceof LaunchActivity)) {
                    t2c t2cVar = this.e2;
                    if (t2cVar != null && t2cVar.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.a2).I0(new w94((byte) 7, z));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public void C() {
        super.C();
        sna snaVar = this.m1;
        if (snaVar != null) {
            snaVar.q();
        }
    }

    public final int D0() {
        ona onaVar = this.z1;
        if (onaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = onaVar.getChildAt(0);
            mg9 mg9Var = (mg9) onaVar.J(childAt);
            if (mg9Var != null) {
                int paddingTop = onaVar.getPaddingTop();
                if (mg9Var.c() == 0 && childAt.getTop() >= 0) {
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
        boa boaVar = this.Q1;
        if (boaVar != null) {
            str2 = strArr[boaVar.e ? 1 : 0];
        } else {
            t2c t2cVar = this.e2;
            if (t2cVar != null) {
                str = t2cVar.link;
            } else {
                str = null;
            }
            if (str == null) {
                str2 = strArr[0];
            } else {
                str2 = str;
            }
        }
        ki2 ki2Var = this.Y1;
        if (ki2Var != null && ki2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", nm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final ch9 F0() {
        if (!this.F2 && !this.G2) {
            return this.z1;
        }
        return this.A1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ch9 ch9Var = this.y1;
        ch9Var.setPivotX(width);
        ch9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ch9Var.setScaleX(f3);
        ch9Var.setScaleY(f3);
        ch9Var.setAlpha(f);
        ch9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        jv4 jv4Var = this.s2;
        jv4Var.setPivotX(jv4Var.getWidth() / 2.0f);
        jv4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        jv4Var.setScaleX(f6);
        jv4Var.setScaleY(f6);
        jv4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-nm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(nm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(nm.M(16.0f) * f5);
        aVar.setAlpha(f);
        ch9Var.getLocationInWindow(iArr);
        float interpolation = i63.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof qoa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ch9Var.getChildCount(); i2++) {
            View childAt2 = ch9Var.getChildAt(i2);
            if (childAt2 instanceof woa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ch9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new xna(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void K0(View view, g0c g0cVar) {
        Activity activity;
        ArrayList m;
        joa joaVar;
        if (g0cVar instanceof foa) {
            I0(view);
        } else if (((view instanceof qoa) && ((qoa) view).J) || ((view instanceof l59) && ((l59) view).r0)) {
            O0(g0cVar.id, view);
        } else {
            ch9 ch9Var = this.y1;
            if (ch9Var.getVisibility() == 8 && (activity = this.a2) != null) {
                boolean y = gj3.y(g0cVar.id);
                byte b = this.J1;
                if (y) {
                    bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-g0cVar.id));
                    if (qe2.T(O0) && !O0.megagroup) {
                        bxb O02 = mk7.w1(this.a).O0(Long.valueOf(-g0cVar.id));
                        if ((!qe2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M0 = fj6.M0(2131745119, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (b == 3) {
                                if (qe2.P(10, O0)) {
                                    zeVar.X = fj6.M0(2131751007, null);
                                } else {
                                    zeVar.X = fj6.M0(2131751008, null);
                                }
                            } else if (b == 2) {
                                if (this.h2) {
                                    zeVar.X = fj6.M0(2131746118, null);
                                } else if (qe2.P(10, O0)) {
                                    zeVar.X = fj6.M0(2131751015, null);
                                } else {
                                    zeVar.X = fj6.M0(2131751016, null);
                                }
                            } else {
                                zeVar.X = fj6.M0(2131752376, null);
                            }
                            nu8.z(null, 2131747363, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (gj3.B(g0cVar.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M02 = fj6.M0(2131745119, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    if (b == 3) {
                        zeVar2.X = fj6.M0(2131743503, null);
                    } else if (b != 0) {
                        zeVar2.X = fj6.M0(2131746707, null);
                    } else {
                        zeVar2.X = fj6.M0(2131748746, null);
                    }
                    nu8.z(null, 2131747363, alertDialog$Builder2, null);
                    return;
                }
                long j = g0cVar.id;
                sp6 sp6Var = this.O1;
                if (sp6Var.h(j) >= 0) {
                    sp6Var.l(g0cVar.id);
                    this.P1.remove(g0cVar);
                    if (view instanceof l59) {
                        ((l59) view).v(false, true);
                    } else if (view instanceof qoa) {
                        ((qoa) view).b(false, true);
                    }
                    S0(1);
                } else {
                    k2d b2 = mk7.w1(this.a).b2(Long.valueOf(g0cVar.id));
                    bxb O03 = mk7.w1(this.a).O0(Long.valueOf(-g0cVar.id));
                    if ((faf.w(b2) && (((m = mk7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !mk7.w1(this.a).m4.f(-b2.id))) || (gj3.y(g0cVar.id) && (qe2.c0(O03) || (qe2.p0(O03) && qe2.A(this.a, O03, 24))))) {
                        this.w2 = g0cVar;
                        this.C1.g1(0, this.j2 - ch9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        vna vnaVar = new vna(this, g0cVar, atomicReference, view);
                        atomicReference.set(new pz8(this, atomicReference, vnaVar, g0cVar, (byte) 25));
                        ex7 f = ex7.f(this.a);
                        int i = ex7.z5;
                        f.a(vnaVar, i);
                        ArrayList m2 = mk7.w1(this.a).m4.m(-g0cVar.id);
                        int i2 = this.a;
                        if (m2 != null) {
                            vnaVar.didReceivedNotification(i, i2, Long.valueOf(-g0cVar.id));
                            return;
                        }
                        mk7.w1(i2).m4.p(-g0cVar.id);
                        nm.i3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    sp6Var.k(g0cVar.id, g0cVar);
                    if (view instanceof l59) {
                        ((l59) view).v(true, true);
                    } else if (view instanceof qoa) {
                        ((qoa) view).b(true, true);
                    }
                    S0(2);
                    long j2 = t9f.h(this.a).n;
                    if (this.F2) {
                        goa goaVar = this.E1;
                        sp6 sp6Var2 = goaVar.e;
                        ArrayList arrayList = goaVar.d;
                        g0c g0cVar2 = (g0c) sp6Var2.f(g0cVar.id);
                        if (g0cVar2 == null) {
                            goaVar.e.k(g0cVar.id, g0cVar);
                            arrayList.add(!arrayList.isEmpty(), g0cVar);
                        } else if (g0cVar2.id != j2) {
                            arrayList.remove(g0cVar2);
                            arrayList.add(!arrayList.isEmpty(), g0cVar2);
                        }
                        goaVar.f();
                        this.u2 = false;
                        jv4 jv4Var = this.s2;
                        jv4Var.r.setText("");
                        z0(false);
                        nm.x1(jv4Var.r);
                    }
                }
                koa koaVar = this.G1;
                if (koaVar != null && (joaVar = koaVar.L) != null) {
                    joaVar.m(0, joaVar.b());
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
            sp6 sp6Var = this.O1;
            int m = sp6Var.m();
            rna rnaVar = this.l1;
            sna snaVar = this.m1;
            boolean z2 = true;
            if (i4 < m) {
                long j = sp6Var.j(i4);
                if (qk.h(getContext(), this.a, j, (rnaVar.getTag() == null || snaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = snaVar.getText();
                ux3 ux3Var = snaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = zz6.e0(this.a).Z(charSequenceArr, true, true);
                ki2 ki2Var = this.Y1;
                if (ki2Var != null && ki2Var.a.q) {
                    i = this.V1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i2 = 0;
                    while (i3 < sp6Var.m()) {
                        long j2 = sp6Var.j(i3);
                        long Q1 = mk7.w1(this.a).Q1(j2);
                        if (Q1 <= 0) {
                            Q1 = gj3.j(mk7.w1(this.a).R2(j2));
                        }
                        if (rnaVar.getTag() != null && ux3Var.length() > 0 && Q1 > 0) {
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
                    boa boaVar = this.Q1;
                    if (boaVar != null) {
                        r9 = boaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.z2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < sp6Var.m()) {
                            long j3 = sp6Var.j(i6);
                            long Q12 = mk7.w1(this.a).Q1(j3);
                            if (Q12 <= 0) {
                                Q12 = gj3.j(mk7.w1(this.a).R2(j3));
                            }
                            int i8 = i3;
                            if (this.z2 != null && rnaVar.getTag() != null && ux3Var.length() > 0 && charSequenceArr[i8] != null && Q12 > 0) {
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
                            for (int i11 = 0; i11 < sp6Var.m(); i11++) {
                                long j4 = sp6Var.j(i11);
                                long Q13 = mk7.w1(this.a).Q1(j4);
                                if (Q13 <= 0) {
                                    Q13 = gj3.j(mk7.w1(this.a).R2(j4));
                                }
                                if (rnaVar.getTag() != null && ux3Var.length() > 0 && Q13 > 0) {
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
                qk.Z(this.a, arrayList, i2, new ubf() {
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
                        dc7 dc7Var;
                        sna snaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        dc7 dc7Var2;
                        mha c2;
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
                        dc7 dc7Var3;
                        dc7 dc7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        noa noaVar = noa.this;
                        String[] strArr2 = noaVar.I1;
                        rna rnaVar2 = noaVar.l1;
                        sna snaVar3 = noaVar.m1;
                        HashMap hashMap3 = noaVar.P1;
                        Long l6 = 0L;
                        sp6 sp6Var2 = noaVar.O1;
                        ArrayList arrayList4 = noaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < sp6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = sp6Var2.j(i18);
                                    boolean F2 = mk7.w1(noaVar.a).F2(j8);
                                    rna rnaVar3 = rnaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.f(j8));
                                    if (tL_forumTopic3 != null && F2) {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = gj3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        dc7Var3 = new dc7(noaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        dc7Var3 = null;
                                    }
                                    if (dc7Var3 != null) {
                                        dc7Var3.p = true;
                                    }
                                    if (rnaVar3.getTag() != null && snaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        dc7Var4 = dc7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        mha c3 = mha.c(charSequence3, j8, dc7Var4, dc7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        c3.S = longValue5;
                                        c3.T = j7;
                                        oha.B(noaVar.a).q0(c3);
                                    } else {
                                        dc7Var4 = dc7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    oha B = oha.B(noaVar.a);
                                    dc7 dc7Var5 = dc7Var4;
                                    ArrayList arrayList8 = noaVar.H1;
                                    boolean z11 = !noaVar.C2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, dc7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (sp6Var2.m() == 1) {
                                        qk.q0(p0, r11, noaVar.Z1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    rnaVar2 = rnaVar3;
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
                                g0c g0cVar = (g0c) sp6Var2.f(longValue6);
                                sp6Var2.l(longValue6);
                                if (g0cVar != null) {
                                    hashMap3.remove(g0cVar);
                                }
                            }
                            if (!sp6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (sp6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                noaVar.H0(sp6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            boa boaVar2 = noaVar.Q1;
                            if (boaVar2 != null) {
                                r12 = boaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (noaVar.z2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < sp6Var2.m()) {
                                    long j9 = sp6Var2.j(i20);
                                    boolean F22 = mk7.w1(noaVar.a).F2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.f(j9));
                                    if (tL_forumTopic4 != null && F22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = gj3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !F22) {
                                        i16 = i20;
                                        l3 = l2;
                                        dc7Var2 = new dc7(noaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        dc7Var2 = null;
                                    }
                                    if (noaVar.z2 == null) {
                                        if (rnaVar2.getTag() != null && snaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            c2 = mha.c(charSequence2, j9, dc7Var2, dc7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            c2 = mha.c(strArr[r12], j9, dc7Var2, dc7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (rnaVar2.getTag() != null && snaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            dc7 dc7Var6 = dc7Var2;
                                            dc7Var2 = dc7Var6;
                                            oha.B(noaVar.a).q0(mha.c(charSequenceArr3[0].toString(), j9, null, dc7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        c2 = mha.c(null, j9, dc7Var2, dc7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        c2.I = noaVar.z2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    c2.S = longValue3;
                                    c2.T = j6;
                                    oha.B(noaVar.a).q0(c2);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < sp6Var2.m()) {
                                    long j10 = sp6Var2.j(i21);
                                    boolean F23 = mk7.w1(noaVar.a).F2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.f(j10));
                                    if (tL_forumTopic5 != null && F23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = gj3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !F23) {
                                        z4 = z16;
                                        c = 0;
                                        dc7Var = new dc7(noaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        dc7Var = null;
                                    }
                                    if (rnaVar2.getTag() != null && snaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        mha c4 = mha.c(charSequence, j10, dc7Var, dc7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            snaVar2 = snaVar3;
                                            longValue2 = 0;
                                        } else {
                                            snaVar2 = snaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        c4.S = longValue2;
                                        c4.T = j5;
                                        oha.B(noaVar.a).q0(c4);
                                    } else {
                                        snaVar2 = snaVar3;
                                    }
                                    dc7 dc7Var7 = dc7Var;
                                    mha c5 = mha.c(strArr2[r12], j10, dc7Var7, dc7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    c5.S = longValue;
                                    c5.T = j5;
                                    oha.B(noaVar.a).q0(c5);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    snaVar3 = snaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                noaVar.H0(sp6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            noaVar.H0(sp6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.n(i14)), !z3);
                        }
                        doa doaVar = noaVar.m2;
                        if (doaVar != null) {
                            doaVar.G();
                        }
                        noaVar.dismiss();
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
        rna rnaVar = this.l1;
        if (rnaVar.getTag() != null) {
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
        rnaVar.setTag(num);
        sna snaVar = this.m1;
        if (snaVar.getEditText().isFocused()) {
            nm.x1(snaVar.getEditText());
        }
        snaVar.m(true);
        FrameLayout frameLayout = this.W1;
        rna rnaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            rnaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            rnaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = cif.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = cif.a;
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
        arrayList.add(ObjectAnimator.ofFloat(rnaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(rnaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(rnaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(rnaVar2, property, f3));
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
        this.x1.addListener(new xna(this, z, (byte) 1));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        String str;
        o41 K;
        int i = -this.B2;
        this.B2 = i;
        nm.F3(i, view, null);
        oy0.APP_ERROR.a();
        if (j >= 0) {
            str = faf.r(mk7.w1(this.a).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean R3 = mk7.w1(this.a).R3();
        ule uleVar = this.K0;
        FrameLayout frameLayout = this.u1;
        if (R3) {
            K = new v41(frameLayout, uleVar).Q(2131624228, 36, nm.X2(fj6.a0(null, null, 2131743175, str)));
        } else {
            K = new v41(frameLayout, uleVar).K(2131624228, nm.X2(fj6.a0(null, null, 2131743175, str)), fj6.M0(2131743174, null), new jna(this, (byte) 1));
        }
        K.j();
    }

    public final void P0() {
        ib ibVar;
        rna rnaVar = this.l1;
        if (rnaVar == null) {
            return;
        }
        sna snaVar = this.m1;
        if (snaVar != null && snaVar.o()) {
            snaVar.getEmojiPaddingShown();
        } else {
            zna znaVar = this.x2;
            if (znaVar != null && (ibVar = znaVar.L) != null && !ibVar.f) {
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
        rnaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        ona onaVar;
        int i;
        int i2;
        if (!this.l2) {
            boolean z = this.F2;
            ona onaVar2 = this.z1;
            ona onaVar3 = this.A1;
            if (z) {
                onaVar = onaVar3;
            } else {
                onaVar = onaVar2;
            }
            if (onaVar.getChildCount() > 0) {
                View childAt = onaVar.getChildAt(0);
                for (int i3 = 0; i3 < onaVar.getChildCount(); i3++) {
                    if (onaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = onaVar.getChildAt(i3);
                    }
                }
                mg9 mg9Var = (mg9) onaVar.J(childAt);
                int top = childAt.getTop() - nm.M(8.0f);
                if (top > 0 && mg9Var != null && mg9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && mg9Var != null && mg9Var.b() == 0) {
                    this.E2 = childAt.getTop();
                    J0(false);
                } else {
                    this.E2 = Integer.MAX_VALUE;
                    J0(true);
                    top = i;
                }
                ch9 ch9Var = this.y1;
                if (ch9Var.getVisibility() == 0) {
                    if (ch9Var.getChildCount() > 0) {
                        View childAt2 = ch9Var.getChildAt(0);
                        for (int i4 = 0; i4 < ch9Var.getChildCount(); i4++) {
                            if (ch9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = ch9Var.getChildAt(i4);
                            }
                        }
                        mg9 mg9Var2 = (mg9) ch9Var.J(childAt2);
                        int top2 = childAt2.getTop() - nm.M(8.0f);
                        if (top2 > 0 && mg9Var2 != null && mg9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && mg9Var2 != null && mg9Var2.b() == 0) {
                            this.E2 = childAt2.getTop();
                            J0(false);
                        } else {
                            this.E2 = Integer.MAX_VALUE;
                            J0(true);
                            top2 = i2;
                        }
                        top = nm.Y1(ch9Var.getAlpha(), top, top2);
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
                    onaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.n2 + f);
                    this.j2 = i7;
                    onaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.n2);
                    this.j2 = i8;
                    ch9Var.setTopGlowOffset(i8);
                    this.k1.setTranslationY(this.j2 + this.n2);
                    this.K1.setTranslationY(this.j2 + this.n2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void R0() {
        bwa bwaVar = this.t1;
        if (bwaVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            bwaVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        int size;
        boolean z;
        boolean z2;
        sp6 sp6Var = this.O1;
        if (sp6Var.m() == 0) {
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
        sna snaVar = this.m1;
        if (tag != null && snaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < sp6Var.m(); i2++) {
            long j2 = ((g0c) sp6Var.n(i2)).id;
            long Q1 = mk7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = gj3.j(mk7.w1(this.a).R2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, sp6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        ml3 ml3Var = this.n1;
        ml3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ml3Var.i(size, j, z2);
        N0(true);
        snaVar.setPadding(0, 0, Math.max(nm.M(84.0f), ml3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.r;
        if (i == i3) {
            goa goaVar = this.E1;
            if (goaVar != null) {
                goaVar.E();
            }
            ex7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        sna snaVar = this.m1;
        if (snaVar != null) {
            nm.x1(snaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        ex7.f(this.a).n(this, ex7.r);
    }

    @Override
    public final void m0() {
        boolean z;
        try {
            super.m0();
            a75 a75Var = this.J2;
            if (a75Var != null) {
                a75Var.a(yle.u0(yle.X5, this.K0));
            }
            uy0 uy0Var = this.c;
            if (uy0Var != null) {
                if (nm.B(yle.u0(yle.b5, this.K0)) > 0.721f) {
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
            ug4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        sna snaVar = this.m1;
        if (snaVar != null && snaVar.e) {
            snaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        jv4 jv4Var = this.s2;
        l7 l7Var = jv4Var.r;
        l7 l7Var2 = jv4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        ona onaVar = this.z1;
        ona onaVar2 = this.A1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !l7Var2.hasFocus()) && !this.G2)) {
            if (this.w2 == null) {
                nm.Y3(onaVar, true, 0.98f, true, true);
                nm.W3(onaVar2, false);
            }
            z2 = false;
        } else {
            this.u2 = true;
            if (this.w2 == null) {
                nm.Y3(onaVar, false, 0.98f, true, true);
                nm.W3(onaVar2, true);
            }
        }
        if (this.F2 == z2 && !z) {
            return;
        }
        this.F2 = z2;
        koa koaVar = this.G1;
        koaVar.f();
        this.E1.f();
        boolean z3 = this.F2;
        int i = this.E2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((xb6) onaVar2.getLayoutManager()).g1(0, -onaVar2.getPaddingTop());
            } else {
                ((xb6) onaVar2.getLayoutManager()).g1(0, this.E2 - onaVar2.getPaddingTop());
            }
            koaVar.E(l7Var2.getText().toString());
            return;
        }
        pd5 pd5Var = this.B1;
        if (i == Integer.MAX_VALUE) {
            pd5Var.g1(0, 0);
        } else {
            pd5Var.g1(0, 0);
        }
    }

    public void I0(View view) {
    }

    public void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public noa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public noa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, ule uleVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, uleVar);
    }
}
