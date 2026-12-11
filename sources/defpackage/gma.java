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
public class gma extends vy0 implements nu7 {
    public static final int P2 = 0;
    public final ch4 A1;
    public o8 A2;
    public final yla B1;
    public int B2;
    public final ema C1;
    public boolean C2;
    public final dma D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final ct3 F2;
    public final byte G1;
    public final s45 G2;
    public final gbb H1;
    public final tm0 H2;
    public final Drawable I1;
    public final tm0 I2;
    public final View[] J1;
    public final tm0 J2;
    public final AnimatorSet[] K1;
    public final ic0 K2;
    public final vn6 L1;
    public final rm0 L2;
    public final HashMap M1;
    public final an0 M2;
    public final tla N1;
    public final rm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final mi2 V1;
    public final hw1 W1;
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
    public final jla i1;
    public boolean i2;
    public final kla j1;
    public vla j2;
    public final kk3 k1;
    public float k2;
    public final jla l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final ly8 o1;
    public final ce9 o2;
    public final FrameLayout p1;
    public final zt4 p2;
    public final kua q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public zxa s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final rla u2;
    public final ye9 v1;
    public ArrayList v2;
    public final gla w1;
    public TL_stories.StoryItem w2;
    public final gla x1;
    public xv5 x2;
    public final gb5 y1;
    public int y2;
    public final gb5 z1;
    public boolean z2;

    public gma(android.content.Context r34, defpackage.hw1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.ewb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gma.<init>(android.content.Context, hw1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, ewb):void");
    }

    public static gma B0(Context context, ca7 ca7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (ca7Var != null) {
            arrayList = ah4.t(ca7Var);
        } else {
            arrayList = null;
        }
        return new gma(context, arrayList, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, ewb ewbVar) {
        int i2;
        int w0 = jwb.w0(i, ewbVar);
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
            hxb.R(childAt, jwb.Y(w0, i2, i4), null, hxb.M(i), ewbVar);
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
                vla vlaVar = this.j2;
                if ((vlaVar == null || !vlaVar.C()) && (this.X1 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.X1).H0(new s84((byte) 7, z));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final int C0() {
        gla glaVar = this.w1;
        if (glaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = glaVar.getChildAt(0);
            ie9 ie9Var = (ie9) glaVar.H(childAt);
            if (ie9Var != null) {
                int paddingTop = glaVar.getPaddingTop();
                if (ie9Var.c() == 0 && childAt.getTop() >= 0) {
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
        tla tlaVar = this.N1;
        if (tlaVar != null) {
            str2 = strArr[tlaVar.e ? 1 : 0];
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
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", am.o0(this.S1)).build().toString();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    @Override
    public void E() {
        super.E();
        kla klaVar = this.j1;
        if (klaVar != null) {
            klaVar.q();
        }
    }

    public final ye9 E0() {
        if (!this.C2 && !this.D2) {
            return this.w1;
        }
        return this.x1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ye9 ye9Var = this.v1;
        ye9Var.setPivotX(width);
        ye9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ye9Var.setScaleX(f3);
        ye9Var.setScaleY(f3);
        ye9Var.setAlpha(f);
        ye9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        zt4 zt4Var = this.p2;
        zt4Var.setPivotX(zt4Var.getWidth() / 2.0f);
        zt4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        zt4Var.setScaleX(f6);
        zt4Var.setScaleY(f6);
        zt4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-am.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(am.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(am.M(16.0f) * f5);
        aVar.setAlpha(f);
        ye9Var.getLocationInWindow(iArr);
        float interpolation = r63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof jma) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ye9Var.getChildCount(); i2++) {
            View childAt2 = ye9Var.getChildAt(i2);
            if (childAt2 instanceof pma) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ye9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new pla(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        cma cmaVar;
        if (dialog instanceof xla) {
            H0(view);
        } else if (((view instanceof jma) && ((jma) view).G) || ((view instanceof b39) && ((b39) view).o0)) {
            N0(dialog.id, view);
        } else {
            ye9 ye9Var = this.v1;
            if (ye9Var.getVisibility() == 8 && (activity = this.X1) != null) {
                boolean y = fi3.y(dialog.id);
                byte b = this.G1;
                if (y) {
                    TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (ve2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = li7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!ve2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = jh6.M0(2131745246, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M03;
                            if (b == 3) {
                                if (ve2.P(10, M0)) {
                                    ceVar.U = jh6.M0(2131751043, null);
                                } else {
                                    ceVar.U = jh6.M0(2131751044, null);
                                }
                            } else if (b == 2) {
                                if (this.e2) {
                                    ceVar.U = jh6.M0(2131746245, null);
                                } else if (ve2.P(10, M0)) {
                                    ceVar.U = jh6.M0(2131751051, null);
                                } else {
                                    ceVar.U = jh6.M0(2131751052, null);
                                }
                            } else {
                                ceVar.U = jh6.M0(2131752408, null);
                            }
                            zr8.y(null, 2131747489, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (fi3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = jh6.M0(2131745246, null);
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.S = M04;
                    if (b == 3) {
                        ceVar2.U = jh6.M0(2131743662, null);
                    } else if (b != 0) {
                        ceVar2.U = jh6.M0(2131746834, null);
                    } else {
                        ceVar2.U = jh6.M0(2131748834, null);
                    }
                    zr8.y(null, 2131747489, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                vn6 vn6Var = this.L1;
                if (vn6Var.h(j) >= 0) {
                    vn6Var.l(dialog.id);
                    this.M1.remove(dialog);
                    if (view instanceof b39) {
                        ((b39) view).w(false, true);
                    } else if (view instanceof jma) {
                        ((jma) view).b(false, true);
                    }
                    R0(1);
                } else {
                    TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = li7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((rjc.w(X1) && (((l = li7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !li7.s1(this.a).j4.e(-X1.id))) || (fi3.y(dialog.id) && (ve2.c0(M05) || (ve2.p0(M05) && ve2.A(this.a, M05, 24))))) {
                        this.t2 = dialog;
                        this.z1.g1(0, this.g2 - ye9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        nla nlaVar = new nla(this, dialog, atomicReference, view);
                        atomicReference.set(new ex8(this, atomicReference, nlaVar, dialog, (byte) 25));
                        ru7 f = ru7.f(this.a);
                        int i = ru7.v5;
                        f.a(nlaVar, i);
                        ArrayList l2 = li7.s1(this.a).j4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            nlaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        li7.s1(i2).j4.o(-dialog.id);
                        am.g3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    vn6Var.k(dialog.id, dialog);
                    if (view instanceof b39) {
                        ((b39) view).w(true, true);
                    } else if (view instanceof jma) {
                        ((jma) view).b(true, true);
                    }
                    R0(2);
                    long j2 = djc.h(this.a).n;
                    if (this.C2) {
                        yla ylaVar = this.B1;
                        vn6 vn6Var2 = ylaVar.e;
                        ArrayList arrayList = ylaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) vn6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            ylaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        ylaVar.f();
                        this.r2 = false;
                        zt4 zt4Var = this.p2;
                        zt4Var.r.setText("");
                        y0(false);
                        am.w1(zt4Var.r);
                    }
                }
                dma dmaVar = this.D1;
                if (dmaVar != null && (cmaVar = dmaVar.I) != null) {
                    cmaVar.m(0, cmaVar.b());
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
            vn6 vn6Var = this.L1;
            int m = vn6Var.m();
            jla jlaVar = this.i1;
            kla klaVar = this.j1;
            boolean z2 = true;
            if (i4 < m) {
                long j = vn6Var.j(i4);
                if (ck.h(getContext(), this.a, j, (jlaVar.getTag() == null || klaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = klaVar.getText();
                pw3 pw3Var = klaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = rx6.d0(this.a).Y(charSequenceArr, true, true);
                mi2 mi2Var = this.V1;
                if (mi2Var != null && mi2Var.a.q) {
                    i = this.S1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i2 = 0;
                    while (i3 < vn6Var.m()) {
                        long j2 = vn6Var.j(i3);
                        long M1 = li7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = fi3.j(li7.s1(this.a).P2(j2));
                        }
                        if (jlaVar.getTag() != null && pw3Var.length() > 0 && M1 > 0) {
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
                    tla tlaVar = this.N1;
                    if (tlaVar != null) {
                        r9 = tlaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.w2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < vn6Var.m()) {
                            long j3 = vn6Var.j(i6);
                            long M12 = li7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = fi3.j(li7.s1(this.a).P2(j3));
                            }
                            int i8 = i3;
                            if (this.w2 != null && jlaVar.getTag() != null && pw3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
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
                            for (int i11 = 0; i11 < vn6Var.m(); i11++) {
                                long j4 = vn6Var.j(i11);
                                long M13 = li7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = fi3.j(li7.s1(this.a).P2(j4));
                                }
                                if (jlaVar.getTag() != null && pw3Var.length() > 0 && M13 > 0) {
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
                ck.Z(this.a, arrayList, i2, new xkc() {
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
                        ca7 ca7Var;
                        kla klaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        ca7 ca7Var2;
                        gfa b;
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
                        ca7 ca7Var3;
                        ca7 ca7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        gma gmaVar = gma.this;
                        String[] strArr2 = gmaVar.F1;
                        jla jlaVar2 = gmaVar.i1;
                        kla klaVar3 = gmaVar.j1;
                        HashMap hashMap3 = gmaVar.M1;
                        Long l6 = 0L;
                        vn6 vn6Var2 = gmaVar.L1;
                        ArrayList arrayList4 = gmaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < vn6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = vn6Var2.j(i18);
                                    boolean B2 = li7.s1(gmaVar.a).B2(j8);
                                    jla jlaVar3 = jlaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.f(j8));
                                    if (tL_forumTopic3 != null && B2) {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = fi3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        ca7Var3 = new ca7(gmaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        ca7Var3 = null;
                                    }
                                    if (ca7Var3 != null) {
                                        ca7Var3.p = true;
                                    }
                                    if (jlaVar3.getTag() != null && klaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        ca7Var4 = ca7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        gfa b2 = gfa.b(charSequence3, j8, ca7Var4, ca7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.Q = longValue5;
                                        b2.R = j7;
                                        ifa.B(gmaVar.a).q0(b2);
                                    } else {
                                        ca7Var4 = ca7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    ifa B = ifa.B(gmaVar.a);
                                    ca7 ca7Var5 = ca7Var4;
                                    ArrayList arrayList8 = gmaVar.E1;
                                    boolean z11 = !gmaVar.z2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, ca7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (vn6Var2.m() == 1) {
                                        ck.q0(p0, r11, gmaVar.W1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    jlaVar2 = jlaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) vn6Var2.f(longValue6);
                                vn6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!vn6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (vn6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                gmaVar.G0(vn6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            tla tlaVar2 = gmaVar.N1;
                            if (tlaVar2 != null) {
                                r12 = tlaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (gmaVar.w2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < vn6Var2.m()) {
                                    long j9 = vn6Var2.j(i20);
                                    boolean B22 = li7.s1(gmaVar.a).B2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.f(j9));
                                    if (tL_forumTopic4 != null && B22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = fi3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !B22) {
                                        i16 = i20;
                                        l3 = l2;
                                        ca7Var2 = new ca7(gmaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        ca7Var2 = null;
                                    }
                                    if (gmaVar.w2 == null) {
                                        if (jlaVar2.getTag() != null && klaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = gfa.b(charSequence2, j9, ca7Var2, ca7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = gfa.b(strArr[r12], j9, ca7Var2, ca7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (jlaVar2.getTag() != null && klaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            ca7 ca7Var6 = ca7Var2;
                                            ca7Var2 = ca7Var6;
                                            ifa.B(gmaVar.a).q0(gfa.b(charSequenceArr3[0].toString(), j9, null, ca7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = gfa.b(null, j9, ca7Var2, ca7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = gmaVar.w2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.Q = longValue3;
                                    b.R = j6;
                                    ifa.B(gmaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < vn6Var2.m()) {
                                    long j10 = vn6Var2.j(i21);
                                    boolean B23 = li7.s1(gmaVar.a).B2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.f(j10));
                                    if (tL_forumTopic5 != null && B23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = fi3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !B23) {
                                        z4 = z16;
                                        c = 0;
                                        ca7Var = new ca7(gmaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        ca7Var = null;
                                    }
                                    if (jlaVar2.getTag() != null && klaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        gfa b3 = gfa.b(charSequence, j10, ca7Var, ca7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            klaVar2 = klaVar3;
                                            longValue2 = 0;
                                        } else {
                                            klaVar2 = klaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.Q = longValue2;
                                        b3.R = j5;
                                        ifa.B(gmaVar.a).q0(b3);
                                    } else {
                                        klaVar2 = klaVar3;
                                    }
                                    ca7 ca7Var7 = ca7Var;
                                    gfa b4 = gfa.b(strArr2[r12], j10, ca7Var7, ca7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.Q = longValue;
                                    b4.R = j5;
                                    ifa.B(gmaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    klaVar3 = klaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                gmaVar.G0(vn6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            gmaVar.G0(vn6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.n(i14)), !z3);
                        }
                        vla vlaVar = gmaVar.j2;
                        if (vlaVar != null) {
                            vlaVar.y();
                        }
                        gmaVar.dismiss();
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
        jla jlaVar = this.i1;
        if (jlaVar.getTag() != null) {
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
        jlaVar.setTag(num);
        kla klaVar = this.j1;
        if (klaVar.getEditText().isFocused()) {
            am.w1(klaVar.getEditText());
        }
        klaVar.m(true);
        FrameLayout frameLayout = this.T1;
        jla jlaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            jlaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            jlaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = qpc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = qpc.a;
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
        arrayList.add(ObjectAnimator.ofFloat(jlaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(jlaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(jlaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(jlaVar2, property, f3));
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
                f6 = am.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new pla(this, z, (byte) 1));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        String str;
        e41 K;
        int i = -this.y2;
        this.y2 = i;
        am.D3(i, view, null);
        gy0.APP_ERROR.a();
        if (j >= 0) {
            str = rjc.r(li7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean N3 = li7.s1(this.a).N3();
        ewb ewbVar = this.H0;
        FrameLayout frameLayout = this.r1;
        if (N3) {
            K = new m41(frameLayout, ewbVar).Q(2131624214, 36, am.V2(jh6.a0(null, null, 2131743334, str)));
        } else {
            K = new m41(frameLayout, ewbVar).K(2131624214, am.V2(jh6.a0(null, null, 2131743334, str)), jh6.M0(2131743333, null), new bla(this, (byte) 1));
        }
        K.j();
    }

    public final void O0() {
        jb jbVar;
        jla jlaVar = this.i1;
        if (jlaVar == null) {
            return;
        }
        kla klaVar = this.j1;
        if (klaVar != null && klaVar.o()) {
            klaVar.getEmojiPaddingShown();
        } else {
            rla rlaVar = this.u2;
            if (rlaVar != null && (jbVar = rlaVar.I) != null && !jbVar.f) {
                Typeface typeface = am.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + am.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        jlaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        gla glaVar;
        int i;
        int i2;
        if (!this.i2) {
            boolean z = this.C2;
            gla glaVar2 = this.w1;
            gla glaVar3 = this.x1;
            if (z) {
                glaVar = glaVar3;
            } else {
                glaVar = glaVar2;
            }
            if (glaVar.getChildCount() > 0) {
                View childAt = glaVar.getChildAt(0);
                for (int i3 = 0; i3 < glaVar.getChildCount(); i3++) {
                    if (glaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = glaVar.getChildAt(i3);
                    }
                }
                ie9 ie9Var = (ie9) glaVar.H(childAt);
                int top = childAt.getTop() - am.M(8.0f);
                if (top > 0 && ie9Var != null && ie9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && ie9Var != null && ie9Var.b() == 0) {
                    this.B2 = childAt.getTop();
                    I0(false);
                } else {
                    this.B2 = Integer.MAX_VALUE;
                    I0(true);
                    top = i;
                }
                ye9 ye9Var = this.v1;
                if (ye9Var.getVisibility() == 0) {
                    if (ye9Var.getChildCount() > 0) {
                        View childAt2 = ye9Var.getChildAt(0);
                        for (int i4 = 0; i4 < ye9Var.getChildCount(); i4++) {
                            if (ye9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = ye9Var.getChildAt(i4);
                            }
                        }
                        ie9 ie9Var2 = (ie9) ye9Var.H(childAt2);
                        int top2 = childAt2.getTop() - am.M(8.0f);
                        if (top2 > 0 && ie9Var2 != null && ie9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && ie9Var2 != null && ie9Var2.b() == 0) {
                            this.B2 = childAt2.getTop();
                            I0(false);
                        } else {
                            this.B2 = Integer.MAX_VALUE;
                            I0(true);
                            top2 = i2;
                        }
                        top = am.X1(ye9Var.getAlpha(), top, top2);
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
                    glaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.k2 + f);
                    this.g2 = i7;
                    glaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.k2);
                    this.g2 = i8;
                    ye9Var.setTopGlowOffset(i8);
                    this.h1.setTranslationY(this.g2 + this.k2);
                    this.H1.setTranslationY(this.g2 + this.k2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void Q0() {
        kua kuaVar = this.q1;
        if (kuaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            kuaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        int size;
        boolean z;
        boolean z2;
        vn6 vn6Var = this.L1;
        if (vn6Var.m() == 0) {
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
        kla klaVar = this.j1;
        if (tag != null && klaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < vn6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) vn6Var.n(i2)).id;
            long M1 = li7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = fi3.j(li7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, vn6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        kk3 kk3Var = this.k1;
        kk3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        kk3Var.i(size, j, z2);
        M0(true);
        klaVar.setPadding(0, 0, Math.max(am.M(84.0f), kk3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.r;
        if (i == i3) {
            yla ylaVar = this.B1;
            if (ylaVar != null) {
                ylaVar.E();
            }
            ru7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        kla klaVar = this.j1;
        if (klaVar != null) {
            am.w1(klaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        ru7.f(this.a).n(this, ru7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            s45 s45Var = this.G2;
            if (s45Var != null) {
                s45Var.a(jwb.w0(jwb.d6, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                if (am.B(jwb.w0(jwb.h5, this.H0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.O2) {
                    this.O2 = z;
                    am.m3(my0Var, z);
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        kla klaVar = this.j1;
        if (klaVar != null && klaVar.e) {
            klaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0(boolean z) {
        zt4 zt4Var = this.p2;
        n7 n7Var = zt4Var.r;
        n7 n7Var2 = zt4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        gla glaVar = this.w1;
        gla glaVar2 = this.x1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.D2)) {
            if (this.t2 == null) {
                am.W3(glaVar, true, 0.98f, true, true);
                am.U3(glaVar2, false);
            }
            z2 = false;
        } else {
            this.r2 = true;
            if (this.t2 == null) {
                am.W3(glaVar, false, 0.98f, true, true);
                am.U3(glaVar2, true);
            }
        }
        if (this.C2 == z2 && !z) {
            return;
        }
        this.C2 = z2;
        dma dmaVar = this.D1;
        dmaVar.f();
        this.B1.f();
        boolean z3 = this.C2;
        int i = this.B2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((pa6) glaVar2.getLayoutManager()).g1(0, -glaVar2.getPaddingTop());
            } else {
                ((pa6) glaVar2.getLayoutManager()).g1(0, this.B2 - glaVar2.getPaddingTop());
            }
            dmaVar.E(n7Var2.getText().toString());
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
            jma jmaVar = null;
            this.t2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof jma) && ((jma) childAt).getCurrentDialog() == dialog.id) {
                    jmaVar = childAt;
                }
            }
            if (jmaVar == null) {
                return;
            }
            zxa zxaVar = this.s2;
            if (zxaVar != null) {
                zxaVar.d();
            }
            E0().setVisibility(0);
            zt4 zt4Var = this.p2;
            zt4Var.setVisibility(0);
            n7 n7Var = zt4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                am.H3(n7Var);
            }
            int[] iArr = new int[2];
            zxa zxaVar2 = new zxa(new eo4(1000.0f));
            aya ayaVar = new aya(0.0f);
            hw1 hw1Var = this.W1;
            if (hw1Var != null && hw1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            ayaVar.b(f);
            ayaVar.a(1.0f);
            zxaVar2.m = ayaVar;
            this.s2 = zxaVar2;
            zxaVar2.b(new yka(this, jmaVar, iArr, (byte) 0));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public gma(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public gma(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, ewb ewbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, ewbVar);
    }
}
