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
public class tna extends vy0 implements nv7 {
    public static final int P2 = 0;
    public final rh4 A1;
    public o8 A2;
    public final lna B1;
    public int B2;
    public final rna C1;
    public boolean C2;
    public final qna D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final st3 F2;
    public final byte G1;
    public final i55 G2;
    public final wcb H1;
    public final tm0 H2;
    public final Drawable I1;
    public final tm0 I2;
    public final View[] J1;
    public final tm0 J2;
    public final AnimatorSet[] K1;
    public final jc0 K2;
    public final to6 L1;
    public final rm0 L2;
    public final HashMap M1;
    public final an0 M2;
    public final gna N1;
    public final rm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final yi2 V1;
    public final gw1 W1;
    public final Activity X1;
    public final boolean Y1;
    public boolean Z1;
    public final TextPaint a2;
    public TLRPC.TL_exportedMessageLink b2;
    public boolean c2;
    public boolean d2;
    public final boolean e2;
    public final String[] f2;
    public int g2;
    public final FrameLayout h1;
    public int h2;
    public final wma i1;
    public boolean i2;
    public final xma j1;
    public ina j2;
    public final yk3 k1;
    public float k2;
    public final wma l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final pz8 o1;
    public final hf9 o2;
    public final FrameLayout p1;
    public final ou4 p2;
    public final vva q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public mza s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final ena u2;
    public final dg9 v1;
    public ArrayList v2;
    public final tma w1;
    public TL_stories.StoryItem w2;
    public final tma x1;
    public uw5 x2;
    public final ac5 y1;
    public int y2;
    public final ac5 z1;
    public boolean z2;

    public tna(android.content.Context r34, defpackage.gw1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.yxb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tna.<init>(android.content.Context, gw1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, yxb):void");
    }

    public static tna B0(Context context, ab7 ab7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (ab7Var != null) {
            arrayList = io4.t(ab7Var);
        } else {
            arrayList = null;
        }
        return new tna(context, arrayList, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, yxb yxbVar) {
        int i2;
        int u0 = cyb.u0(i, yxbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        for (int i3 = 0; i3 < itemsCount; i3++) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
            int i4 = 6;
            if (i3 == 0) {
                i2 = 6;
            } else {
                i2 = 0;
            }
            if (i3 != itemsCount - 1) {
                i4 = 0;
            }
            ezb.R(childAt, cyb.V(u0, i2, i4), null, ezb.M(i), yxbVar);
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        boolean z = false;
        if (this.b2 != null || this.f2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
                ina inaVar = this.j2;
                if ((inaVar == null || !inaVar.q0()) && (this.X1 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.X1).H0(new i94((byte) 7, z));
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    public final int C0() {
        tma tmaVar = this.w1;
        if (tmaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = tmaVar.getChildAt(0);
            nf9 nf9Var = (nf9) tmaVar.I(childAt);
            if (nf9Var != null) {
                int paddingTop = tmaVar.getPaddingTop();
                if (nf9Var.c() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    public final String D0() {
        String str;
        String str2;
        String[] strArr = this.f2;
        gna gnaVar = this.N1;
        if (gnaVar != null) {
            str2 = strArr[gnaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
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
        yi2 yi2Var = this.V1;
        if (yi2Var != null && yi2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", bm.o0(this.S1)).build().toString();
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final dg9 E0() {
        if (!this.C2 && !this.D2) {
            return this.w1;
        }
        return this.x1;
    }

    @Override
    public void F() {
        super.F();
        xma xmaVar = this.j1;
        if (xmaVar != null) {
            xmaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        dg9 dg9Var = this.v1;
        dg9Var.setPivotX(width);
        dg9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        dg9Var.setScaleX(f3);
        dg9Var.setScaleY(f3);
        dg9Var.setAlpha(f);
        dg9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        ou4 ou4Var = this.p2;
        ou4Var.setPivotX(ou4Var.getWidth() / 2.0f);
        ou4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        ou4Var.setScaleX(f6);
        ou4Var.setScaleY(f6);
        ou4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-bm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.setAlpha(f);
        dg9Var.getLocationInWindow(iArr);
        float interpolation = f73.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof wna) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < dg9Var.getChildCount(); i2++) {
            View childAt2 = dg9Var.getChildAt(i2);
            if (childAt2 instanceof coa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((dg9Var.getTranslationY() + y) - view.getY()))));
            }
        }
        this.b.requestLayout();
        E0.invalidate();
    }

    public final void I0(boolean z) {
        Integer num;
        float f;
        View[] viewArr = this.J1;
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
        AnimatorSet[] animatorSetArr = this.K1;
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
        animatorSetArr[0].addListener(new cna(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        pna pnaVar;
        if (dialog instanceof kna) {
            H0(view);
        } else if (((view instanceof wna) && ((wna) view).G) || ((view instanceof g49) && ((g49) view).o0)) {
            N0(dialog.id, view);
        } else {
            dg9 dg9Var = this.v1;
            if (dg9Var.getVisibility() == 8 && (activity = this.X1) != null) {
                boolean y = si3.y(dialog.id);
                byte b = this.G1;
                if (y) {
                    TLRPC.Chat M0 = lj7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (bf2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = lj7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!bf2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = hi6.M0(2131745230, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M03;
                            if (b == 3) {
                                if (bf2.P(10, M0)) {
                                    deVar.U = hi6.M0(2131751043, null);
                                } else {
                                    deVar.U = hi6.M0(2131751044, null);
                                }
                            } else if (b == 2) {
                                if (this.e2) {
                                    deVar.U = hi6.M0(2131746229, null);
                                } else if (bf2.P(10, M0)) {
                                    deVar.U = hi6.M0(2131751051, null);
                                } else {
                                    deVar.U = hi6.M0(2131751052, null);
                                }
                            } else {
                                deVar.U = hi6.M0(2131752408, null);
                            }
                            ct8.z(null, 2131747473, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (si3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = hi6.M0(2131745230, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M04;
                    if (b == 3) {
                        deVar2.U = hi6.M0(2131743646, null);
                    } else if (b != 0) {
                        deVar2.U = hi6.M0(2131746818, null);
                    } else {
                        deVar2.U = hi6.M0(2131748825, null);
                    }
                    ct8.z(null, 2131747473, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                to6 to6Var = this.L1;
                if (to6Var.h(j) >= 0) {
                    to6Var.l(dialog.id);
                    this.M1.remove(dialog);
                    if (view instanceof g49) {
                        ((g49) view).y(false, true);
                    } else if (view instanceof wna) {
                        ((wna) view).b(false, true);
                    }
                    R0(1);
                } else {
                    TLRPC.User X1 = lj7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = lj7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((rlc.w(X1) && (((l = lj7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !lj7.s1(this.a).j4.e(-X1.id))) || (si3.y(dialog.id) && (bf2.c0(M05) || (bf2.p0(M05) && bf2.A(this.a, M05, 24))))) {
                        this.t2 = dialog;
                        this.z1.g1(0, this.g2 - dg9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        ana anaVar = new ana(this, dialog, atomicReference, view);
                        atomicReference.set(new fy8(this, atomicReference, anaVar, dialog, (byte) 26));
                        rv7 f = rv7.f(this.a);
                        int i = rv7.v5;
                        f.a(anaVar, i);
                        ArrayList l2 = lj7.s1(this.a).j4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            anaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        lj7.s1(i2).j4.o(-dialog.id);
                        bm.g3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    to6Var.k(dialog.id, dialog);
                    if (view instanceof g49) {
                        ((g49) view).y(true, true);
                    } else if (view instanceof wna) {
                        ((wna) view).b(true, true);
                    }
                    R0(2);
                    long j2 = dlc.h(this.a).n;
                    if (this.C2) {
                        lna lnaVar = this.B1;
                        to6 to6Var2 = lnaVar.e;
                        ArrayList arrayList = lnaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) to6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            lnaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        lnaVar.f();
                        this.r2 = false;
                        ou4 ou4Var = this.p2;
                        ou4Var.r.setText("");
                        y0(false);
                        bm.w1(ou4Var.r);
                    }
                }
                qna qnaVar = this.D1;
                if (qnaVar != null && (pnaVar = qnaVar.I) != null) {
                    pnaVar.m(0, pnaVar.b());
                }
            }
        }
    }

    public final void K0(final boolean z) {
        int i;
        ?? r9;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            to6 to6Var = this.L1;
            int m = to6Var.m();
            wma wmaVar = this.i1;
            xma xmaVar = this.j1;
            boolean z2 = true;
            if (i4 < m) {
                long j = to6Var.j(i4);
                if (dk.h(getContext(), this.a, j, (wmaVar.getTag() == null || xmaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = xmaVar.getText();
                ex3 ex3Var = xmaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = py6.d0(this.a).Y(charSequenceArr, true, true);
                yi2 yi2Var = this.V1;
                if (yi2Var != null && yi2Var.a.q) {
                    i = this.S1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i2 = 0;
                    while (i3 < to6Var.m()) {
                        long j2 = to6Var.j(i3);
                        long M1 = lj7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = si3.j(lj7.s1(this.a).P2(j2));
                        }
                        if (wmaVar.getTag() != null && ex3Var.length() > 0 && M1 > 0) {
                            i2++;
                        }
                        int i5 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                        if (i5 > 0) {
                            i2++;
                        }
                        if (i5 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                            arrayList.add(Long.valueOf(j2));
                        }
                        i3++;
                    }
                } else {
                    gna gnaVar = this.N1;
                    if (gnaVar != null) {
                        r9 = gnaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.w2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < to6Var.m()) {
                            long j3 = to6Var.j(i6);
                            long M12 = lj7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = si3.j(lj7.s1(this.a).P2(j3));
                            }
                            int i8 = i3;
                            if (this.w2 != null && wmaVar.getTag() != null && ex3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
                                i7++;
                            }
                            int i9 = (M12 > 0L ? 1 : (M12 == 0L ? 0 : -1));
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
                        if (this.F1[r9] != null) {
                            for (int i11 = 0; i11 < to6Var.m(); i11++) {
                                long j4 = to6Var.j(i11);
                                long M13 = lj7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = si3.j(lj7.s1(this.a).P2(j4));
                                }
                                if (wmaVar.getTag() != null && ex3Var.length() > 0 && M13 > 0) {
                                    i10++;
                                }
                                int i12 = (M13 > 0L ? 1 : (M13 == 0L ? 0 : -1));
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
                dk.Z(this.a, arrayList, i2, new xmc() {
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
                        ab7 ab7Var;
                        xma xmaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        ab7 ab7Var2;
                        oga b;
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
                        ab7 ab7Var3;
                        ab7 ab7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        tna tnaVar = tna.this;
                        String[] strArr2 = tnaVar.F1;
                        wma wmaVar2 = tnaVar.i1;
                        xma xmaVar3 = tnaVar.j1;
                        HashMap hashMap3 = tnaVar.M1;
                        Long l6 = 0L;
                        to6 to6Var2 = tnaVar.L1;
                        ArrayList arrayList4 = tnaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < to6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = to6Var2.j(i18);
                                    boolean B2 = lj7.s1(tnaVar.a).B2(j8);
                                    wma wmaVar3 = wmaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.f(j8));
                                    if (tL_forumTopic3 != null && B2) {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = si3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        ab7Var3 = new ab7(tnaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        ab7Var3 = null;
                                    }
                                    if (ab7Var3 != null) {
                                        ab7Var3.p = true;
                                    }
                                    if (wmaVar3.getTag() != null && xmaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        ab7Var4 = ab7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        oga b2 = oga.b(charSequence3, j8, ab7Var4, ab7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.S = longValue5;
                                        b2.T = j7;
                                        qga.B(tnaVar.a).q0(b2);
                                    } else {
                                        ab7Var4 = ab7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    qga B = qga.B(tnaVar.a);
                                    ab7 ab7Var5 = ab7Var4;
                                    ArrayList arrayList8 = tnaVar.E1;
                                    boolean z11 = !tnaVar.z2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, ab7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (to6Var2.m() == 1) {
                                        dk.q0(p0, r11, tnaVar.W1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    wmaVar2 = wmaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) to6Var2.f(longValue6);
                                to6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!to6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (to6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                tnaVar.G0(to6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            gna gnaVar2 = tnaVar.N1;
                            if (gnaVar2 != null) {
                                r12 = gnaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (tnaVar.w2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < to6Var2.m()) {
                                    long j9 = to6Var2.j(i20);
                                    boolean B22 = lj7.s1(tnaVar.a).B2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.f(j9));
                                    if (tL_forumTopic4 != null && B22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = si3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !B22) {
                                        i16 = i20;
                                        l3 = l2;
                                        ab7Var2 = new ab7(tnaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        ab7Var2 = null;
                                    }
                                    if (tnaVar.w2 == null) {
                                        if (wmaVar2.getTag() != null && xmaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = oga.b(charSequence2, j9, ab7Var2, ab7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = oga.b(strArr[r12], j9, ab7Var2, ab7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (wmaVar2.getTag() != null && xmaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            ab7 ab7Var6 = ab7Var2;
                                            ab7Var2 = ab7Var6;
                                            qga.B(tnaVar.a).q0(oga.b(charSequenceArr3[0].toString(), j9, null, ab7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = oga.b(null, j9, ab7Var2, ab7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = tnaVar.w2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.S = longValue3;
                                    b.T = j6;
                                    qga.B(tnaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < to6Var2.m()) {
                                    long j10 = to6Var2.j(i21);
                                    boolean B23 = lj7.s1(tnaVar.a).B2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.f(j10));
                                    if (tL_forumTopic5 != null && B23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = si3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !B23) {
                                        z4 = z16;
                                        c = 0;
                                        ab7Var = new ab7(tnaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        ab7Var = null;
                                    }
                                    if (wmaVar2.getTag() != null && xmaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        oga b3 = oga.b(charSequence, j10, ab7Var, ab7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            xmaVar2 = xmaVar3;
                                            longValue2 = 0;
                                        } else {
                                            xmaVar2 = xmaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.S = longValue2;
                                        b3.T = j5;
                                        qga.B(tnaVar.a).q0(b3);
                                    } else {
                                        xmaVar2 = xmaVar3;
                                    }
                                    ab7 ab7Var7 = ab7Var;
                                    oga b4 = oga.b(strArr2[r12], j10, ab7Var7, ab7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.S = longValue;
                                    b4.T = j5;
                                    qga.B(tnaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    xmaVar3 = xmaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                tnaVar.G0(to6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            tnaVar.G0(to6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.n(i14)), !z3);
                        }
                        ina inaVar = tnaVar.j2;
                        if (inaVar != null) {
                            inaVar.S();
                        }
                        tnaVar.dismiss();
                    }
                });
                return;
            }
        }
    }

    @Override
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void M0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        wma wmaVar = this.i1;
        if (wmaVar.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        wmaVar.setTag(num);
        xma xmaVar = this.j1;
        if (xmaVar.getEditText().isFocused()) {
            bm.w1(xmaVar.getEditText());
        }
        xmaVar.m(true);
        FrameLayout frameLayout = this.T1;
        wma wmaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            wmaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            wmaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = rrc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = rrc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f6 = 0.0f;
        float f7 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(wmaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(wmaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(wmaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(wmaVar2, property, f3));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            View view = this.J1[1];
            if (!z) {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(view, property, f7));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property4 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                if (this.U1 != null) {
                    f4 = 5.0f;
                } else {
                    f4 = 16.0f;
                }
                f6 = bm.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new cna(this, z, (byte) 1));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        String str;
        e41 K;
        int i = -this.y2;
        this.y2 = i;
        bm.D3(i, view, null);
        gy0.APP_ERROR.a();
        if (j >= 0) {
            str = rlc.r(lj7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean N3 = lj7.s1(this.a).N3();
        yxb yxbVar = this.H0;
        FrameLayout frameLayout = this.r1;
        if (N3) {
            K = new m41(frameLayout, yxbVar).Q(2131624214, 36, bm.V2(hi6.a0(null, null, 2131743318, str)));
        } else {
            K = new m41(frameLayout, yxbVar).K(2131624214, bm.V2(hi6.a0(null, null, 2131743318, str)), hi6.M0(2131743317, null), new oma(this, (byte) 1));
        }
        K.j();
    }

    public final void O0() {
        kb kbVar;
        wma wmaVar = this.i1;
        if (wmaVar == null) {
            return;
        }
        xma xmaVar = this.j1;
        if (xmaVar != null && xmaVar.o()) {
            xmaVar.getEmojiPaddingShown();
        } else {
            ena enaVar = this.u2;
            if (enaVar != null && (kbVar = enaVar.I) != null && !kbVar.f) {
                Typeface typeface = bm.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + bm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        wmaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        tma tmaVar;
        int i;
        int i2;
        if (!this.i2) {
            boolean z = this.C2;
            tma tmaVar2 = this.w1;
            tma tmaVar3 = this.x1;
            if (z) {
                tmaVar = tmaVar3;
            } else {
                tmaVar = tmaVar2;
            }
            if (tmaVar.getChildCount() > 0) {
                View childAt = tmaVar.getChildAt(0);
                for (int i3 = 0; i3 < tmaVar.getChildCount(); i3++) {
                    if (tmaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = tmaVar.getChildAt(i3);
                    }
                }
                nf9 nf9Var = (nf9) tmaVar.I(childAt);
                int top = childAt.getTop() - bm.M(8.0f);
                if (top > 0 && nf9Var != null && nf9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && nf9Var != null && nf9Var.b() == 0) {
                    this.B2 = childAt.getTop();
                    I0(false);
                } else {
                    this.B2 = Integer.MAX_VALUE;
                    I0(true);
                    top = i;
                }
                dg9 dg9Var = this.v1;
                if (dg9Var.getVisibility() == 0) {
                    if (dg9Var.getChildCount() > 0) {
                        View childAt2 = dg9Var.getChildAt(0);
                        for (int i4 = 0; i4 < dg9Var.getChildCount(); i4++) {
                            if (dg9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = dg9Var.getChildAt(i4);
                            }
                        }
                        nf9 nf9Var2 = (nf9) dg9Var.I(childAt2);
                        int top2 = childAt2.getTop() - bm.M(8.0f);
                        if (top2 > 0 && nf9Var2 != null && nf9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && nf9Var2 != null && nf9Var2.b() == 0) {
                            this.B2 = childAt2.getTop();
                            I0(false);
                        } else {
                            this.B2 = Integer.MAX_VALUE;
                            I0(true);
                            top2 = i2;
                        }
                        top = bm.X1(dg9Var.getAlpha(), top, top2);
                    } else {
                        return;
                    }
                }
                int i5 = this.g2;
                if (i5 != top) {
                    this.h2 = i5;
                    float f = top;
                    int i6 = (int) (this.k2 + f);
                    this.g2 = i6;
                    tmaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.k2 + f);
                    this.g2 = i7;
                    tmaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.k2);
                    this.g2 = i8;
                    dg9Var.setTopGlowOffset(i8);
                    this.h1.setTranslationY(this.g2 + this.k2);
                    this.H1.setTranslationY(this.g2 + this.k2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void Q0() {
        vva vvaVar = this.q1;
        if (vvaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            vvaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        int size;
        boolean z;
        boolean z2;
        to6 to6Var = this.L1;
        if (to6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        if (arrayList == null) {
            size = 1;
        } else {
            size = arrayList.size();
        }
        Object tag = this.i1.getTag();
        xma xmaVar = this.j1;
        if (tag != null && xmaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < to6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) to6Var.n(i2)).id;
            long M1 = lj7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = si3.j(lj7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, to6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        yk3 yk3Var = this.k1;
        yk3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        yk3Var.i(size, j, z2);
        M0(true);
        xmaVar.setPadding(0, 0, Math.max(bm.M(84.0f), yk3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.r;
        if (i == i3) {
            lna lnaVar = this.B1;
            if (lnaVar != null) {
                lnaVar.E();
            }
            rv7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        xma xmaVar = this.j1;
        if (xmaVar != null) {
            bm.w1(xmaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        rv7.f(this.a).n(this, rv7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            i55 i55Var = this.G2;
            if (i55Var != null) {
                i55Var.a(cyb.u0(cyb.X5, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                if (bm.B(cyb.u0(cyb.b5, this.H0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.O2) {
                    this.O2 = z;
                    bm.m3(my0Var, z);
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        xma xmaVar = this.j1;
        if (xmaVar != null && xmaVar.e) {
            xmaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0(boolean z) {
        ou4 ou4Var = this.p2;
        n7 n7Var = ou4Var.r;
        n7 n7Var2 = ou4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        tma tmaVar = this.w1;
        tma tmaVar2 = this.x1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.D2)) {
            if (this.t2 == null) {
                bm.W3(tmaVar, true, 0.98f, true, true);
                bm.U3(tmaVar2, false);
            }
            z2 = false;
        } else {
            this.r2 = true;
            if (this.t2 == null) {
                bm.W3(tmaVar, false, 0.98f, true, true);
                bm.U3(tmaVar2, true);
            }
        }
        if (this.C2 == z2 && !z) {
            return;
        }
        this.C2 = z2;
        qna qnaVar = this.D1;
        qnaVar.f();
        this.B1.f();
        boolean z3 = this.C2;
        int i = this.B2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((nb6) tmaVar2.getLayoutManager()).g1(0, -tmaVar2.getPaddingTop());
            } else {
                ((nb6) tmaVar2.getLayoutManager()).g1(0, this.B2 - tmaVar2.getPaddingTop());
            }
            qnaVar.E(n7Var2.getText().toString());
            return;
        }
        ac5 ac5Var = this.y1;
        if (i == Integer.MAX_VALUE) {
            ac5Var.g1(0, 0);
        } else {
            ac5Var.g1(0, 0);
        }
    }

    public final void z0() {
        float f;
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            wna wnaVar = null;
            this.t2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof wna) && ((wna) childAt).getCurrentDialog() == dialog.id) {
                    wnaVar = childAt;
                }
            }
            if (wnaVar == null) {
                return;
            }
            mza mzaVar = this.s2;
            if (mzaVar != null) {
                mzaVar.d();
            }
            E0().setVisibility(0);
            ou4 ou4Var = this.p2;
            ou4Var.setVisibility(0);
            n7 n7Var = ou4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.H3(n7Var);
            }
            int[] iArr = new int[2];
            mza mzaVar2 = new mza(new uo4(1000.0f));
            nza nzaVar = new nza(0.0f);
            gw1 gw1Var = this.W1;
            if (gw1Var != null && gw1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            nzaVar.b(f);
            nzaVar.a(1.0f);
            mzaVar2.m = nzaVar;
            this.s2 = mzaVar2;
            mzaVar2.b(new lma(this, wnaVar, iArr, (byte) 0));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public tna(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public tna(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, yxb yxbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, yxbVar);
    }
}
