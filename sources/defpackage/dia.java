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
public class dia extends nx0 implements hq7 {
    public static final int T2 = 0;
    public final eha A1;
    public TL_stories.StoryItem A2;
    public final eha B1;
    public os5 B2;
    public final u75 C1;
    public int C2;
    public final u75 D1;
    public boolean D2;
    public final ue4 E1;
    public m8 E2;
    public final wha F1;
    public int F2;
    public final bia G1;
    public boolean G2;
    public final aia H1;
    public boolean H2;
    public final ArrayList I1;
    public int I2;
    public final String[] J1;
    public final gr3 J2;
    public final byte K1;
    public final g15 K2;
    public final u6b L1;
    public final ll0 L2;
    public final Drawable M1;
    public final ll0 M2;
    public final View[] N1;
    public final ll0 N2;
    public final AnimatorSet[] O1;
    public final mr0 O2;
    public final ik6 P1;
    public final jl0 P2;
    public final HashMap Q1;
    public final rl0 Q2;
    public final rha R1;
    public final jl0 R2;
    public int S1;
    public boolean S2;
    public boolean T1;
    public final boolean U1;
    public boolean V1;
    public final int W1;
    public final FrameLayout X1;
    public final LinearLayout Y1;
    public final yg2 Z1;
    public final cv1 a2;
    public final Activity b2;
    public final boolean c2;
    public boolean d2;
    public final TextPaint e2;
    public TLRPC.TL_exportedMessageLink f2;
    public boolean g2;
    public boolean h2;
    public final boolean i2;
    public final String[] j2;
    public int k2;
    public final FrameLayout l1;
    public int l2;
    public final hha m1;
    public boolean m2;
    public final iha n1;
    public tha n2;
    public final pi3 o1;
    public float o2;
    public final hha p1;
    public float p2;
    public final FrameLayout q1;
    public float q2;
    public float r1;
    public ValueAnimator r2;
    public final eu8 s1;
    public final w99 s2;
    public final FrameLayout t1;
    public final tr4 t2;
    public final xpa u1;
    public final a u2;
    public final FrameLayout v1;
    public boolean v2;
    public final FrameLayout w1;
    public pta w2;
    public final LinearLayout x1;
    public TLRPC.Dialog x2;
    public AnimatorSet y1;
    public final pha y2;
    public final ra9 z1;
    public ArrayList z2;

    public dia(android.content.Context r34, defpackage.cv1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.trb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dia.<init>(android.content.Context, cv1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, trb):void");
    }

    public static dia H0(Context context, a77 a77Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (a77Var != null) {
            arrayList = se4.u(a77Var);
        } else {
            arrayList = null;
        }
        return new dia(context, arrayList, str, null, z, str2, null, false);
    }

    public static void R0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, trb trbVar) {
        int i2;
        int v0 = xrb.v0(i, trbVar);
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
            vsb.R(childAt, xrb.Y(v0, i2, i4), null, vsb.M(i), trbVar);
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0(boolean z) {
        tr4 tr4Var = this.t2;
        l7 l7Var = tr4Var.r;
        l7 l7Var2 = tr4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        eha ehaVar = this.A1;
        eha ehaVar2 = this.B1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !l7Var2.hasFocus()) && !this.H2)) {
            if (this.x2 == null) {
                hl.U3(ehaVar, true, 0.98f, true, true);
                hl.S3(ehaVar2, false);
            }
            z2 = false;
        } else {
            this.v2 = true;
            if (this.x2 == null) {
                hl.U3(ehaVar, false, 0.98f, true, true);
                hl.S3(ehaVar2, true);
            }
        }
        if (this.G2 == z2 && !z) {
            return;
        }
        this.G2 = z2;
        aia aiaVar = this.H1;
        aiaVar.f();
        this.F1.f();
        boolean z3 = this.G2;
        int i = this.F2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((e76) ehaVar2.getLayoutManager()).g1(0, -ehaVar2.getPaddingTop());
            } else {
                ((e76) ehaVar2.getLayoutManager()).g1(0, this.F2 - ehaVar2.getPaddingTop());
            }
            aiaVar.E(l7Var2.getText().toString());
            return;
        }
        u75 u75Var = this.C1;
        if (i == Integer.MAX_VALUE) {
            u75Var.g1(0, 0);
        } else {
            u75Var.g1(0, 0);
        }
    }

    public final void F0() {
        float f;
        TLRPC.Dialog dialog = this.x2;
        if (dialog != null) {
            gia giaVar = null;
            this.x2 = null;
            for (int i = 0; i < K0().getChildCount(); i++) {
                View childAt = K0().getChildAt(i);
                if ((childAt instanceof gia) && ((gia) childAt).getCurrentDialog() == dialog.id) {
                    giaVar = childAt;
                }
            }
            if (giaVar == null) {
                return;
            }
            pta ptaVar = this.w2;
            if (ptaVar != null) {
                ptaVar.d();
            }
            K0().setVisibility(0);
            tr4 tr4Var = this.t2;
            tr4Var.setVisibility(0);
            l7 l7Var = tr4Var.r;
            if (this.G2 || this.H2) {
                this.y2.I.v = true;
                l7Var.requestFocus();
                hl.F3(l7Var);
            }
            int[] iArr = new int[2];
            pta ptaVar2 = new pta(new yl4(1000.0f));
            qta qtaVar = new qta(0.0f);
            cv1 cv1Var = this.a2;
            if (cv1Var != null && cv1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            qtaVar.b(f);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            this.w2 = ptaVar2;
            ptaVar2.b(new wga(this, giaVar, iArr, (byte) 0));
            this.w2.a(new iw0(this, (byte) 10));
            this.w2.h();
        }
    }

    public final void G0() {
        boolean z = false;
        if (this.f2 != null || this.j2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", J0()));
                tha thaVar = this.n2;
                if ((thaVar == null || !thaVar.B()) && (this.b2 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.b2).H0(new v64((byte) 7, z));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public void H() {
        super.H();
        iha ihaVar = this.n1;
        if (ihaVar != null) {
            ihaVar.o();
        }
    }

    public final int I0() {
        eha ehaVar = this.A1;
        if (ehaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = ehaVar.getChildAt(0);
            ba9 ba9Var = (ba9) ehaVar.H(childAt);
            if (ba9Var != null) {
                int paddingTop = ehaVar.getPaddingTop();
                if (ba9Var.c() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    public final String J0() {
        String str;
        String str2;
        String[] strArr = this.j2;
        rha rhaVar = this.R1;
        if (rhaVar != null) {
            str2 = strArr[rhaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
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
        yg2 yg2Var = this.Z1;
        if (yg2Var != null && yg2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", hl.o0(this.W1)).build().toString();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final ra9 K0() {
        if (!this.G2 && !this.H2) {
            return this.A1;
        }
        return this.B1;
    }

    public final void L0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ra9 ra9Var = this.z1;
        ra9Var.setPivotX(width);
        ra9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ra9Var.setScaleX(f3);
        ra9Var.setScaleY(f3);
        ra9Var.setAlpha(f);
        ra9 K0 = K0();
        K0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        K0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        K0.setScaleX(f4);
        K0.setScaleY(f4);
        float f5 = 1.0f - f;
        K0.setAlpha(f5);
        tr4 tr4Var = this.t2;
        tr4Var.setPivotX(tr4Var.getWidth() / 2.0f);
        tr4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        tr4Var.setScaleX(f6);
        tr4Var.setScaleY(f6);
        tr4Var.setAlpha(f5);
        a aVar = this.u2;
        aVar.getBackButton().setTranslationX((-hl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(hl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(hl.M(16.0f) * f5);
        aVar.setAlpha(f);
        ra9Var.getLocationInWindow(iArr);
        float interpolation = v43.g.getInterpolation(f);
        for (int i = 0; i < K0.getChildCount(); i++) {
            View childAt = K0.getChildAt(i);
            if (childAt instanceof gia) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ra9Var.getChildCount(); i2++) {
            View childAt2 = ra9Var.getChildAt(i2);
            if (childAt2 instanceof mia) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ra9Var.getTranslationY() + y) - view.getY()))));
            }
        }
        this.b.requestLayout();
        K0.invalidate();
    }

    public final void O0(boolean z) {
        Integer num;
        float f;
        View[] viewArr = this.N1;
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
        AnimatorSet[] animatorSetArr = this.O1;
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
        animatorSetArr[0].addListener(new nha(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    @Override
    public final int P() {
        return this.b.getMeasuredHeight() - this.S1;
    }

    public final void P0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        zha zhaVar;
        if (dialog instanceof vha) {
            N0(view);
        } else if (((view instanceof gia) && ((gia) view).G) || ((view instanceof qy8) && ((qy8) view).p0)) {
            T0(dialog.id, view);
        } else {
            ra9 ra9Var = this.z1;
            if (ra9Var.getVisibility() == 8 && (activity = this.b2) != null) {
                boolean y = ig3.y(dialog.id);
                byte b = this.K1;
                if (y) {
                    TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if (gd2.T(M0) && !M0.megagroup) {
                        TLRPC.Chat M02 = ef7.s1(this.a).M0(Long.valueOf(-dialog.id));
                        if ((!gd2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M03 = xd6.M0(2131745316, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M03;
                            if (b == 3) {
                                if (gd2.P(10, M0)) {
                                    idVar.U = xd6.M0(2131751041, null);
                                } else {
                                    idVar.U = xd6.M0(2131751042, null);
                                }
                            } else if (b == 2) {
                                if (this.i2) {
                                    idVar.U = xd6.M0(2131746306, null);
                                } else if (gd2.P(10, M0)) {
                                    idVar.U = xd6.M0(2131751049, null);
                                } else {
                                    idVar.U = xd6.M0(2131751050, null);
                                }
                            } else {
                                idVar.U = xd6.M0(2131752406, null);
                            }
                            tn8.y(null, 2131747550, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (ig3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M04 = xd6.M0(2131745316, null);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.S = M04;
                    if (b == 3) {
                        idVar2.U = xd6.M0(2131743735, null);
                    } else if (b != 0) {
                        idVar2.U = xd6.M0(2131746895, null);
                    } else {
                        idVar2.U = xd6.M0(2131748850, null);
                    }
                    tn8.y(null, 2131747550, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                ik6 ik6Var = this.P1;
                if (ik6Var.h(j) >= 0) {
                    ik6Var.l(dialog.id);
                    this.Q1.remove(dialog);
                    if (view instanceof qy8) {
                        ((qy8) view).y(false, true);
                    } else if (view instanceof gia) {
                        ((gia) view).b(false, true);
                    }
                    X0(1);
                } else {
                    TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(dialog.id));
                    TLRPC.Chat M05 = ef7.s1(this.a).M0(Long.valueOf(-dialog.id));
                    if ((jfc.w(X1) && (((l = ef7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !ef7.s1(this.a).h4.e(-X1.id))) || (ig3.y(dialog.id) && (gd2.c0(M05) || (gd2.p0(M05) && gd2.A(this.a, M05, 24))))) {
                        this.x2 = dialog;
                        this.D1.g1(0, this.k2 - ra9Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        lha lhaVar = new lha(this, dialog, atomicReference, view);
                        atomicReference.set(new at8(this, atomicReference, lhaVar, dialog, (byte) 25));
                        lq7 f = lq7.f(this.a);
                        int i = lq7.t5;
                        f.a(lhaVar, i);
                        ArrayList l2 = ef7.s1(this.a).h4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            lhaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        ef7.s1(i2).h4.o(-dialog.id);
                        hl.e3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    ik6Var.k(dialog.id, dialog);
                    if (view instanceof qy8) {
                        ((qy8) view).y(true, true);
                    } else if (view instanceof gia) {
                        ((gia) view).b(true, true);
                    }
                    X0(2);
                    long j2 = wec.h(this.a).n;
                    if (this.G2) {
                        wha whaVar = this.F1;
                        ik6 ik6Var2 = whaVar.e;
                        ArrayList arrayList = whaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) ik6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            whaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        whaVar.f();
                        this.v2 = false;
                        tr4 tr4Var = this.t2;
                        tr4Var.r.setText("");
                        E0(false);
                        hl.u1(tr4Var.r);
                    }
                }
                aia aiaVar = this.H1;
                if (aiaVar != null && (zhaVar = aiaVar.I) != null) {
                    zhaVar.l(0, zhaVar.b());
                }
            }
        }
    }

    public final void Q0(final boolean z) {
        int i;
        ?? r9;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ik6 ik6Var = this.P1;
            int m = ik6Var.m();
            hha hhaVar = this.m1;
            iha ihaVar = this.n1;
            boolean z2 = true;
            if (i4 < m) {
                long j = ik6Var.j(i4);
                if (jj.h(getContext(), this.a, j, (hhaVar.getTag() == null || ihaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = ihaVar.getText();
                qu3 qu3Var = ihaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = qu6.d0(this.a).Y(charSequenceArr, true, true);
                yg2 yg2Var = this.Z1;
                if (yg2Var != null && yg2Var.a.q) {
                    i = this.W1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.I1 != null) {
                    i2 = 0;
                    while (i3 < ik6Var.m()) {
                        long j2 = ik6Var.j(i3);
                        long M1 = ef7.s1(this.a).M1(j2);
                        if (M1 <= 0) {
                            M1 = ig3.j(ef7.s1(this.a).P2(j2));
                        }
                        if (hhaVar.getTag() != null && qu3Var.length() > 0 && M1 > 0) {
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
                    rha rhaVar = this.R1;
                    if (rhaVar != null) {
                        r9 = rhaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.A2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < ik6Var.m()) {
                            long j3 = ik6Var.j(i6);
                            long M12 = ef7.s1(this.a).M1(j3);
                            if (M12 <= 0) {
                                M12 = ig3.j(ef7.s1(this.a).P2(j3));
                            }
                            int i8 = i3;
                            if (this.A2 != null && hhaVar.getTag() != null && qu3Var.length() > 0 && charSequenceArr[i8] != null && M12 > 0) {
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
                        if (this.J1[r9] != null) {
                            for (int i11 = 0; i11 < ik6Var.m(); i11++) {
                                long j4 = ik6Var.j(i11);
                                long M13 = ef7.s1(this.a).M1(j4);
                                if (M13 <= 0) {
                                    M13 = ig3.j(ef7.s1(this.a).P2(j4));
                                }
                                if (hhaVar.getTag() != null && qu3Var.length() > 0 && M13 > 0) {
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
                jj.Z(this.a, arrayList, i2, new ngc() {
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
                        a77 a77Var;
                        iha ihaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        a77 a77Var2;
                        iba b;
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
                        a77 a77Var3;
                        a77 a77Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        dia diaVar = dia.this;
                        String[] strArr2 = diaVar.J1;
                        hha hhaVar2 = diaVar.m1;
                        iha ihaVar3 = diaVar.n1;
                        HashMap hashMap3 = diaVar.Q1;
                        Long l6 = 0L;
                        ik6 ik6Var2 = diaVar.P1;
                        ArrayList arrayList4 = diaVar.I1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < ik6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = ik6Var2.j(i18);
                                    boolean B2 = ef7.s1(diaVar.a).B2(j8);
                                    hha hhaVar3 = hhaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.f(j8));
                                    if (tL_forumTopic3 != null && B2) {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = ig3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = B2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        a77Var3 = new a77(diaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        a77Var3 = null;
                                    }
                                    if (a77Var3 != null) {
                                        a77Var3.p = true;
                                    }
                                    if (hhaVar3.getTag() != null && ihaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        a77Var4 = a77Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        iba b2 = iba.b(charSequence3, j8, a77Var4, a77Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.Q = longValue5;
                                        b2.R = j7;
                                        kba.B(diaVar.a).q0(b2);
                                    } else {
                                        a77Var4 = a77Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    kba B = kba.B(diaVar.a);
                                    a77 a77Var5 = a77Var4;
                                    ArrayList arrayList8 = diaVar.I1;
                                    boolean z11 = !diaVar.D2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, a77Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (ik6Var2.m() == 1) {
                                        jj.q0(p0, r11, diaVar.a2);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    hhaVar2 = hhaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) ik6Var2.f(longValue6);
                                ik6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!ik6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (ik6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                diaVar.M0(ik6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            rha rhaVar2 = diaVar.R1;
                            if (rhaVar2 != null) {
                                r12 = rhaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (diaVar.A2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < ik6Var2.m()) {
                                    long j9 = ik6Var2.j(i20);
                                    boolean B22 = ef7.s1(diaVar.a).B2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.f(j9));
                                    if (tL_forumTopic4 != null && B22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = ig3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !B22) {
                                        i16 = i20;
                                        l3 = l2;
                                        a77Var2 = new a77(diaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        a77Var2 = null;
                                    }
                                    if (diaVar.A2 == null) {
                                        if (hhaVar2.getTag() != null && ihaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = iba.b(charSequence2, j9, a77Var2, a77Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = iba.b(strArr[r12], j9, a77Var2, a77Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (hhaVar2.getTag() != null && ihaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            a77 a77Var6 = a77Var2;
                                            a77Var2 = a77Var6;
                                            kba.B(diaVar.a).q0(iba.b(charSequenceArr3[0].toString(), j9, null, a77Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = iba.b(null, j9, a77Var2, a77Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = diaVar.A2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.Q = longValue3;
                                    b.R = j6;
                                    kba.B(diaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < ik6Var2.m()) {
                                    long j10 = ik6Var2.j(i21);
                                    boolean B23 = ef7.s1(diaVar.a).B2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.f(j10));
                                    if (tL_forumTopic5 != null && B23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = ig3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !B23) {
                                        z4 = z16;
                                        c = 0;
                                        a77Var = new a77(diaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        a77Var = null;
                                    }
                                    if (hhaVar2.getTag() != null && ihaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        iba b3 = iba.b(charSequence, j10, a77Var, a77Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            ihaVar2 = ihaVar3;
                                            longValue2 = 0;
                                        } else {
                                            ihaVar2 = ihaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.Q = longValue2;
                                        b3.R = j5;
                                        kba.B(diaVar.a).q0(b3);
                                    } else {
                                        ihaVar2 = ihaVar3;
                                    }
                                    a77 a77Var7 = a77Var;
                                    iba b4 = iba.b(strArr2[r12], j10, a77Var7, a77Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.Q = longValue;
                                    b4.R = j5;
                                    kba.B(diaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    ihaVar3 = ihaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                diaVar.M0(ik6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            diaVar.M0(ik6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.n(i14)), !z3);
                        }
                        tha thaVar = diaVar.n2;
                        if (thaVar != null) {
                            thaVar.u();
                        }
                        diaVar.dismiss();
                    }
                });
                return;
            }
        }
    }

    public final void S0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        hha hhaVar = this.m1;
        if (hhaVar.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        AnimatorSet animatorSet = this.y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        hhaVar.setTag(num);
        iha ihaVar = this.n1;
        if (ihaVar.getEditText().isFocused()) {
            hl.u1(ihaVar.getEditText());
        }
        ihaVar.k(true);
        FrameLayout frameLayout = this.X1;
        hha hhaVar2 = this.p1;
        FrameLayout frameLayout2 = this.q1;
        if (z) {
            hhaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            hhaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = hlc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.x1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = hlc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.y1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f6 = 0.0f;
        float f7 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(hhaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(hhaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(hhaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(hhaVar2, property, f3));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            View view = this.N1[1];
            if (!z) {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(view, property, f7));
        }
        FrameLayout frameLayout3 = this.t1;
        if (frameLayout3 != null) {
            Property property4 = View.TRANSLATION_Y;
            if (this.c2 && z) {
                if (this.Y1 != null) {
                    f4 = 5.0f;
                } else {
                    f4 = 16.0f;
                }
                f6 = hl.M(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.y1.playTogether(arrayList);
        this.y1.setInterpolator(new DecelerateInterpolator());
        this.y1.setDuration(180L);
        this.y1.addListener(new nha(this, z, (byte) 1));
        this.y1.start();
    }

    public final void T0(long j, View view) {
        String str;
        w21 K;
        int i = -this.C2;
        this.C2 = i;
        hl.B3(i, view, null);
        yw0.APP_ERROR.a();
        if (j >= 0) {
            str = jfc.r(ef7.s1(this.a).X1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean M3 = ef7.s1(this.a).M3();
        trb trbVar = this.J0;
        FrameLayout frameLayout = this.v1;
        if (M3) {
            K = new e31(frameLayout, trbVar).Q(2131624213, 36, hl.T2(xd6.a0(null, null, 2131743407, str)));
        } else {
            K = new e31(frameLayout, trbVar).K(2131624213, hl.T2(xd6.a0(null, null, 2131743407, str)), xd6.M0(2131743406, null), new zga(this, (byte) 1));
        }
        K.j();
    }

    public final void U0() {
        hb hbVar;
        hha hhaVar = this.m1;
        if (hhaVar == null) {
            return;
        }
        iha ihaVar = this.n1;
        if (ihaVar != null && ihaVar.m()) {
            ihaVar.getEmojiPaddingShown();
        } else {
            pha phaVar = this.y2;
            if (phaVar != null && (hbVar = phaVar.I) != null && !hbVar.f) {
                Typeface typeface = hl.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.X1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + hl.M(48.0f);
        }
        FrameLayout frameLayout2 = this.q1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        hhaVar.setTranslationY(f2);
        this.p1.setTranslationY(f2);
    }

    public final void V0() {
        eha ehaVar;
        int i;
        int i2;
        if (!this.m2) {
            boolean z = this.G2;
            eha ehaVar2 = this.A1;
            eha ehaVar3 = this.B1;
            if (z) {
                ehaVar = ehaVar3;
            } else {
                ehaVar = ehaVar2;
            }
            if (ehaVar.getChildCount() > 0) {
                View childAt = ehaVar.getChildAt(0);
                for (int i3 = 0; i3 < ehaVar.getChildCount(); i3++) {
                    if (ehaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = ehaVar.getChildAt(i3);
                    }
                }
                ba9 ba9Var = (ba9) ehaVar.H(childAt);
                int top = childAt.getTop() - hl.M(8.0f);
                if (top > 0 && ba9Var != null && ba9Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && ba9Var != null && ba9Var.b() == 0) {
                    this.F2 = childAt.getTop();
                    O0(false);
                } else {
                    this.F2 = Integer.MAX_VALUE;
                    O0(true);
                    top = i;
                }
                ra9 ra9Var = this.z1;
                if (ra9Var.getVisibility() == 0) {
                    if (ra9Var.getChildCount() > 0) {
                        View childAt2 = ra9Var.getChildAt(0);
                        for (int i4 = 0; i4 < ra9Var.getChildCount(); i4++) {
                            if (ra9Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = ra9Var.getChildAt(i4);
                            }
                        }
                        ba9 ba9Var2 = (ba9) ra9Var.H(childAt2);
                        int top2 = childAt2.getTop() - hl.M(8.0f);
                        if (top2 > 0 && ba9Var2 != null && ba9Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && ba9Var2 != null && ba9Var2.b() == 0) {
                            this.F2 = childAt2.getTop();
                            O0(false);
                        } else {
                            this.F2 = Integer.MAX_VALUE;
                            O0(true);
                            top2 = i2;
                        }
                        top = hl.V1(ra9Var.getAlpha(), top, top2);
                    } else {
                        return;
                    }
                }
                int i5 = this.k2;
                if (i5 != top) {
                    this.l2 = i5;
                    float f = top;
                    int i6 = (int) (this.o2 + f);
                    this.k2 = i6;
                    ehaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.o2 + f);
                    this.k2 = i7;
                    ehaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.o2);
                    this.k2 = i8;
                    ra9Var.setTopGlowOffset(i8);
                    this.l1.setTranslationY(this.k2 + this.o2);
                    this.L1.setTranslationY(this.k2 + this.o2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void W0() {
        xpa xpaVar = this.u1;
        if (xpaVar != null) {
            String J0 = J0();
            if (J0.startsWith("https://")) {
                J0 = J0.substring(8);
            } else if (J0.startsWith("http://")) {
                J0 = J0.substring(7);
            }
            xpaVar.l(J0, false);
        }
    }

    public final void X0(int i) {
        int size;
        boolean z;
        boolean z2;
        ik6 ik6Var = this.P1;
        if (ik6Var.m() == 0) {
            S0(false);
            return;
        }
        ArrayList arrayList = this.I1;
        if (arrayList == null) {
            size = 1;
        } else {
            size = arrayList.size();
        }
        Object tag = this.m1.getTag();
        iha ihaVar = this.n1;
        if (tag != null && ihaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < ik6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) ik6Var.n(i2)).id;
            long M1 = ef7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = ig3.j(ef7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, ik6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        pi3 pi3Var = this.o1;
        pi3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        pi3Var.i(size, j, z2);
        S0(true);
        ihaVar.setPadding(0, 0, Math.max(hl.M(84.0f), pi3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.r;
        if (i == i3) {
            wha whaVar = this.F1;
            if (whaVar != null) {
                whaVar.E();
            }
            lq7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        iha ihaVar = this.n1;
        if (ihaVar != null) {
            hl.u1(ihaVar.getEditText());
        }
        this.T1 = false;
        super.dismiss();
        lq7.f(this.a).n(this, lq7.r);
    }

    @Override
    public final void onBackPressed() {
        if (this.x2 != null) {
            F0();
            return;
        }
        iha ihaVar = this.n1;
        if (ihaVar != null && ihaVar.e) {
            ihaVar.k(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void q0() {
        boolean z;
        try {
            super.q0();
            g15 g15Var = this.K2;
            if (g15Var != null) {
                g15Var.a(xrb.v0(xrb.d6, this.J0));
            }
            ex0 ex0Var = this.c;
            if (ex0Var != null) {
                if (hl.B(xrb.v0(xrb.h5, this.J0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.S2) {
                    this.S2 = z;
                    hl.k3(ex0Var, z);
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public void N0(View view) {
    }

    public void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public dia(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public dia(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, trb trbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, trbVar);
    }
}
