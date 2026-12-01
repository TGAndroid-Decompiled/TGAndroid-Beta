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
public class fja extends yx0 implements gr7 {
    public static final int P2 = 0;
    public final pf4 A1;
    public m8 A2;
    public final yia B1;
    public int B2;
    public final dja C1;
    public boolean C2;
    public final cja D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final as3 F2;
    public final byte G1;
    public final d25 G2;
    public final w7b H1;
    public final wl0 H2;
    public final Drawable I1;
    public final wl0 I2;
    public final View[] J1;
    public final wl0 J2;
    public final AnimatorSet[] K1;
    public final xr0 K2;
    public final fl6 L1;
    public final ul0 L2;
    public final HashMap M1;
    public final cm0 M2;
    public final tia N1;
    public final ul0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final qh2 V1;
    public final ov1 W1;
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
    public final iia i1;
    public boolean i2;
    public final kia j1;
    public via j2;
    public final ij3 k1;
    public float k2;
    public final iia l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final ev8 o1;
    public final ua9 o2;
    public final FrameLayout p1;
    public final ps4 p2;
    public final ara q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public qua s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final ria u2;
    public final qb9 v1;
    public ArrayList v2;
    public final fia w1;
    public TL_stories.StoryItem w2;
    public final fia x1;
    public kt5 x2;
    public final r85 y1;
    public int y2;
    public final r85 z1;
    public boolean z2;

    public fja(android.content.Context r34, defpackage.ov1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.vsb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fja.<init>(android.content.Context, ov1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, vsb):void");
    }

    public static fja B0(Context context, z77 z77Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (z77Var != null) {
            arrayList = nf4.u(z77Var);
        } else {
            arrayList = null;
        }
        return new fja(context, arrayList, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, vsb vsbVar) {
        int i2;
        int v0 = zsb.v0(i, vsbVar);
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
            xtb.R(childAt, zsb.Y(v0, i2, i4), null, xtb.M(i), vsbVar);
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
                via viaVar = this.j2;
                if ((viaVar == null || !viaVar.G()) && (this.X1 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.X1).H0(new q74((byte) 7, z));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public final int C0() {
        fia fiaVar = this.w1;
        if (fiaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = fiaVar.getChildAt(0);
            ab9 ab9Var = (ab9) fiaVar.H(childAt);
            if (ab9Var != null) {
                int paddingTop = fiaVar.getPaddingTop();
                if (ab9Var.c() == 0 && childAt.getTop() >= 0) {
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
        tia tiaVar = this.N1;
        if (tiaVar != null) {
            str2 = strArr[tiaVar.e ? 1 : 0];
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
        qh2 qh2Var = this.V1;
        if (qh2Var != null && qh2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", gl.o0(this.S1)).build().toString();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final qb9 E0() {
        if (!this.C2 && !this.D2) {
            return this.w1;
        }
        return this.x1;
    }

    @Override
    public void F() {
        super.F();
        kia kiaVar = this.j1;
        if (kiaVar != null) {
            kiaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        qb9 qb9Var = this.v1;
        qb9Var.setPivotX(width);
        qb9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        qb9Var.setScaleX(f3);
        qb9Var.setScaleY(f3);
        qb9Var.setAlpha(f);
        qb9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        ps4 ps4Var = this.p2;
        ps4Var.setPivotX(ps4Var.getWidth() / 2.0f);
        ps4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        ps4Var.setScaleX(f6);
        ps4Var.setScaleY(f6);
        ps4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-gl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(gl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(gl.M(16.0f) * f5);
        aVar.setAlpha(f);
        qb9Var.getLocationInWindow(iArr);
        float interpolation = q53.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof ija) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < qb9Var.getChildCount(); i2++) {
            View childAt2 = qb9Var.getChildAt(i2);
            if (childAt2 instanceof oja) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((qb9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new pia(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        bja bjaVar;
        if (dialog instanceof xia) {
            H0(view);
        } else if (((view instanceof ija) && ((ija) view).G) || ((view instanceof qz8) && ((qz8) view).p0)) {
            N0(dialog.id, view);
        } else {
            qb9 qb9Var = this.v1;
            if (qb9Var.getVisibility() == 8 && (activity = this.X1) != null) {
                boolean y = bh3.y(dialog.id);
                byte b = this.G1;
                if (y) {
                    TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (ae2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = fg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!ae2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = ue6.M0(2131745316, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M03;
                            if (b == 3) {
                                if (ae2.P(10, M0)) {
                                    hdVar.U = ue6.M0(2131751041, null);
                                } else {
                                    hdVar.U = ue6.M0(2131751042, null);
                                }
                            } else if (b == 2) {
                                if (this.e2) {
                                    hdVar.U = ue6.M0(2131746306, null);
                                } else if (ae2.P(10, M0)) {
                                    hdVar.U = ue6.M0(2131751049, null);
                                } else {
                                    hdVar.U = ue6.M0(2131751050, null);
                                }
                            } else {
                                hdVar.U = ue6.M0(2131752406, null);
                            }
                            vo8.y(null, 2131747550, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (bh3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = ue6.M0(2131745316, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M04;
                    if (b == 3) {
                        hdVar2.U = ue6.M0(2131743735, null);
                    } else if (b != 0) {
                        hdVar2.U = ue6.M0(2131746895, null);
                    } else {
                        hdVar2.U = ue6.M0(2131748850, null);
                    }
                    vo8.y(null, 2131747550, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                fl6 fl6Var = this.L1;
                if (fl6Var.h(j) >= 0) {
                    fl6Var.l(dialog.id);
                    this.M1.remove(dialog);
                    if (view instanceof qz8) {
                        ((qz8) view).x(false, true);
                    } else if (view instanceof ija) {
                        ((ija) view).b(false, true);
                    }
                    R0(1);
                } else {
                    TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = fg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((lgc.w(X1) && (((l = fg7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !fg7.s1(this.a).h4.e(-X1.id))) || (bh3.y(dialog.id) && (ae2.c0(M05) || (ae2.p0(M05) && ae2.A(this.a, M05, 24))))) {
                        this.t2 = dialog;
                        this.z1.g1(0, this.g2 - qb9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        nia niaVar = new nia(this, dialog, atomicReference, view);
                        atomicReference.set(new au8(this, atomicReference, niaVar, dialog, (byte) 25));
                        kr7 f = kr7.f(this.a);
                        int i = kr7.t5;
                        f.a(niaVar, i);
                        ArrayList l2 = fg7.s1(this.a).h4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            niaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        fg7.s1(i2).h4.o(-dialog.id);
                        gl.e3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    fl6Var.k(dialog.id, dialog);
                    if (view instanceof qz8) {
                        ((qz8) view).x(true, true);
                    } else if (view instanceof ija) {
                        ((ija) view).b(true, true);
                    }
                    R0(2);
                    long j2 = yfc.h(this.a).n;
                    if (this.C2) {
                        yia yiaVar = this.B1;
                        fl6 fl6Var2 = yiaVar.e;
                        ArrayList arrayList = yiaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) fl6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            yiaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        yiaVar.f();
                        this.r2 = false;
                        ps4 ps4Var = this.p2;
                        ps4Var.r.setText("");
                        y0(false);
                        gl.u1(ps4Var.r);
                    }
                }
                cja cjaVar = this.D1;
                if (cjaVar != null && (bjaVar = cjaVar.I) != null) {
                    bjaVar.l(0, bjaVar.b());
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
            fl6 fl6Var = this.L1;
            int m = fl6Var.m();
            iia iiaVar = this.i1;
            kia kiaVar = this.j1;
            boolean z2 = true;
            if (i4 < m) {
                long j = fl6Var.j(i4);
                if (ij.h(getContext(), this.a, j, (iiaVar.getTag() == null || kiaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = kiaVar.getText();
                mv3 mv3Var = kiaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = nv6.d0(this.a).Y(charSequenceArr, true, true);
                qh2 qh2Var = this.V1;
                if (qh2Var != null && qh2Var.a.q) {
                    i = this.S1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i2 = 0;
                    while (i3 < fl6Var.m()) {
                        long j2 = fl6Var.j(i3);
                        long M1 = fg7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = bh3.j(fg7.s1(this.a).P2(j2));
                        }
                        if (iiaVar.getTag() != null && mv3Var.length() > 0 && M1 > 0) {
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
                    tia tiaVar = this.N1;
                    if (tiaVar != null) {
                        r9 = tiaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.w2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < fl6Var.m()) {
                            long j3 = fl6Var.j(i6);
                            long M12 = fg7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = bh3.j(fg7.s1(this.a).P2(j3));
                            }
                            int i8 = i3;
                            if (this.w2 != null && iiaVar.getTag() != null && mv3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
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
                            for (int i11 = 0; i11 < fl6Var.m(); i11++) {
                                long j4 = fl6Var.j(i11);
                                long M13 = fg7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = bh3.j(fg7.s1(this.a).P2(j4));
                                }
                                if (iiaVar.getTag() != null && mv3Var.length() > 0 && M13 > 0) {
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
                ij.Z(this.a, arrayList, i2, new phc() {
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
                        z77 z77Var;
                        kia kiaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        z77 z77Var2;
                        ica b;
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
                        z77 z77Var3;
                        z77 z77Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        fja fjaVar = fja.this;
                        String[] strArr2 = fjaVar.F1;
                        iia iiaVar2 = fjaVar.i1;
                        kia kiaVar3 = fjaVar.j1;
                        HashMap hashMap3 = fjaVar.M1;
                        Long l6 = 0L;
                        fl6 fl6Var2 = fjaVar.L1;
                        ArrayList arrayList4 = fjaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < fl6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = fl6Var2.j(i18);
                                    boolean B2 = fg7.s1(fjaVar.a).B2(j8);
                                    iia iiaVar3 = iiaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.f(j8));
                                    if (tL_forumTopic3 != null && B2) {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = bh3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        z77Var3 = new z77(fjaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        z77Var3 = null;
                                    }
                                    if (z77Var3 != null) {
                                        z77Var3.p = true;
                                    }
                                    if (iiaVar3.getTag() != null && kiaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        z77Var4 = z77Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        ica b2 = ica.b(charSequence3, j8, z77Var4, z77Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.Q = longValue5;
                                        b2.R = j7;
                                        kca.B(fjaVar.a).q0(b2);
                                    } else {
                                        z77Var4 = z77Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    kca B = kca.B(fjaVar.a);
                                    z77 z77Var5 = z77Var4;
                                    ArrayList arrayList8 = fjaVar.E1;
                                    boolean z11 = !fjaVar.z2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, z77Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (fl6Var2.m() == 1) {
                                        ij.q0(p0, r11, fjaVar.W1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    iiaVar2 = iiaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) fl6Var2.f(longValue6);
                                fl6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!fl6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (fl6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                fjaVar.G0(fl6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            tia tiaVar2 = fjaVar.N1;
                            if (tiaVar2 != null) {
                                r12 = tiaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (fjaVar.w2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < fl6Var2.m()) {
                                    long j9 = fl6Var2.j(i20);
                                    boolean B22 = fg7.s1(fjaVar.a).B2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.f(j9));
                                    if (tL_forumTopic4 != null && B22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = bh3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !B22) {
                                        i16 = i20;
                                        l3 = l2;
                                        z77Var2 = new z77(fjaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        z77Var2 = null;
                                    }
                                    if (fjaVar.w2 == null) {
                                        if (iiaVar2.getTag() != null && kiaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = ica.b(charSequence2, j9, z77Var2, z77Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = ica.b(strArr[r12], j9, z77Var2, z77Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (iiaVar2.getTag() != null && kiaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            z77 z77Var6 = z77Var2;
                                            z77Var2 = z77Var6;
                                            kca.B(fjaVar.a).q0(ica.b(charSequenceArr3[0].toString(), j9, null, z77Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = ica.b(null, j9, z77Var2, z77Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = fjaVar.w2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.Q = longValue3;
                                    b.R = j6;
                                    kca.B(fjaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < fl6Var2.m()) {
                                    long j10 = fl6Var2.j(i21);
                                    boolean B23 = fg7.s1(fjaVar.a).B2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.f(j10));
                                    if (tL_forumTopic5 != null && B23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = bh3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !B23) {
                                        z4 = z16;
                                        c = 0;
                                        z77Var = new z77(fjaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        z77Var = null;
                                    }
                                    if (iiaVar2.getTag() != null && kiaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        ica b3 = ica.b(charSequence, j10, z77Var, z77Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            kiaVar2 = kiaVar3;
                                            longValue2 = 0;
                                        } else {
                                            kiaVar2 = kiaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.Q = longValue2;
                                        b3.R = j5;
                                        kca.B(fjaVar.a).q0(b3);
                                    } else {
                                        kiaVar2 = kiaVar3;
                                    }
                                    z77 z77Var7 = z77Var;
                                    ica b4 = ica.b(strArr2[r12], j10, z77Var7, z77Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.Q = longValue;
                                    b4.R = j5;
                                    kca.B(fjaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    kiaVar3 = kiaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                fjaVar.G0(fl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            fjaVar.G0(fl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.n(i14)), !z3);
                        }
                        via viaVar = fjaVar.j2;
                        if (viaVar != null) {
                            viaVar.w();
                        }
                        fjaVar.dismiss();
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
        iia iiaVar = this.i1;
        if (iiaVar.getTag() != null) {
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
        iiaVar.setTag(num);
        kia kiaVar = this.j1;
        if (kiaVar.getEditText().isFocused()) {
            gl.u1(kiaVar.getEditText());
        }
        kiaVar.m(true);
        FrameLayout frameLayout = this.T1;
        iia iiaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            iiaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            iiaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = imc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = imc.a;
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
        arrayList.add(ObjectAnimator.ofFloat(iiaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(iiaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(iiaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(iiaVar2, property, f3));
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
                f6 = gl.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new pia(this, z, (byte) 1));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        String str;
        h31 K;
        int i = -this.y2;
        this.y2 = i;
        gl.B3(i, view, null);
        jx0.APP_ERROR.a();
        if (j >= 0) {
            str = lgc.r(fg7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean M3 = fg7.s1(this.a).M3();
        vsb vsbVar = this.H0;
        FrameLayout frameLayout = this.r1;
        if (M3) {
            K = new p31(frameLayout, vsbVar).Q(2131624213, 36, gl.T2(ue6.a0(null, null, 2131743407, str)));
        } else {
            K = new p31(frameLayout, vsbVar).K(2131624213, gl.T2(ue6.a0(null, null, 2131743407, str)), ue6.M0(2131743406, null), new aia(this, (byte) 1));
        }
        K.j();
    }

    public final void O0() {
        gb gbVar;
        iia iiaVar = this.i1;
        if (iiaVar == null) {
            return;
        }
        kia kiaVar = this.j1;
        if (kiaVar != null && kiaVar.o()) {
            kiaVar.getEmojiPaddingShown();
        } else {
            ria riaVar = this.u2;
            if (riaVar != null && (gbVar = riaVar.I) != null && !gbVar.f) {
                Typeface typeface = gl.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + gl.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        iiaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        fia fiaVar;
        int i;
        int i2;
        if (!this.i2) {
            boolean z = this.C2;
            fia fiaVar2 = this.w1;
            fia fiaVar3 = this.x1;
            if (z) {
                fiaVar = fiaVar3;
            } else {
                fiaVar = fiaVar2;
            }
            if (fiaVar.getChildCount() > 0) {
                View childAt = fiaVar.getChildAt(0);
                for (int i3 = 0; i3 < fiaVar.getChildCount(); i3++) {
                    if (fiaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = fiaVar.getChildAt(i3);
                    }
                }
                ab9 ab9Var = (ab9) fiaVar.H(childAt);
                int top = childAt.getTop() - gl.M(8.0f);
                if (top > 0 && ab9Var != null && ab9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && ab9Var != null && ab9Var.b() == 0) {
                    this.B2 = childAt.getTop();
                    I0(false);
                } else {
                    this.B2 = Integer.MAX_VALUE;
                    I0(true);
                    top = i;
                }
                qb9 qb9Var = this.v1;
                if (qb9Var.getVisibility() == 0) {
                    if (qb9Var.getChildCount() > 0) {
                        View childAt2 = qb9Var.getChildAt(0);
                        for (int i4 = 0; i4 < qb9Var.getChildCount(); i4++) {
                            if (qb9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = qb9Var.getChildAt(i4);
                            }
                        }
                        ab9 ab9Var2 = (ab9) qb9Var.H(childAt2);
                        int top2 = childAt2.getTop() - gl.M(8.0f);
                        if (top2 > 0 && ab9Var2 != null && ab9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && ab9Var2 != null && ab9Var2.b() == 0) {
                            this.B2 = childAt2.getTop();
                            I0(false);
                        } else {
                            this.B2 = Integer.MAX_VALUE;
                            I0(true);
                            top2 = i2;
                        }
                        top = gl.V1(qb9Var.getAlpha(), top, top2);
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
                    fiaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.k2 + f);
                    this.g2 = i7;
                    fiaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.k2);
                    this.g2 = i8;
                    qb9Var.setTopGlowOffset(i8);
                    this.h1.setTranslationY(this.g2 + this.k2);
                    this.H1.setTranslationY(this.g2 + this.k2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void Q0() {
        ara araVar = this.q1;
        if (araVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            araVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        int size;
        boolean z;
        boolean z2;
        fl6 fl6Var = this.L1;
        if (fl6Var.m() == 0) {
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
        kia kiaVar = this.j1;
        if (tag != null && kiaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < fl6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) fl6Var.n(i2)).id;
            long M1 = fg7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = bh3.j(fg7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, fl6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        ij3 ij3Var = this.k1;
        ij3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ij3Var.i(size, j, z2);
        M0(true);
        kiaVar.setPadding(0, 0, Math.max(gl.M(84.0f), ij3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.r;
        if (i == i3) {
            yia yiaVar = this.B1;
            if (yiaVar != null) {
                yiaVar.E();
            }
            kr7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        kia kiaVar = this.j1;
        if (kiaVar != null) {
            gl.u1(kiaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        kr7.f(this.a).n(this, kr7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            d25 d25Var = this.G2;
            if (d25Var != null) {
                d25Var.a(zsb.v0(zsb.d6, this.H0));
            }
            px0 px0Var = this.c;
            if (px0Var != null) {
                if (gl.B(zsb.v0(zsb.h5, this.H0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.O2) {
                    this.O2 = z;
                    gl.k3(px0Var, z);
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        kia kiaVar = this.j1;
        if (kiaVar != null && kiaVar.e) {
            kiaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0(boolean z) {
        ps4 ps4Var = this.p2;
        l7 l7Var = ps4Var.r;
        l7 l7Var2 = ps4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        fia fiaVar = this.w1;
        fia fiaVar2 = this.x1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !l7Var2.hasFocus()) && !this.D2)) {
            if (this.t2 == null) {
                gl.U3(fiaVar, true, 0.98f, true, true);
                gl.S3(fiaVar2, false);
            }
            z2 = false;
        } else {
            this.r2 = true;
            if (this.t2 == null) {
                gl.U3(fiaVar, false, 0.98f, true, true);
                gl.S3(fiaVar2, true);
            }
        }
        if (this.C2 == z2 && !z) {
            return;
        }
        this.C2 = z2;
        cja cjaVar = this.D1;
        cjaVar.f();
        this.B1.f();
        boolean z3 = this.C2;
        int i = this.B2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((a86) fiaVar2.getLayoutManager()).g1(0, -fiaVar2.getPaddingTop());
            } else {
                ((a86) fiaVar2.getLayoutManager()).g1(0, this.B2 - fiaVar2.getPaddingTop());
            }
            cjaVar.E(l7Var2.getText().toString());
            return;
        }
        r85 r85Var = this.y1;
        if (i == Integer.MAX_VALUE) {
            r85Var.g1(0, 0);
        } else {
            r85Var.g1(0, 0);
        }
    }

    public final void z0() {
        float f;
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            ija ijaVar = null;
            this.t2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof ija) && ((ija) childAt).getCurrentDialog() == dialog.id) {
                    ijaVar = childAt;
                }
            }
            if (ijaVar == null) {
                return;
            }
            qua quaVar = this.s2;
            if (quaVar != null) {
                quaVar.d();
            }
            E0().setVisibility(0);
            ps4 ps4Var = this.p2;
            ps4Var.setVisibility(0);
            l7 l7Var = ps4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                l7Var.requestFocus();
                gl.F3(l7Var);
            }
            int[] iArr = new int[2];
            qua quaVar2 = new qua(new vm4(1000.0f));
            rua ruaVar = new rua(0.0f);
            ov1 ov1Var = this.W1;
            if (ov1Var != null && ov1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            ruaVar.b(f);
            ruaVar.a(1.0f);
            quaVar2.m = ruaVar;
            this.s2 = quaVar2;
            quaVar2.b(new xha(this, ijaVar, iArr, (byte) 0));
            this.s2.a(new tw0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public fja(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public fja(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, vsb vsbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, vsbVar);
    }
}
