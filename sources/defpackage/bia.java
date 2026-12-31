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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public class bia extends sy0 implements ss7 {
    public static final int S2 = 0;
    public final dha A1;
    public ut5 A2;
    public final va5 B1;
    public int B2;
    public final va5 C1;
    public boolean C2;
    public final ig4 D1;
    public o8 D2;
    public final l72 E1;
    public int E2;
    public final zha F1;
    public boolean F2;
    public final yha G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final ts3 I2;
    public final byte J1;
    public final g45 J2;
    public final r5b K1;
    public final en0 K2;
    public final Drawable L1;
    public final en0 L2;
    public final View[] M1;
    public final en0 M2;
    public final AnimatorSet[] N1;
    public final xc0 N2;
    public final bm6 O1;
    public final cn0 O2;
    public final HashMap P1;
    public final ln0 P2;
    public final qha Q1;
    public final cn0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final xg2 Y1;
    public final wu1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public qxb e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final gha l1;
    public boolean l2;
    public final hha m1;
    public sha m2;
    public final wj3 n1;
    public float n2;
    public final gha o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final ti8 r1;
    public final wa9 r2;
    public final FrameLayout s1;
    public final vs4 s2;
    public final kpa t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public ata v2;
    public final LinearLayout w1;
    public qub w2;
    public AnimatorSet x1;
    public final oha x2;
    public final rb9 y1;
    public ArrayList y2;
    public final dha z1;
    public e0d z2;

    public bia(android.content.Context r34, defpackage.wu1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.wue r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bia.<init>(android.content.Context, wu1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, wue):void");
    }

    public static bia B0(Context context, z77 z77Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (z77Var != null) {
            arrayList = zo6.t(z77Var);
        } else {
            arrayList = null;
        }
        return new bia(context, arrayList, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, wue wueVar) {
        int i2;
        int u0 = ave.u0(i, wueVar);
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
            bwe.R(childAt, ave.W(u0, i2, i4), null, bwe.M(i), wueVar);
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.e2 != null || this.i2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
                sha shaVar = this.m2;
                if ((shaVar == null || !shaVar.I()) && (this.a2 instanceof LaunchActivity)) {
                    qxb qxbVar = this.e2;
                    if (qxbVar != null && qxbVar.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.a2).I0(new v74((byte) 7, z));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public void C() {
        super.C();
        hha hhaVar = this.m1;
        if (hhaVar != null) {
            hhaVar.q();
        }
    }

    public final int C0() {
        dha dhaVar = this.z1;
        if (dhaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = dhaVar.getChildAt(0);
            bb9 bb9Var = (bb9) dhaVar.J(childAt);
            if (bb9Var != null) {
                int paddingTop = dhaVar.getPaddingTop();
                if (bb9Var.c() == 0 && childAt.getTop() >= 0) {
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
        String[] strArr = this.i2;
        qha qhaVar = this.Q1;
        if (qhaVar != null) {
            str2 = strArr[qhaVar.e ? 1 : 0];
        } else {
            qxb qxbVar = this.e2;
            if (qxbVar != null) {
                str = qxbVar.link;
            } else {
                str = null;
            }
            if (str == null) {
                str2 = strArr[0];
            } else {
                str2 = str;
            }
        }
        xg2 xg2Var = this.Y1;
        if (xg2Var != null && xg2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", pm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final rb9 E0() {
        if (!this.F2 && !this.G2) {
            return this.z1;
        }
        return this.A1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        rb9 rb9Var = this.y1;
        rb9Var.setPivotX(width);
        rb9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        rb9Var.setScaleX(f3);
        rb9Var.setScaleY(f3);
        rb9Var.setAlpha(f);
        rb9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        vs4 vs4Var = this.s2;
        vs4Var.setPivotX(vs4Var.getWidth() / 2.0f);
        vs4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        vs4Var.setScaleX(f6);
        vs4Var.setScaleY(f6);
        vs4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-pm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(pm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(pm.M(16.0f) * f5);
        aVar.setAlpha(f);
        rb9Var.getLocationInWindow(iArr);
        float interpolation = t43.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof eia) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < rb9Var.getChildCount(); i2++) {
            View childAt2 = rb9Var.getChildAt(i2);
            if (childAt2 instanceof kia) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((rb9Var.getTranslationY() + y) - view.getY()))));
            }
        }
        this.b.requestLayout();
        E0.invalidate();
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
        animatorSetArr[0].addListener(new mha(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    @Override
    public final int K() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    public final void K0(View view, qub qubVar) {
        Activity activity;
        ArrayList m;
        xha xhaVar;
        if (qubVar instanceof uha) {
            I0(view);
        } else if (((view instanceof eia) && ((eia) view).J) || ((view instanceof f09) && ((f09) view).r0)) {
            O0(qubVar.id, view);
        } else {
            rb9 rb9Var = this.y1;
            if (rb9Var.getVisibility() == 8 && (activity = this.a2) != null) {
                boolean y = nth.y(qubVar.id);
                byte b = this.J1;
                if (y) {
                    iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-qubVar.id));
                    if (gd2.T(O0) && !O0.megagroup) {
                        iqb O02 = gg7.w1(this.a).O0(Long.valueOf(-qubVar.id));
                        if ((!gd2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M0 = rf6.M0(2131745119, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (b == 3) {
                                if (gd2.P(10, O0)) {
                                    bfVar.X = rf6.M0(2131751007, null);
                                } else {
                                    bfVar.X = rf6.M0(2131751008, null);
                                }
                            } else if (b == 2) {
                                if (this.h2) {
                                    bfVar.X = rf6.M0(2131746118, null);
                                } else if (gd2.P(10, O0)) {
                                    bfVar.X = rf6.M0(2131751015, null);
                                } else {
                                    bfVar.X = rf6.M0(2131751016, null);
                                }
                            } else {
                                bfVar.X = rf6.M0(2131752376, null);
                            }
                            qp8.z(null, 2131747363, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (nth.B(qubVar.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M02 = rf6.M0(2131745119, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    if (b == 3) {
                        bfVar2.X = rf6.M0(2131743501, null);
                    } else if (b != 0) {
                        bfVar2.X = rf6.M0(2131746707, null);
                    } else {
                        bfVar2.X = rf6.M0(2131748746, null);
                    }
                    qp8.z(null, 2131747363, alertDialog$Builder2, null);
                    return;
                }
                long j = qubVar.id;
                bm6 bm6Var = this.O1;
                if (bm6Var.h(j) >= 0) {
                    bm6Var.l(qubVar.id);
                    this.P1.remove(qubVar);
                    if (view instanceof f09) {
                        ((f09) view).u(false, true);
                    } else if (view instanceof eia) {
                        ((eia) view).b(false, true);
                    }
                    S0(1);
                } else {
                    s8d b2 = gg7.w1(this.a).b2(Long.valueOf(qubVar.id));
                    iqb O03 = gg7.w1(this.a).O0(Long.valueOf(-qubVar.id));
                    if ((iif.w(b2) && (((m = gg7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !gg7.w1(this.a).m4.f(-b2.id))) || (nth.y(qubVar.id) && (gd2.c0(O03) || (gd2.p0(O03) && gd2.A(this.a, O03, 24))))) {
                        this.w2 = qubVar;
                        this.C1.g1(0, this.j2 - rb9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        kha khaVar = new kha(this, qubVar, atomicReference, view);
                        atomicReference.set(new pu8(this, atomicReference, khaVar, qubVar, (byte) 25));
                        ws7 f = ws7.f(this.a);
                        int i = ws7.z5;
                        f.a(khaVar, i);
                        ArrayList m2 = gg7.w1(this.a).m4.m(-qubVar.id);
                        int i2 = this.a;
                        if (m2 != null) {
                            khaVar.didReceivedNotification(i, i2, Long.valueOf(-qubVar.id));
                            return;
                        }
                        gg7.w1(i2).m4.p(-qubVar.id);
                        pm.i3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    bm6Var.k(qubVar.id, qubVar);
                    if (view instanceof f09) {
                        ((f09) view).u(true, true);
                    } else if (view instanceof eia) {
                        ((eia) view).b(true, true);
                    }
                    S0(2);
                    long j2 = zhf.h(this.a).n;
                    if (this.F2) {
                        l72 l72Var = this.E1;
                        ArrayList arrayList = (ArrayList) l72Var.e;
                        qub qubVar2 = (qub) ((bm6) l72Var.f).f(qubVar.id);
                        if (qubVar2 == null) {
                            ((bm6) l72Var.f).k(qubVar.id, qubVar);
                            arrayList.add(!arrayList.isEmpty(), qubVar);
                        } else if (qubVar2.id != j2) {
                            arrayList.remove(qubVar2);
                            arrayList.add(!arrayList.isEmpty(), qubVar2);
                        }
                        l72Var.f();
                        this.u2 = false;
                        vs4 vs4Var = this.s2;
                        vs4Var.r.setText("");
                        y0(false);
                        pm.x1(vs4Var.r);
                    }
                }
                yha yhaVar = this.G1;
                if (yhaVar != null && (xhaVar = yhaVar.L) != null) {
                    xhaVar.m(0, xhaVar.b());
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
            bm6 bm6Var = this.O1;
            int m = bm6Var.m();
            gha ghaVar = this.l1;
            hha hhaVar = this.m1;
            boolean z2 = true;
            if (i4 < m) {
                long j = bm6Var.j(i4);
                if (sk.h(getContext(), this.a, j, (ghaVar.getTag() == null || hhaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = hhaVar.getText();
                dw3 dw3Var = hhaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = cw6.e0(this.a).Z(charSequenceArr, true, true);
                xg2 xg2Var = this.Y1;
                if (xg2Var != null && xg2Var.a.q) {
                    i = this.V1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i2 = 0;
                    while (i3 < bm6Var.m()) {
                        long j2 = bm6Var.j(i3);
                        long Q1 = gg7.w1(this.a).Q1(j2);
                        if (Q1 <= 0) {
                            Q1 = nth.j(gg7.w1(this.a).R2(j2));
                        }
                        if (ghaVar.getTag() != null && dw3Var.length() > 0 && Q1 > 0) {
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
                    qha qhaVar = this.Q1;
                    if (qhaVar != null) {
                        r9 = qhaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.z2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < bm6Var.m()) {
                            long j3 = bm6Var.j(i6);
                            long Q12 = gg7.w1(this.a).Q1(j3);
                            if (Q12 <= 0) {
                                Q12 = nth.j(gg7.w1(this.a).R2(j3));
                            }
                            int i8 = i3;
                            if (this.z2 != null && ghaVar.getTag() != null && dw3Var.length() > 0 && charSequenceArr[i8] != null && Q12 > 0) {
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
                            for (int i11 = 0; i11 < bm6Var.m(); i11++) {
                                long j4 = bm6Var.j(i11);
                                long Q13 = gg7.w1(this.a).Q1(j4);
                                if (Q13 <= 0) {
                                    Q13 = nth.j(gg7.w1(this.a).R2(j4));
                                }
                                if (ghaVar.getTag() != null && dw3Var.length() > 0 && Q13 > 0) {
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
                sk.Z(this.a, arrayList, i2, new yjf() {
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
                        hha hhaVar2;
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
                        fba d;
                        long longValue3;
                        String charSequence2;
                        ArrayList arrayList2;
                        fyb fybVar;
                        fyb fybVar2;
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
                        bia biaVar = bia.this;
                        String[] strArr2 = biaVar.I1;
                        gha ghaVar2 = biaVar.l1;
                        hha hhaVar3 = biaVar.m1;
                        HashMap hashMap3 = biaVar.P1;
                        Long l6 = 0L;
                        bm6 bm6Var2 = biaVar.O1;
                        ArrayList arrayList4 = biaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < bm6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = bm6Var2.j(i18);
                                    boolean F2 = gg7.w1(biaVar.a).F2(j8);
                                    gha ghaVar3 = ghaVar2;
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
                                    fyb fybVar3 = (fyb) hashMap3.get(bm6Var2.f(j8));
                                    if (fybVar3 != null && F2) {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = nth.n(fybVar3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = F2;
                                        j7 = 0;
                                    }
                                    if (fybVar3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        z77Var3 = new z77(biaVar.a, fybVar3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        z77Var3 = null;
                                    }
                                    if (z77Var3 != null) {
                                        z77Var3.p = true;
                                    }
                                    if (ghaVar3.getTag() != null && hhaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        z77Var4 = z77Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        fba d2 = fba.d(charSequence3, j8, z77Var4, z77Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        d2.S = longValue5;
                                        d2.T = j7;
                                        hba.B(biaVar.a).q0(d2);
                                    } else {
                                        z77Var4 = z77Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    hba B = hba.B(biaVar.a);
                                    z77 z77Var5 = z77Var4;
                                    ArrayList arrayList8 = biaVar.H1;
                                    boolean z11 = !biaVar.C2;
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
                                    if (bm6Var2.m() == 1) {
                                        sk.q0(p0, r11, biaVar.Z1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            fybVar = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    ghaVar2 = ghaVar3;
                                    z9 = z6;
                                    l6 = l5;
                                    arrayList4 = arrayList2;
                                    charSequenceArr3 = charSequenceArr2;
                                } else {
                                    arrayList2 = arrayList4;
                                    fybVar = null;
                                    break;
                                }
                            }
                            int size = arrayList6.size();
                            int i19 = 0;
                            while (i19 < size) {
                                Object obj2 = arrayList6.get(i19);
                                i19++;
                                long longValue6 = ((Long) obj2).longValue();
                                qub qubVar = (qub) bm6Var2.f(longValue6);
                                bm6Var2.l(longValue6);
                                if (qubVar != null) {
                                    hashMap3.remove(qubVar);
                                }
                            }
                            if (!bm6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (bm6Var2.m() == 1) {
                                    fybVar2 = (fyb) hashMap3.get(bm6Var2.n(0));
                                } else {
                                    fybVar2 = fybVar;
                                }
                                biaVar.H0(bm6Var2, size2, fybVar2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            qha qhaVar2 = biaVar.Q1;
                            if (qhaVar2 != null) {
                                r12 = qhaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (biaVar.z2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < bm6Var2.m()) {
                                    long j9 = bm6Var2.j(i20);
                                    boolean F22 = gg7.w1(biaVar.a).F2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    fyb fybVar4 = (fyb) hashMap3.get(bm6Var2.f(j9));
                                    if (fybVar4 != null && F22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = nth.n(fybVar4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (fybVar4 != null && !F22) {
                                        i16 = i20;
                                        l3 = l2;
                                        z77Var2 = new z77(biaVar.a, fybVar4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        z77Var2 = null;
                                    }
                                    if (biaVar.z2 == null) {
                                        if (ghaVar2.getTag() != null && hhaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            d = fba.d(charSequence2, j9, z77Var2, z77Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            d = fba.d(strArr[r12], j9, z77Var2, z77Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (ghaVar2.getTag() != null && hhaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            z77 z77Var6 = z77Var2;
                                            z77Var2 = z77Var6;
                                            hba.B(biaVar.a).q0(fba.d(charSequenceArr3[0].toString(), j9, null, z77Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        d = fba.d(null, j9, z77Var2, z77Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        d.I = biaVar.z2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    d.S = longValue3;
                                    d.T = j6;
                                    hba.B(biaVar.a).q0(d);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < bm6Var2.m()) {
                                    long j10 = bm6Var2.j(i21);
                                    boolean F23 = gg7.w1(biaVar.a).F2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    fyb fybVar5 = (fyb) hashMap3.get(bm6Var2.f(j10));
                                    if (fybVar5 != null && F23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = nth.n(fybVar5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (fybVar5 != null && !F23) {
                                        z4 = z16;
                                        c = 0;
                                        z77Var = new z77(biaVar.a, fybVar5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        z77Var = null;
                                    }
                                    if (ghaVar2.getTag() != null && hhaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        fba d3 = fba.d(charSequence, j10, z77Var, z77Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            hhaVar2 = hhaVar3;
                                            longValue2 = 0;
                                        } else {
                                            hhaVar2 = hhaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        d3.S = longValue2;
                                        d3.T = j5;
                                        hba.B(biaVar.a).q0(d3);
                                    } else {
                                        hhaVar2 = hhaVar3;
                                    }
                                    z77 z77Var7 = z77Var;
                                    fba d4 = fba.d(strArr2[r12], j10, z77Var7, z77Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    d4.S = longValue;
                                    d4.T = j5;
                                    hba.B(biaVar.a).q0(d4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    hhaVar3 = hhaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                biaVar.H0(bm6Var2, 1, (fyb) hashMap3.get(bm6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            biaVar.H0(bm6Var2, 1, (fyb) hashMap3.get(bm6Var2.n(i14)), !z3);
                        }
                        sha shaVar = biaVar.m2;
                        if (shaVar != null) {
                            shaVar.F();
                        }
                        biaVar.dismiss();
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
        gha ghaVar = this.l1;
        if (ghaVar.getTag() != null) {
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
        ghaVar.setTag(num);
        hha hhaVar = this.m1;
        if (hhaVar.getEditText().isFocused()) {
            pm.x1(hhaVar.getEditText());
        }
        hhaVar.m(true);
        FrameLayout frameLayout = this.W1;
        gha ghaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            ghaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            ghaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = fqf.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = fqf.a;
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
        arrayList.add(ObjectAnimator.ofFloat(ghaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(ghaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ghaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ghaVar2, property, f3));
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
                f6 = pm.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new mha(this, z, (byte) 1));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        String str;
        c41 K;
        int i = -this.B2;
        this.B2 = i;
        pm.F3(i, view, null);
        dy0.APP_ERROR.a();
        if (j >= 0) {
            str = iif.r(gg7.w1(this.a).b2(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean R3 = gg7.w1(this.a).R3();
        wue wueVar = this.K0;
        FrameLayout frameLayout = this.u1;
        if (R3) {
            K = new j41(frameLayout, wueVar).Q(2131624228, 36, pm.X2(rf6.a0(null, null, 2131743173, str)));
        } else {
            K = new j41(frameLayout, wueVar).K(2131624228, pm.X2(rf6.a0(null, null, 2131743173, str)), rf6.M0(2131743172, null), new yga(this, (byte) 1));
        }
        K.j();
    }

    public final void P0() {
        kb kbVar;
        gha ghaVar = this.l1;
        if (ghaVar == null) {
            return;
        }
        hha hhaVar = this.m1;
        if (hhaVar != null && hhaVar.o()) {
            hhaVar.getEmojiPaddingShown();
        } else {
            oha ohaVar = this.x2;
            if (ohaVar != null && (kbVar = ohaVar.L) != null && !kbVar.f) {
                Typeface typeface = pm.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + pm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        ghaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        dha dhaVar;
        int i;
        int i2;
        if (!this.l2) {
            boolean z = this.F2;
            dha dhaVar2 = this.z1;
            dha dhaVar3 = this.A1;
            if (z) {
                dhaVar = dhaVar3;
            } else {
                dhaVar = dhaVar2;
            }
            if (dhaVar.getChildCount() > 0) {
                View childAt = dhaVar.getChildAt(0);
                for (int i3 = 0; i3 < dhaVar.getChildCount(); i3++) {
                    if (dhaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = dhaVar.getChildAt(i3);
                    }
                }
                bb9 bb9Var = (bb9) dhaVar.J(childAt);
                int top = childAt.getTop() - pm.M(8.0f);
                if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && bb9Var != null && bb9Var.b() == 0) {
                    this.E2 = childAt.getTop();
                    J0(false);
                } else {
                    this.E2 = Integer.MAX_VALUE;
                    J0(true);
                    top = i;
                }
                rb9 rb9Var = this.y1;
                if (rb9Var.getVisibility() == 0) {
                    if (rb9Var.getChildCount() > 0) {
                        View childAt2 = rb9Var.getChildAt(0);
                        for (int i4 = 0; i4 < rb9Var.getChildCount(); i4++) {
                            if (rb9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = rb9Var.getChildAt(i4);
                            }
                        }
                        bb9 bb9Var2 = (bb9) rb9Var.J(childAt2);
                        int top2 = childAt2.getTop() - pm.M(8.0f);
                        if (top2 > 0 && bb9Var2 != null && bb9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && bb9Var2 != null && bb9Var2.b() == 0) {
                            this.E2 = childAt2.getTop();
                            J0(false);
                        } else {
                            this.E2 = Integer.MAX_VALUE;
                            J0(true);
                            top2 = i2;
                        }
                        top = pm.Y1(rb9Var.getAlpha(), top, top2);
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
                    dhaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.n2 + f);
                    this.j2 = i7;
                    dhaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.n2);
                    this.j2 = i8;
                    rb9Var.setTopGlowOffset(i8);
                    this.k1.setTranslationY(this.j2 + this.n2);
                    this.K1.setTranslationY(this.j2 + this.n2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void R0() {
        kpa kpaVar = this.t1;
        if (kpaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            kpaVar.l(D0, false);
        }
    }

    public final void S0(int i) {
        int size;
        boolean z;
        boolean z2;
        bm6 bm6Var = this.O1;
        if (bm6Var.m() == 0) {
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
        hha hhaVar = this.m1;
        if (tag != null && hhaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
            long j2 = ((qub) bm6Var.n(i2)).id;
            long Q1 = gg7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = nth.j(gg7.w1(this.a).R2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, bm6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        wj3 wj3Var = this.n1;
        wj3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wj3Var.i(size, j, z2);
        N0(true);
        hhaVar.setPadding(0, 0, Math.max(pm.M(84.0f), wj3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.r;
        if (i == i3) {
            l72 l72Var = this.E1;
            if (l72Var != null) {
                l72Var.E();
            }
            ws7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        hha hhaVar = this.m1;
        if (hhaVar != null) {
            pm.x1(hhaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        ws7.f(this.a).n(this, ws7.r);
    }

    @Override
    public final void l0() {
        boolean z;
        try {
            super.l0();
            g45 g45Var = this.J2;
            if (g45Var != null) {
                g45Var.a(ave.u0(ave.X5, this.K0));
            }
            jy0 jy0Var = this.c;
            if (jy0Var != null) {
                if (pm.B(ave.u0(ave.b5, this.K0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.R2) {
                    this.R2 = z;
                    pm.o3(jy0Var, z);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.w2 != null) {
            z0();
            return;
        }
        hha hhaVar = this.m1;
        if (hhaVar != null && hhaVar.e) {
            hhaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0(boolean z) {
        vs4 vs4Var = this.s2;
        n7 n7Var = vs4Var.r;
        n7 n7Var2 = vs4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        dha dhaVar = this.z1;
        dha dhaVar2 = this.A1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.G2)) {
            if (this.w2 == null) {
                pm.Y3(dhaVar, true, 0.98f, true, true);
                pm.W3(dhaVar2, false);
            }
            z2 = false;
        } else {
            this.u2 = true;
            if (this.w2 == null) {
                pm.Y3(dhaVar, false, 0.98f, true, true);
                pm.W3(dhaVar2, true);
            }
        }
        if (this.F2 == z2 && !z) {
            return;
        }
        this.F2 = z2;
        yha yhaVar = this.G1;
        yhaVar.f();
        this.E1.f();
        boolean z3 = this.F2;
        int i = this.E2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((l86) dhaVar2.getLayoutManager()).g1(0, -dhaVar2.getPaddingTop());
            } else {
                ((l86) dhaVar2.getLayoutManager()).g1(0, this.E2 - dhaVar2.getPaddingTop());
            }
            yhaVar.E(n7Var2.getText().toString());
            return;
        }
        va5 va5Var = this.B1;
        if (i == Integer.MAX_VALUE) {
            va5Var.g1(0, 0);
        } else {
            va5Var.g1(0, 0);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        float f;
        qub qubVar = this.w2;
        if (qubVar != null) {
            eia eiaVar = null;
            this.w2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof eia) && ((eia) childAt).getCurrentDialog() == qubVar.id) {
                    eiaVar = childAt;
                }
            }
            if (eiaVar == null) {
                return;
            }
            ata ataVar = this.v2;
            if (ataVar != null) {
                ataVar.d();
            }
            E0().setVisibility(0);
            vs4 vs4Var = this.s2;
            vs4Var.setVisibility(0);
            n7 n7Var = vs4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                pm.J3(n7Var);
            }
            int[] iArr = new int[2];
            ata ataVar2 = new ata(new dn4(1000.0f));
            bta btaVar = new bta(0.0f);
            wu1 wu1Var = this.Z1;
            if (wu1Var != null && wu1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            btaVar.b(f);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            this.v2 = ataVar2;
            ataVar2.b(new vga(this, eiaVar, iArr, (byte) 0));
            this.v2.a(new nx0(this, (byte) 11));
            this.v2.h();
        }
    }

    public void I0(View view) {
    }

    public void H0(bm6 bm6Var, int i, fyb fybVar, boolean z) {
    }

    public bia(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public bia(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, wue wueVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, wueVar);
    }
}
