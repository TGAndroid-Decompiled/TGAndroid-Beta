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
public class jwa extends h01 implements r28 {
    public static final int S2 = 0;
    public final kva A1;
    public x26 A2;
    public final wh5 B1;
    public int B2;
    public final wh5 C1;
    public boolean C2;
    public final jm4 D1;
    public o8 D2;
    public final cwa E1;
    public int E2;
    public final hwa F1;
    public boolean F2;
    public final gwa G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final ox3 I2;
    public final byte J1;
    public final fb5 J2;
    public final plb K1;
    public final jo0 K2;
    public final Drawable L1;
    public final jo0 L2;
    public final View[] M1;
    public final jo0 M2;
    public final AnimatorSet[] N1;
    public final ud0 N2;
    public final jv6 O1;
    public final ho0 O2;
    public final HashMap P1;
    public final qo0 P2;
    public final xva Q1;
    public final ho0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final dl2 Y1;
    public final wx1 Z1;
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
    public final nva l1;
    public boolean l2;
    public final ova m1;
    public zva m2;
    public final oo3 n1;
    public float n2;
    public final nva o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final a79 r1;
    public final zm9 r2;
    public final FrameLayout s1;
    public final mz4 s2;
    public final q4b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public h8b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final vva x2;
    public final un9 y1;
    public ArrayList y2;
    public final kva z1;
    public TL_stories.StoryItem z2;

    public jwa(android.content.Context r34, defpackage.wx1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.z6c r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jwa.<init>(android.content.Context, wx1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, z6c):void");
    }

    public static jwa C0(Context context, qh7 qh7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (qh7Var != null) {
            arrayList = jz6.s(qh7Var);
        } else {
            arrayList = null;
        }
        return new jwa(context, arrayList, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, z6c z6cVar) {
        int i2;
        int u0 = d7c.u0(i, z6cVar);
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
            f8c.R(childAt, d7c.W(u0, i2, i4), null, f8c.M(i), z6cVar);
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
            mwa mwaVar = null;
            this.w2 = null;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof mwa) && ((mwa) childAt).getCurrentDialog() == dialog.id) {
                    mwaVar = childAt;
                }
            }
            if (mwaVar == null) {
                return;
            }
            h8b h8bVar = this.v2;
            if (h8bVar != null) {
                h8bVar.d();
            }
            F0().setVisibility(0);
            mz4 mz4Var = this.s2;
            mz4Var.setVisibility(0);
            n7 n7Var = mz4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                cn.I3(n7Var);
            }
            int[] iArr = new int[2];
            h8b h8bVar2 = new h8b(new rt4(1000.0f));
            i8b i8bVar = new i8b(0.0f);
            wx1 wx1Var = this.Z1;
            if (wx1Var != null && wx1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            i8bVar.b(f);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            this.v2 = h8bVar2;
            h8bVar2.b(new cva(this, mwaVar, iArr, (byte) 0));
            this.v2.a(new cz0(this, (byte) 11));
            this.v2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.e2 != null || this.i2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
                zva zvaVar = this.m2;
                if ((zvaVar == null || !zvaVar.p0()) && (this.a2 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.a2).I0(new pd4((byte) 7, z));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public void D() {
        super.D();
        ova ovaVar = this.m1;
        if (ovaVar != null) {
            ovaVar.q();
        }
    }

    public final int D0() {
        kva kvaVar = this.z1;
        if (kvaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = kvaVar.getChildAt(0);
            en9 en9Var = (en9) kvaVar.J(childAt);
            if (en9Var != null) {
                int paddingTop = kvaVar.getPaddingTop();
                if (en9Var.c() == 0 && childAt.getTop() >= 0) {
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
        xva xvaVar = this.Q1;
        if (xvaVar != null) {
            str2 = strArr[xvaVar.e ? 1 : 0];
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
        dl2 dl2Var = this.Y1;
        if (dl2Var != null && dl2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", cn.o0(this.V1)).build().toString();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final un9 F0() {
        if (!this.F2 && !this.G2) {
            return this.z1;
        }
        return this.A1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        un9 un9Var = this.y1;
        un9Var.setPivotX(width);
        un9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        un9Var.setScaleX(f3);
        un9Var.setScaleY(f3);
        un9Var.setAlpha(f);
        un9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        mz4 mz4Var = this.s2;
        mz4Var.setPivotX(mz4Var.getWidth() / 2.0f);
        mz4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        mz4Var.setScaleX(f6);
        mz4Var.setScaleY(f6);
        mz4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-cn.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(cn.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(cn.M(16.0f) * f5);
        aVar.setAlpha(f);
        un9Var.getLocationInWindow(iArr);
        float interpolation = k93.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof mwa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < un9Var.getChildCount(); i2++) {
            View childAt2 = un9Var.getChildAt(i2);
            if (childAt2 instanceof twa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((un9Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new tva(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        fwa fwaVar;
        if (dialog instanceof bwa) {
            I0(view);
        } else if (((view instanceof mwa) && ((mwa) view).J) || ((view instanceof ub9) && ((ub9) view).r0)) {
            O0(dialog.id, view);
        } else {
            un9 un9Var = this.y1;
            if (un9Var.getVisibility() == 8 && (activity = this.a2) != null) {
                boolean y = im3.y(dialog.id);
                byte b = this.J1;
                if (y) {
                    TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-dialog.id));
                    if (fh2.T(O0) && !O0.megagroup) {
                        TLRPC.Chat O02 = cq7.w1(this.a).O0(Long.valueOf(-dialog.id));
                        if ((!fh2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M0 = uo6.M0(2131745152, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (b == 3) {
                                if (fh2.P(10, O0)) {
                                    efVar.X = uo6.M0(2131751007, null);
                                } else {
                                    efVar.X = uo6.M0(2131751008, null);
                                }
                            } else if (b == 2) {
                                if (this.h2) {
                                    efVar.X = uo6.M0(2131746151, null);
                                } else if (fh2.P(10, O0)) {
                                    efVar.X = uo6.M0(2131751015, null);
                                } else {
                                    efVar.X = uo6.M0(2131751016, null);
                                }
                            } else {
                                efVar.X = uo6.M0(2131752376, null);
                            }
                            k09.z(null, 2131747396, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (im3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M02 = uo6.M0(2131745152, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    if (b == 3) {
                        efVar2.X = uo6.M0(2131743537, null);
                    } else if (b != 0) {
                        efVar2.X = uo6.M0(2131746740, null);
                    } else {
                        efVar2.X = uo6.M0(2131748746, null);
                    }
                    k09.z(null, 2131747396, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                jv6 jv6Var = this.O1;
                if (jv6Var.h(j) >= 0) {
                    jv6Var.l(dialog.id);
                    this.P1.remove(dialog);
                    if (view instanceof ub9) {
                        ((ub9) view).u(false, true);
                    } else if (view instanceof mwa) {
                        ((mwa) view).b(false, true);
                    }
                    S0(1);
                } else {
                    TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(dialog.id));
                    TLRPC.Chat O03 = cq7.w1(this.a).O0(Long.valueOf(-dialog.id));
                    if ((lvc.w(b2) && (((m = cq7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !cq7.w1(this.a).m4.f(-b2.id))) || (im3.y(dialog.id) && (fh2.c0(O03) || (fh2.p0(O03) && fh2.A(this.a, O03, 24))))) {
                        this.w2 = dialog;
                        this.C1.g1(0, this.j2 - un9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        rva rvaVar = new rva(this, dialog, atomicReference, view);
                        atomicReference.set(new r59(this, atomicReference, rvaVar, dialog, (byte) 25));
                        v28 f = v28.f(this.a);
                        int i = v28.z5;
                        f.a(rvaVar, i);
                        ArrayList m2 = cq7.w1(this.a).m4.m(-dialog.id);
                        int i2 = this.a;
                        if (m2 != null) {
                            rvaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        cq7.w1(i2).m4.p(-dialog.id);
                        cn.h3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    jv6Var.k(dialog.id, dialog);
                    if (view instanceof ub9) {
                        ((ub9) view).u(true, true);
                    } else if (view instanceof mwa) {
                        ((mwa) view).b(true, true);
                    }
                    S0(2);
                    long j2 = yuc.h(this.a).n;
                    if (this.F2) {
                        cwa cwaVar = this.E1;
                        jv6 jv6Var2 = cwaVar.e;
                        ArrayList arrayList = cwaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) jv6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            cwaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        cwaVar.f();
                        this.u2 = false;
                        mz4 mz4Var = this.s2;
                        mz4Var.r.setText("");
                        z0(false);
                        cn.x1(mz4Var.r);
                    }
                }
                gwa gwaVar = this.G1;
                if (gwaVar != null && (fwaVar = gwaVar.L) != null) {
                    fwaVar.m(0, fwaVar.b());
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
            jv6 jv6Var = this.O1;
            int m = jv6Var.m();
            nva nvaVar = this.l1;
            ova ovaVar = this.m1;
            boolean z2 = true;
            if (i4 < m) {
                long j = jv6Var.j(i4);
                if (el.h(getContext(), this.a, j, (nvaVar.getTag() == null || ovaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = ovaVar.getText();
                y04 y04Var = ovaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = i57.e0(this.a).Z(charSequenceArr, true, true);
                dl2 dl2Var = this.Y1;
                if (dl2Var != null && dl2Var.a.q) {
                    i = this.V1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i2 = 0;
                    while (i3 < jv6Var.m()) {
                        long j2 = jv6Var.j(i3);
                        long Q1 = cq7.w1(this.a).Q1(j2);
                        if (Q1 <= 0) {
                            Q1 = im3.j(cq7.w1(this.a).T2(j2));
                        }
                        if (nvaVar.getTag() != null && y04Var.length() > 0 && Q1 > 0) {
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
                    xva xvaVar = this.Q1;
                    if (xvaVar != null) {
                        r9 = xvaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.z2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < jv6Var.m()) {
                            long j3 = jv6Var.j(i6);
                            long Q12 = cq7.w1(this.a).Q1(j3);
                            if (Q12 <= 0) {
                                Q12 = im3.j(cq7.w1(this.a).T2(j3));
                            }
                            int i8 = i3;
                            if (this.z2 != null && nvaVar.getTag() != null && y04Var.length() > 0 && charSequenceArr[i8] != null && Q12 > 0) {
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
                            for (int i11 = 0; i11 < jv6Var.m(); i11++) {
                                long j4 = jv6Var.j(i11);
                                long Q13 = cq7.w1(this.a).Q1(j4);
                                if (Q13 <= 0) {
                                    Q13 = im3.j(cq7.w1(this.a).T2(j4));
                                }
                                if (nvaVar.getTag() != null && y04Var.length() > 0 && Q13 > 0) {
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
                el.Z(this.a, arrayList, i2, new cxc() {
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
                        qh7 qh7Var;
                        ova ovaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        qh7 qh7Var2;
                        cpa b;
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
                        qh7 qh7Var3;
                        qh7 qh7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        jwa jwaVar = jwa.this;
                        String[] strArr2 = jwaVar.I1;
                        nva nvaVar2 = jwaVar.l1;
                        ova ovaVar3 = jwaVar.m1;
                        HashMap hashMap3 = jwaVar.P1;
                        Long l6 = 0L;
                        jv6 jv6Var2 = jwaVar.O1;
                        ArrayList arrayList4 = jwaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < jv6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = jv6Var2.j(i18);
                                    boolean F2 = cq7.w1(jwaVar.a).F2(j8);
                                    nva nvaVar3 = nvaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.f(j8));
                                    if (tL_forumTopic3 != null && F2) {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = im3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        qh7Var3 = new qh7(jwaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        qh7Var3 = null;
                                    }
                                    if (qh7Var3 != null) {
                                        qh7Var3.p = true;
                                    }
                                    if (nvaVar3.getTag() != null && ovaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        qh7Var4 = qh7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        cpa b2 = cpa.b(charSequence3, j8, qh7Var4, qh7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.S = longValue5;
                                        b2.T = j7;
                                        epa.B(jwaVar.a).q0(b2);
                                    } else {
                                        qh7Var4 = qh7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    epa B = epa.B(jwaVar.a);
                                    qh7 qh7Var5 = qh7Var4;
                                    ArrayList arrayList8 = jwaVar.H1;
                                    boolean z11 = !jwaVar.C2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, qh7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (jv6Var2.m() == 1) {
                                        el.q0(p0, r11, jwaVar.Z1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    nvaVar2 = nvaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var2.f(longValue6);
                                jv6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!jv6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (jv6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                jwaVar.H0(jv6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            xva xvaVar2 = jwaVar.Q1;
                            if (xvaVar2 != null) {
                                r12 = xvaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (jwaVar.z2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < jv6Var2.m()) {
                                    long j9 = jv6Var2.j(i20);
                                    boolean F22 = cq7.w1(jwaVar.a).F2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.f(j9));
                                    if (tL_forumTopic4 != null && F22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = im3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !F22) {
                                        i16 = i20;
                                        l3 = l2;
                                        qh7Var2 = new qh7(jwaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        qh7Var2 = null;
                                    }
                                    if (jwaVar.z2 == null) {
                                        if (nvaVar2.getTag() != null && ovaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = cpa.b(charSequence2, j9, qh7Var2, qh7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = cpa.b(strArr[r12], j9, qh7Var2, qh7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (nvaVar2.getTag() != null && ovaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            qh7 qh7Var6 = qh7Var2;
                                            qh7Var2 = qh7Var6;
                                            epa.B(jwaVar.a).q0(cpa.b(charSequenceArr3[0].toString(), j9, null, qh7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = cpa.b(null, j9, qh7Var2, qh7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = jwaVar.z2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.S = longValue3;
                                    b.T = j6;
                                    epa.B(jwaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < jv6Var2.m()) {
                                    long j10 = jv6Var2.j(i21);
                                    boolean F23 = cq7.w1(jwaVar.a).F2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.f(j10));
                                    if (tL_forumTopic5 != null && F23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = im3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !F23) {
                                        z4 = z16;
                                        c = 0;
                                        qh7Var = new qh7(jwaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        qh7Var = null;
                                    }
                                    if (nvaVar2.getTag() != null && ovaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        cpa b3 = cpa.b(charSequence, j10, qh7Var, qh7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            ovaVar2 = ovaVar3;
                                            longValue2 = 0;
                                        } else {
                                            ovaVar2 = ovaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.S = longValue2;
                                        b3.T = j5;
                                        epa.B(jwaVar.a).q0(b3);
                                    } else {
                                        ovaVar2 = ovaVar3;
                                    }
                                    qh7 qh7Var7 = qh7Var;
                                    cpa b4 = cpa.b(strArr2[r12], j10, qh7Var7, qh7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.S = longValue;
                                    b4.T = j5;
                                    epa.B(jwaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    ovaVar3 = ovaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                jwaVar.H0(jv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            jwaVar.H0(jv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.n(i14)), !z3);
                        }
                        zva zvaVar = jwaVar.m2;
                        if (zvaVar != null) {
                            zvaVar.J();
                        }
                        jwaVar.dismiss();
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
        nva nvaVar = this.l1;
        if (nvaVar.getTag() != null) {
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
        nvaVar.setTag(num);
        ova ovaVar = this.m1;
        if (ovaVar.getEditText().isFocused()) {
            cn.x1(ovaVar.getEditText());
        }
        ovaVar.m(true);
        FrameLayout frameLayout = this.W1;
        nva nvaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            nvaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            nvaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = b3d.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = b3d.a;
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
        arrayList.add(ObjectAnimator.ofFloat(nvaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(nvaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(nvaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(nvaVar2, property, f3));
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
        this.x1.addListener(new tva(this, z, (byte) 1));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        String str;
        u51 K;
        int i = -this.B2;
        this.B2 = i;
        cn.E3(i, view, null);
        sz0.APP_ERROR.a();
        if (j >= 0) {
            str = lvc.r(cq7.w1(this.a).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean S3 = cq7.w1(this.a).S3();
        z6c z6cVar = this.K0;
        FrameLayout frameLayout = this.u1;
        if (S3) {
            K = new b61(frameLayout, z6cVar).Q(2131624228, 36, cn.W2(uo6.a0(null, null, 2131743209, str)));
        } else {
            K = new b61(frameLayout, z6cVar).K(2131624228, cn.W2(uo6.a0(null, null, 2131743209, str)), uo6.M0(2131743208, null), new fva(this, (byte) 1));
        }
        K.j();
    }

    public final void P0() {
        kb kbVar;
        nva nvaVar = this.l1;
        if (nvaVar == null) {
            return;
        }
        ova ovaVar = this.m1;
        if (ovaVar != null && ovaVar.o()) {
            ovaVar.getEmojiPaddingShown();
        } else {
            vva vvaVar = this.x2;
            if (vvaVar != null && (kbVar = vvaVar.L) != null && !kbVar.f) {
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
        nvaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        kva kvaVar;
        int i;
        int i2;
        if (!this.l2) {
            boolean z = this.F2;
            kva kvaVar2 = this.z1;
            kva kvaVar3 = this.A1;
            if (z) {
                kvaVar = kvaVar3;
            } else {
                kvaVar = kvaVar2;
            }
            if (kvaVar.getChildCount() > 0) {
                View childAt = kvaVar.getChildAt(0);
                for (int i3 = 0; i3 < kvaVar.getChildCount(); i3++) {
                    if (kvaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = kvaVar.getChildAt(i3);
                    }
                }
                en9 en9Var = (en9) kvaVar.J(childAt);
                int top = childAt.getTop() - cn.M(8.0f);
                if (top > 0 && en9Var != null && en9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && en9Var != null && en9Var.b() == 0) {
                    this.E2 = childAt.getTop();
                    J0(false);
                } else {
                    this.E2 = Integer.MAX_VALUE;
                    J0(true);
                    top = i;
                }
                un9 un9Var = this.y1;
                if (un9Var.getVisibility() == 0) {
                    if (un9Var.getChildCount() > 0) {
                        View childAt2 = un9Var.getChildAt(0);
                        for (int i4 = 0; i4 < un9Var.getChildCount(); i4++) {
                            if (un9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = un9Var.getChildAt(i4);
                            }
                        }
                        en9 en9Var2 = (en9) un9Var.J(childAt2);
                        int top2 = childAt2.getTop() - cn.M(8.0f);
                        if (top2 > 0 && en9Var2 != null && en9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && en9Var2 != null && en9Var2.b() == 0) {
                            this.E2 = childAt2.getTop();
                            J0(false);
                        } else {
                            this.E2 = Integer.MAX_VALUE;
                            J0(true);
                            top2 = i2;
                        }
                        top = cn.Y1(un9Var.getAlpha(), top, top2);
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
                    kvaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.n2 + f);
                    this.j2 = i7;
                    kvaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.n2);
                    this.j2 = i8;
                    un9Var.setTopGlowOffset(i8);
                    this.k1.setTranslationY(this.j2 + this.n2);
                    this.K1.setTranslationY(this.j2 + this.n2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void R0() {
        q4b q4bVar = this.t1;
        if (q4bVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            q4bVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        int size;
        boolean z;
        boolean z2;
        jv6 jv6Var = this.O1;
        if (jv6Var.m() == 0) {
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
        ova ovaVar = this.m1;
        if (tag != null && ovaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < jv6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) jv6Var.n(i2)).id;
            long Q1 = cq7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = im3.j(cq7.w1(this.a).T2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, jv6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        oo3 oo3Var = this.n1;
        oo3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        oo3Var.i(size, j, z2);
        N0(true);
        ovaVar.setPadding(0, 0, Math.max(cn.M(84.0f), oo3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.r;
        if (i == i3) {
            cwa cwaVar = this.E1;
            if (cwaVar != null) {
                cwaVar.E();
            }
            v28.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        ova ovaVar = this.m1;
        if (ovaVar != null) {
            cn.x1(ovaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        v28.f(this.a).n(this, v28.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            fb5 fb5Var = this.J2;
            if (fb5Var != null) {
                fb5Var.a(d7c.u0(d7c.X5, this.K0));
            }
            yz0 yz0Var = this.c;
            if (yz0Var != null) {
                if (cn.B(d7c.u0(d7c.b5, this.K0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.R2) {
                    this.R2 = z;
                    cn.n3(yz0Var, z);
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        ova ovaVar = this.m1;
        if (ovaVar != null && ovaVar.e) {
            ovaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void z0(boolean z) {
        mz4 mz4Var = this.s2;
        n7 n7Var = mz4Var.r;
        n7 n7Var2 = mz4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        kva kvaVar = this.z1;
        kva kvaVar2 = this.A1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.G2)) {
            if (this.w2 == null) {
                cn.X3(kvaVar, true, 0.98f, true, true);
                cn.V3(kvaVar2, false);
            }
            z2 = false;
        } else {
            this.u2 = true;
            if (this.w2 == null) {
                cn.X3(kvaVar, false, 0.98f, true, true);
                cn.V3(kvaVar2, true);
            }
        }
        if (this.F2 == z2 && !z) {
            return;
        }
        this.F2 = z2;
        gwa gwaVar = this.G1;
        gwaVar.f();
        this.E1.f();
        boolean z3 = this.F2;
        int i = this.E2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((bi6) kvaVar2.getLayoutManager()).g1(0, -kvaVar2.getPaddingTop());
            } else {
                ((bi6) kvaVar2.getLayoutManager()).g1(0, this.E2 - kvaVar2.getPaddingTop());
            }
            gwaVar.E(n7Var2.getText().toString());
            return;
        }
        wh5 wh5Var = this.B1;
        if (i == Integer.MAX_VALUE) {
            wh5Var.g1(0, 0);
        } else {
            wh5Var.g1(0, 0);
        }
    }

    public void I0(View view) {
    }

    public void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public jwa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public jwa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, z6c z6cVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, z6cVar);
    }
}
