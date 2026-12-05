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
public class fla extends ly0 implements nt7 {
    public static final int P2 = 0;
    public final vg4 A1;
    public n8 A2;
    public final yka B1;
    public int B2;
    public final dla C1;
    public boolean C2;
    public final cla D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final ws3 F2;
    public final byte G1;
    public final h35 G2;
    public final gab H1;
    public final jm0 H2;
    public final Drawable I1;
    public final jm0 I2;
    public final View[] J1;
    public final jm0 J2;
    public final AnimatorSet[] K1;
    public final ks0 K2;
    public final lm6 L1;
    public final hm0 L2;
    public final HashMap M1;
    public final pm0 M2;
    public final tka N1;
    public final hm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final di2 V1;
    public final bw1 W1;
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
    public final jka i1;
    public boolean i2;
    public final kka j1;
    public vka j2;
    public final bk3 k1;
    public float k2;
    public final jka l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final fx8 o1;
    public final yc9 o2;
    public final FrameLayout p1;
    public final st4 p2;
    public final gta q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public axa s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final rka u2;
    public final td9 v1;
    public ArrayList v2;
    public final gka w1;
    public TL_stories.StoryItem w2;
    public final gka x1;
    public nu5 x2;
    public final v95 y1;
    public int y2;
    public final v95 z1;
    public boolean z2;

    public fla(android.content.Context r33, defpackage.bw1 r34, java.util.ArrayList r35, java.lang.String r36, java.lang.String r37, boolean r38, java.lang.String r39, java.lang.String r40, boolean r41, boolean r42, boolean r43, java.lang.Integer r44, defpackage.hvb r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fla.<init>(android.content.Context, bw1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, hvb):void");
    }

    public static fla B0(Context context, e97 e97Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (e97Var != null) {
            arrayList = tg4.u(e97Var);
        } else {
            arrayList = null;
        }
        return new fla(context, arrayList, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, hvb hvbVar) {
        int i2;
        int v0 = lvb.v0(i, hvbVar);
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
            jwb.R(childAt, lvb.Y(v0, i2, i4), null, jwb.M(i), hvbVar);
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.b2 != null || this.f2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
                vka vkaVar = this.j2;
                if ((vkaVar == null || !vkaVar.E()) && (this.X1 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.X1).H0(new l84((byte) 7, z));
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public final int C0() {
        gka gkaVar = this.w1;
        if (gkaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = gkaVar.getChildAt(0);
            dd9 dd9Var = (dd9) gkaVar.H(childAt);
            if (dd9Var != null) {
                int paddingTop = gkaVar.getPaddingTop();
                if (dd9Var.c() == 0 && childAt.getTop() >= 0) {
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
        tka tkaVar = this.N1;
        if (tkaVar != null) {
            str2 = strArr[tkaVar.e ? 1 : 0];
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
        di2 di2Var = this.V1;
        if (di2Var != null && di2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", pl.o0(this.S1)).build().toString();
            } catch (Exception e) {
                ef4.g(e, true);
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
        kka kkaVar = this.j1;
        if (kkaVar != null) {
            kkaVar.q();
        }
    }

    public final td9 E0() {
        if (!this.C2 && !this.D2) {
            return this.w1;
        }
        return this.x1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        td9 td9Var = this.v1;
        td9Var.setPivotX(width);
        td9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        td9Var.setScaleX(f3);
        td9Var.setScaleY(f3);
        td9Var.setAlpha(f);
        td9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        st4 st4Var = this.p2;
        st4Var.setPivotX(st4Var.getWidth() / 2.0f);
        st4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        st4Var.setScaleX(f6);
        st4Var.setScaleY(f6);
        st4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-pl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(pl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(pl.M(16.0f) * f5);
        aVar.setAlpha(f);
        td9Var.getLocationInWindow(iArr);
        float interpolation = j63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof ila) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < td9Var.getChildCount(); i2++) {
            View childAt2 = td9Var.getChildAt(i2);
            if (childAt2 instanceof ola) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((td9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new pka(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        bla blaVar;
        if (dialog instanceof xka) {
            H0(view);
        } else if (((view instanceof ila) && ((ila) view).G) || ((view instanceof t19) && ((t19) view).p0)) {
            N0(dialog.id, view);
        } else {
            td9 td9Var = this.v1;
            if (td9Var.getVisibility() == 8 && (activity = this.X1) != null) {
                boolean y = uh3.y(dialog.id);
                byte b = this.G1;
                if (y) {
                    TLRPC.Chat M0 = kh7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (ne2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = kh7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!ne2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = ag6.M0(2131745268, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M03;
                            if (b == 3) {
                                if (ne2.P(10, M0)) {
                                    qdVar.U = ag6.M0(2131751041, null);
                                } else {
                                    qdVar.U = ag6.M0(2131751042, null);
                                }
                            } else if (b == 2) {
                                if (this.e2) {
                                    qdVar.U = ag6.M0(2131746261, null);
                                } else if (ne2.P(10, M0)) {
                                    qdVar.U = ag6.M0(2131751049, null);
                                } else {
                                    qdVar.U = ag6.M0(2131751050, null);
                                }
                            } else {
                                qdVar.U = ag6.M0(2131752406, null);
                            }
                            xq8.y(null, 2131747505, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (uh3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = ag6.M0(2131745268, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M04;
                    if (b == 3) {
                        qdVar2.U = ag6.M0(2131743684, null);
                    } else if (b != 0) {
                        qdVar2.U = ag6.M0(2131746850, null);
                    } else {
                        qdVar2.U = ag6.M0(2131748850, null);
                    }
                    xq8.y(null, 2131747505, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                lm6 lm6Var = this.L1;
                if (lm6Var.h(j) >= 0) {
                    lm6Var.l(dialog.id);
                    this.M1.remove(dialog);
                    if (view instanceof t19) {
                        ((t19) view).w(false, true);
                    } else if (view instanceof ila) {
                        ((ila) view).b(false, true);
                    }
                    R0(1);
                } else {
                    TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = kh7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((bjc.w(X1) && (((l = kh7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !kh7.s1(this.a).j4.e(-X1.id))) || (uh3.y(dialog.id) && (ne2.c0(M05) || (ne2.p0(M05) && ne2.A(this.a, M05, 24))))) {
                        this.t2 = dialog;
                        this.z1.g1(0, this.g2 - td9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        nka nkaVar = new nka(this, dialog, atomicReference, view);
                        atomicReference.set(new bw8(this, atomicReference, nkaVar, dialog, (byte) 25));
                        rt7 f = rt7.f(this.a);
                        int i = rt7.v5;
                        f.a(nkaVar, i);
                        ArrayList l2 = kh7.s1(this.a).j4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            nkaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        kh7.s1(i2).j4.o(-dialog.id);
                        pl.f3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    lm6Var.k(dialog.id, dialog);
                    if (view instanceof t19) {
                        ((t19) view).w(true, true);
                    } else if (view instanceof ila) {
                        ((ila) view).b(true, true);
                    }
                    R0(2);
                    long j2 = nic.h(this.a).n;
                    if (this.C2) {
                        yka ykaVar = this.B1;
                        lm6 lm6Var2 = ykaVar.e;
                        ArrayList arrayList = ykaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) lm6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            ykaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        ykaVar.f();
                        this.r2 = false;
                        st4 st4Var = this.p2;
                        st4Var.r.setText("");
                        y0(false);
                        pl.v1(st4Var.r);
                    }
                }
                cla claVar = this.D1;
                if (claVar != null && (blaVar = claVar.I) != null) {
                    blaVar.m(0, blaVar.b());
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
            lm6 lm6Var = this.L1;
            int m = lm6Var.m();
            jka jkaVar = this.i1;
            kka kkaVar = this.j1;
            boolean z2 = true;
            if (i4 < m) {
                long j = lm6Var.j(i4);
                if (rj.h(getContext(), this.a, j, (jkaVar.getTag() == null || kkaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = kkaVar.getText();
                iw3 iw3Var = kkaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = sw6.d0(this.a).Y(charSequenceArr, true, true);
                di2 di2Var = this.V1;
                if (di2Var != null && di2Var.a.q) {
                    i = this.S1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i2 = 0;
                    while (i3 < lm6Var.m()) {
                        long j2 = lm6Var.j(i3);
                        long M1 = kh7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = uh3.j(kh7.s1(this.a).P2(j2));
                        }
                        if (jkaVar.getTag() != null && iw3Var.length() > 0 && M1 > 0) {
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
                    tka tkaVar = this.N1;
                    if (tkaVar != null) {
                        r9 = tkaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.w2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < lm6Var.m()) {
                            long j3 = lm6Var.j(i6);
                            long M12 = kh7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = uh3.j(kh7.s1(this.a).P2(j3));
                            }
                            int i8 = i3;
                            if (this.w2 != null && jkaVar.getTag() != null && iw3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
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
                            for (int i11 = 0; i11 < lm6Var.m(); i11++) {
                                long j4 = lm6Var.j(i11);
                                long M13 = kh7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = uh3.j(kh7.s1(this.a).P2(j4));
                                }
                                if (jkaVar.getTag() != null && iw3Var.length() > 0 && M13 > 0) {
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
                rj.Z(this.a, arrayList, i2, new fkc() {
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
                        e97 e97Var;
                        kka kkaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        e97 e97Var2;
                        iea b;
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
                        e97 e97Var3;
                        e97 e97Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        fla flaVar = fla.this;
                        String[] strArr2 = flaVar.F1;
                        jka jkaVar2 = flaVar.i1;
                        kka kkaVar3 = flaVar.j1;
                        HashMap hashMap3 = flaVar.M1;
                        Long l6 = 0L;
                        lm6 lm6Var2 = flaVar.L1;
                        ArrayList arrayList4 = flaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < lm6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = lm6Var2.j(i18);
                                    boolean B2 = kh7.s1(flaVar.a).B2(j8);
                                    jka jkaVar3 = jkaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.f(j8));
                                    if (tL_forumTopic3 != null && B2) {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = uh3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        e97Var3 = new e97(flaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        e97Var3 = null;
                                    }
                                    if (e97Var3 != null) {
                                        e97Var3.p = true;
                                    }
                                    if (jkaVar3.getTag() != null && kkaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        e97Var4 = e97Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        iea b2 = iea.b(charSequence3, j8, e97Var4, e97Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.Q = longValue5;
                                        b2.R = j7;
                                        kea.B(flaVar.a).q0(b2);
                                    } else {
                                        e97Var4 = e97Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    kea B = kea.B(flaVar.a);
                                    e97 e97Var5 = e97Var4;
                                    ArrayList arrayList8 = flaVar.E1;
                                    boolean z11 = !flaVar.z2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, e97Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (lm6Var2.m() == 1) {
                                        rj.q0(p0, r11, flaVar.W1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    jkaVar2 = jkaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) lm6Var2.f(longValue6);
                                lm6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!lm6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (lm6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                flaVar.G0(lm6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            tka tkaVar2 = flaVar.N1;
                            if (tkaVar2 != null) {
                                r12 = tkaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (flaVar.w2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < lm6Var2.m()) {
                                    long j9 = lm6Var2.j(i20);
                                    boolean B22 = kh7.s1(flaVar.a).B2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.f(j9));
                                    if (tL_forumTopic4 != null && B22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = uh3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !B22) {
                                        i16 = i20;
                                        l3 = l2;
                                        e97Var2 = new e97(flaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        e97Var2 = null;
                                    }
                                    if (flaVar.w2 == null) {
                                        if (jkaVar2.getTag() != null && kkaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = iea.b(charSequence2, j9, e97Var2, e97Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = iea.b(strArr[r12], j9, e97Var2, e97Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (jkaVar2.getTag() != null && kkaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            e97 e97Var6 = e97Var2;
                                            e97Var2 = e97Var6;
                                            kea.B(flaVar.a).q0(iea.b(charSequenceArr3[0].toString(), j9, null, e97Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = iea.b(null, j9, e97Var2, e97Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = flaVar.w2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.Q = longValue3;
                                    b.R = j6;
                                    kea.B(flaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < lm6Var2.m()) {
                                    long j10 = lm6Var2.j(i21);
                                    boolean B23 = kh7.s1(flaVar.a).B2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.f(j10));
                                    if (tL_forumTopic5 != null && B23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = uh3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !B23) {
                                        z4 = z16;
                                        c = 0;
                                        e97Var = new e97(flaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        e97Var = null;
                                    }
                                    if (jkaVar2.getTag() != null && kkaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        iea b3 = iea.b(charSequence, j10, e97Var, e97Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            kkaVar2 = kkaVar3;
                                            longValue2 = 0;
                                        } else {
                                            kkaVar2 = kkaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.Q = longValue2;
                                        b3.R = j5;
                                        kea.B(flaVar.a).q0(b3);
                                    } else {
                                        kkaVar2 = kkaVar3;
                                    }
                                    e97 e97Var7 = e97Var;
                                    iea b4 = iea.b(strArr2[r12], j10, e97Var7, e97Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.Q = longValue;
                                    b4.R = j5;
                                    kea.B(flaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    kkaVar3 = kkaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                flaVar.G0(lm6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            flaVar.G0(lm6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.n(i14)), !z3);
                        }
                        vka vkaVar = flaVar.j2;
                        if (vkaVar != null) {
                            vkaVar.o();
                        }
                        flaVar.dismiss();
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
        jka jkaVar = this.i1;
        if (jkaVar.getTag() != null) {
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
        jkaVar.setTag(num);
        kka kkaVar = this.j1;
        if (kkaVar.getEditText().isFocused()) {
            pl.v1(kkaVar.getEditText());
        }
        kkaVar.m(true);
        FrameLayout frameLayout = this.T1;
        jka jkaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            jkaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            jkaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = zoc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = zoc.a;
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
        arrayList.add(ObjectAnimator.ofFloat(jkaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(jkaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(jkaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(jkaVar2, property, f3));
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
                f6 = pl.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new pka(this, z, (byte) 1));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        String str;
        u31 K;
        int i = -this.y2;
        this.y2 = i;
        pl.C3(i, view, null);
        wx0.APP_ERROR.a();
        if (j >= 0) {
            str = bjc.r(kh7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean N3 = kh7.s1(this.a).N3();
        hvb hvbVar = this.H0;
        FrameLayout frameLayout = this.r1;
        if (N3) {
            K = new c41(frameLayout, hvbVar).Q(2131624213, 36, pl.U2(ag6.a0(null, null, 2131743356, str)));
        } else {
            K = new c41(frameLayout, hvbVar).K(2131624213, pl.U2(ag6.a0(null, null, 2131743356, str)), ag6.M0(2131743355, null), new bka(this, (byte) 1));
        }
        K.j();
    }

    public final void O0() {
        hb hbVar;
        jka jkaVar = this.i1;
        if (jkaVar == null) {
            return;
        }
        kka kkaVar = this.j1;
        if (kkaVar != null && kkaVar.o()) {
            kkaVar.getEmojiPaddingShown();
        } else {
            rka rkaVar = this.u2;
            if (rkaVar != null && (hbVar = rkaVar.I) != null && !hbVar.f) {
                Typeface typeface = pl.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + pl.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        jkaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        gka gkaVar;
        int i;
        int i2;
        if (!this.i2) {
            boolean z = this.C2;
            gka gkaVar2 = this.w1;
            gka gkaVar3 = this.x1;
            if (z) {
                gkaVar = gkaVar3;
            } else {
                gkaVar = gkaVar2;
            }
            if (gkaVar.getChildCount() > 0) {
                View childAt = gkaVar.getChildAt(0);
                for (int i3 = 0; i3 < gkaVar.getChildCount(); i3++) {
                    if (gkaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = gkaVar.getChildAt(i3);
                    }
                }
                dd9 dd9Var = (dd9) gkaVar.H(childAt);
                int top = childAt.getTop() - pl.M(8.0f);
                if (top > 0 && dd9Var != null && dd9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && dd9Var != null && dd9Var.b() == 0) {
                    this.B2 = childAt.getTop();
                    I0(false);
                } else {
                    this.B2 = Integer.MAX_VALUE;
                    I0(true);
                    top = i;
                }
                td9 td9Var = this.v1;
                if (td9Var.getVisibility() == 0) {
                    if (td9Var.getChildCount() > 0) {
                        View childAt2 = td9Var.getChildAt(0);
                        for (int i4 = 0; i4 < td9Var.getChildCount(); i4++) {
                            if (td9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = td9Var.getChildAt(i4);
                            }
                        }
                        dd9 dd9Var2 = (dd9) td9Var.H(childAt2);
                        int top2 = childAt2.getTop() - pl.M(8.0f);
                        if (top2 > 0 && dd9Var2 != null && dd9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && dd9Var2 != null && dd9Var2.b() == 0) {
                            this.B2 = childAt2.getTop();
                            I0(false);
                        } else {
                            this.B2 = Integer.MAX_VALUE;
                            I0(true);
                            top2 = i2;
                        }
                        top = pl.W1(td9Var.getAlpha(), top, top2);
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
                    gkaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.k2 + f);
                    this.g2 = i7;
                    gkaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.k2);
                    this.g2 = i8;
                    td9Var.setTopGlowOffset(i8);
                    this.h1.setTranslationY(this.g2 + this.k2);
                    this.H1.setTranslationY(this.g2 + this.k2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void Q0() {
        gta gtaVar = this.q1;
        if (gtaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            gtaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        int size;
        boolean z;
        boolean z2;
        lm6 lm6Var = this.L1;
        if (lm6Var.m() == 0) {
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
        kka kkaVar = this.j1;
        if (tag != null && kkaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < lm6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) lm6Var.n(i2)).id;
            long M1 = kh7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = uh3.j(kh7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, lm6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        bk3 bk3Var = this.k1;
        bk3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bk3Var.i(size, j, z2);
        M0(true);
        kkaVar.setPadding(0, 0, Math.max(pl.M(84.0f), bk3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.r;
        if (i == i3) {
            yka ykaVar = this.B1;
            if (ykaVar != null) {
                ykaVar.E();
            }
            rt7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        kka kkaVar = this.j1;
        if (kkaVar != null) {
            pl.v1(kkaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        rt7.f(this.a).n(this, rt7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            h35 h35Var = this.G2;
            if (h35Var != null) {
                h35Var.a(lvb.v0(lvb.d6, this.H0));
            }
            cy0 cy0Var = this.c;
            if (cy0Var != null) {
                if (pl.B(lvb.v0(lvb.h5, this.H0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.O2) {
                    this.O2 = z;
                    pl.l3(cy0Var, z);
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        kka kkaVar = this.j1;
        if (kkaVar != null && kkaVar.e) {
            kkaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0(boolean z) {
        st4 st4Var = this.p2;
        m7 m7Var = st4Var.r;
        m7 m7Var2 = st4Var.r;
        boolean isEmpty = TextUtils.isEmpty(m7Var.getText());
        gka gkaVar = this.w1;
        gka gkaVar2 = this.x1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !m7Var2.hasFocus()) && !this.D2)) {
            if (this.t2 == null) {
                pl.V3(gkaVar, true, 0.98f, true, true);
                pl.T3(gkaVar2, false);
            }
            z2 = false;
        } else {
            this.r2 = true;
            if (this.t2 == null) {
                pl.V3(gkaVar, false, 0.98f, true, true);
                pl.T3(gkaVar2, true);
            }
        }
        if (this.C2 == z2 && !z) {
            return;
        }
        this.C2 = z2;
        cla claVar = this.D1;
        claVar.f();
        this.B1.f();
        boolean z3 = this.C2;
        int i = this.B2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((g96) gkaVar2.getLayoutManager()).g1(0, -gkaVar2.getPaddingTop());
            } else {
                ((g96) gkaVar2.getLayoutManager()).g1(0, this.B2 - gkaVar2.getPaddingTop());
            }
            claVar.E(m7Var2.getText().toString());
            return;
        }
        v95 v95Var = this.y1;
        if (i == Integer.MAX_VALUE) {
            v95Var.g1(0, 0);
        } else {
            v95Var.g1(0, 0);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        float f;
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            ila ilaVar = null;
            this.t2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof ila) && ((ila) childAt).getCurrentDialog() == dialog.id) {
                    ilaVar = childAt;
                }
            }
            if (ilaVar == null) {
                return;
            }
            axa axaVar = this.s2;
            if (axaVar != null) {
                axaVar.d();
            }
            E0().setVisibility(0);
            st4 st4Var = this.p2;
            st4Var.setVisibility(0);
            m7 m7Var = st4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                m7Var.requestFocus();
                pl.G3(m7Var);
            }
            int[] iArr = new int[2];
            axa axaVar2 = new axa(new zn4(1000.0f));
            bxa bxaVar = new bxa(0.0f);
            bw1 bw1Var = this.W1;
            if (bw1Var != null && bw1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            bxaVar.b(f);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            this.s2 = axaVar2;
            axaVar2.b(new yja(this, ilaVar, iArr, (byte) 0));
            this.s2.a(new gx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public fla(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public fla(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, hvb hvbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, hvbVar);
    }
}
