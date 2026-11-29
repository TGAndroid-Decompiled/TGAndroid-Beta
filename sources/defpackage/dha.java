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
public class dha extends my0 implements kp7 {
    public static final int T2 = 0;
    public final ega A1;
    public TL_stories.StoryItem A2;
    public final ega B1;
    public gs5 B2;
    public final m75 C1;
    public int C2;
    public final m75 D1;
    public boolean D2;
    public final ve4 E1;
    public m8 E2;
    public final wga F1;
    public int F2;
    public final bha G1;
    public boolean G2;
    public final aha H1;
    public boolean H2;
    public final ArrayList I1;
    public int I2;
    public final String[] J1;
    public final as3 J2;
    public final byte K1;
    public final h15 K2;
    public final v5b L1;
    public final lm0 L2;
    public final Drawable M1;
    public final lm0 M2;
    public final View[] N1;
    public final lm0 N2;
    public final AnimatorSet[] O1;
    public final ms0 O2;
    public final zj6 P1;
    public final jm0 P2;
    public final HashMap Q1;
    public final rm0 Q2;
    public final rga R1;
    public final jm0 R2;
    public int S1;
    public boolean S2;
    public boolean T1;
    public final boolean U1;
    public boolean V1;
    public final int W1;
    public final FrameLayout X1;
    public final LinearLayout Y1;
    public final vh2 Z1;
    public final zv1 a2;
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
    public final hga m1;
    public boolean m2;
    public final iga n1;
    public tga n2;
    public final kj3 o1;
    public float o2;
    public final hga p1;
    public float p2;
    public final FrameLayout q1;
    public float q2;
    public float r1;
    public ValueAnimator r2;
    public final fi9 s1;
    public final x89 s2;
    public final FrameLayout t1;
    public final tr4 t2;
    public final yoa u1;
    public final a u2;
    public final FrameLayout v1;
    public boolean v2;
    public final FrameLayout w1;
    public qsa w2;
    public final LinearLayout x1;
    public TLRPC.Dialog x2;
    public AnimatorSet y1;
    public final pga y2;
    public final u99 z1;
    public ArrayList z2;

    public dha(android.content.Context r34, defpackage.zv1 r35, java.util.ArrayList r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, boolean r44, java.lang.Integer r45, defpackage.wqb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dha.<init>(android.content.Context, zv1, java.util.ArrayList, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.Integer, wqb):void");
    }

    public static dha H0(Context context, s67 s67Var, String str, boolean z, String str2) {
        ArrayList arrayList;
        if (s67Var != null) {
            arrayList = te4.t(s67Var);
        } else {
            arrayList = null;
        }
        return new dha(context, arrayList, str, null, z, str2, null, false);
    }

    public static void R0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, wqb wqbVar) {
        int i2;
        int v0 = brb.v0(i, wqbVar);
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
            asb.R(childAt, brb.Y(v0, i2, i4), null, asb.M(i), wqbVar);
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
        ega egaVar = this.A1;
        ega egaVar2 = this.B1;
        boolean z2 = true;
        if (isEmpty && ((!this.d || !l7Var2.hasFocus()) && !this.H2)) {
            if (this.x2 == null) {
                hm.T3(egaVar, true, 0.98f, true, true);
                hm.R3(egaVar2, false);
            }
            z2 = false;
        } else {
            this.v2 = true;
            if (this.x2 == null) {
                hm.T3(egaVar, false, 0.98f, true, true);
                hm.R3(egaVar2, true);
            }
        }
        if (this.G2 == z2 && !z) {
            return;
        }
        this.G2 = z2;
        aha ahaVar = this.H1;
        ahaVar.f();
        this.F1.f();
        boolean z3 = this.G2;
        int i = this.F2;
        if (z3) {
            if (i == Integer.MAX_VALUE) {
                ((v66) egaVar2.getLayoutManager()).g1(0, -egaVar2.getPaddingTop());
            } else {
                ((v66) egaVar2.getLayoutManager()).g1(0, this.F2 - egaVar2.getPaddingTop());
            }
            ahaVar.E(l7Var2.getText().toString());
            return;
        }
        m75 m75Var = this.C1;
        if (i == Integer.MAX_VALUE) {
            m75Var.g1(0, 0);
        } else {
            m75Var.g1(0, 0);
        }
    }

    public final void F0() {
        float f;
        TLRPC.Dialog dialog = this.x2;
        if (dialog != null) {
            hha hhaVar = null;
            this.x2 = null;
            for (int i = 0; i < K0().getChildCount(); i++) {
                View childAt = K0().getChildAt(i);
                if ((childAt instanceof hha) && ((hha) childAt).getCurrentDialog() == dialog.id) {
                    hhaVar = childAt;
                }
            }
            if (hhaVar == null) {
                return;
            }
            qsa qsaVar = this.w2;
            if (qsaVar != null) {
                qsaVar.d();
            }
            K0().setVisibility(0);
            tr4 tr4Var = this.t2;
            tr4Var.setVisibility(0);
            l7 l7Var = tr4Var.r;
            if (this.G2 || this.H2) {
                this.y2.I.v = true;
                l7Var.requestFocus();
                hm.E3(l7Var);
            }
            int[] iArr = new int[2];
            qsa qsaVar2 = new qsa(new bm4(1000.0f));
            rsa rsaVar = new rsa(0.0f);
            zv1 zv1Var = this.a2;
            if (zv1Var != null && zv1Var.b) {
                f = 10.0f;
            } else {
                f = 800.0f;
            }
            rsaVar.b(f);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            this.w2 = qsaVar2;
            qsaVar2.b(new wfa(this, hhaVar, iArr, (byte) 0));
            this.w2.a(new hx0(this, (byte) 10));
            this.w2.h();
        }
    }

    public final void G0() {
        boolean z = false;
        if (this.f2 != null || this.j2[0] != null) {
            try {
                ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", J0()));
                tga tgaVar = this.n2;
                if ((tgaVar == null || !tgaVar.B()) && (this.b2 instanceof LaunchActivity)) {
                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
                    if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                        z = true;
                    }
                    ((LaunchActivity) this.b2).H0(new n74((byte) 7, z));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public void H() {
        super.H();
        iga igaVar = this.n1;
        if (igaVar != null) {
            igaVar.o();
        }
    }

    public final int I0() {
        ega egaVar = this.A1;
        if (egaVar.getChildCount() != 0) {
            int i = 0;
            View childAt = egaVar.getChildAt(0);
            e99 e99Var = (e99) egaVar.H(childAt);
            if (e99Var != null) {
                int paddingTop = egaVar.getPaddingTop();
                if (e99Var.c() == 0 && childAt.getTop() >= 0) {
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
        rga rgaVar = this.R1;
        if (rgaVar != null) {
            str2 = strArr[rgaVar.e ? 1 : 0];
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
        vh2 vh2Var = this.Z1;
        if (vh2Var != null && vh2Var.a.q) {
            try {
                str2 = Uri.parse(str2).buildUpon().appendQueryParameter("t", hm.n0(this.W1)).build().toString();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final u99 K0() {
        if (!this.G2 && !this.H2) {
            return this.A1;
        }
        return this.B1;
    }

    public final void L0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        u99 u99Var = this.z1;
        u99Var.setPivotX(width);
        u99Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        u99Var.setScaleX(f3);
        u99Var.setScaleY(f3);
        u99Var.setAlpha(f);
        u99 K0 = K0();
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
        aVar.getBackButton().setTranslationX((-hm.L(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(hm.L(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(hm.L(16.0f) * f5);
        aVar.setAlpha(f);
        u99Var.getLocationInWindow(iArr);
        float interpolation = r53.g.getInterpolation(f);
        for (int i = 0; i < K0.getChildCount(); i++) {
            View childAt = K0.getChildAt(i);
            if (childAt instanceof hha) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < u99Var.getChildCount(); i2++) {
            View childAt2 = u99Var.getChildAt(i2);
            if (childAt2 instanceof nha) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                float y = childAt2.getY();
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((u99Var.getTranslationY() + y) - view.getY()))));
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
        animatorSetArr[0].addListener(new nga(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    @Override
    public final int P() {
        return this.b.getMeasuredHeight() - this.S1;
    }

    public final void P0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        zga zgaVar;
        if (dialog instanceof vga) {
            N0(view);
        } else if (((view instanceof hha) && ((hha) view).G) || ((view instanceof rx8) && ((rx8) view).p0)) {
            T0(dialog.id, view);
        } else {
            u99 u99Var = this.z1;
            if (u99Var.getVisibility() == 8 && (activity = this.b2) != null) {
                boolean y = fh3.y(dialog.id);
                byte b = this.K1;
                if (y) {
                    TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-dialog.id));
                    if (de2.T(N0) && !N0.megagroup) {
                        TLRPC.Chat N02 = ye7.t1(this.a).N0(Long.valueOf(-dialog.id));
                        if ((!de2.n(N02) && !N02.megagroup) || b == 2 || b == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                            String M0 = nd6.M0(2131745292, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (b == 3) {
                                if (de2.P(10, N0)) {
                                    ieVar.U = nd6.M0(2131751017, null);
                                } else {
                                    ieVar.U = nd6.M0(2131751018, null);
                                }
                            } else if (b == 2) {
                                if (this.i2) {
                                    ieVar.U = nd6.M0(2131746282, null);
                                } else if (de2.P(10, N0)) {
                                    ieVar.U = nd6.M0(2131751025, null);
                                } else {
                                    ieVar.U = nd6.M0(2131751026, null);
                                }
                            } else {
                                ieVar.U = nd6.M0(2131752382, null);
                            }
                            um8.y(null, 2131747526, alertDialog$Builder, null);
                            return;
                        }
                    }
                } else if (fh3.B(dialog.id) && b != 0) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
                    String M02 = nd6.M0(2131745292, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = M02;
                    if (b == 3) {
                        ieVar2.U = nd6.M0(2131743711, null);
                    } else if (b != 0) {
                        ieVar2.U = nd6.M0(2131746871, null);
                    } else {
                        ieVar2.U = nd6.M0(2131748826, null);
                    }
                    um8.y(null, 2131747526, alertDialog$Builder2, null);
                    return;
                }
                long j = dialog.id;
                zj6 zj6Var = this.P1;
                if (zj6Var.h(j) >= 0) {
                    zj6Var.l(dialog.id);
                    this.Q1.remove(dialog);
                    if (view instanceof rx8) {
                        ((rx8) view).y(false, true);
                    } else if (view instanceof hha) {
                        ((hha) view).b(false, true);
                    }
                    X0(1);
                } else {
                    TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(dialog.id));
                    TLRPC.Chat N03 = ye7.t1(this.a).N0(Long.valueOf(-dialog.id));
                    if ((nec.w(Y1) && (((l = ye7.t1(this.a).h4.l(-Y1.id)) != null && !l.isEmpty()) || !ye7.t1(this.a).h4.e(-Y1.id))) || (fh3.y(dialog.id) && (de2.c0(N03) || (de2.p0(N03) && de2.A(this.a, N03, 24))))) {
                        this.x2 = dialog;
                        this.D1.g1(0, this.k2 - u99Var.getPaddingTop());
                        AtomicReference atomicReference = new AtomicReference();
                        lga lgaVar = new lga(this, dialog, atomicReference, view);
                        atomicReference.set(new as8(this, atomicReference, lgaVar, dialog, (byte) 24));
                        op7 f = op7.f(this.a);
                        int i = op7.t5;
                        f.a(lgaVar, i);
                        ArrayList l2 = ye7.t1(this.a).h4.l(-dialog.id);
                        int i2 = this.a;
                        if (l2 != null) {
                            lgaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                            return;
                        }
                        ye7.t1(i2).h4.o(-dialog.id);
                        hm.d3((Runnable) atomicReference.get(), 300L);
                        return;
                    }
                    zj6Var.k(dialog.id, dialog);
                    if (view instanceof rx8) {
                        ((rx8) view).y(true, true);
                    } else if (view instanceof hha) {
                        ((hha) view).b(true, true);
                    }
                    X0(2);
                    long j2 = aec.h(this.a).n;
                    if (this.G2) {
                        wga wgaVar = this.F1;
                        zj6 zj6Var2 = wgaVar.e;
                        ArrayList arrayList = wgaVar.d;
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) zj6Var2.f(dialog.id);
                        if (dialog2 == null) {
                            wgaVar.e.k(dialog.id, dialog);
                            arrayList.add(!arrayList.isEmpty(), dialog);
                        } else if (dialog2.id != j2) {
                            arrayList.remove(dialog2);
                            arrayList.add(!arrayList.isEmpty(), dialog2);
                        }
                        wgaVar.f();
                        this.v2 = false;
                        tr4 tr4Var = this.t2;
                        tr4Var.r.setText("");
                        E0(false);
                        hm.t1(tr4Var.r);
                    }
                }
                aha ahaVar = this.H1;
                if (ahaVar != null && (zgaVar = ahaVar.I) != null) {
                    zgaVar.l(0, zgaVar.b());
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
            zj6 zj6Var = this.P1;
            int m = zj6Var.m();
            hga hgaVar = this.m1;
            iga igaVar = this.n1;
            boolean z2 = true;
            if (i4 < m) {
                long j = zj6Var.j(i4);
                if (jk.h(getContext(), this.a, j, (hgaVar.getTag() == null || igaVar.a.length() <= 0) ? false : false)) {
                    return;
                }
                i4++;
            } else {
                Editable text = igaVar.getText();
                lv3 lv3Var = igaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = iu6.d0(this.a).Y(charSequenceArr, true, true);
                vh2 vh2Var = this.Z1;
                if (vh2Var != null && vh2Var.a.q) {
                    i = this.W1;
                } else {
                    i = -1;
                }
                ArrayList arrayList = new ArrayList();
                if (this.I1 != null) {
                    i2 = 0;
                    while (i3 < zj6Var.m()) {
                        long j2 = zj6Var.j(i3);
                        long N1 = ye7.t1(this.a).N1(j2);
                        if (N1 <= 0) {
                            N1 = fh3.j(ye7.t1(this.a).Q2(j2));
                        }
                        if (hgaVar.getTag() != null && lv3Var.length() > 0 && N1 > 0) {
                            i2++;
                        }
                        int i5 = (N1 > 0L ? 1 : (N1 == 0L ? 0 : -1));
                        if (i5 > 0) {
                            i2++;
                        }
                        if (i5 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                            arrayList.add(Long.valueOf(j2));
                        }
                        i3++;
                    }
                } else {
                    rga rgaVar = this.R1;
                    if (rgaVar != null) {
                        r9 = rgaVar.e;
                    } else {
                        r9 = 0;
                    }
                    if (this.A2 != null) {
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < zj6Var.m()) {
                            long j3 = zj6Var.j(i6);
                            long N12 = ye7.t1(this.a).N1(j3);
                            if (N12 <= 0) {
                                N12 = fh3.j(ye7.t1(this.a).Q2(j3));
                            }
                            int i8 = i3;
                            if (this.A2 != null && hgaVar.getTag() != null && lv3Var.length() > 0 && charSequenceArr[i8] != null && N12 > 0) {
                                i7++;
                            }
                            int i9 = (N12 > 0L ? 1 : (N12 == 0L ? 0 : -1));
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
                            for (int i11 = 0; i11 < zj6Var.m(); i11++) {
                                long j4 = zj6Var.j(i11);
                                long N13 = ye7.t1(this.a).N1(j4);
                                if (N13 <= 0) {
                                    N13 = fh3.j(ye7.t1(this.a).Q2(j4));
                                }
                                if (hgaVar.getTag() != null && lv3Var.length() > 0 && N13 > 0) {
                                    i10++;
                                }
                                int i12 = (N13 > 0L ? 1 : (N13 == 0L ? 0 : -1));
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
                jk.Z(this.a, arrayList, i2, new rfc() {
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
                        s67 s67Var;
                        iga igaVar2;
                        long longValue;
                        String charSequence;
                        long longValue2;
                        Long l2;
                        String[] strArr;
                        boolean z5;
                        long j6;
                        int i16;
                        Long l3;
                        s67 s67Var2;
                        haa b;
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
                        s67 s67Var3;
                        s67 s67Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        long longValue4;
                        String charSequence3;
                        long longValue5;
                        HashMap hashMap2 = (HashMap) obj;
                        dha dhaVar = dha.this;
                        String[] strArr2 = dhaVar.J1;
                        hga hgaVar2 = dhaVar.m1;
                        iga igaVar3 = dhaVar.n1;
                        HashMap hashMap3 = dhaVar.Q1;
                        Long l6 = 0L;
                        zj6 zj6Var2 = dhaVar.P1;
                        ArrayList arrayList4 = dhaVar.I1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z8 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i18 = 0;
                            boolean z9 = false;
                            while (true) {
                                if (i18 < zj6Var2.m()) {
                                    boolean z10 = z8;
                                    long j8 = zj6Var2.j(i18);
                                    boolean C2 = ye7.t1(dhaVar.a).C2(j8);
                                    hga hgaVar3 = hgaVar2;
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
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.f(j8));
                                    if (tL_forumTopic3 != null && C2) {
                                        i17 = i18;
                                        z7 = C2;
                                        j7 = fh3.n(tL_forumTopic3.from_id);
                                    } else {
                                        i17 = i18;
                                        z7 = C2;
                                        j7 = 0;
                                    }
                                    if (tL_forumTopic3 != null && !z7) {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        s67Var3 = new s67(dhaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    } else {
                                        l5 = l6;
                                        arrayList2 = arrayList4;
                                        charSequenceArr2 = charSequenceArr3;
                                        s67Var3 = null;
                                    }
                                    if (s67Var3 != null) {
                                        s67Var3.p = true;
                                    }
                                    if (hgaVar3.getTag() != null && igaVar3.a.length() > 0) {
                                        CharSequence charSequence4 = charSequenceArr2[0];
                                        if (charSequence4 == null) {
                                            charSequence3 = null;
                                        } else {
                                            charSequence3 = charSequence4.toString();
                                        }
                                        r11 = 0;
                                        s67Var4 = s67Var3;
                                        ArrayList arrayList7 = arrayList5;
                                        haa b2 = haa.b(charSequence3, j8, s67Var4, s67Var3, null, true, arrayList7, null, null, z10, 0, 0, null, false);
                                        arrayList3 = arrayList7;
                                        z10 = z10;
                                        if (l7 == null) {
                                            longValue5 = 0;
                                        } else {
                                            longValue5 = l7.longValue();
                                        }
                                        b2.Q = longValue5;
                                        b2.R = j7;
                                        jaa.B(dhaVar.a).q0(b2);
                                    } else {
                                        s67Var4 = s67Var3;
                                        arrayList3 = arrayList5;
                                        r11 = 0;
                                    }
                                    jaa B = jaa.B(dhaVar.a);
                                    s67 s67Var5 = s67Var4;
                                    ArrayList arrayList8 = dhaVar.I1;
                                    boolean z11 = !dhaVar.D2;
                                    if (l7 == null) {
                                        longValue4 = 0;
                                    } else {
                                        longValue4 = l7.longValue();
                                    }
                                    boolean z12 = z10;
                                    int p0 = B.p0(arrayList8, j8, z11, false, z12, 0, 0, s67Var5, i13, longValue4, j7, null);
                                    if (p0 != 0) {
                                        arrayList6.add(Long.valueOf(j8));
                                    }
                                    if (zj6Var2.m() == 1) {
                                        jk.q0(p0, r11, dhaVar.a2);
                                        if (p0 != 0) {
                                            z9 = z6;
                                            tL_forumTopic = r11;
                                            break;
                                        }
                                    }
                                    i18 = i17 + 1;
                                    arrayList5 = arrayList3;
                                    z8 = z12;
                                    hgaVar2 = hgaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) zj6Var2.f(longValue6);
                                zj6Var2.l(longValue6);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!zj6Var2.i()) {
                                int size2 = arrayList2.size();
                                if (zj6Var2.m() == 1) {
                                    tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.n(0));
                                } else {
                                    tL_forumTopic2 = tL_forumTopic;
                                }
                                dhaVar.M0(zj6Var2, size2, tL_forumTopic2, !z9);
                            }
                        } else {
                            boolean z13 = z8;
                            rga rgaVar2 = dhaVar.R1;
                            if (rgaVar2 != null) {
                                r12 = rgaVar2.e;
                            } else {
                                r12 = 0;
                            }
                            if (dhaVar.A2 != null) {
                                int i20 = 0;
                                boolean z14 = false;
                                while (i20 < zj6Var2.m()) {
                                    long j9 = zj6Var2.j(i20);
                                    boolean C22 = ye7.t1(dhaVar.a).C2(j9);
                                    if (hashMap2 == null) {
                                        l2 = l6;
                                    } else {
                                        l2 = (Long) hashMap2.get(Long.valueOf(j9));
                                    }
                                    if (l2 != null && l2.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.f(j9));
                                    if (tL_forumTopic4 != null && C22) {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = fh3.n(tL_forumTopic4.from_id);
                                    } else {
                                        strArr = strArr2;
                                        z5 = z14;
                                        j6 = 0;
                                    }
                                    if (tL_forumTopic4 != null && !C22) {
                                        i16 = i20;
                                        l3 = l2;
                                        s67Var2 = new s67(dhaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    } else {
                                        i16 = i20;
                                        l3 = l2;
                                        s67Var2 = null;
                                    }
                                    if (dhaVar.A2 == null) {
                                        if (hgaVar2.getTag() != null && igaVar3.a.length() > 0) {
                                            CharSequence charSequence5 = charSequenceArr3[0];
                                            if (charSequence5 == null) {
                                                charSequence2 = null;
                                            } else {
                                                charSequence2 = charSequence5.toString();
                                            }
                                            boolean z15 = z13;
                                            b = haa.b(charSequence2, j9, s67Var2, s67Var2, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                            z13 = z15;
                                        } else {
                                            b = haa.b(strArr[r12], j9, s67Var2, s67Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        }
                                    } else {
                                        if (hgaVar2.getTag() != null && igaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            s67 s67Var6 = s67Var2;
                                            s67Var2 = s67Var6;
                                            jaa.B(dhaVar.a).q0(haa.b(charSequenceArr3[0].toString(), j9, null, s67Var6, null, true, null, null, null, z13, 0, 0, null, false));
                                        }
                                        b = haa.b(null, j9, s67Var2, s67Var2, null, true, null, null, null, z13, 0, 0, null, false);
                                        b.I = dhaVar.A2;
                                    }
                                    if (l3 == null) {
                                        longValue3 = 0;
                                    } else {
                                        longValue3 = l3.longValue();
                                    }
                                    b.Q = longValue3;
                                    b.R = j6;
                                    jaa.B(dhaVar.a).q0(b);
                                    i20 = i16 + 1;
                                    z14 = z5;
                                    strArr2 = strArr;
                                }
                                z3 = z14;
                            } else if (strArr2[r12] != null) {
                                int i21 = 0;
                                boolean z16 = false;
                                while (i21 < zj6Var2.m()) {
                                    long j10 = zj6Var2.j(i21);
                                    boolean C23 = ye7.t1(dhaVar.a).C2(j10);
                                    if (hashMap2 == null) {
                                        l = l6;
                                    } else {
                                        l = (Long) hashMap2.get(Long.valueOf(j10));
                                    }
                                    if (l != null && l.longValue() > 0) {
                                        z16 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic5 = (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.f(j10));
                                    if (tL_forumTopic5 != null && C23) {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = fh3.n(tL_forumTopic5.from_id);
                                    } else {
                                        i15 = i21;
                                        hashMap = hashMap2;
                                        j5 = 0;
                                    }
                                    if (tL_forumTopic5 != null && !C23) {
                                        z4 = z16;
                                        c = 0;
                                        s67Var = new s67(dhaVar.a, tL_forumTopic5.topicStartMessage, false, false);
                                    } else {
                                        z4 = z16;
                                        c = 0;
                                        s67Var = null;
                                    }
                                    if (hgaVar2.getTag() != null && igaVar3.a.length() > 0) {
                                        CharSequence charSequence6 = charSequenceArr3[c];
                                        if (charSequence6 == null) {
                                            charSequence = null;
                                        } else {
                                            charSequence = charSequence6.toString();
                                        }
                                        boolean z17 = z13;
                                        haa b3 = haa.b(charSequence, j10, s67Var, s67Var, null, true, arrayList5, null, null, z17, 0, 0, null, false);
                                        z13 = z17;
                                        if (l == null) {
                                            igaVar2 = igaVar3;
                                            longValue2 = 0;
                                        } else {
                                            igaVar2 = igaVar3;
                                            longValue2 = l.longValue();
                                        }
                                        b3.Q = longValue2;
                                        b3.R = j5;
                                        jaa.B(dhaVar.a).q0(b3);
                                    } else {
                                        igaVar2 = igaVar3;
                                    }
                                    s67 s67Var7 = s67Var;
                                    haa b4 = haa.b(strArr2[r12], j10, s67Var7, s67Var7, null, true, null, null, null, z13, 0, 0, null, false);
                                    if (l == null) {
                                        longValue = 0;
                                    } else {
                                        longValue = l.longValue();
                                    }
                                    b4.Q = longValue;
                                    b4.R = j5;
                                    jaa.B(dhaVar.a).q0(b4);
                                    i21 = i15 + 1;
                                    z16 = z4;
                                    igaVar3 = igaVar2;
                                    hashMap2 = hashMap;
                                }
                                z3 = z16;
                            } else {
                                i14 = 0;
                                z3 = false;
                                dhaVar.M0(zj6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.n(i14)), !z3);
                            }
                            i14 = 0;
                            dhaVar.M0(zj6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(zj6Var2.n(i14)), !z3);
                        }
                        tga tgaVar = dhaVar.n2;
                        if (tgaVar != null) {
                            tgaVar.u();
                        }
                        dhaVar.dismiss();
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
        hga hgaVar = this.m1;
        if (hgaVar.getTag() != null) {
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
        hgaVar.setTag(num);
        iga igaVar = this.n1;
        if (igaVar.getEditText().isFocused()) {
            hm.t1(igaVar.getEditText());
        }
        igaVar.k(true);
        FrameLayout frameLayout = this.X1;
        hga hgaVar2 = this.p1;
        FrameLayout frameLayout2 = this.q1;
        if (z) {
            hgaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            hgaVar2.setVisibility(0);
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
            WeakHashMap weakHashMap = lkc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.x1;
        if (linearLayout != null) {
            if (!z) {
                i2 = 1;
            }
            WeakHashMap weakHashMap2 = lkc.a;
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
        arrayList.add(ObjectAnimator.ofFloat(hgaVar, property, f));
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
        arrayList.add(ObjectAnimator.ofFloat(hgaVar2, property2, f2));
        Property property3 = View.SCALE_Y;
        if (z) {
            f8 = 1.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(hgaVar2, property3, f8));
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(hgaVar2, property, f3));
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
                f6 = hm.L(f4);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, property4, f6));
        }
        this.y1.playTogether(arrayList);
        this.y1.setInterpolator(new DecelerateInterpolator());
        this.y1.setDuration(180L);
        this.y1.addListener(new nga(this, z, (byte) 1));
        this.y1.start();
    }

    public final void T0(long j, View view) {
        String str;
        v31 K;
        int i = -this.C2;
        this.C2 = i;
        hm.A3(i, view, null);
        xx0.APP_ERROR.a();
        if (j >= 0) {
            str = nec.r(ye7.t1(this.a).Y1(Long.valueOf(j)));
        } else {
            str = "";
        }
        boolean N3 = ye7.t1(this.a).N3();
        wqb wqbVar = this.J0;
        FrameLayout frameLayout = this.v1;
        if (N3) {
            K = new d41(frameLayout, wqbVar).Q(2131624211, 36, hm.S2(nd6.a0(null, null, 2131743383, str)));
        } else {
            K = new d41(frameLayout, wqbVar).K(2131624211, hm.S2(nd6.a0(null, null, 2131743383, str)), nd6.M0(2131743382, null), new zfa(this, (byte) 1));
        }
        K.j();
    }

    public final void U0() {
        hb hbVar;
        hga hgaVar = this.m1;
        if (hgaVar == null) {
            return;
        }
        iga igaVar = this.n1;
        if (igaVar != null && igaVar.m()) {
            igaVar.getEmojiPaddingShown();
        } else {
            pga pgaVar = this.y2;
            if (pgaVar != null && (hbVar = pgaVar.I) != null && !hbVar.f) {
                Typeface typeface = hm.a;
            }
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.X1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + hm.L(48.0f);
        }
        FrameLayout frameLayout2 = this.q1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        hgaVar.setTranslationY(f2);
        this.p1.setTranslationY(f2);
    }

    public final void V0() {
        ega egaVar;
        int i;
        int i2;
        if (!this.m2) {
            boolean z = this.G2;
            ega egaVar2 = this.A1;
            ega egaVar3 = this.B1;
            if (z) {
                egaVar = egaVar3;
            } else {
                egaVar = egaVar2;
            }
            if (egaVar.getChildCount() > 0) {
                View childAt = egaVar.getChildAt(0);
                for (int i3 = 0; i3 < egaVar.getChildCount(); i3++) {
                    if (egaVar.getChildAt(i3).getTop() < childAt.getTop()) {
                        childAt = egaVar.getChildAt(i3);
                    }
                }
                e99 e99Var = (e99) egaVar.H(childAt);
                int top = childAt.getTop() - hm.L(8.0f);
                if (top > 0 && e99Var != null && e99Var.b() == 0) {
                    i = top;
                } else {
                    i = 0;
                }
                if (top >= 0 && e99Var != null && e99Var.b() == 0) {
                    this.F2 = childAt.getTop();
                    O0(false);
                } else {
                    this.F2 = Integer.MAX_VALUE;
                    O0(true);
                    top = i;
                }
                u99 u99Var = this.z1;
                if (u99Var.getVisibility() == 0) {
                    if (u99Var.getChildCount() > 0) {
                        View childAt2 = u99Var.getChildAt(0);
                        for (int i4 = 0; i4 < u99Var.getChildCount(); i4++) {
                            if (u99Var.getChildAt(i4).getTop() < childAt2.getTop()) {
                                childAt2 = u99Var.getChildAt(i4);
                            }
                        }
                        e99 e99Var2 = (e99) u99Var.H(childAt2);
                        int top2 = childAt2.getTop() - hm.L(8.0f);
                        if (top2 > 0 && e99Var2 != null && e99Var2.b() == 0) {
                            i2 = top2;
                        } else {
                            i2 = 0;
                        }
                        if (top2 >= 0 && e99Var2 != null && e99Var2.b() == 0) {
                            this.F2 = childAt2.getTop();
                            O0(false);
                        } else {
                            this.F2 = Integer.MAX_VALUE;
                            O0(true);
                            top2 = i2;
                        }
                        top = hm.U1(u99Var.getAlpha(), top, top2);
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
                    egaVar2.setTopGlowOffset(i6);
                    int i7 = (int) (this.o2 + f);
                    this.k2 = i7;
                    egaVar3.setTopGlowOffset(i7);
                    int i8 = (int) (f + this.o2);
                    this.k2 = i8;
                    u99Var.setTopGlowOffset(i8);
                    this.l1.setTranslationY(this.k2 + this.o2);
                    this.L1.setTranslationY(this.k2 + this.o2);
                    this.b.invalidate();
                }
            }
        }
    }

    public final void W0() {
        yoa yoaVar = this.u1;
        if (yoaVar != null) {
            String J0 = J0();
            if (J0.startsWith("https://")) {
                J0 = J0.substring(8);
            } else if (J0.startsWith("http://")) {
                J0 = J0.substring(7);
            }
            yoaVar.l(J0, false);
        }
    }

    public final void X0(int i) {
        int size;
        boolean z;
        boolean z2;
        zj6 zj6Var = this.P1;
        if (zj6Var.m() == 0) {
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
        iga igaVar = this.n1;
        if (tag != null && igaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < zj6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) zj6Var.n(i2)).id;
            long N1 = ye7.t1(this.a).N1(j2);
            if (N1 <= 0) {
                N1 = fh3.j(ye7.t1(this.a).Q2(j2));
            }
            j += N1;
        }
        int max = Math.max(1, zj6Var.m());
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        kj3 kj3Var = this.o1;
        kj3Var.g(max, z);
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        kj3Var.i(size, j, z2);
        S0(true);
        igaVar.setPadding(0, 0, Math.max(hm.L(84.0f), kj3Var.l()), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.r;
        if (i == i3) {
            wga wgaVar = this.F1;
            if (wgaVar != null) {
                wgaVar.E();
            }
            op7.f(this.a).n(this, i3);
        }
    }

    @Override
    public final void dismiss() {
        iga igaVar = this.n1;
        if (igaVar != null) {
            hm.t1(igaVar.getEditText());
        }
        this.T1 = false;
        super.dismiss();
        op7.f(this.a).n(this, op7.r);
    }

    @Override
    public final void onBackPressed() {
        if (this.x2 != null) {
            F0();
            return;
        }
        iga igaVar = this.n1;
        if (igaVar != null && igaVar.e) {
            igaVar.k(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void q0() {
        boolean z;
        try {
            super.q0();
            h15 h15Var = this.K2;
            if (h15Var != null) {
                h15Var.a(brb.v0(brb.d6, this.J0));
            }
            dy0 dy0Var = this.c;
            if (dy0Var != null) {
                if (hm.B(brb.v0(brb.h5, this.J0)) > 0.721f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.S2) {
                    this.S2 = z;
                    hm.j3(dy0Var, z);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public void N0(View view) {
    }

    public void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public dha(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public dha(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, wqb wqbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, wqbVar);
    }
}
