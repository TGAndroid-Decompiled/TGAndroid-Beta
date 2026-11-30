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
public final class qsa extends ldc {
    public nsa e;
    public psa f;
    public psa[] h = new psa[0];
    public String[] n = new String[0];
    public final msa r = new msa(this, (byte) 0);
    public boolean s;
    public LinearLayout w;

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        LinearLayout linearLayout = this.w;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(hl.M(21.0f), hl.M(16.0f), hl.M(21.0f), hl.M(13.0f));
            FrameLayout c0 = c0(2131232772, xd6.M0(2131744966, null), xd6.M0(2131744967, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = xrb.q6;
            int v0 = xrb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(xd6.M0(2131744960, null)).append((CharSequence) " >");
            gn2 gn2Var = new gn2(2131232067, 0);
            gn2Var.a(i);
            gn2Var.c(hl.M(16.0f));
            gn2Var.F = hl.M(10.0f);
            gn2Var.r = -hl.M(4.5f);
            gn2Var.s = hl.M(1.0f);
            append.setSpan(gn2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(hl.M(6.75f), hl.M(3.0f), hl.M(5.0f), hl.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(hl.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(xrb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new osa(this, (byte) 1));
            ((LinearLayout) c0.getChildAt(1)).addView(textView, rwe.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(c0(2131232773, xd6.M0(2131744949, null), xd6.M0(2131744968, null)));
            linearLayout.addView(c0(2131232771, xd6.M0(2131744981, null), xd6.M0(2131744969, null)), rwe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(c0, rwe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(xrb.v0(xrb.d6, getResourceProvider()));
            this.w = linearLayout;
        }
        arrayList.add(acc.j(12, linearLayout));
        arrayList.add(acc.C(null));
        acc i2 = acc.i(6, xd6.M0(2131744955, null));
        i2.L(ef7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(acc.C(xd6.M0(2131744954, null)));
        jdcVar.V();
        dp1.o(2131744963, null, arrayList);
        psa psaVar = this.f;
        if (psaVar != null) {
            arrayList.add(acc.j(1, psaVar));
        }
        int i3 = 0;
        while (true) {
            psa[] psaVarArr = this.h;
            if (i3 >= psaVarArr.length) {
                break;
            }
            psa psaVar2 = psaVarArr[i3];
            if (psaVar2 != null) {
                arrayList.add(acc.j(i3 + 100, psaVar2));
            }
            i3++;
        }
        boolean l = DictationAsr.l();
        this.s = l;
        psa[] psaVarArr2 = this.h;
        if (psaVarArr2.length > 0 && psaVarArr2[psaVarArr2.length - 1] != null) {
            psa psaVar3 = psaVarArr2[psaVarArr2.length - 1];
            if (psaVar3.f != l) {
                psaVar3.f = l;
                psaVar3.requestLayout();
                psaVar3.invalidate();
            }
        }
        if (this.s) {
            acc e = acc.e(4, xd6.M0(2131744980, null));
            e.s = true;
            arrayList.add(e);
        }
        jdcVar.U();
        arrayList.add(acc.C(null));
        boolean C = DictationAsr.C(this.currentAccount);
        jdcVar.V();
        arrayList.add(acc.u(xd6.M0(2131744927, null)));
        acc x = acc.x(10, xd6.M0(2131744925, null));
        x.L(C);
        arrayList.add(x);
        SpannableStringBuilder append2 = new SpannableStringBuilder(xd6.M0(2131744929, null)).append((CharSequence) "  *");
        ko8 ko8Var = mo8.d().f;
        if (ko8Var != null) {
            vl vlVar = new vl(hl.M(18.0f), hl.M(18.0f), ko8Var);
            vlVar.setBounds(0, 0, hl.M(18.0f), hl.M(18.0f));
            append2.setSpan(new ImageSpan(vlVar, 2), append2.length() - 1, append2.length(), 33);
        }
        acc x2 = acc.x(11, append2);
        x2.L(!C);
        arrayList.add(x2);
        jdcVar.U();
        arrayList.add(acc.C(xd6.M0(2131744926, null)));
        boolean z = g11.a;
        acc i4 = acc.i(8, "Show Detected Languages");
        i4.L(DictationAsr.E());
        arrayList.add(i4);
        arrayList.add(acc.C(null));
        f0();
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131744950, null);
    }

    @Override
    public final void a0(acc accVar, View view) {
        boolean z;
        boolean z2;
        int i = accVar.d;
        if (i != 4) {
            if (i != 5) {
                if (i != 6) {
                    if (i != 8) {
                        if (i != 10) {
                            if (i == 11) {
                                z2 = false;
                            } else {
                                return;
                            }
                        } else {
                            z2 = true;
                        }
                        if (!z2 && !wec.h(this.currentAccount).p()) {
                            w21 J = e31.b0(this).J(2131624213, hl.T2(xd6.M0(2131744928, null)), xd6.M0(2131743207, null), 2750, false, new msa(this, (byte) 1));
                            a21 a21Var = J.e;
                            if (a21Var instanceof d21) {
                                ((d21) a21Var).b.setMaxLines(5);
                            }
                            J.j();
                            return;
                        } else if (z2 != DictationAsr.C(this.currentAccount)) {
                            if (wec.h(this.currentAccount).p()) {
                                ef7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                            }
                            for (int i2 = 0; i2 < 4; i2++) {
                                if (wec.h(i2).o()) {
                                    lq7.f(i2).k(lq7.E1, new Object[0]);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        ef7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.E()).apply();
                    }
                } else {
                    ef7.e1().edit().putBoolean("asr_live_text", !ef7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (wec.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        uh7 a0 = uh7.a0(i3);
                        a0.a.c(new ya7(a0, new sa((byte) 6, this, z), (byte) 16));
                    }
                }
                return;
            }
        } else {
            DictationAsr.q();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    public final FrameLayout c0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = xrb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(xrb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, rwe.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(xrb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        v86 v86Var = new v86(parentActivity, getResourceProvider());
        v86Var.setTextSize(1, 14.0f);
        v86Var.setTextColor(xrb.v0(xrb.B6, getResourceProvider()));
        v86Var.setLineSpacing(hl.M(1.5f), 1.0f);
        v86Var.setText(str2);
        linearLayout.addView(v86Var, rwe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, rwe.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        psa psaVar = new psa(context, null, xd6.M0(2131744982, null), false, true);
        this.f = psaVar;
        psaVar.setOnClickListener(new osa(this, (byte) 0));
        d0(context);
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.r);
        do3.j();
        return this.fragmentView;
    }

    public final void d0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] I = DictationAsr.I();
        this.n = I;
        this.h = new psa[I.length];
        int i = 0;
        while (i < I.length) {
            an3 N = DictationAsr.N(I[i]);
            if (i != 0 && DictationAsr.N(I[i - 1]) == N) {
                z = false;
            } else {
                z = true;
            }
            if (i < I.length - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String t = on3.t(I[i]);
            psa[] psaVarArr = this.h;
            String str2 = I[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            psa psaVar = new psa(context2, str2, str, z, z2);
            psaVarArr[i] = psaVar;
            psaVar.i0 = new yaa(this, psaVar, (byte) 13);
            psaVar.setOnClickListener(new b19(this, psaVar, (byte) 13));
            i++;
            context = context2;
        }
    }

    public final boolean e0() {
        if (hl.B(xrb.v0(xrb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void f0() {
        psa[] psaVarArr;
        psa psaVar = this.f;
        if (psaVar != null) {
            psaVar.e();
        }
        for (psa psaVar2 : this.h) {
            if (psaVar2 != null) {
                psaVar2.e();
            }
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final trb getResourceProvider() {
        nsa nsaVar = this.e;
        if (nsaVar == null) {
            final trb resourceProvider = super.getResourceProvider();
            ?? r1 = new trb() {
                @Override
                public final boolean a() {
                    return xrb.I.o();
                }

                @Override
                public final void b(float f, float f2, int i, int i2) {
                    xrb.q(f, f2, i, i2);
                }

                @Override
                public final ColorFilter c() {
                    return xrb.v3;
                }

                @Override
                public final Paint d(String str) {
                    return xrb.T0(str);
                }

                @Override
                public final boolean e() {
                    return qia.D0;
                }

                @Override
                public final int f(int i) {
                    return h(i);
                }

                @Override
                public final boolean g() {
                    return false;
                }

                @Override
                public final Drawable getDrawable(String str) {
                    return null;
                }

                @Override
                public final int h(int i) {
                    qsa qsaVar = qsa.this;
                    boolean e0 = qsaVar.e0();
                    trb trbVar = resourceProvider;
                    if (e0 && i == xrb.N6) {
                        return xrb.v0(xrb.Fi, trbVar);
                    }
                    if (qsaVar.e0() && i == xrb.L6) {
                        return fn2.f(0.28f, xrb.v0(xrb.Fi, trbVar), -1);
                    }
                    return xrb.v0(i, trbVar);
                }

                @Override
                public final int j(int i) {
                    return h(i);
                }

                @Override
                public final void i(int i, int i2) {
                }
            };
            this.e = r1;
            return r1;
        }
        return nsaVar;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.W(this.r);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
