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
public class bxa extends d01 implements a38 {
    public static final int S2 = 0;
    public final cwa A1;
    public t26 A2;
    public final rh5 B1;
    public int B2;
    public final rh5 C1;
    public boolean C2;
    public final em4 D1;
    public o8 D2;
    public final uwa E1;
    public int E2;
    public final zwa F1;
    public boolean F2;
    public final ywa G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final kx3 I2;
    public final byte J1;
    public final bb5 J2;
    public final hmb K1;
    public final go0 K2;
    public final Drawable L1;
    public final go0 L2;
    public final View[] M1;
    public final go0 M2;
    public final AnimatorSet[] N1;
    public final sd0 N2;
    public final fv6 O1;
    public final eo0 O2;
    public final HashMap P1;
    public final no0 P2;
    public final pwa Q1;
    public final eo0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final wk2 Y1;
    public final rx1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public TLRPC.TL_exportedMessageLink e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final fwa l1;
    public boolean l2;
    public final gwa m1;
    public rwa m2;
    public final jo3 n1;
    public float n2;
    public final fwa o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final u79 r1;
    public final tn9 r2;
    public final FrameLayout s1;
    public final iz4 s2;
    public final i5b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public z8b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final nwa x2;
    public final oo9 y1;
    public ArrayList y2;
    public final cwa z1;
    public TL_stories.StoryItem z2;

    public bxa(android.content.Context r34, defpackage.rx1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.krd r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxa.<init>(android.content.Context, rx1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, krd):void");
    }

    public static bxa C0(Context context, vh7 vh7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (vh7Var != null) {
            arrayList = qz6.s(vh7Var);
        } else {
            arrayList = null;
        }
        return new bxa(context, arrayList, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, krd krdVar) {
        int i2;
        int u0 = ord.u0(i, krdVar);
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
            qsd.R(childAt, ord.W(u0, i2, i4), null, qsd.M(i), krdVar);
        }
    }

    public final void A0() {
        float f;
        TLRPC.Dialog dialog = this.w2;
        if (dialog != null) {
            exa exaVar = null;
            this.w2 = null;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof exa) && ((exa) childAt).getCurrentDialog() == dialog.id) {
                    exaVar = childAt;
                }
            }
            if (exaVar == null) {
                return;
            }
            z8b z8bVar = this.v2;
            if (z8bVar != null) {
                z8bVar.d();
            }
            F0().setVisibility(0);
            iz4 iz4Var = this.s2;
            iz4Var.setVisibility(0);
            n7 n7Var = iz4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                an.J3(n7Var);
            }
            int[] iArr = new int[2];
            z8b z8bVar2 = new z8b(new mt4(1000.0f));
            a9b a9bVar = new a9b(0.0f);
            rx1 rx1Var = this.Z1;
            if (rx1Var != null && rx1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            a9bVar.b(f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            this.v2 = z8bVar2;
            z8bVar2.b(new uva(this, exaVar, iArr, (byte) 0));
            this.v2.a(new yy0(this, (byte) 11));
            this.v2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.e2 != null || this.i2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
                rwa rwaVar = this.m2;
                if ((rwaVar == null || !rwaVar.s0()) && (this.a2 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.a2).I0(new kd4((byte) 7, z));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override
    public void C() {
        super.C();
        gwa gwaVar = this.m1;
        if (gwaVar != null) {
            gwaVar.q();
        }
    }

    public final int D0() {
        cwa cwaVar = this.z1;
        if (cwaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = cwaVar.getChildAt(0);
            yn9 yn9Var = (yn9) cwaVar.J(childAt);
            if (yn9Var != null) {
                int paddingTop = cwaVar.getPaddingTop();
                if (yn9Var.c() == 0 && childAt.getTop() >= 0) {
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
        pwa pwaVar = this.Q1;
        if (pwaVar != null) {
            str2 = strArr[pwaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
            if (tL_exportedMessageLink != null) {
                str = tL_exportedMessageLink.link;
            } else {
                str = null;
            }
            if (str == null) {
                str2 = strArr[0];
            } else {
                str2 = str;
            }
        }
        wk2 wk2Var = this.Y1;
        if (wk2Var != null && wk2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", an.o0(this.V1)).build().toString();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final oo9 F0() {
        if (!this.F2 && !this.G2) {
            return this.z1;
        }
        return this.A1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        oo9 oo9Var = this.y1;
        oo9Var.setPivotX(width);
        oo9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        oo9Var.setScaleX(f3);
        oo9Var.setScaleY(f3);
        oo9Var.setAlpha(f);
        oo9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        iz4 iz4Var = this.s2;
        iz4Var.setPivotX(iz4Var.getWidth() / 2.0f);
        iz4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        iz4Var.setScaleX(f6);
        iz4Var.setScaleY(f6);
        iz4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-an.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(an.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(an.M(16.0f) * f5);
        aVar.setAlpha(f);
        oo9Var.getLocationInWindow(iArr);
        float interpolation = d93.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof exa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < oo9Var.getChildCount(); i2++) {
            View childAt2 = oo9Var.getChildAt(i2);
            if (childAt2 instanceof lxa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((oo9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new lwa(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    @Override
    public final int K() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        xwa xwaVar;
        if (dialog instanceof twa) {
            I0(view);
        } else if (((view instanceof exa) && ((exa) view).J) || ((view instanceof pc9) && ((pc9) view).r0)) {
            O0(dialog.id, view);
        } else {
            oo9 oo9Var = this.y1;
            if (oo9Var.getVisibility() == 8 && (activity = this.a2) != null) {
                boolean y = dm3.y(dialog.id);
                byte b = this.J1;
                if (y) {
                    TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-dialog.id));
                    if (yg2.T(O0) && !O0.megagroup) {
                        TLRPC.Chat O02 = kq7.w1(this.a).O0(Long.valueOf(-dialog.id));
                        if ((!yg2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M0 = qo6.M0(2131745152, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (b == 3) {
                                if (yg2.P(10, O0)) {
                                    dfVar.X = qo6.M0(2131751007, null);
                                } else {
                                    dfVar.X = qo6.M0(2131751008, null);
                                }
                            } else if (b == 2) {
                                if (this.h2) {
                                    dfVar.X = qo6.M0(2131746151, null);
                                } else if (yg2.P(10, O0)) {
                                    dfVar.X = qo6.M0(2131751015, null);
                                } else {
                                    dfVar.X = qo6.M0(2131751016, null);
                                }
                            } else {
                                dfVar.X = qo6.M0(2131752376, null);
                            }
                            g19.z(null, 2131747396, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (dm3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M02 = qo6.M0(2131745152, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    if (b == 3) {
                        dfVar2.X = qo6.M0(2131743537, null);
                    } else if (b != 0) {
                        dfVar2.X = qo6.M0(2131746740, null);
                    } else {
                        dfVar2.X = qo6.M0(2131748746, null);
                    }
                    g19.z(null, 2131747396, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                fv6 fv6Var = this.O1;
                if (fv6Var.h(j) >= 0) {
                    fv6Var.l(dialog.id);
                    this.P1.remove(dialog);
                    if (view instanceof pc9) {
                        ((pc9) view).s(false, true);
                    } else if (view instanceof exa) {
                        ((exa) view).b(false, true);
                    }
                    S0(1);
                } else {
                    TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(dialog.id));
                    TLRPC.Chat O03 = kq7.w1(this.a).O0(Long.valueOf(-dialog.id));
                    if ((zfe.w(b2) && (((m = kq7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !kq7.w1(this.a).m4.f(-b2.id))) || (dm3.y(dialog.id) && (yg2.c0(O03) || (yg2.p0(O03) && yg2.A(this.a, O03, 24))))) {
                        this.w2 = dialog;
                        this.C1.g1(0, this.j2 - oo9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        jwa jwaVar = new jwa(this, dialog, atomicReference, view);
                        atomicReference.set(new l69(this, atomicReference, jwaVar, dialog, (byte) 24));
                        e38 f = e38.f(this.a);
                        int i = e38.z5;
                        f.a(jwaVar, i);
                        ArrayList m2 = kq7.w1(this.a).m4.m(-dialog.id);
                        int i2 = this.a;
                        if (m2 != null) {
                            jwaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        kq7.w1(i2).m4.p(-dialog.id);
                        an.i3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    fv6Var.k(dialog.id, dialog);
                    if (view instanceof pc9) {
                        ((pc9) view).s(true, true);
                    } else if (view instanceof exa) {
                        ((exa) view).b(true, true);
                    }
                    S0(2);
                    long j2 = mfe.h(this.a).n;
                    if (this.F2) {
                        uwa uwaVar = this.E1;
                        fv6 fv6Var2 = uwaVar.e;
                        ArrayList arrayList = uwaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) fv6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            uwaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        uwaVar.f();
                        this.u2 = false;
                        iz4 iz4Var = this.s2;
                        iz4Var.r.setText("");
                        z0(false);
                        an.x1(iz4Var.r);
                    }
                }
                ywa ywaVar = this.G1;
                if (ywaVar != null && (xwaVar = ywaVar.L) != null) {
                    xwaVar.m(0, xwaVar.b());
                }
            }
        }
    }

    public final void L0(final boolean z) {
        int i;
        ?? r9;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            fv6 fv6Var = this.O1;
            int m = fv6Var.m();
            fwa fwaVar = this.l1;
            gwa gwaVar = this.m1;
            boolean z2 = true;
            if (i4 < m) {
                long j = fv6Var.j(i4);
                if (dl.h(getContext(), this.a, j, (fwaVar.getTag() == null || gwaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = gwaVar.getText();
                v04 v04Var = gwaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = q57.e0(this.a).Z(charSequenceArr, true, true);
                wk2 wk2Var = this.Y1;
                if (wk2Var != null && wk2Var.a.q) {
                    i = this.V1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i2 = 0;
                    while (i3 < fv6Var.m()) {
                        long j2 = fv6Var.j(i3);
                        long Q1 = kq7.w1(this.a).Q1(j2);
                        if (Q1 <= 0) {
                            Q1 = dm3.j(kq7.w1(this.a).T2(j2));
                        }
                        if (fwaVar.getTag() != null && v04Var.length() > 0 && Q1 > 0) {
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
                    pwa pwaVar = this.Q1;
                    if (pwaVar != null) {
                        r9 = pwaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.z2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < fv6Var.m()) {
                            long j3 = fv6Var.j(i6);
                            long Q12 = kq7.w1(this.a).Q1(j3);
                            if (Q12 <= 0) {
                                Q12 = dm3.j(kq7.w1(this.a).T2(j3));
                            }
                            int i8 = i3;
                            if (this.z2 != null && fwaVar.getTag() != null && v04Var.length() > 0 && charSequenceArr[i8] != null && Q12 > 0) {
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
                            for (int i11 = 0; i11 < fv6Var.m(); i11++) {
                                long j4 = fv6Var.j(i11);
                                long Q13 = kq7.w1(this.a).Q1(j4);
                                if (Q13 <= 0) {
                                    Q13 = dm3.j(kq7.w1(this.a).T2(j4));
                                }
                                if (fwaVar.getTag() != null && v04Var.length() > 0 && Q13 > 0) {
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
                dl.Z(this.a, arrayList, i2, new qhe() {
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
                        vh7 vh7Var;
                        gwa gwaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        vh7 vh7Var2;
                        upa b;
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
                        vh7 vh7Var3;
                        vh7 vh7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        bxa bxaVar = bxa.this;
                        String[] strArr2 = bxaVar.I1;
                        fwa fwaVar2 = bxaVar.l1;
                        gwa gwaVar3 = bxaVar.m1;
                        HashMap hashMap3 = bxaVar.P1;
                        Long l6 = 0L;
                        fv6 fv6Var2 = bxaVar.O1;
                        ArrayList arrayList4 = bxaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < fv6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = fv6Var2.j(i18);
                                    boolean F2 = kq7.w1(bxaVar.a).F2(j8);
                                    fwa fwaVar3 = fwaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.f(j8));
                                    if (tL_forumTopic3 != null && F2) {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = dm3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        vh7Var3 = new vh7(bxaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        vh7Var3 = null;
                                    }
                                    if (vh7Var3 != null) {
                                        vh7Var3.p = true;
                                    }
                                    if (fwaVar3.getTag() != null && gwaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        vh7Var4 = vh7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        upa b2 = upa.b(charSequence3, j8, vh7Var4, vh7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.S = longValue5;
                                        b2.T = j7;
                                        wpa.B(bxaVar.a).q0(b2);
                                    } else {
                                        vh7Var4 = vh7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    wpa B = wpa.B(bxaVar.a);
                                    vh7 vh7Var5 = vh7Var4;
                                    ArrayList arrayList8 = bxaVar.H1;
                                    boolean z11 = !bxaVar.C2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, vh7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (fv6Var2.m() == 1) {
                                        dl.q0(p0, r11, bxaVar.Z1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    fwaVar2 = fwaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var2.f(longValue6);
                                fv6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!fv6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (fv6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                bxaVar.H0(fv6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            pwa pwaVar2 = bxaVar.Q1;
                            if (pwaVar2 != null) {
                                r12 = pwaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (bxaVar.z2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < fv6Var2.m()) {
                                    long j9 = fv6Var2.j(i20);
                                    boolean F22 = kq7.w1(bxaVar.a).F2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.f(j9));
                                    if (tL_forumTopic4 != null && F22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = dm3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !F22) {
                                        i16 = i20;
                                        l3 = l2;
                                        vh7Var2 = new vh7(bxaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        vh7Var2 = null;
                                    }
                                    if (bxaVar.z2 == null) {
                                        if (fwaVar2.getTag() != null && gwaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = upa.b(charSequence2, j9, vh7Var2, vh7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = upa.b(strArr[r12], j9, vh7Var2, vh7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (fwaVar2.getTag() != null && gwaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            vh7 vh7Var6 = vh7Var2;
                                            vh7Var2 = vh7Var6;
                                            wpa.B(bxaVar.a).q0(upa.b(charSequenceArr3[0].toString(), j9, null, vh7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = upa.b(null, j9, vh7Var2, vh7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = bxaVar.z2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.S = longValue3;
                                    b.T = j6;
                                    wpa.B(bxaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < fv6Var2.m()) {
                                    long j10 = fv6Var2.j(i21);
                                    boolean F23 = kq7.w1(bxaVar.a).F2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.f(j10));
                                    if (tL_forumTopic5 != null && F23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = dm3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !F23) {
                                        z4 = z16;
                                        c = 0;
                                        vh7Var = new vh7(bxaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        vh7Var = null;
                                    }
                                    if (fwaVar2.getTag() != null && gwaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        upa b3 = upa.b(charSequence, j10, vh7Var, vh7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            gwaVar2 = gwaVar3;
                                            longValue2 = 0;
                                        } else {
                                            gwaVar2 = gwaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.S = longValue2;
                                        b3.T = j5;
                                        wpa.B(bxaVar.a).q0(b3);
                                    } else {
                                        gwaVar2 = gwaVar3;
                                    }
                                    vh7 vh7Var7 = vh7Var;
                                    upa b4 = upa.b(strArr2[r12], j10, vh7Var7, vh7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.S = longValue;
                                    b4.T = j5;
                                    wpa.B(bxaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    gwaVar3 = gwaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                bxaVar.H0(fv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            bxaVar.H0(fv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.n(i14)), !z3);
                        }
                        rwa rwaVar = bxaVar.m2;
                        if (rwaVar != null) {
                            rwaVar.z();
                        }
                        bxaVar.dismiss();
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
        fwa fwaVar = this.l1;
        if (fwaVar.getTag() != null) {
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
        fwaVar.setTag(num);
        gwa gwaVar = this.m1;
        if (gwaVar.getEditText().isFocused()) {
            an.x1(gwaVar.getEditText());
        }
        gwaVar.m(true);
        FrameLayout frameLayout = this.W1;
        fwa fwaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            fwaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            fwaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = sne.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = sne.a;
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
        arrayList.add(ObjectAnimator.ofFloat(fwaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(fwaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(fwaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(fwaVar2, property, f3));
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
                f6 = an.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new lwa(this, z, (byte) 1));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        String str;
        q51 K;
        int i = -this.B2;
        this.B2 = i;
        an.F3(i, view, null);
        oz0.APP_ERROR.a();
        if (j >= 0) {
            str = zfe.r(kq7.w1(this.a).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean T3 = kq7.w1(this.a).T3();
        krd krdVar = this.K0;
        FrameLayout frameLayout = this.u1;
        if (T3) {
            K = new x51(frameLayout, krdVar).Q(2131624228, 36, an.X2(qo6.a0(null, null, 2131743209, str)));
        } else {
            K = new x51(frameLayout, krdVar).K(2131624228, an.X2(qo6.a0(null, null, 2131743209, str)), qo6.M0(2131743208, null), new xva(this, (byte) 1));
        }
        K.j();
    }

    public final void P0() {
        kb kbVar;
        fwa fwaVar = this.l1;
        if (fwaVar == null) {
            return;
        }
        gwa gwaVar = this.m1;
        if (gwaVar != null && gwaVar.o()) {
            gwaVar.getEmojiPaddingShown();
        } else {
            nwa nwaVar = this.x2;
            if (nwaVar != null && (kbVar = nwaVar.L) != null && !kbVar.f) {
                Typeface typeface = an.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + an.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        fwaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        cwa cwaVar;
        int i;
        int i2;
        if (!this.l2) {
            boolean z = this.F2;
            cwa cwaVar2 = this.z1;
            cwa cwaVar3 = this.A1;
            if (z) {
                cwaVar = cwaVar3;
            } else {
                cwaVar = cwaVar2;
            }
            if (cwaVar.getChildCount() > 0) {
                View childAt = cwaVar.getChildAt(0);
                for (int i3 = 0; i3 < cwaVar.getChildCount(); i3++) {
                    if (cwaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = cwaVar.getChildAt(i3);
                    }
                }
                yn9 yn9Var = (yn9) cwaVar.J(childAt);
                int top = childAt.getTop() - an.M(8.0f);
                if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && yn9Var != null && yn9Var.b() == 0) {
                    this.E2 = childAt.getTop();
                    J0(false);
                } else {
                    this.E2 = Integer.MAX_VALUE;
                    J0(true);
                    top = i;
                }
                oo9 oo9Var = this.y1;
                if (oo9Var.getVisibility() == 0) {
                    if (oo9Var.getChildCount() > 0) {
                        View childAt2 = oo9Var.getChildAt(0);
                        for (int i4 = 0; i4 < oo9Var.getChildCount(); i4++) {
                            if (oo9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = oo9Var.getChildAt(i4);
                            }
                        }
                        yn9 yn9Var2 = (yn9) oo9Var.J(childAt2);
                        int top2 = childAt2.getTop() - an.M(8.0f);
                        if (top2 > 0 && yn9Var2 != null && yn9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && yn9Var2 != null && yn9Var2.b() == 0) {
                            this.E2 = childAt2.getTop();
                            J0(false);
                        } else {
                            this.E2 = Integer.MAX_VALUE;
                            J0(true);
                            top2 = i2;
                        }
                        top = an.Y1(oo9Var.getAlpha(), top, top2);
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
                    cwaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.n2 + f);
                    this.j2 = i7;
                    cwaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.n2);
                    this.j2 = i8;
                    oo9Var.setTopGlowOffset(i8);
                    this.k1.setTranslationY(this.j2 + this.n2);
                    this.K1.setTranslationY(this.j2 + this.n2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void R0() {
        i5b i5bVar = this.t1;
        if (i5bVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            i5bVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        int size;
        boolean z;
        boolean z2;
        fv6 fv6Var = this.O1;
        if (fv6Var.m() == 0) {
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
        gwa gwaVar = this.m1;
        if (tag != null && gwaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < fv6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) fv6Var.n(i2)).id;
            long Q1 = kq7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = dm3.j(kq7.w1(this.a).T2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, fv6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        jo3 jo3Var = this.n1;
        jo3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jo3Var.i(size, j, z2);
        N0(true);
        gwaVar.setPadding(0, 0, Math.max(an.M(84.0f), jo3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.r;
        if (i == i3) {
            uwa uwaVar = this.E1;
            if (uwaVar != null) {
                uwaVar.E();
            }
            e38.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        gwa gwaVar = this.m1;
        if (gwaVar != null) {
            an.x1(gwaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        e38.f(this.a).n(this, e38.r);
    }

    @Override
    public final void m0() {
        boolean z;
        try {
            super.m0();
            bb5 bb5Var = this.J2;
            if (bb5Var != null) {
                bb5Var.a(ord.u0(ord.X5, this.K0));
            }
            uz0 uz0Var = this.c;
            if (uz0Var != null) {
                if (an.B(ord.u0(ord.b5, this.K0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.R2) {
                    this.R2 = z;
                    an.o3(uz0Var, z);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        gwa gwaVar = this.m1;
        if (gwaVar != null && gwaVar.e) {
            gwaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        iz4 iz4Var = this.s2;
        n7 n7Var = iz4Var.r;
        n7 n7Var2 = iz4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        cwa cwaVar = this.z1;
        cwa cwaVar2 = this.A1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.G2)) {
            if (this.w2 == null) {
                an.Y3(cwaVar, true, 0.98f, true, true);
                an.W3(cwaVar2, false);
            }
            z2 = false;
        } else {
            this.u2 = true;
            if (this.w2 == null) {
                an.Y3(cwaVar, false, 0.98f, true, true);
                an.W3(cwaVar2, true);
            }
        }
        if (this.F2 == z2 && !z) {
            return;
        }
        this.F2 = z2;
        ywa ywaVar = this.G1;
        ywaVar.f();
        this.E1.f();
        boolean z3 = this.F2;
        int i = this.E2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((xh6) cwaVar2.getLayoutManager()).g1(0, -cwaVar2.getPaddingTop());
            } else {
                ((xh6) cwaVar2.getLayoutManager()).g1(0, this.E2 - cwaVar2.getPaddingTop());
            }
            ywaVar.E(n7Var2.getText().toString());
            return;
        }
        rh5 rh5Var = this.B1;
        if (i == Integer.MAX_VALUE) {
            rh5Var.g1(0, 0);
        } else {
            rh5Var.g1(0, 0);
        }
    }

    public void I0(View view) {
    }

    public void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public bxa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public bxa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, krd krdVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, krdVar);
    }
}
