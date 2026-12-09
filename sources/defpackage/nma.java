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
public class nma extends vy0 implements zu7 {
    public static final int P2 = 0;
    public final dh4 A1;
    public o8 A2;
    public final fma B1;
    public int B2;
    public final lma C1;
    public boolean C2;
    public final kma D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final et3 F2;
    public final byte G1;
    public final s45 G2;
    public final kbb H1;
    public final sm0 H2;
    public final Drawable I1;
    public final sm0 I2;
    public final View[] J1;
    public final sm0 J2;
    public final AnimatorSet[] K1;
    public final us0 K2;
    public final wn6 L1;
    public final qm0 L2;
    public final HashMap M1;
    public final zm0 M2;
    public final ama N1;
    public final qm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final mi2 V1;
    public final kw1 W1;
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
    public final qla i1;
    public boolean i2;
    public final rla j1;
    public cma j2;
    public final lk3 k1;
    public float k2;
    public final qla l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final uy8 o1;
    public final le9 o2;
    public final FrameLayout p1;
    public final bu4 p2;
    public final qua q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public fya s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final yla u2;
    public final hf9 v1;
    public ArrayList v2;
    public final nla w1;
    public TL_stories.StoryItem w2;
    public final nla x1;
    public yv5 x2;
    public final gb5 y1;
    public int y2;
    public final gb5 z1;
    public boolean z2;

    public nma(android.content.Context r35, defpackage.kw1 r36, java.util.ArrayList r37, java.lang.String r38, java.lang.String r39, boolean r40, java.lang.String r41, java.lang.String r42, boolean r43, boolean r44, boolean r45, java.lang.Integer r46, defpackage.iwb r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nma.<init>(android.content.Context, kw1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, iwb):void");
    }

    public static nma B0(Context context, pa7 pa7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (pa7Var != null) {
            arrayList = bh4.t(pa7Var);
        } else {
            arrayList = null;
        }
        return new nma(context, arrayList, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, iwb iwbVar) {
        int i2;
        int w0 = nwb.w0(i, iwbVar);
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
            lxb.R(childAt, nwb.Y(w0, i2, i4), null, lxb.M(i), iwbVar);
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
                cma cmaVar = this.j2;
                if ((cmaVar == null || !cmaVar.F()) && (this.X1 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.X1).H0(new t84((byte) 7, z));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final int C0() {
        nla nlaVar = this.w1;
        if (nlaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = nlaVar.getChildAt(0);
            re9 re9Var = (re9) nlaVar.H(childAt);
            if (re9Var != null) {
                int paddingTop = nlaVar.getPaddingTop();
                if (re9Var.c() == 0 && childAt.getTop() >= 0) {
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
        ama amaVar = this.N1;
        if (amaVar != null) {
            str2 = strArr[amaVar.e ? 1 : 0];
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
        mi2 mi2Var = this.V1;
        if (mi2Var != null && mi2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", bm.o0(this.S1)).build().toString();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final hf9 E0() {
        if (!this.C2 && !this.D2) {
            return this.w1;
        }
        return this.x1;
    }

    @Override
    public void F() {
        super.F();
        rla rlaVar = this.j1;
        if (rlaVar != null) {
            rlaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        hf9 hf9Var = this.v1;
        hf9Var.setPivotX(width);
        hf9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        hf9Var.setScaleX(f3);
        hf9Var.setScaleY(f3);
        hf9Var.setAlpha(f);
        hf9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        bu4 bu4Var = this.p2;
        bu4Var.setPivotX(bu4Var.getWidth() / 2.0f);
        bu4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        bu4Var.setScaleX(f6);
        bu4Var.setScaleY(f6);
        bu4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-bm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.setAlpha(f);
        hf9Var.getLocationInWindow(iArr);
        float interpolation = t63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof qma) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < hf9Var.getChildCount(); i2++) {
            View childAt2 = hf9Var.getChildAt(i2);
            if (childAt2 instanceof wma) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((hf9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new wla(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        jma jmaVar;
        if (dialog instanceof ema) {
            H0(view);
        } else if (((view instanceof qma) && ((qma) view).G) || ((view instanceof m39) && ((m39) view).o0)) {
            N0(dialog.id, view);
        } else {
            hf9 hf9Var = this.v1;
            if (hf9Var.getVisibility() == 8 && (activity = this.X1) != null) {
                boolean y = gi3.y(dialog.id);
                byte b = this.G1;
                if (y) {
                    TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (we2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = xi7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!we2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = kh6.M0(2131745260, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M03;
                            if (b == 3) {
                                if (we2.P(10, M0)) {
                                    deVar.U = kh6.M0(2131751042, null);
                                } else {
                                    deVar.U = kh6.M0(2131751043, null);
                                }
                            } else if (b == 2) {
                                if (this.e2) {
                                    deVar.U = kh6.M0(2131746253, null);
                                } else if (we2.P(10, M0)) {
                                    deVar.U = kh6.M0(2131751050, null);
                                } else {
                                    deVar.U = kh6.M0(2131751051, null);
                                }
                            } else {
                                deVar.U = kh6.M0(2131752407, null);
                            }
                            js8.y(null, 2131747497, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (gi3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = kh6.M0(2131745260, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M04;
                    if (b == 3) {
                        deVar2.U = kh6.M0(2131743676, null);
                    } else if (b != 0) {
                        deVar2.U = kh6.M0(2131746842, null);
                    } else {
                        deVar2.U = kh6.M0(2131748842, null);
                    }
                    js8.y(null, 2131747497, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                wn6 wn6Var = this.L1;
                if (wn6Var.h(j) >= 0) {
                    wn6Var.l(dialog.id);
                    this.M1.remove(dialog);
                    if (view instanceof m39) {
                        ((m39) view).w(false, true);
                    } else if (view instanceof qma) {
                        ((qma) view).b(false, true);
                    }
                    R0(1);
                } else {
                    TLRPC.User X1 = xi7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = xi7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((bkc.w(X1) && (((l = xi7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !xi7.s1(this.a).j4.e(-X1.id))) || (gi3.y(dialog.id) && (we2.c0(M05) || (we2.p0(M05) && we2.A(this.a, M05, 24))))) {
                        this.t2 = dialog;
                        this.z1.g1(0, this.g2 - hf9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        ula ulaVar = new ula(this, dialog, atomicReference, view);
                        atomicReference.set(new nx8(this, atomicReference, ulaVar, dialog, (byte) 25));
                        dv7 f = dv7.f(this.a);
                        int i = dv7.v5;
                        f.a(ulaVar, i);
                        ArrayList l2 = xi7.s1(this.a).j4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            ulaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        xi7.s1(i2).j4.o(-dialog.id);
                        bm.g3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    wn6Var.k(dialog.id, dialog);
                    if (view instanceof m39) {
                        ((m39) view).w(true, true);
                    } else if (view instanceof qma) {
                        ((qma) view).b(true, true);
                    }
                    R0(2);
                    long j2 = njc.h(this.a).n;
                    if (this.C2) {
                        fma fmaVar = this.B1;
                        wn6 wn6Var2 = fmaVar.e;
                        ArrayList arrayList = fmaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) wn6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            fmaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        fmaVar.f();
                        this.r2 = false;
                        bu4 bu4Var = this.p2;
                        bu4Var.r.setText("");
                        y0(false);
                        bm.w1(bu4Var.r);
                    }
                }
                kma kmaVar = this.D1;
                if (kmaVar != null && (jmaVar = kmaVar.I) != null) {
                    jmaVar.m(0, jmaVar.b());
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
            wn6 wn6Var = this.L1;
            int m = wn6Var.m();
            qla qlaVar = this.i1;
            rla rlaVar = this.j1;
            boolean z2 = true;
            if (i4 < m) {
                long j = wn6Var.j(i4);
                if (dk.h(getContext(), this.a, j, (qlaVar.getTag() == null || rlaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = rlaVar.getText();
                rw3 rw3Var = rlaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = dy6.d0(this.a).Y(charSequenceArr, true, true);
                mi2 mi2Var = this.V1;
                if (mi2Var != null && mi2Var.a.q) {
                    i = this.S1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i2 = 0;
                    while (i3 < wn6Var.m()) {
                        long j2 = wn6Var.j(i3);
                        long M1 = xi7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = gi3.j(xi7.s1(this.a).P2(j2));
                        }
                        if (qlaVar.getTag() != null && rw3Var.length() > 0 && M1 > 0) {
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
                    ama amaVar = this.N1;
                    if (amaVar != null) {
                        r9 = amaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.w2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < wn6Var.m()) {
                            long j3 = wn6Var.j(i6);
                            long M12 = xi7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = gi3.j(xi7.s1(this.a).P2(j3));
                            }
                            int i8 = i3;
                            if (this.w2 != null && qlaVar.getTag() != null && rw3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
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
                            for (int i11 = 0; i11 < wn6Var.m(); i11++) {
                                long j4 = wn6Var.j(i11);
                                long M13 = xi7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = gi3.j(xi7.s1(this.a).P2(j4));
                                }
                                if (qlaVar.getTag() != null && rw3Var.length() > 0 && M13 > 0) {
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
                dk.Z(this.a, arrayList, i2, new glc() {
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
                        pa7 pa7Var;
                        rla rlaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        pa7 pa7Var2;
                        ofa b;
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
                        pa7 pa7Var3;
                        pa7 pa7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        nma nmaVar = nma.this;
                        String[] strArr2 = nmaVar.F1;
                        qla qlaVar2 = nmaVar.i1;
                        rla rlaVar3 = nmaVar.j1;
                        HashMap hashMap3 = nmaVar.M1;
                        Long l6 = 0L;
                        wn6 wn6Var2 = nmaVar.L1;
                        ArrayList arrayList4 = nmaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < wn6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = wn6Var2.j(i18);
                                    boolean B2 = xi7.s1(nmaVar.a).B2(j8);
                                    qla qlaVar3 = qlaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.f(j8));
                                    if (tL_forumTopic3 != null && B2) {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = gi3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        pa7Var3 = new pa7(nmaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        pa7Var3 = null;
                                    }
                                    if (pa7Var3 != null) {
                                        pa7Var3.p = true;
                                    }
                                    if (qlaVar3.getTag() != null && rlaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        pa7Var4 = pa7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        ofa b2 = ofa.b(charSequence3, j8, pa7Var4, pa7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.Q = longValue5;
                                        b2.R = j7;
                                        qfa.B(nmaVar.a).q0(b2);
                                    } else {
                                        pa7Var4 = pa7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    qfa B = qfa.B(nmaVar.a);
                                    pa7 pa7Var5 = pa7Var4;
                                    ArrayList arrayList8 = nmaVar.E1;
                                    boolean z11 = !nmaVar.z2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, pa7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (wn6Var2.m() == 1) {
                                        dk.q0(p0, r11, nmaVar.W1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    qlaVar2 = qlaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) wn6Var2.f(longValue6);
                                wn6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!wn6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (wn6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                nmaVar.G0(wn6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            ama amaVar2 = nmaVar.N1;
                            if (amaVar2 != null) {
                                r12 = amaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (nmaVar.w2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < wn6Var2.m()) {
                                    long j9 = wn6Var2.j(i20);
                                    boolean B22 = xi7.s1(nmaVar.a).B2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.f(j9));
                                    if (tL_forumTopic4 != null && B22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = gi3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !B22) {
                                        i16 = i20;
                                        l3 = l2;
                                        pa7Var2 = new pa7(nmaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        pa7Var2 = null;
                                    }
                                    if (nmaVar.w2 == null) {
                                        if (qlaVar2.getTag() != null && rlaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = ofa.b(charSequence2, j9, pa7Var2, pa7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = ofa.b(strArr[r12], j9, pa7Var2, pa7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (qlaVar2.getTag() != null && rlaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            pa7 pa7Var6 = pa7Var2;
                                            pa7Var2 = pa7Var6;
                                            qfa.B(nmaVar.a).q0(ofa.b(charSequenceArr3[0].toString(), j9, null, pa7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = ofa.b(null, j9, pa7Var2, pa7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = nmaVar.w2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.Q = longValue3;
                                    b.R = j6;
                                    qfa.B(nmaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < wn6Var2.m()) {
                                    long j10 = wn6Var2.j(i21);
                                    boolean B23 = xi7.s1(nmaVar.a).B2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.f(j10));
                                    if (tL_forumTopic5 != null && B23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = gi3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !B23) {
                                        z4 = z16;
                                        c = 0;
                                        pa7Var = new pa7(nmaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        pa7Var = null;
                                    }
                                    if (qlaVar2.getTag() != null && rlaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        ofa b3 = ofa.b(charSequence, j10, pa7Var, pa7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            rlaVar2 = rlaVar3;
                                            longValue2 = 0;
                                        } else {
                                            rlaVar2 = rlaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.Q = longValue2;
                                        b3.R = j5;
                                        qfa.B(nmaVar.a).q0(b3);
                                    } else {
                                        rlaVar2 = rlaVar3;
                                    }
                                    pa7 pa7Var7 = pa7Var;
                                    ofa b4 = ofa.b(strArr2[r12], j10, pa7Var7, pa7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.Q = longValue;
                                    b4.R = j5;
                                    qfa.B(nmaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    rlaVar3 = rlaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                nmaVar.G0(wn6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            nmaVar.G0(wn6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.n(i14)), !z3);
                        }
                        cma cmaVar = nmaVar.j2;
                        if (cmaVar != null) {
                            cmaVar.s();
                        }
                        nmaVar.dismiss();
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
        qla qlaVar = this.i1;
        if (qlaVar.getTag() != null) {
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
        qlaVar.setTag(num);
        rla rlaVar = this.j1;
        if (rlaVar.getEditText().isFocused()) {
            bm.w1(rlaVar.getEditText());
        }
        rlaVar.m(true);
        FrameLayout frameLayout = this.T1;
        qla qlaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            qlaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            qlaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = aqc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = aqc.a;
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
        arrayList.add(ObjectAnimator.ofFloat(qlaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(qlaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(qlaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(qlaVar2, property, f3));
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
        this.u1.addListener(new wla(this, z, (byte) 1));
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
            str = bkc.r(xi7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean N3 = xi7.s1(this.a).N3();
        iwb iwbVar = this.H0;
        FrameLayout frameLayout = this.r1;
        if (N3) {
            K = new m41(frameLayout, iwbVar).Q(2131624214, 36, bm.V2(kh6.a0(null, null, 2131743348, str)));
        } else {
            K = new m41(frameLayout, iwbVar).K(2131624214, bm.V2(kh6.a0(null, null, 2131743348, str)), kh6.M0(2131743347, null), new ila(this, (byte) 1));
        }
        K.j();
    }

    public final void O0() {
        kb kbVar;
        qla qlaVar = this.i1;
        if (qlaVar == null) {
            return;
        }
        rla rlaVar = this.j1;
        if (rlaVar != null && rlaVar.o()) {
            rlaVar.getEmojiPaddingShown();
        } else {
            yla ylaVar = this.u2;
            if (ylaVar != null && (kbVar = ylaVar.I) != null && !kbVar.f) {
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
        qlaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        nla nlaVar;
        int i;
        int i2;
        if (!this.i2) {
            boolean z = this.C2;
            nla nlaVar2 = this.w1;
            nla nlaVar3 = this.x1;
            if (z) {
                nlaVar = nlaVar3;
            } else {
                nlaVar = nlaVar2;
            }
            if (nlaVar.getChildCount() > 0) {
                View childAt = nlaVar.getChildAt(0);
                for (int i3 = 0; i3 < nlaVar.getChildCount(); i3++) {
                    if (nlaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = nlaVar.getChildAt(i3);
                    }
                }
                re9 re9Var = (re9) nlaVar.H(childAt);
                int top = childAt.getTop() - bm.M(8.0f);
                if (top > 0 && re9Var != null && re9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && re9Var != null && re9Var.b() == 0) {
                    this.B2 = childAt.getTop();
                    I0(false);
                } else {
                    this.B2 = Integer.MAX_VALUE;
                    I0(true);
                    top = i;
                }
                hf9 hf9Var = this.v1;
                if (hf9Var.getVisibility() == 0) {
                    if (hf9Var.getChildCount() > 0) {
                        View childAt2 = hf9Var.getChildAt(0);
                        for (int i4 = 0; i4 < hf9Var.getChildCount(); i4++) {
                            if (hf9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = hf9Var.getChildAt(i4);
                            }
                        }
                        re9 re9Var2 = (re9) hf9Var.H(childAt2);
                        int top2 = childAt2.getTop() - bm.M(8.0f);
                        if (top2 > 0 && re9Var2 != null && re9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && re9Var2 != null && re9Var2.b() == 0) {
                            this.B2 = childAt2.getTop();
                            I0(false);
                        } else {
                            this.B2 = Integer.MAX_VALUE;
                            I0(true);
                            top2 = i2;
                        }
                        top = bm.X1(hf9Var.getAlpha(), top, top2);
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
                    nlaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.k2 + f);
                    this.g2 = i7;
                    nlaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.k2);
                    this.g2 = i8;
                    hf9Var.setTopGlowOffset(i8);
                    this.h1.setTranslationY(this.g2 + this.k2);
                    this.H1.setTranslationY(this.g2 + this.k2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void Q0() {
        qua quaVar = this.q1;
        if (quaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            quaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        int size;
        boolean z;
        boolean z2;
        wn6 wn6Var = this.L1;
        if (wn6Var.m() == 0) {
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
        rla rlaVar = this.j1;
        if (tag != null && rlaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < wn6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) wn6Var.n(i2)).id;
            long M1 = xi7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = gi3.j(xi7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, wn6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        lk3 lk3Var = this.k1;
        lk3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        lk3Var.i(size, j, z2);
        M0(true);
        rlaVar.setPadding(0, 0, Math.max(bm.M(84.0f), lk3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.r;
        if (i == i3) {
            fma fmaVar = this.B1;
            if (fmaVar != null) {
                fmaVar.E();
            }
            dv7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        rla rlaVar = this.j1;
        if (rlaVar != null) {
            bm.w1(rlaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        dv7.f(this.a).n(this, dv7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            s45 s45Var = this.G2;
            if (s45Var != null) {
                s45Var.a(nwb.w0(nwb.d6, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                if (bm.B(nwb.w0(nwb.h5, this.H0)) > 0.721f) {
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
            mf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        rla rlaVar = this.j1;
        if (rlaVar != null && rlaVar.e) {
            rlaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0(boolean z) {
        bu4 bu4Var = this.p2;
        n7 n7Var = bu4Var.r;
        n7 n7Var2 = bu4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        nla nlaVar = this.w1;
        nla nlaVar2 = this.x1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.D2)) {
            if (this.t2 == null) {
                bm.W3(nlaVar, true, 0.98f, true, true);
                bm.U3(nlaVar2, false);
            }
            z2 = false;
        } else {
            this.r2 = true;
            if (this.t2 == null) {
                bm.W3(nlaVar, false, 0.98f, true, true);
                bm.U3(nlaVar2, true);
            }
        }
        if (this.C2 == z2 && !z) {
            return;
        }
        this.C2 = z2;
        kma kmaVar = this.D1;
        kmaVar.f();
        this.B1.f();
        boolean z3 = this.C2;
        int i = this.B2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((ra6) nlaVar2.getLayoutManager()).g1(0, -nlaVar2.getPaddingTop());
            } else {
                ((ra6) nlaVar2.getLayoutManager()).g1(0, this.B2 - nlaVar2.getPaddingTop());
            }
            kmaVar.E(n7Var2.getText().toString());
            return;
        }
        gb5 gb5Var = this.y1;
        if (i == Integer.MAX_VALUE) {
            gb5Var.g1(0, 0);
        } else {
            gb5Var.g1(0, 0);
        }
    }

    public final void z0() {
        float f;
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            qma qmaVar = null;
            this.t2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof qma) && ((qma) childAt).getCurrentDialog() == dialog.id) {
                    qmaVar = childAt;
                }
            }
            if (qmaVar == null) {
                return;
            }
            fya fyaVar = this.s2;
            if (fyaVar != null) {
                fyaVar.d();
            }
            E0().setVisibility(0);
            bu4 bu4Var = this.p2;
            bu4Var.setVisibility(0);
            n7 n7Var = bu4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.H3(n7Var);
            }
            int[] iArr = new int[2];
            fya fyaVar2 = new fya(new fo4(1000.0f));
            gya gyaVar = new gya(0.0f);
            kw1 kw1Var = this.W1;
            if (kw1Var != null && kw1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            gyaVar.b(f);
            gyaVar.a(1.0f);
            fyaVar2.m = gyaVar;
            this.s2 = fyaVar2;
            fyaVar2.b(new fla(this, qmaVar, iArr, (byte) 0));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public nma(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public nma(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, iwb iwbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, iwbVar);
    }
}
