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
public class tpa extends ry0 implements tw7 {
    public static final int P2 = 0;
    public final ph4 A1;
    public o8 A2;
    public final mpa B1;
    public int B2;
    public final rpa C1;
    public boolean C2;
    public final qpa D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final wt3 F2;
    public final byte G1;
    public final u55 G2;
    public final teb H1;
    public final sm0 H2;
    public final Drawable I1;
    public final sm0 I2;
    public final View[] J1;
    public final sm0 J2;
    public final AnimatorSet[] K1;
    public final jc0 K2;
    public final kp6 L1;
    public final qm0 L2;
    public final HashMap M1;
    public final ym0 M2;
    public final hpa N1;
    public final qm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final yi2 V1;
    public final zv1 W1;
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
    public final xoa i1;
    public boolean i2;
    public final yoa j1;
    public jpa j2;
    public final xk3 k1;
    public float k2;
    public final xoa l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final g19 o1;
    public final fh9 o2;
    public final FrameLayout p1;
    public final ou4 p2;
    public final xxa q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public l1b s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final fpa u2;
    public final bi9 v1;
    public ArrayList v2;
    public final uoa w1;
    public TL_stories.StoryItem w2;
    public final uoa x1;
    public hx5 x2;
    public final jc5 y1;
    public int y2;
    public final jc5 z1;
    public boolean z2;

    public tpa(android.content.Context r35, defpackage.zv1 r36, java.util.ArrayList r37, java.lang.String r38, java.lang.String r39, boolean r40, java.lang.String r41, java.lang.String r42, boolean r43, boolean r44, boolean r45, java.lang.Integer r46, defpackage.k0c r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tpa.<init>(android.content.Context, zv1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, k0c):void");
    }

    public static tpa C0(Context context, fc7 fc7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (fc7Var != null) {
            arrayList = ho4.t(fc7Var);
        } else {
            arrayList = null;
        }
        return new tpa(context, arrayList, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, k0c k0cVar) {
        int i2;
        int u0 = p0c.u0(i, k0cVar);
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
            r1c.R(childAt, p0c.W(u0, i2, i4), null, r1c.M(i), k0cVar);
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        float f;
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            wpa wpaVar = null;
            this.t2 = null;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof wpa) && ((wpa) childAt).getCurrentDialog() == dialog.id) {
                    wpaVar = childAt;
                }
            }
            if (wpaVar == null) {
                return;
            }
            l1b l1bVar = this.s2;
            if (l1bVar != null) {
                l1bVar.d();
            }
            F0().setVisibility(0);
            ou4 ou4Var = this.p2;
            ou4Var.setVisibility(0);
            n7 n7Var = ou4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.I3(n7Var);
            }
            int[] iArr = new int[2];
            l1b l1bVar2 = new l1b(new to4(1000.0f));
            m1b m1bVar = new m1b(0.0f);
            zv1 zv1Var = this.W1;
            if (zv1Var != null && zv1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            m1bVar.b(f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            this.s2 = l1bVar2;
            l1bVar2.b(new moa(this, wpaVar, iArr, (byte) 0));
            this.s2.a(new mx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.b2 != null || this.f2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
                jpa jpaVar = this.j2;
                if ((jpaVar == null || !jpaVar.y0()) && (this.X1 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.X1).I0(new g94((byte) 7, z));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final int D0() {
        uoa uoaVar = this.w1;
        if (uoaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = uoaVar.getChildAt(0);
            lh9 lh9Var = (lh9) uoaVar.J(childAt);
            if (lh9Var != null) {
                int paddingTop = uoaVar.getPaddingTop();
                if (lh9Var.c() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public void E() {
        super.E();
        yoa yoaVar = this.j1;
        if (yoaVar != null) {
            yoaVar.q();
        }
    }

    public final String E0() {
        String str;
        String str2;
        String[] strArr = this.f2;
        hpa hpaVar = this.N1;
        if (hpaVar != null) {
            str2 = strArr[hpaVar.e ? 1 : 0];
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
                zf4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final bi9 F0() {
        if (!this.C2 && !this.D2) {
            return this.w1;
        }
        return this.x1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        bi9 bi9Var = this.v1;
        bi9Var.setPivotX(width);
        bi9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        bi9Var.setScaleX(f3);
        bi9Var.setScaleY(f3);
        bi9Var.setAlpha(f);
        bi9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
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
        bi9Var.getLocationInWindow(iArr);
        float interpolation = a73.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof wpa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < bi9Var.getChildCount(); i2++) {
            View childAt2 = bi9Var.getChildAt(i2);
            if (childAt2 instanceof dqa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((bi9Var.getTranslationY() + y) - view.getY()))));
            }
        }
        this.b.requestLayout();
        F0.invalidate();
    }

    public final void J0(boolean z) {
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
        animatorSetArr[0].addListener(new dpa(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        ppa ppaVar;
        if (dialog instanceof lpa) {
            I0(view);
        } else if (((view instanceof wpa) && ((wpa) view).G) || ((view instanceof d69) && ((d69) view).o0)) {
            O0(dialog.id, view);
        } else {
            bi9 bi9Var = this.v1;
            if (bi9Var.getVisibility() == 8 && (activity = this.X1) != null) {
                boolean y = qi3.y(dialog.id);
                byte b = this.G1;
                if (y) {
                    TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-dialog.id));
                    if (bf2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = pk7.u1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!bf2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = wi6.M0(2131745180, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M03;
                            if (b == 3) {
                                if (bf2.P(10, M0)) {
                                    deVar.U = wi6.M0(2131751040, null);
                                } else {
                                    deVar.U = wi6.M0(2131751041, null);
                                }
                            } else if (b == 2) {
                                if (this.e2) {
                                    deVar.U = wi6.M0(2131746179, null);
                                } else if (bf2.P(10, M0)) {
                                    deVar.U = wi6.M0(2131751048, null);
                                } else {
                                    deVar.U = wi6.M0(2131751049, null);
                                }
                            } else {
                                deVar.U = wi6.M0(2131752408, null);
                            }
                            vu8.z(null, 2131747424, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (qi3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = wi6.M0(2131745180, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M04;
                    if (b == 3) {
                        deVar2.U = wi6.M0(2131743565, null);
                    } else if (b != 0) {
                        deVar2.U = wi6.M0(2131746768, null);
                    } else {
                        deVar2.U = wi6.M0(2131748776, null);
                    }
                    vu8.z(null, 2131747424, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                kp6 kp6Var = this.L1;
                if (kp6Var.h(j) >= 0) {
                    kp6Var.l(dialog.id);
                    this.M1.remove(dialog);
                    if (view instanceof d69) {
                        ((d69) view).v(false, true);
                    } else if (view instanceof wpa) {
                        ((wpa) view).b(false, true);
                    }
                    S0(1);
                } else {
                    TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = pk7.u1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((moc.w(Z1) && (((m = pk7.u1(this.a).j4.m(-Z1.id)) != null && !m.isEmpty()) || !pk7.u1(this.a).j4.f(-Z1.id))) || (qi3.y(dialog.id) && (bf2.c0(M05) || (bf2.p0(M05) && bf2.A(this.a, M05, 24))))) {
                        this.t2 = dialog;
                        this.z1.g1(0, this.g2 - bi9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        bpa bpaVar = new bpa(this, dialog, atomicReference, view);
                        atomicReference.set(new zz8(this, atomicReference, bpaVar, dialog, (byte) 24));
                        xw7 f = xw7.f(this.a);
                        int i = xw7.y5;
                        f.a(bpaVar, i);
                        ArrayList m2 = pk7.u1(this.a).j4.m(-dialog.id);
                        int i2 = this.a;
                        if (m2 != null) {
                            bpaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        pk7.u1(i2).j4.p(-dialog.id);
                        bm.h3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    kp6Var.k(dialog.id, dialog);
                    if (view instanceof d69) {
                        ((d69) view).v(true, true);
                    } else if (view instanceof wpa) {
                        ((wpa) view).b(true, true);
                    }
                    S0(2);
                    long j2 = znc.h(this.a).n;
                    if (this.C2) {
                        mpa mpaVar = this.B1;
                        kp6 kp6Var2 = mpaVar.e;
                        ArrayList arrayList = mpaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) kp6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            mpaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        mpaVar.f();
                        this.r2 = false;
                        ou4 ou4Var = this.p2;
                        ou4Var.r.setText("");
                        z0(false);
                        bm.x1(ou4Var.r);
                    }
                }
                qpa qpaVar = this.D1;
                if (qpaVar != null && (ppaVar = qpaVar.I) != null) {
                    ppaVar.m(0, ppaVar.b());
                }
            }
        }
    }

    @Override
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void L0(final boolean z) {
        int i;
        ?? r9;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            kp6 kp6Var = this.L1;
            int m = kp6Var.m();
            xoa xoaVar = this.i1;
            yoa yoaVar = this.j1;
            boolean z2 = true;
            if (i4 < m) {
                long j = kp6Var.j(i4);
                if (dk.h(getContext(), this.a, j, (xoaVar.getTag() == null || yoaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = yoaVar.getText();
                hx3 hx3Var = yoaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = uz6.e0(this.a).Z(charSequenceArr, true, true);
                yi2 yi2Var = this.V1;
                if (yi2Var != null && yi2Var.a.q) {
                    i = this.S1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i2 = 0;
                    while (i3 < kp6Var.m()) {
                        long j2 = kp6Var.j(i3);
                        long O1 = pk7.u1(this.a).O1(j2);
                        if (O1 <= 0) {
                            O1 = qi3.j(pk7.u1(this.a).Q2(j2));
                        }
                        if (xoaVar.getTag() != null && hx3Var.length() > 0 && O1 > 0) {
                            i2++;
                        }
                        int i5 = (O1 > 0L ? 1 : (O1 == 0L ? 0 : -1));
                        if (i5 > 0) {
                            i2++;
                        }
                        if (i5 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                            arrayList.add(Long.valueOf(j2));
                        }
                        i3++;
                    }
                } else {
                    hpa hpaVar = this.N1;
                    if (hpaVar != null) {
                        r9 = hpaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.w2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < kp6Var.m()) {
                            long j3 = kp6Var.j(i6);
                            long O12 = pk7.u1(this.a).O1(j3);
                            if (O12 <= 0) {
                                O12 = qi3.j(pk7.u1(this.a).Q2(j3));
                            }
                            int i8 = i3;
                            if (this.w2 != null && xoaVar.getTag() != null && hx3Var.length() > 0 && charSequenceArr[i8] != null && O12 > 0) {
                                i7++;
                            }
                            int i9 = (O12 > 0L ? 1 : (O12 == 0L ? 0 : -1));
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
                            for (int i11 = 0; i11 < kp6Var.m(); i11++) {
                                long j4 = kp6Var.j(i11);
                                long O13 = pk7.u1(this.a).O1(j4);
                                if (O13 <= 0) {
                                    O13 = qi3.j(pk7.u1(this.a).Q2(j4));
                                }
                                if (xoaVar.getTag() != null && hx3Var.length() > 0 && O13 > 0) {
                                    i10++;
                                }
                                int i12 = (O13 > 0L ? 1 : (O13 == 0L ? 0 : -1));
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
                dk.Z(this.a, arrayList, i2, new cqc() {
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
                        fc7 fc7Var;
                        yoa yoaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        fc7 fc7Var2;
                        nia b;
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
                        fc7 fc7Var3;
                        fc7 fc7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        tpa tpaVar = tpa.this;
                        String[] strArr2 = tpaVar.F1;
                        xoa xoaVar2 = tpaVar.i1;
                        yoa yoaVar3 = tpaVar.j1;
                        HashMap hashMap3 = tpaVar.M1;
                        Long l6 = 0L;
                        kp6 kp6Var2 = tpaVar.L1;
                        ArrayList arrayList4 = tpaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < kp6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = kp6Var2.j(i18);
                                    boolean C2 = pk7.u1(tpaVar.a).C2(j8);
                                    xoa xoaVar3 = xoaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.f(j8));
                                    if (tL_forumTopic3 != null && C2) {
                                        i17 = i18;
                                        z7 = C2;
                                        j7 = qi3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = C2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        fc7Var3 = new fc7(tpaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        fc7Var3 = null;
                                    }
                                    if (fc7Var3 != null) {
                                        fc7Var3.p = true;
                                    }
                                    if (xoaVar3.getTag() != null && yoaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        fc7Var4 = fc7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        nia b2 = nia.b(charSequence3, j8, fc7Var4, fc7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.S = longValue5;
                                        b2.T = j7;
                                        pia.B(tpaVar.a).q0(b2);
                                    } else {
                                        fc7Var4 = fc7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    pia B = pia.B(tpaVar.a);
                                    fc7 fc7Var5 = fc7Var4;
                                    ArrayList arrayList8 = tpaVar.E1;
                                    boolean z11 = !tpaVar.z2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, fc7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (kp6Var2.m() == 1) {
                                        dk.q0(p0, r11, tpaVar.W1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    xoaVar2 = xoaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) kp6Var2.f(longValue6);
                                kp6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!kp6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (kp6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                tpaVar.H0(kp6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            hpa hpaVar2 = tpaVar.N1;
                            if (hpaVar2 != null) {
                                r12 = hpaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (tpaVar.w2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < kp6Var2.m()) {
                                    long j9 = kp6Var2.j(i20);
                                    boolean C22 = pk7.u1(tpaVar.a).C2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.f(j9));
                                    if (tL_forumTopic4 != null && C22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = qi3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !C22) {
                                        i16 = i20;
                                        l3 = l2;
                                        fc7Var2 = new fc7(tpaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        fc7Var2 = null;
                                    }
                                    if (tpaVar.w2 == null) {
                                        if (xoaVar2.getTag() != null && yoaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = nia.b(charSequence2, j9, fc7Var2, fc7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = nia.b(strArr[r12], j9, fc7Var2, fc7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (xoaVar2.getTag() != null && yoaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            fc7 fc7Var6 = fc7Var2;
                                            fc7Var2 = fc7Var6;
                                            pia.B(tpaVar.a).q0(nia.b(charSequenceArr3[0].toString(), j9, null, fc7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = nia.b(null, j9, fc7Var2, fc7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = tpaVar.w2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.S = longValue3;
                                    b.T = j6;
                                    pia.B(tpaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < kp6Var2.m()) {
                                    long j10 = kp6Var2.j(i21);
                                    boolean C23 = pk7.u1(tpaVar.a).C2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.f(j10));
                                    if (tL_forumTopic5 != null && C23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = qi3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !C23) {
                                        z4 = z16;
                                        c = 0;
                                        fc7Var = new fc7(tpaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        fc7Var = null;
                                    }
                                    if (xoaVar2.getTag() != null && yoaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        nia b3 = nia.b(charSequence, j10, fc7Var, fc7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            yoaVar2 = yoaVar3;
                                            longValue2 = 0;
                                        } else {
                                            yoaVar2 = yoaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.S = longValue2;
                                        b3.T = j5;
                                        pia.B(tpaVar.a).q0(b3);
                                    } else {
                                        yoaVar2 = yoaVar3;
                                    }
                                    fc7 fc7Var7 = fc7Var;
                                    nia b4 = nia.b(strArr2[r12], j10, fc7Var7, fc7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.S = longValue;
                                    b4.T = j5;
                                    pia.B(tpaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    yoaVar3 = yoaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                tpaVar.H0(kp6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            tpaVar.H0(kp6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.n(i14)), !z3);
                        }
                        jpa jpaVar = tpaVar.j2;
                        if (jpaVar != null) {
                            jpaVar.Q();
                        }
                        tpaVar.dismiss();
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
        xoa xoaVar = this.i1;
        if (xoaVar.getTag() != null) {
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
        xoaVar.setTag(num);
        yoa yoaVar = this.j1;
        if (yoaVar.getEditText().isFocused()) {
            bm.x1(yoaVar.getEditText());
        }
        yoaVar.m(true);
        FrameLayout frameLayout = this.T1;
        xoa xoaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            xoaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            xoaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = cvc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = cvc.a;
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
        arrayList.add(ObjectAnimator.ofFloat(xoaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(xoaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(xoaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(xoaVar2, property, f3));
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
        this.u1.addListener(new dpa(this, z, (byte) 1));
        this.u1.start();
    }

    public final void O0(long j, View view) {
        String str;
        b41 K;
        int i = -this.y2;
        this.y2 = i;
        bm.E3(i, view, null);
        cy0.APP_ERROR.a();
        if (j >= 0) {
            str = moc.r(pk7.u1(this.a).Z1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean P3 = pk7.u1(this.a).P3();
        k0c k0cVar = this.H0;
        FrameLayout frameLayout = this.r1;
        if (P3) {
            K = new j41(frameLayout, k0cVar).Q(2131624215, 36, bm.W2(wi6.a0(null, null, 2131743237, str)));
        } else {
            K = new j41(frameLayout, k0cVar).K(2131624215, bm.W2(wi6.a0(null, null, 2131743237, str)), wi6.M0(2131743236, null), new poa(this, (byte) 1));
        }
        K.j();
    }

    public final void P0() {
        kb kbVar;
        xoa xoaVar = this.i1;
        if (xoaVar == null) {
            return;
        }
        yoa yoaVar = this.j1;
        if (yoaVar != null && yoaVar.o()) {
            yoaVar.getEmojiPaddingShown();
        } else {
            fpa fpaVar = this.u2;
            if (fpaVar != null && (kbVar = fpaVar.I) != null && !kbVar.f) {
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
        xoaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void Q0() {
        uoa uoaVar;
        int i;
        int i2;
        if (!this.i2) {
            boolean z = this.C2;
            uoa uoaVar2 = this.w1;
            uoa uoaVar3 = this.x1;
            if (z) {
                uoaVar = uoaVar3;
            } else {
                uoaVar = uoaVar2;
            }
            if (uoaVar.getChildCount() > 0) {
                View childAt = uoaVar.getChildAt(0);
                for (int i3 = 0; i3 < uoaVar.getChildCount(); i3++) {
                    if (uoaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = uoaVar.getChildAt(i3);
                    }
                }
                lh9 lh9Var = (lh9) uoaVar.J(childAt);
                int top = childAt.getTop() - bm.M(8.0f);
                if (top > 0 && lh9Var != null && lh9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && lh9Var != null && lh9Var.b() == 0) {
                    this.B2 = childAt.getTop();
                    J0(false);
                } else {
                    this.B2 = Integer.MAX_VALUE;
                    J0(true);
                    top = i;
                }
                bi9 bi9Var = this.v1;
                if (bi9Var.getVisibility() == 0) {
                    if (bi9Var.getChildCount() > 0) {
                        View childAt2 = bi9Var.getChildAt(0);
                        for (int i4 = 0; i4 < bi9Var.getChildCount(); i4++) {
                            if (bi9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = bi9Var.getChildAt(i4);
                            }
                        }
                        lh9 lh9Var2 = (lh9) bi9Var.J(childAt2);
                        int top2 = childAt2.getTop() - bm.M(8.0f);
                        if (top2 > 0 && lh9Var2 != null && lh9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && lh9Var2 != null && lh9Var2.b() == 0) {
                            this.B2 = childAt2.getTop();
                            J0(false);
                        } else {
                            this.B2 = Integer.MAX_VALUE;
                            J0(true);
                            top2 = i2;
                        }
                        top = bm.Y1(bi9Var.getAlpha(), top, top2);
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
                    uoaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.k2 + f);
                    this.g2 = i7;
                    uoaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.k2);
                    this.g2 = i8;
                    bi9Var.setTopGlowOffset(i8);
                    this.h1.setTranslationY(this.g2 + this.k2);
                    this.H1.setTranslationY(this.g2 + this.k2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void R0() {
        xxa xxaVar = this.q1;
        if (xxaVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            xxaVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        int size;
        boolean z;
        boolean z2;
        kp6 kp6Var = this.L1;
        if (kp6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        if (arrayList == null) {
            size = 1;
        } else {
            size = arrayList.size();
        }
        Object tag = this.i1.getTag();
        yoa yoaVar = this.j1;
        if (tag != null && yoaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < kp6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) kp6Var.n(i2)).id;
            long O1 = pk7.u1(this.a).O1(j2);
            if (O1 <= 0) {
                O1 = qi3.j(pk7.u1(this.a).Q2(j2));
            }
            j += O1;
        }
        int max = Math.max(1, kp6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        xk3 xk3Var = this.k1;
        xk3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        xk3Var.i(size, j, z2);
        N0(true);
        yoaVar.setPadding(0, 0, Math.max(bm.M(84.0f), xk3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.r;
        if (i == i3) {
            mpa mpaVar = this.B1;
            if (mpaVar != null) {
                mpaVar.E();
            }
            xw7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        yoa yoaVar = this.j1;
        if (yoaVar != null) {
            bm.x1(yoaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        xw7.f(this.a).n(this, xw7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            u55 u55Var = this.G2;
            if (u55Var != null) {
                u55Var.a(p0c.u0(p0c.X5, this.H0));
            }
            iy0 iy0Var = this.c;
            if (iy0Var != null) {
                if (bm.B(p0c.u0(p0c.b5, this.H0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.O2) {
                    this.O2 = z;
                    bm.n3(iy0Var, z);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.t2 != null) {
            A0();
            return;
        }
        yoa yoaVar = this.j1;
        if (yoaVar != null && yoaVar.e) {
            yoaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void z0(boolean z) {
        ou4 ou4Var = this.p2;
        n7 n7Var = ou4Var.r;
        n7 n7Var2 = ou4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        uoa uoaVar = this.w1;
        uoa uoaVar2 = this.x1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.D2)) {
            if (this.t2 == null) {
                bm.X3(uoaVar, true, 0.98f, true, true);
                bm.V3(uoaVar2, false);
            }
            z2 = false;
        } else {
            this.r2 = true;
            if (this.t2 == null) {
                bm.X3(uoaVar, false, 0.98f, true, true);
                bm.V3(uoaVar2, true);
            }
        }
        if (this.C2 == z2 && !z) {
            return;
        }
        this.C2 = z2;
        qpa qpaVar = this.D1;
        qpaVar.f();
        this.B1.f();
        boolean z3 = this.C2;
        int i = this.B2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((cc6) uoaVar2.getLayoutManager()).g1(0, -uoaVar2.getPaddingTop());
            } else {
                ((cc6) uoaVar2.getLayoutManager()).g1(0, this.B2 - uoaVar2.getPaddingTop());
            }
            qpaVar.E(n7Var2.getText().toString());
            return;
        }
        jc5 jc5Var = this.y1;
        if (i == Integer.MAX_VALUE) {
            jc5Var.g1(0, 0);
        } else {
            jc5Var.g1(0, 0);
        }
    }

    public void I0(View view) {
    }

    public void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public tpa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public tpa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, k0c k0cVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, k0cVar);
    }
}
