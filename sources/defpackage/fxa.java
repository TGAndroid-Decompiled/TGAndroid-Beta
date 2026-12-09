package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class fxa extends dic {
    public cxa e;
    public exa f;
    public exa[] h;
    public String[] n;
    public String r;
    public byte s;
    public final Runnable w;
    public boolean x;
    public LinearLayout y;

    public fxa(String str) {
        this.h = new exa[0];
        this.n = new String[0];
        this.w = new bxa(this, (byte) 0);
        this.r = str;
    }

    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
        LinearLayout linearLayout = this.y;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(21.0f), bm.M(16.0f), bm.M(21.0f), bm.M(13.0f));
            FrameLayout d0 = d0(2131232780, kh6.M0(2131744910, null), kh6.M0(2131744911, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = nwb.q6;
            int w0 = nwb.w0(i, getResourceProvider());
            textView.setTextColor(w0);
            SpannableStringBuilder append = new SpannableStringBuilder(kh6.M0(2131744904, null)).append((CharSequence) " >");
            wo2 wo2Var = new wo2(2131232069, 0);
            wo2Var.a(i);
            wo2Var.c(bm.M(16.0f));
            wo2Var.F = bm.M(10.0f);
            wo2Var.r = -bm.M(4.5f);
            wo2Var.s = bm.M(1.0f);
            append.setSpan(wo2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(bm.M(6.75f), bm.M(3.0f), bm.M(5.0f), bm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(bm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(nwb.r1(0.14f, w0)), null, gradientDrawable));
            textView.setOnClickListener(new dxa(this, (byte) 1));
            ((LinearLayout) d0.getChildAt(1)).addView(textView, k1f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(2131232781, kh6.M0(2131744891, null), kh6.M0(2131744912, null)));
            linearLayout.addView(d0(2131232779, kh6.M0(2131744925, null), kh6.M0(2131744913, null)), k1f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, k1f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(nwb.w0(nwb.d6, getResourceProvider()));
            this.y = linearLayout;
        }
        arrayList.add(sgc.j(12, linearLayout));
        arrayList.add(sgc.D(null));
        sgc i2 = sgc.i(6, kh6.M0(2131744899, null));
        i2.M(xi7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(sgc.D(kh6.M0(2131744898, null)));
        bicVar.V();
        arrayList.add(sgc.u(2, kh6.M0(2131744907, null)));
        exa exaVar = this.f;
        if (exaVar != null) {
            arrayList.add(sgc.j(1, exaVar));
        }
        int i3 = 0;
        while (true) {
            exa[] exaVarArr = this.h;
            if (i3 >= exaVarArr.length) {
                break;
            }
            exa exaVar2 = exaVarArr[i3];
            if (exaVar2 != null) {
                arrayList.add(sgc.j(i3 + 100, exaVar2));
            }
            i3++;
        }
        boolean z = o21.a;
        this.x = DictationAsr.m();
        exa[] exaVarArr2 = this.h;
        if (exaVarArr2.length > 0 && exaVarArr2[exaVarArr2.length - 1] != null) {
            exa exaVar3 = exaVarArr2[exaVarArr2.length - 1];
            if (!exaVar3.f) {
                exaVar3.f = true;
                exaVar3.requestLayout();
                exaVar3.invalidate();
            }
        }
        if (this.x) {
            sgc e = sgc.e(4, kh6.M0(2131744924, null));
            e.s = true;
            arrayList.add(e);
        }
        sgc e2 = sgc.e(5, kh6.M0(2131744923, null));
        e2.s = true;
        arrayList.add(e2);
        bicVar.U();
        arrayList.add(sgc.D(null));
        boolean G = DictationAsr.G(this.currentAccount);
        bicVar.V();
        arrayList.add(sgc.u(3, kh6.M0(2131744868, null)));
        sgc y = sgc.y(10, kh6.M0(2131744866, null));
        y.M(G);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(kh6.M0(2131744870, null)).append((CharSequence) "  *");
        at8 at8Var = ct8.d().f;
        if (at8Var != null) {
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), at8Var);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            append2.setSpan(new ImageSpan(pmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        sgc y2 = sgc.y(11, append2);
        y2.M(!G);
        arrayList.add(y2);
        bicVar.U();
        arrayList.add(sgc.D(kh6.M0(2131744867, null)));
        sgc i4 = sgc.i(8, "Show Detected Languages");
        i4.M(DictationAsr.L());
        arrayList.add(i4);
        arrayList.add(sgc.D(null));
        sgc i5 = sgc.i(13, kh6.M0(2131744893, null));
        i5.M(DictationAsr.K());
        arrayList.add(i5);
        arrayList.add(sgc.D(kh6.M0(2131744892, null)));
        i0();
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131744894, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        boolean z;
        vo3[] W;
        boolean z2;
        int i = sgcVar.d;
        if (i != 4) {
            if (i != 5) {
                if (i != 6) {
                    if (i != 8) {
                        if (i != 13) {
                            if (i != 10) {
                                if (i == 11) {
                                    z2 = false;
                                } else {
                                    return;
                                }
                            } else {
                                z2 = true;
                            }
                            if (!z2 && !njc.h(this.currentAccount).p()) {
                                e41 J = m41.b0(this).J(2131624214, bm.V2(kh6.M0(2131744869, null)), kh6.M0(2131743148, null), 2750, false, new bxa(this, (byte) 1));
                                i31 i31Var = J.e;
                                if (i31Var instanceof l31) {
                                    ((l31) i31Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.G(this.currentAccount)) {
                                if (njc.h(this.currentAccount).p()) {
                                    xi7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (njc.h(i2).o()) {
                                        dv7.f(i2).k(dv7.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean K = DictationAsr.K();
                            boolean z3 = !K;
                            if (z3 != DictationAsr.K()) {
                                xi7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!K && DictationAsr.m()) {
                                    DictationAsr.x(true);
                                }
                                if (K) {
                                    for (vo3 vo3Var : DictationAsr.W()) {
                                        synchronized (vo3Var) {
                                            DictationAsr.f0(vo3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        xi7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.L()).apply();
                    }
                } else {
                    xi7.e1().edit().putBoolean("asr_live_text", !xi7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (njc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ml7 a0 = ml7.a0(i3);
                        a0.a.b(new le7(a0, new va((byte) 7, this, z), (byte) 23));
                    }
                }
                return;
            }
        } else {
            DictationAsr.r();
        }
        this.a.h3.O(true);
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        exa exaVar = new exa(context, null, kh6.M0(2131744926, null), false, true);
        this.f = exaVar;
        exaVar.setOnClickListener(new dxa(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.j(this.w);
        zp3.k();
        f0();
        g0();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = nwb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(nwb.w0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, k1f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(nwb.w0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        ic6 ic6Var = new ic6(parentActivity, getResourceProvider());
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setTextColor(nwb.w0(nwb.B6, getResourceProvider()));
        ic6Var.setLineSpacing(bm.M(1.5f), 1.0f);
        ic6Var.setText(str2);
        linearLayout.addView(ic6Var, k1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, k1f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void e0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] P = DictationAsr.P();
        this.n = P;
        this.h = new exa[P.length];
        int i = 0;
        while (i < P.length) {
            vo3 V = DictationAsr.V(P[i]);
            if (i != 0 && DictationAsr.V(P[i - 1]) == V) {
                z = false;
            } else {
                z = true;
            }
            if (i < P.length - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String t = lp3.t(P[i]);
            exa[] exaVarArr = this.h;
            String str2 = P[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            exa exaVar = new exa(context2, str2, str, z, z2);
            exaVarArr[i] = exaVar;
            exaVar.l0 = new fqa(this, exaVar, (byte) 4);
            exaVar.m0 = new bxa(this, (byte) 2);
            exaVar.setOnClickListener(new px8(this, exaVar, (byte) 17));
            i++;
            context = context2;
        }
    }

    public final void f0() {
        int i;
        int H1;
        if (this.r != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.n;
                if (i2 < strArr.length) {
                    if (rp3.g(strArr[i2], this.r)) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0 && (H1 = this.a.H1((i = i2 + 100))) >= 0) {
                this.r = null;
                boolean z = this.a.getLayoutManager() instanceof ra6;
                za zaVar = this.a;
                if (z) {
                    ((ra6) zaVar.getLayoutManager()).g1(H1, bm.M(120.0f));
                } else {
                    zaVar.z0(H1);
                }
                bm.g3(new xh7(this, i, (byte) 23), 200L);
            }
        }
    }

    public final void g0() {
        za zaVar;
        int H1;
        byte b = this.s;
        if (b != 0 && (zaVar = this.a) != null && (H1 = zaVar.H1(b)) >= 0) {
            this.s = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof ra6;
            za zaVar2 = this.a;
            if (z) {
                ((ra6) zaVar2.getLayoutManager()).g1(H1, bm.M(120.0f));
            } else {
                zaVar2.z0(H1);
            }
            bm.g3(new rx1(this, b, (byte) 6), 200L);
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final iwb getResourceProvider() {
        cxa cxaVar = this.e;
        if (cxaVar == null) {
            final iwb resourceProvider = super.getResourceProvider();
            ?? r1 = new iwb() {
                @Override
                public final boolean b() {
                    return nwb.I.o();
                }

                @Override
                public final void c(float f, float f2, int i, int i2) {
                    nwb.q(f, f2, i, i2);
                }

                @Override
                public final ColorFilter d() {
                    return nwb.v3;
                }

                @Override
                public final Paint e(String str) {
                    return nwb.U0(str);
                }

                @Override
                public final boolean f() {
                    return bna.C0;
                }

                @Override
                public final int g(int i) {
                    return j(i);
                }

                @Override
                public final Drawable getDrawable(String str) {
                    return null;
                }

                @Override
                public final boolean h() {
                    return false;
                }

                @Override
                public final int j(int i) {
                    fxa fxaVar = fxa.this;
                    boolean h0 = fxaVar.h0();
                    iwb iwbVar = resourceProvider;
                    if (h0 && i == nwb.N6) {
                        return nwb.w0(nwb.Di, iwbVar);
                    }
                    if (fxaVar.h0() && i == nwb.L6) {
                        return vo2.f(0.28f, nwb.w0(nwb.Di, iwbVar), -1);
                    }
                    return nwb.w0(i, iwbVar);
                }

                @Override
                public final int l(int i) {
                    return j(i);
                }

                @Override
                public final iwb i() {
                    return this;
                }

                @Override
                public final void k(int i, int i2) {
                }
            };
            this.e = r1;
            return r1;
        }
        return cxaVar;
    }

    public final boolean h0() {
        if (bm.B(nwb.w0(nwb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void i0() {
        exa[] exaVarArr;
        exa exaVar = this.f;
        if (exaVar != null) {
            exaVar.e();
        }
        for (exa exaVar2 : this.h) {
            if (exaVar2 != null) {
                exaVar2.e();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.e0(this.w);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public fxa() {
        this.h = new exa[0];
        this.n = new String[0];
        this.w = new bxa(this, (byte) 0);
    }
}
