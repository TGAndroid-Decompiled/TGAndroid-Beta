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
public class jxa extends i01 implements f38 {
    public static final int S2 = 0;
    public final kwa A1;
    public b36 A2;
    public final ai5 B1;
    public int B2;
    public final ai5 C1;
    public boolean C2;
    public final lm4 D1;
    public o8 D2;
    public final cxa E1;
    public int E2;
    public final hxa F1;
    public boolean F2;
    public final gxa G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final qx3 I2;
    public final byte J1;
    public final hb5 J2;
    public final omb K1;
    public final ko0 K2;
    public final Drawable L1;
    public final ko0 L2;
    public final View[] M1;
    public final ko0 M2;
    public final AnimatorSet[] N1;
    public final ud0 N2;
    public final mv6 O1;
    public final io0 O2;
    public final HashMap P1;
    public final ro0 P2;
    public final xwa Q1;
    public final io0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final fl2 Y1;
    public final yx1 Z1;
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
    public final nwa l1;
    public boolean l2;
    public final owa m1;
    public zwa m2;
    public final qo3 n1;
    public float n2;
    public final nwa o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final x79 r1;
    public final zn9 r2;
    public final FrameLayout s1;
    public final oz4 s2;
    public final p5b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public g9b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final vwa x2;
    public final uo9 y1;
    public ArrayList y2;
    public final kwa z1;
    public TL_stories.StoryItem z2;

    public jxa(android.content.Context r34, defpackage.yx1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.h8c r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jxa.<init>(android.content.Context, yx1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, h8c):void");
    }

    public static jxa C0(Context context, fi7 fi7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (fi7Var != null) {
            arrayList = yz6.r(fi7Var);
        } else {
            arrayList = null;
        }
        return new jxa(context, arrayList, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, h8c h8cVar) {
        int i2;
        int u0 = l8c.u0(i, h8cVar);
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
            n9c.R(childAt, l8c.W(u0, i2, i4), null, n9c.M(i), h8cVar);
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        float f;
        TLRPC.Dialog dialog = this.w2;
        if (dialog != null) {
            mxa mxaVar = null;
            this.w2 = null;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof mxa) && ((mxa) childAt).getCurrentDialog() == dialog.id) {
                    mxaVar = childAt;
                }
            }
            if (mxaVar == null) {
                return;
            }
            g9b g9bVar = this.v2;
            if (g9bVar != null) {
                g9bVar.d();
            }
            F0().setVisibility(0);
            oz4 oz4Var = this.s2;
            oz4Var.setVisibility(0);
            n7 n7Var = oz4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                cn.I3(n7Var);
            }
            int[] iArr = new int[2];
            g9b g9bVar2 = new g9b(new tt4(1000.0f));
            h9b h9bVar = new h9b(0.0f);
            yx1 yx1Var = this.Z1;
            if (yx1Var != null && yx1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            h9bVar.b(f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            this.v2 = g9bVar2;
            g9bVar2.b(new cwa(this, mxaVar, iArr, (byte) 0));
            this.v2.a(new dz0(this, (byte) 11));
            this.v2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.e2 != null || this.i2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
                zwa zwaVar = this.m2;
                if ((zwaVar == null || !zwaVar.q0()) && (this.a2 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.a2).I0(new rd4((byte) 7, z));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public void D() {
        super.D();
        owa owaVar = this.m1;
        if (owaVar != null) {
            owaVar.q();
        }
    }

    public final int D0() {
        kwa kwaVar = this.z1;
        if (kwaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = kwaVar.getChildAt(0);
            eo9 eo9Var = (eo9) kwaVar.J(childAt);
            if (eo9Var != null) {
                int paddingTop = kwaVar.getPaddingTop();
                if (eo9Var.c() == 0 && childAt.getTop() >= 0) {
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
        xwa xwaVar = this.Q1;
        if (xwaVar != null) {
            str2 = strArr[xwaVar.e ? 1 : 0];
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
        fl2 fl2Var = this.Y1;
        if (fl2Var != null && fl2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", cn.o0(this.V1)).build().toString();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final uo9 F0() {
        if (!this.F2 && !this.G2) {
            return this.z1;
        }
        return this.A1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        uo9 uo9Var = this.y1;
        uo9Var.setPivotX(width);
        uo9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        uo9Var.setScaleX(f3);
        uo9Var.setScaleY(f3);
        uo9Var.setAlpha(f);
        uo9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        oz4 oz4Var = this.s2;
        oz4Var.setPivotX(oz4Var.getWidth() / 2.0f);
        oz4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        oz4Var.setScaleX(f6);
        oz4Var.setScaleY(f6);
        oz4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-cn.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(cn.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(cn.M(16.0f) * f5);
        aVar.setAlpha(f);
        uo9Var.getLocationInWindow(iArr);
        float interpolation = m93.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof mxa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < uo9Var.getChildCount(); i2++) {
            View childAt2 = uo9Var.getChildAt(i2);
            if (childAt2 instanceof uxa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((uo9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new twa(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        fxa fxaVar;
        if (dialog instanceof bxa) {
            I0(view);
        } else if (((view instanceof mxa) && ((mxa) view).J) || ((view instanceof tc9) && ((tc9) view).r0)) {
            O0(dialog.id, view);
        } else {
            uo9 uo9Var = this.y1;
            if (uo9Var.getVisibility() == 8 && (activity = this.a2) != null) {
                boolean y = km3.y(dialog.id);
                byte b = this.J1;
                if (y) {
                    TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-dialog.id));
                    if (hh2.T(N0) && !N0.megagroup) {
                        TLRPC.Chat N02 = pq7.v1(this.a).N0(Long.valueOf(-dialog.id));
                        if ((!hh2.n(N02) && !N02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M0 = xo6.M0(2131745149, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (b == 3) {
                                if (hh2.P(10, N0)) {
                                    efVar.X = xo6.M0(2131751007, null);
                                } else {
                                    efVar.X = xo6.M0(2131751008, null);
                                }
                            } else if (b == 2) {
                                if (this.h2) {
                                    efVar.X = xo6.M0(2131746148, null);
                                } else if (hh2.P(10, N0)) {
                                    efVar.X = xo6.M0(2131751015, null);
                                } else {
                                    efVar.X = xo6.M0(2131751016, null);
                                }
                            } else {
                                efVar.X = xo6.M0(2131752376, null);
                            }
                            j19.z(null, 2131747393, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (km3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M02 = xo6.M0(2131745149, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    if (b == 3) {
                        efVar2.X = xo6.M0(2131743534, null);
                    } else if (b != 0) {
                        efVar2.X = xo6.M0(2131746737, null);
                    } else {
                        efVar2.X = xo6.M0(2131748743, null);
                    }
                    j19.z(null, 2131747393, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                mv6 mv6Var = this.O1;
                if (mv6Var.h(j) >= 0) {
                    mv6Var.l(dialog.id);
                    this.P1.remove(dialog);
                    if (view instanceof tc9) {
                        ((tc9) view).u(false, true);
                    } else if (view instanceof mxa) {
                        ((mxa) view).b(false, true);
                    }
                    S0(1);
                } else {
                    TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(dialog.id));
                    TLRPC.Chat N03 = pq7.v1(this.a).N0(Long.valueOf(-dialog.id));
                    if ((uwc.w(a2) && (((m = pq7.v1(this.a).m4.m(-a2.id)) != null && !m.isEmpty()) || !pq7.v1(this.a).m4.f(-a2.id))) || (km3.y(dialog.id) && (hh2.c0(N03) || (hh2.p0(N03) && hh2.A(this.a, N03, 24))))) {
                        this.w2 = dialog;
                        this.C1.g1(0, this.j2 - uo9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        rwa rwaVar = new rwa(this, dialog, atomicReference, view);
                        atomicReference.set(new q69(this, atomicReference, rwaVar, dialog, (byte) 25));
                        j38 f = j38.f(this.a);
                        int i = j38.z5;
                        f.a(rwaVar, i);
                        ArrayList m2 = pq7.v1(this.a).m4.m(-dialog.id);
                        int i2 = this.a;
                        if (m2 != null) {
                            rwaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        pq7.v1(i2).m4.p(-dialog.id);
                        cn.h3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    mv6Var.k(dialog.id, dialog);
                    if (view instanceof tc9) {
                        ((tc9) view).u(true, true);
                    } else if (view instanceof mxa) {
                        ((mxa) view).b(true, true);
                    }
                    S0(2);
                    long j2 = hwc.h(this.a).n;
                    if (this.F2) {
                        cxa cxaVar = this.E1;
                        mv6 mv6Var2 = cxaVar.e;
                        ArrayList arrayList = cxaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) mv6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            cxaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        cxaVar.f();
                        this.u2 = false;
                        oz4 oz4Var = this.s2;
                        oz4Var.r.setText("");
                        z0(false);
                        cn.x1(oz4Var.r);
                    }
                }
                gxa gxaVar = this.G1;
                if (gxaVar != null && (fxaVar = gxaVar.L) != null) {
                    fxaVar.m(0, fxaVar.b());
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
            mv6 mv6Var = this.O1;
            int m = mv6Var.m();
            nwa nwaVar = this.l1;
            owa owaVar = this.m1;
            boolean z2 = true;
            if (i4 < m) {
                long j = mv6Var.j(i4);
                if (el.h(getContext(), this.a, j, (nwaVar.getTag() == null || owaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = owaVar.getText();
                a14 a14Var = owaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = x57.e0(this.a).Z(charSequenceArr, true, true);
                fl2 fl2Var = this.Y1;
                if (fl2Var != null && fl2Var.a.q) {
                    i = this.V1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i2 = 0;
                    while (i3 < mv6Var.m()) {
                        long j2 = mv6Var.j(i3);
                        long P1 = pq7.v1(this.a).P1(j2);
                        if (P1 <= 0) {
                            P1 = km3.j(pq7.v1(this.a).S2(j2));
                        }
                        if (nwaVar.getTag() != null && a14Var.length() > 0 && P1 > 0) {
                            i2++;
                        }
                        int i5 = (P1 > 0L ? 1 : (P1 == 0L ? 0 : -1));
                        if (i5 > 0) {
                            i2++;
                        }
                        if (i5 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                            arrayList.add(Long.valueOf(j2));
                        }
                        i3++;
                    }
                } else {
                    xwa xwaVar = this.Q1;
                    if (xwaVar != null) {
                        r9 = xwaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.z2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < mv6Var.m()) {
                            long j3 = mv6Var.j(i6);
                            long P12 = pq7.v1(this.a).P1(j3);
                            if (P12 <= 0) {
                                P12 = km3.j(pq7.v1(this.a).S2(j3));
                            }
                            int i8 = i3;
                            if (this.z2 != null && nwaVar.getTag() != null && a14Var.length() > 0 && charSequenceArr[i8] != null && P12 > 0) {
                                i7++;
                            }
                            int i9 = (P12 > 0L ? 1 : (P12 == 0L ? 0 : -1));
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
                            for (int i11 = 0; i11 < mv6Var.m(); i11++) {
                                long j4 = mv6Var.j(i11);
                                long P13 = pq7.v1(this.a).P1(j4);
                                if (P13 <= 0) {
                                    P13 = km3.j(pq7.v1(this.a).S2(j4));
                                }
                                if (nwaVar.getTag() != null && a14Var.length() > 0 && P13 > 0) {
                                    i10++;
                                }
                                int i12 = (P13 > 0L ? 1 : (P13 == 0L ? 0 : -1));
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
                el.Z(this.a, arrayList, i2, new kyc() {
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
                        fi7 fi7Var;
                        owa owaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        fi7 fi7Var2;
                        cqa b;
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
                        fi7 fi7Var3;
                        fi7 fi7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        jxa jxaVar = jxa.this;
                        String[] strArr2 = jxaVar.I1;
                        nwa nwaVar2 = jxaVar.l1;
                        owa owaVar3 = jxaVar.m1;
                        HashMap hashMap3 = jxaVar.P1;
                        Long l6 = 0L;
                        mv6 mv6Var2 = jxaVar.O1;
                        ArrayList arrayList4 = jxaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < mv6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = mv6Var2.j(i18);
                                    boolean E2 = pq7.v1(jxaVar.a).E2(j8);
                                    nwa nwaVar3 = nwaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.f(j8));
                                    if (tL_forumTopic3 != null && E2) {
                                        i17 = i18;
                                        z7 = E2;
                                        j7 = km3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = E2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        fi7Var3 = new fi7(jxaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        fi7Var3 = null;
                                    }
                                    if (fi7Var3 != null) {
                                        fi7Var3.p = true;
                                    }
                                    if (nwaVar3.getTag() != null && owaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        fi7Var4 = fi7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        cqa b2 = cqa.b(charSequence3, j8, fi7Var4, fi7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.S = longValue5;
                                        b2.T = j7;
                                        eqa.B(jxaVar.a).q0(b2);
                                    } else {
                                        fi7Var4 = fi7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    eqa B = eqa.B(jxaVar.a);
                                    fi7 fi7Var5 = fi7Var4;
                                    ArrayList arrayList8 = jxaVar.H1;
                                    boolean z11 = !jxaVar.C2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, fi7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (mv6Var2.m() == 1) {
                                        el.q0(p0, r11, jxaVar.Z1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    nwaVar2 = nwaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) mv6Var2.f(longValue6);
                                mv6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!mv6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (mv6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                jxaVar.H0(mv6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            xwa xwaVar2 = jxaVar.Q1;
                            if (xwaVar2 != null) {
                                r12 = xwaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (jxaVar.z2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < mv6Var2.m()) {
                                    long j9 = mv6Var2.j(i20);
                                    boolean E22 = pq7.v1(jxaVar.a).E2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.f(j9));
                                    if (tL_forumTopic4 != null && E22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = km3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !E22) {
                                        i16 = i20;
                                        l3 = l2;
                                        fi7Var2 = new fi7(jxaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        fi7Var2 = null;
                                    }
                                    if (jxaVar.z2 == null) {
                                        if (nwaVar2.getTag() != null && owaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = cqa.b(charSequence2, j9, fi7Var2, fi7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = cqa.b(strArr[r12], j9, fi7Var2, fi7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (nwaVar2.getTag() != null && owaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            fi7 fi7Var6 = fi7Var2;
                                            fi7Var2 = fi7Var6;
                                            eqa.B(jxaVar.a).q0(cqa.b(charSequenceArr3[0].toString(), j9, null, fi7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = cqa.b(null, j9, fi7Var2, fi7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = jxaVar.z2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.S = longValue3;
                                    b.T = j6;
                                    eqa.B(jxaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < mv6Var2.m()) {
                                    long j10 = mv6Var2.j(i21);
                                    boolean E23 = pq7.v1(jxaVar.a).E2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.f(j10));
                                    if (tL_forumTopic5 != null && E23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = km3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !E23) {
                                        z4 = z16;
                                        c = 0;
                                        fi7Var = new fi7(jxaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        fi7Var = null;
                                    }
                                    if (nwaVar2.getTag() != null && owaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        cqa b3 = cqa.b(charSequence, j10, fi7Var, fi7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            owaVar2 = owaVar3;
                                            longValue2 = 0;
                                        } else {
                                            owaVar2 = owaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.S = longValue2;
                                        b3.T = j5;
                                        eqa.B(jxaVar.a).q0(b3);
                                    } else {
                                        owaVar2 = owaVar3;
                                    }
                                    fi7 fi7Var7 = fi7Var;
                                    cqa b4 = cqa.b(strArr2[r12], j10, fi7Var7, fi7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.S = longValue;
                                    b4.T = j5;
                                    eqa.B(jxaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    owaVar3 = owaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                jxaVar.H0(mv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            jxaVar.H0(mv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.n(i14)), !z3);
                        }
                        zwa zwaVar = jxaVar.m2;
                        if (zwaVar != null) {
                            zwaVar.J();
                        }
                        jxaVar.dismiss();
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
        nwa nwaVar = this.l1;
        if (nwaVar.getTag() != null) {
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
        nwaVar.setTag(num);
        owa owaVar = this.m1;
        if (owaVar.getEditText().isFocused()) {
            cn.x1(owaVar.getEditText());
        }
        owaVar.m(true);
        FrameLayout frameLayout = this.W1;
        nwa nwaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            nwaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            nwaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = m4d.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = m4d.a;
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
        arrayList.add(ObjectAnimator.ofFloat(nwaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(nwaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(nwaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(nwaVar2, property, f3));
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
                f6 = cn.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new twa(this, z, (byte) 1));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        String str;
        w51 K;
        int i = -this.B2;
        this.B2 = i;
        cn.E3(i, view, null);
        tz0.APP_ERROR.a();
        if (j >= 0) {
            str = uwc.r(pq7.v1(this.a).a2(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean R3 = pq7.v1(this.a).R3();
        h8c h8cVar = this.K0;
        FrameLayout frameLayout = this.u1;
        if (R3) {
            K = new d61(frameLayout, h8cVar).Q(2131624228, 36, cn.W2(xo6.a0(null, null, 2131743206, str)));
        } else {
            K = new d61(frameLayout, h8cVar).K(2131624228, cn.W2(xo6.a0(null, null, 2131743206, str)), xo6.M0(2131743205, null), new fwa(this, (byte) 1));
        }
        K.j();
    }

    public final void P0() {
        kb kbVar;
        nwa nwaVar = this.l1;
        if (nwaVar == null) {
            return;
        }
        owa owaVar = this.m1;
        if (owaVar != null && owaVar.o()) {
            owaVar.getEmojiPaddingShown();
        } else {
            vwa vwaVar = this.x2;
            if (vwaVar != null && (kbVar = vwaVar.L) != null && !kbVar.f) {
                Typeface typeface = cn.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + cn.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        nwaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        kwa kwaVar;
        int i;
        int i2;
        if (!this.l2) {
            boolean z = this.F2;
            kwa kwaVar2 = this.z1;
            kwa kwaVar3 = this.A1;
            if (z) {
                kwaVar = kwaVar3;
            } else {
                kwaVar = kwaVar2;
            }
            if (kwaVar.getChildCount() > 0) {
                View childAt = kwaVar.getChildAt(0);
                for (int i3 = 0; i3 < kwaVar.getChildCount(); i3++) {
                    if (kwaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = kwaVar.getChildAt(i3);
                    }
                }
                eo9 eo9Var = (eo9) kwaVar.J(childAt);
                int top = childAt.getTop() - cn.M(8.0f);
                if (top > 0 && eo9Var != null && eo9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && eo9Var != null && eo9Var.b() == 0) {
                    this.E2 = childAt.getTop();
                    J0(false);
                } else {
                    this.E2 = Integer.MAX_VALUE;
                    J0(true);
                    top = i;
                }
                uo9 uo9Var = this.y1;
                if (uo9Var.getVisibility() == 0) {
                    if (uo9Var.getChildCount() > 0) {
                        View childAt2 = uo9Var.getChildAt(0);
                        for (int i4 = 0; i4 < uo9Var.getChildCount(); i4++) {
                            if (uo9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = uo9Var.getChildAt(i4);
                            }
                        }
                        eo9 eo9Var2 = (eo9) uo9Var.J(childAt2);
                        int top2 = childAt2.getTop() - cn.M(8.0f);
                        if (top2 > 0 && eo9Var2 != null && eo9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && eo9Var2 != null && eo9Var2.b() == 0) {
                            this.E2 = childAt2.getTop();
                            J0(false);
                        } else {
                            this.E2 = Integer.MAX_VALUE;
                            J0(true);
                            top2 = i2;
                        }
                        top = cn.Y1(uo9Var.getAlpha(), top, top2);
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
                    kwaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.n2 + f);
                    this.j2 = i7;
                    kwaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.n2);
                    this.j2 = i8;
                    uo9Var.setTopGlowOffset(i8);
                    this.k1.setTranslationY(this.j2 + this.n2);
                    this.K1.setTranslationY(this.j2 + this.n2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void R0() {
        p5b p5bVar = this.t1;
        if (p5bVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            p5bVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        int size;
        boolean z;
        boolean z2;
        mv6 mv6Var = this.O1;
        if (mv6Var.m() == 0) {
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
        owa owaVar = this.m1;
        if (tag != null && owaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < mv6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) mv6Var.n(i2)).id;
            long P1 = pq7.v1(this.a).P1(j2);
            if (P1 <= 0) {
                P1 = km3.j(pq7.v1(this.a).S2(j2));
            }
            j += P1;
        }
        int max = Math.max(1, mv6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        qo3 qo3Var = this.n1;
        qo3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        qo3Var.i(size, j, z2);
        N0(true);
        owaVar.setPadding(0, 0, Math.max(cn.M(84.0f), qo3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.r;
        if (i == i3) {
            cxa cxaVar = this.E1;
            if (cxaVar != null) {
                cxaVar.E();
            }
            j38.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        owa owaVar = this.m1;
        if (owaVar != null) {
            cn.x1(owaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        j38.f(this.a).n(this, j38.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            hb5 hb5Var = this.J2;
            if (hb5Var != null) {
                hb5Var.a(l8c.u0(l8c.X5, this.K0));
            }
            zz0 zz0Var = this.c;
            if (zz0Var != null) {
                if (cn.B(l8c.u0(l8c.b5, this.K0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.R2) {
                    this.R2 = z;
                    cn.n3(zz0Var, z);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        owa owaVar = this.m1;
        if (owaVar != null && owaVar.e) {
            owaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void z0(boolean z) {
        oz4 oz4Var = this.s2;
        n7 n7Var = oz4Var.r;
        n7 n7Var2 = oz4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        kwa kwaVar = this.z1;
        kwa kwaVar2 = this.A1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.G2)) {
            if (this.w2 == null) {
                cn.X3(kwaVar, true, 0.98f, true, true);
                cn.V3(kwaVar2, false);
            }
            z2 = false;
        } else {
            this.u2 = true;
            if (this.w2 == null) {
                cn.X3(kwaVar, false, 0.98f, true, true);
                cn.V3(kwaVar2, true);
            }
        }
        if (this.F2 == z2 && !z) {
            return;
        }
        this.F2 = z2;
        gxa gxaVar = this.G1;
        gxaVar.f();
        this.E1.f();
        boolean z3 = this.F2;
        int i = this.E2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((di6) kwaVar2.getLayoutManager()).g1(0, -kwaVar2.getPaddingTop());
            } else {
                ((di6) kwaVar2.getLayoutManager()).g1(0, this.E2 - kwaVar2.getPaddingTop());
            }
            gxaVar.E(n7Var2.getText().toString());
            return;
        }
        ai5 ai5Var = this.B1;
        if (i == Integer.MAX_VALUE) {
            ai5Var.g1(0, 0);
        } else {
            ai5Var.g1(0, 0);
        }
    }

    public void I0(View view) {
    }

    public void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public jxa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public jxa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, h8c h8cVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, h8cVar);
    }
}
