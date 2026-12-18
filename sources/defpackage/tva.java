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
public class tva extends jz0 implements r18 {
    public static final int S2 = 0;
    public final uua A1;
    public u16 A2;
    public final tg5 B1;
    public int B2;
    public final tg5 C1;
    public boolean C2;
    public final hl4 D1;
    public o8 D2;
    public final mva E1;
    public int E2;
    public final rva F1;
    public boolean F2;
    public final qva G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final jw3 I2;
    public final byte J1;
    public final y95 J2;
    public final rkb K1;
    public final jn0 K2;
    public final Drawable L1;
    public final jn0 L2;
    public final View[] M1;
    public final jn0 M2;
    public final AnimatorSet[] N1;
    public final uc0 N2;
    public final cu6 O1;
    public final hn0 O2;
    public final HashMap P1;
    public final rn0 P2;
    public final hva Q1;
    public final hn0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ck2 Y1;
    public final zw1 Z1;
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
    public final xua l1;
    public boolean l2;
    public final yua m1;
    public jva m2;
    public final ln3 n1;
    public float n2;
    public final xua o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final l69 r1;
    public final fm9 r2;
    public final FrameLayout s1;
    public final ky4 s2;
    public final t3b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public j7b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final fva x2;
    public final bn9 y1;
    public ArrayList y2;
    public final uua z1;
    public TL_stories.StoryItem z2;

    public tva(android.content.Context r33, defpackage.zw1 r34, java.util.ArrayList r35, java.lang.String r36, java.lang.String r37, boolean r38, java.lang.String r39, java.lang.String r40, boolean r41, boolean r42, boolean r43, java.lang.Integer r44, defpackage.f6c r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tva.<init>(android.content.Context, zw1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, f6c):void");
    }

    public static tva B0(Context context, ug7 ug7Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (ug7Var != null) {
            arrayList = ny6.r(ug7Var);
        } else {
            arrayList = null;
        }
        return new tva(context, arrayList, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, f6c f6cVar) {
        int i2;
        int u0 = j6c.u0(i, f6cVar);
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
            m7c.R(childAt, j6c.V(u0, i2, i4), null, m7c.M(i), f6cVar);
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.e2 != null || this.i2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
                jva jvaVar = this.m2;
                if ((jvaVar == null || !jvaVar.r0()) && (this.a2 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.a2).H0(new mc4((byte) 7, z));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public void C() {
        super.C();
        yua yuaVar = this.m1;
        if (yuaVar != null) {
            yuaVar.q();
        }
    }

    public final int C0() {
        uua uuaVar = this.z1;
        if (uuaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = uuaVar.getChildAt(0);
            lm9 lm9Var = (lm9) uuaVar.J(childAt);
            if (lm9Var != null) {
                int paddingTop = uuaVar.getPaddingTop();
                if (lm9Var.c() == 0 && childAt.getTop() >= 0) {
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
        hva hvaVar = this.Q1;
        if (hvaVar != null) {
            str2 = strArr[hvaVar.e ? 1 : 0];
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
        ck2 ck2Var = this.Y1;
        if (ck2Var != null && ck2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", cm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final bn9 E0() {
        if (!this.F2 && !this.G2) {
            return this.z1;
        }
        return this.A1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        bn9 bn9Var = this.y1;
        bn9Var.setPivotX(width);
        bn9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        bn9Var.setScaleX(f3);
        bn9Var.setScaleY(f3);
        bn9Var.setAlpha(f);
        bn9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        ky4 ky4Var = this.s2;
        ky4Var.setPivotX(ky4Var.getWidth() / 2.0f);
        ky4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        ky4Var.setScaleX(f6);
        ky4Var.setScaleY(f6);
        ky4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-cm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(cm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(cm.M(16.0f) * f5);
        aVar.setAlpha(f);
        bn9Var.getLocationInWindow(iArr);
        float interpolation = i83.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof xva) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < bn9Var.getChildCount(); i2++) {
            View childAt2 = bn9Var.getChildAt(i2);
            if (childAt2 instanceof dwa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((bn9Var.getTranslationY() + y) - view.getY()))));
            }
        }
        this.b.requestLayout();
        E0.invalidate();
    }

    public final void I0(boolean z) {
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
        animatorSetArr[0].addListener(new dva(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    @Override
    public final int J() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        pva pvaVar;
        if (dialog instanceof lva) {
            H0(view);
        } else if (((view instanceof xva) && ((xva) view).J) || ((view instanceof cb9) && ((cb9) view).r0)) {
            N0(dialog.id, view);
        } else {
            bn9 bn9Var = this.y1;
            if (bn9Var.getVisibility() == 8 && (activity = this.a2) != null) {
                boolean y = gl3.y(dialog.id);
                byte b = this.J1;
                if (y) {
                    TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (dg2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = ep7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!dg2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = on6.M0(2131745194, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M03;
                            if (b == 3) {
                                if (dg2.P(10, M0)) {
                                    eeVar.X = on6.M0(2131751043, null);
                                } else {
                                    eeVar.X = on6.M0(2131751044, null);
                                }
                            } else if (b == 2) {
                                if (this.h2) {
                                    eeVar.X = on6.M0(2131746193, null);
                                } else if (dg2.P(10, M0)) {
                                    eeVar.X = on6.M0(2131751051, null);
                                } else {
                                    eeVar.X = on6.M0(2131751052, null);
                                }
                            } else {
                                eeVar.X = on6.M0(2131752408, null);
                            }
                            wz8.z(null, 2131747437, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (gl3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = on6.M0(2131745194, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = M04;
                    if (b == 3) {
                        eeVar2.X = on6.M0(2131743610, null);
                    } else if (b != 0) {
                        eeVar2.X = on6.M0(2131746782, null);
                    } else {
                        eeVar2.X = on6.M0(2131748789, null);
                    }
                    wz8.z(null, 2131747437, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                cu6 cu6Var = this.O1;
                if (cu6Var.h(j) >= 0) {
                    cu6Var.l(dialog.id);
                    this.P1.remove(dialog);
                    if (view instanceof cb9) {
                        ((cb9) view).w(false, true);
                    } else if (view instanceof xva) {
                        ((xva) view).b(false, true);
                    }
                    R0(1);
                } else {
                    TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = ep7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((muc.w(X1) && (((l = ep7.s1(this.a).m4.l(-X1.id)) != null && !l.isEmpty()) || !ep7.s1(this.a).m4.e(-X1.id))) || (gl3.y(dialog.id) && (dg2.c0(M05) || (dg2.p0(M05) && dg2.A(this.a, M05, 24))))) {
                        this.w2 = dialog;
                        this.C1.g1(0, this.j2 - bn9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        bva bvaVar = new bva(this, dialog, atomicReference, view);
                        atomicReference.set(new y49(this, atomicReference, bvaVar, dialog, (byte) 27));
                        v18 f = v18.f(this.a);
                        int i = v18.v5;
                        f.a(bvaVar, i);
                        ArrayList l2 = ep7.s1(this.a).m4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            bvaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        ep7.s1(i2).m4.o(-dialog.id);
                        cm.g3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    cu6Var.k(dialog.id, dialog);
                    if (view instanceof cb9) {
                        ((cb9) view).w(true, true);
                    } else if (view instanceof xva) {
                        ((xva) view).b(true, true);
                    }
                    R0(2);
                    long j2 = ztc.h(this.a).n;
                    if (this.F2) {
                        mva mvaVar = this.E1;
                        cu6 cu6Var2 = mvaVar.e;
                        ArrayList arrayList = mvaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) cu6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            mvaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        mvaVar.f();
                        this.u2 = false;
                        ky4 ky4Var = this.s2;
                        ky4Var.r.setText("");
                        x0(false);
                        cm.w1(ky4Var.r);
                    }
                }
                qva qvaVar = this.G1;
                if (qvaVar != null && (pvaVar = qvaVar.L) != null) {
                    pvaVar.m(0, pvaVar.b());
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
            cu6 cu6Var = this.O1;
            int m = cu6Var.m();
            xua xuaVar = this.l1;
            yua yuaVar = this.m1;
            boolean z2 = true;
            if (i4 < m) {
                long j = cu6Var.j(i4);
                if (ek.h(getContext(), this.a, j, (xuaVar.getTag() == null || yuaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = yuaVar.getText();
                sz3 sz3Var = yuaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = l47.d0(this.a).Y(charSequenceArr, true, true);
                ck2 ck2Var = this.Y1;
                if (ck2Var != null && ck2Var.a.q) {
                    i = this.V1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i2 = 0;
                    while (i3 < cu6Var.m()) {
                        long j2 = cu6Var.j(i3);
                        long M1 = ep7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = gl3.j(ep7.s1(this.a).P2(j2));
                        }
                        if (xuaVar.getTag() != null && sz3Var.length() > 0 && M1 > 0) {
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
                    hva hvaVar = this.Q1;
                    if (hvaVar != null) {
                        r9 = hvaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.z2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < cu6Var.m()) {
                            long j3 = cu6Var.j(i6);
                            long M12 = ep7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = gl3.j(ep7.s1(this.a).P2(j3));
                            }
                            int i8 = i3;
                            if (this.z2 != null && xuaVar.getTag() != null && sz3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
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
                        if (this.I1[r9] != null) {
                            for (int i11 = 0; i11 < cu6Var.m(); i11++) {
                                long j4 = cu6Var.j(i11);
                                long M13 = ep7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = gl3.j(ep7.s1(this.a).P2(j4));
                                }
                                if (xuaVar.getTag() != null && sz3Var.length() > 0 && M13 > 0) {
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
                ek.Z(this.a, arrayList, i2, new yvc() {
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
                        ug7 ug7Var;
                        yua yuaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        ug7 ug7Var2;
                        loa b;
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
                        ug7 ug7Var3;
                        ug7 ug7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        tva tvaVar = tva.this;
                        String[] strArr2 = tvaVar.I1;
                        xua xuaVar2 = tvaVar.l1;
                        yua yuaVar3 = tvaVar.m1;
                        HashMap hashMap3 = tvaVar.P1;
                        Long l6 = 0L;
                        cu6 cu6Var2 = tvaVar.O1;
                        ArrayList arrayList4 = tvaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < cu6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = cu6Var2.j(i18);
                                    boolean B2 = ep7.s1(tvaVar.a).B2(j8);
                                    xua xuaVar3 = xuaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.f(j8));
                                    if (tL_forumTopic3 != null && B2) {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = gl3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        ug7Var3 = new ug7(tvaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        ug7Var3 = null;
                                    }
                                    if (ug7Var3 != null) {
                                        ug7Var3.p = true;
                                    }
                                    if (xuaVar3.getTag() != null && yuaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        ug7Var4 = ug7Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        loa b2 = loa.b(charSequence3, j8, ug7Var4, ug7Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.S = longValue5;
                                        b2.T = j7;
                                        noa.B(tvaVar.a).q0(b2);
                                    } else {
                                        ug7Var4 = ug7Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    noa B = noa.B(tvaVar.a);
                                    ug7 ug7Var5 = ug7Var4;
                                    ArrayList arrayList8 = tvaVar.H1;
                                    boolean z11 = !tvaVar.C2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, ug7Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (cu6Var2.m() == 1) {
                                        ek.q0(p0, r11, tvaVar.Z1);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    xuaVar2 = xuaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) cu6Var2.f(longValue6);
                                cu6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!cu6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (cu6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                tvaVar.G0(cu6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            hva hvaVar2 = tvaVar.Q1;
                            if (hvaVar2 != null) {
                                r12 = hvaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (tvaVar.z2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < cu6Var2.m()) {
                                    long j9 = cu6Var2.j(i20);
                                    boolean B22 = ep7.s1(tvaVar.a).B2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.f(j9));
                                    if (tL_forumTopic4 != null && B22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = gl3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !B22) {
                                        i16 = i20;
                                        l3 = l2;
                                        ug7Var2 = new ug7(tvaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        ug7Var2 = null;
                                    }
                                    if (tvaVar.z2 == null) {
                                        if (xuaVar2.getTag() != null && yuaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = loa.b(charSequence2, j9, ug7Var2, ug7Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = loa.b(strArr[r12], j9, ug7Var2, ug7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (xuaVar2.getTag() != null && yuaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            ug7 ug7Var6 = ug7Var2;
                                            ug7Var2 = ug7Var6;
                                            noa.B(tvaVar.a).q0(loa.b(charSequenceArr3[0].toString(), j9, null, ug7Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = loa.b(null, j9, ug7Var2, ug7Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = tvaVar.z2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.S = longValue3;
                                    b.T = j6;
                                    noa.B(tvaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < cu6Var2.m()) {
                                    long j10 = cu6Var2.j(i21);
                                    boolean B23 = ep7.s1(tvaVar.a).B2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.f(j10));
                                    if (tL_forumTopic5 != null && B23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = gl3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !B23) {
                                        z4 = z16;
                                        c = 0;
                                        ug7Var = new ug7(tvaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        ug7Var = null;
                                    }
                                    if (xuaVar2.getTag() != null && yuaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        loa b3 = loa.b(charSequence, j10, ug7Var, ug7Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            yuaVar2 = yuaVar3;
                                            longValue2 = 0;
                                        } else {
                                            yuaVar2 = yuaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.S = longValue2;
                                        b3.T = j5;
                                        noa.B(tvaVar.a).q0(b3);
                                    } else {
                                        yuaVar2 = yuaVar3;
                                    }
                                    ug7 ug7Var7 = ug7Var;
                                    loa b4 = loa.b(strArr2[r12], j10, ug7Var7, ug7Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.S = longValue;
                                    b4.T = j5;
                                    noa.B(tvaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    yuaVar3 = yuaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                tvaVar.G0(cu6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            tvaVar.G0(cu6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(cu6Var2.n(i14)), !z3);
                        }
                        jva jvaVar = tvaVar.m2;
                        if (jvaVar != null) {
                            jvaVar.L();
                        }
                        tvaVar.dismiss();
                    }
                });
                return;
            }
        }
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
        xua xuaVar = this.l1;
        if (xuaVar.getTag() != null) {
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
        xuaVar.setTag(num);
        yua yuaVar = this.m1;
        if (yuaVar.getEditText().isFocused()) {
            cm.w1(yuaVar.getEditText());
        }
        yuaVar.m(true);
        FrameLayout frameLayout = this.W1;
        xua xuaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            xuaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            xuaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = c2d.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = c2d.a;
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
        arrayList.add(ObjectAnimator.ofFloat(xuaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(xuaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(xuaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(xuaVar2, property, f3));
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
                f6 = cm.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new dva(this, z, (byte) 1));
        this.x1.start();
    }

    public final void N0(long j, View view) {
        String str;
        w41 K;
        int i = -this.B2;
        this.B2 = i;
        cm.D3(i, view, null);
        uy0.APP_ERROR.a();
        if (j >= 0) {
            str = muc.r(ep7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean N3 = ep7.s1(this.a).N3();
        f6c f6cVar = this.K0;
        FrameLayout frameLayout = this.u1;
        if (N3) {
            K = new d51(frameLayout, f6cVar).Q(2131624227, 36, cm.V2(on6.a0(null, null, 2131743282, str)));
        } else {
            K = new d51(frameLayout, f6cVar).K(2131624227, cm.V2(on6.a0(null, null, 2131743282, str)), on6.M0(2131743281, null), new pua(this, (byte) 1));
        }
        K.j();
    }

    public final void O0() {
        kb kbVar;
        xua xuaVar = this.l1;
        if (xuaVar == null) {
            return;
        }
        yua yuaVar = this.m1;
        if (yuaVar != null && yuaVar.o()) {
            yuaVar.getEmojiPaddingShown();
        } else {
            fva fvaVar = this.x2;
            if (fvaVar != null && (kbVar = fvaVar.L) != null && !kbVar.f) {
                Typeface typeface = cm.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + cm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        xuaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void P0() {
        uua uuaVar;
        int i;
        int i2;
        if (!this.l2) {
            boolean z = this.F2;
            uua uuaVar2 = this.z1;
            uua uuaVar3 = this.A1;
            if (z) {
                uuaVar = uuaVar3;
            } else {
                uuaVar = uuaVar2;
            }
            if (uuaVar.getChildCount() > 0) {
                View childAt = uuaVar.getChildAt(0);
                for (int i3 = 0; i3 < uuaVar.getChildCount(); i3++) {
                    if (uuaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = uuaVar.getChildAt(i3);
                    }
                }
                lm9 lm9Var = (lm9) uuaVar.J(childAt);
                int top = childAt.getTop() - cm.M(8.0f);
                if (top > 0 && lm9Var != null && lm9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && lm9Var != null && lm9Var.b() == 0) {
                    this.E2 = childAt.getTop();
                    I0(false);
                } else {
                    this.E2 = Integer.MAX_VALUE;
                    I0(true);
                    top = i;
                }
                bn9 bn9Var = this.y1;
                if (bn9Var.getVisibility() == 0) {
                    if (bn9Var.getChildCount() > 0) {
                        View childAt2 = bn9Var.getChildAt(0);
                        for (int i4 = 0; i4 < bn9Var.getChildCount(); i4++) {
                            if (bn9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = bn9Var.getChildAt(i4);
                            }
                        }
                        lm9 lm9Var2 = (lm9) bn9Var.J(childAt2);
                        int top2 = childAt2.getTop() - cm.M(8.0f);
                        if (top2 > 0 && lm9Var2 != null && lm9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && lm9Var2 != null && lm9Var2.b() == 0) {
                            this.E2 = childAt2.getTop();
                            I0(false);
                        } else {
                            this.E2 = Integer.MAX_VALUE;
                            I0(true);
                            top2 = i2;
                        }
                        top = cm.X1(bn9Var.getAlpha(), top, top2);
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
                    uuaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.n2 + f);
                    this.j2 = i7;
                    uuaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.n2);
                    this.j2 = i8;
                    bn9Var.setTopGlowOffset(i8);
                    this.k1.setTranslationY(this.j2 + this.n2);
                    this.K1.setTranslationY(this.j2 + this.n2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void Q0() {
        t3b t3bVar = this.t1;
        if (t3bVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            t3bVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        int size;
        boolean z;
        boolean z2;
        cu6 cu6Var = this.O1;
        if (cu6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        if (arrayList == null) {
            size = 1;
        } else {
            size = arrayList.size();
        }
        Object tag = this.l1.getTag();
        yua yuaVar = this.m1;
        if (tag != null && yuaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < cu6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) cu6Var.n(i2)).id;
            long M1 = ep7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = gl3.j(ep7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, cu6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        ln3 ln3Var = this.n1;
        ln3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ln3Var.i(size, j, z2);
        M0(true);
        yuaVar.setPadding(0, 0, Math.max(cm.M(84.0f), ln3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.r;
        if (i == i3) {
            mva mvaVar = this.E1;
            if (mvaVar != null) {
                mvaVar.E();
            }
            v18.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        yua yuaVar = this.m1;
        if (yuaVar != null) {
            cm.w1(yuaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        v18.f(this.a).n(this, v18.r);
    }

    @Override
    public final void k0() {
        boolean z;
        try {
            super.k0();
            y95 y95Var = this.J2;
            if (y95Var != null) {
                y95Var.a(j6c.u0(j6c.X5, this.K0));
            }
            az0 az0Var = this.c;
            if (az0Var != null) {
                if (cm.B(j6c.u0(j6c.b5, this.K0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.R2) {
                    this.R2 = z;
                    cm.m3(az0Var, z);
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.w2 != null) {
            y0();
            return;
        }
        yua yuaVar = this.m1;
        if (yuaVar != null && yuaVar.e) {
            yuaVar.m(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void x0(boolean z) {
        ky4 ky4Var = this.s2;
        n7 n7Var = ky4Var.r;
        n7 n7Var2 = ky4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        uua uuaVar = this.z1;
        uua uuaVar2 = this.A1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !n7Var2.hasFocus()) && !this.G2)) {
            if (this.w2 == null) {
                cm.W3(uuaVar, true, 0.98f, true, true);
                cm.U3(uuaVar2, false);
            }
            z2 = false;
        } else {
            this.u2 = true;
            if (this.w2 == null) {
                cm.W3(uuaVar, false, 0.98f, true, true);
                cm.U3(uuaVar2, true);
            }
        }
        if (this.F2 == z2 && !z) {
            return;
        }
        this.F2 = z2;
        qva qvaVar = this.G1;
        qvaVar.f();
        this.E1.f();
        boolean z3 = this.F2;
        int i = this.E2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((ug6) uuaVar2.getLayoutManager()).g1(0, -uuaVar2.getPaddingTop());
            } else {
                ((ug6) uuaVar2.getLayoutManager()).g1(0, this.E2 - uuaVar2.getPaddingTop());
            }
            qvaVar.E(n7Var2.getText().toString());
            return;
        }
        tg5 tg5Var = this.B1;
        if (i == Integer.MAX_VALUE) {
            tg5Var.g1(0, 0);
        } else {
            tg5Var.g1(0, 0);
        }
    }

    public final void y0() {
        float f;
        TLRPC.Dialog dialog = this.w2;
        if (dialog != null) {
            xva xvaVar = null;
            this.w2 = null;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof xva) && ((xva) childAt).getCurrentDialog() == dialog.id) {
                    xvaVar = childAt;
                }
            }
            if (xvaVar == null) {
                return;
            }
            j7b j7bVar = this.v2;
            if (j7bVar != null) {
                j7bVar.d();
            }
            E0().setVisibility(0);
            ky4 ky4Var = this.s2;
            ky4Var.setVisibility(0);
            n7 n7Var = ky4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                cm.H3(n7Var);
            }
            int[] iArr = new int[2];
            j7b j7bVar2 = new j7b(new ns4(1000.0f));
            k7b k7bVar = new k7b(0.0f);
            zw1 zw1Var = this.Z1;
            if (zw1Var != null && zw1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            k7bVar.b(f);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            this.v2 = j7bVar2;
            j7bVar2.b(new mua(this, xvaVar, iArr, (byte) 0));
            this.v2.a(new ey0(this, (byte) 11));
            this.v2.h();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public void H0(View view) {
    }

    public void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public tva(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public tva(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, f6c f6cVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, f6cVar);
    }
}
