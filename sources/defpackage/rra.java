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
public final class rra extends pcc {
    public ora e;
    public qra f;
    public qra[] h = new qra[0];
    public String[] n = new String[0];
    public final nra r = new nra(this, (byte) 0);
    public boolean s;
    public LinearLayout w;

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        LinearLayout linearLayout = this.w;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(hm.L(21.0f), hm.L(16.0f), hm.L(21.0f), hm.L(13.0f));
            FrameLayout d0 = d0(2131232770, nd6.M0(2131744942, null), nd6.M0(2131744943, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = brb.q6;
            int v0 = brb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(nd6.M0(2131744936, null)).append((CharSequence) " >");
            do2 do2Var = new do2(2131232065, 0);
            do2Var.a(i);
            do2Var.c(hm.L(16.0f));
            do2Var.F = hm.L(10.0f);
            do2Var.r = -hm.L(4.5f);
            do2Var.s = hm.L(1.0f);
            append.setSpan(do2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(hm.L(6.75f), hm.L(3.0f), hm.L(5.0f), hm.L(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(hm.L(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(brb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new pra(this, (byte) 1));
            ((LinearLayout) d0.getChildAt(1)).addView(textView, dve.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(2131232771, nd6.M0(2131744925, null), nd6.M0(2131744944, null)));
            linearLayout.addView(d0(2131232769, nd6.M0(2131744957, null), nd6.M0(2131744945, null)), dve.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, dve.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(brb.v0(brb.d6, getResourceProvider()));
            this.w = linearLayout;
        }
        arrayList.add(ebc.j(12, linearLayout));
        arrayList.add(ebc.C(null));
        ebc i2 = ebc.i(6, nd6.M0(2131744931, null));
        i2.L(ye7.f1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(ebc.C(nd6.M0(2131744930, null)));
        nccVar.V();
        bq1.o(2131744939, null, arrayList);
        qra qraVar = this.f;
        if (qraVar != null) {
            arrayList.add(ebc.j(1, qraVar));
        }
        int i3 = 0;
        while (true) {
            qra[] qraVarArr = this.h;
            if (i3 >= qraVarArr.length) {
                break;
            }
            qra qraVar2 = qraVarArr[i3];
            if (qraVar2 != null) {
                arrayList.add(ebc.j(i3 + 100, qraVar2));
            }
            i3++;
        }
        boolean l = DictationAsr.l();
        this.s = l;
        qra[] qraVarArr2 = this.h;
        if (qraVarArr2.length > 0 && qraVarArr2[qraVarArr2.length - 1] != null) {
            qra qraVar3 = qraVarArr2[qraVarArr2.length - 1];
            if (qraVar3.f != l) {
                qraVar3.f = l;
                qraVar3.requestLayout();
                qraVar3.invalidate();
            }
        }
        if (this.s) {
            ebc e = ebc.e(4, nd6.M0(2131744956, null));
            e.s = true;
            arrayList.add(e);
        }
        nccVar.U();
        arrayList.add(ebc.C(null));
        boolean C = DictationAsr.C(this.currentAccount);
        nccVar.V();
        arrayList.add(ebc.u(nd6.M0(2131744903, null)));
        ebc x = ebc.x(10, nd6.M0(2131744901, null));
        x.L(C);
        arrayList.add(x);
        SpannableStringBuilder append2 = new SpannableStringBuilder(nd6.M0(2131744905, null)).append((CharSequence) "  *");
        ln8 ln8Var = nn8.d().f;
        if (ln8Var != null) {
            vm vmVar = new vm(hm.L(18.0f), hm.L(18.0f), ln8Var);
            vmVar.setBounds(0, 0, hm.L(18.0f), hm.L(18.0f));
            append2.setSpan(new ImageSpan(vmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        ebc x2 = ebc.x(11, append2);
        x2.L(!C);
        arrayList.add(x2);
        nccVar.U();
        arrayList.add(ebc.C(nd6.M0(2131744902, null)));
        boolean z = f21.a;
        ebc i4 = ebc.i(8, "Show Detected Languages");
        i4.L(DictationAsr.E());
        arrayList.add(i4);
        arrayList.add(ebc.C(null));
        g0();
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131744926, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        boolean z;
        boolean z2;
        int i = ebcVar.d;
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
                        if (!z2 && !aec.h(this.currentAccount).p()) {
                            v31 J = d41.b0(this).J(2131624211, hm.S2(nd6.M0(2131744904, null)), nd6.M0(2131743183, null), 2750, false, new nra(this, (byte) 1));
                            z21 z21Var = J.e;
                            if (z21Var instanceof c31) {
                                ((c31) z21Var).b.setMaxLines(5);
                            }
                            J.j();
                            return;
                        } else if (z2 != DictationAsr.C(this.currentAccount)) {
                            if (aec.h(this.currentAccount).p()) {
                                ye7.f1().edit().putBoolean("asr_local_premium", z2).apply();
                            }
                            for (int i2 = 0; i2 < 4; i2++) {
                                if (aec.h(i2).o()) {
                                    op7.f(i2).k(op7.E1, new Object[0]);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        ye7.f1().edit().putBoolean("asr_show_detected", !DictationAsr.E()).apply();
                    }
                } else {
                    ye7.f1().edit().putBoolean("asr_live_text", !ye7.f1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (aec.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nh7 a0 = nh7.a0(i3);
                        a0.a.c(new sa7(a0, new sa((byte) 6, this, z), (byte) 16));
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
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        qra qraVar = new qra(context, null, nd6.M0(2131744958, null), false, true);
        this.f = qraVar;
        qraVar.setOnClickListener(new pra(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.r);
        xo3.j();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = brb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(brb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, dve.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(brb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        n86 n86Var = new n86(parentActivity, getResourceProvider());
        n86Var.setTextSize(1, 14.0f);
        n86Var.setTextColor(brb.v0(brb.B6, getResourceProvider()));
        n86Var.setLineSpacing(hm.L(1.5f), 1.0f);
        n86Var.setText(str2);
        linearLayout.addView(n86Var, dve.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, dve.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void e0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] I = DictationAsr.I();
        this.n = I;
        this.h = new qra[I.length];
        int i = 0;
        while (i < I.length) {
            un3 N = DictationAsr.N(I[i]);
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
            String t = io3.t(I[i]);
            qra[] qraVarArr = this.h;
            String str2 = I[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            qra qraVar = new qra(context2, str2, str, z, z2);
            qraVarArr[i] = qraVar;
            qraVar.i0 = new naa(this, qraVar, (byte) 10);
            qraVar.setOnClickListener(new y09(this, qraVar, (byte) 12));
            i++;
            context = context2;
        }
    }

    public final boolean f0() {
        if (hm.B(brb.v0(brb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void g0() {
        qra[] qraVarArr;
        qra qraVar = this.f;
        if (qraVar != null) {
            qraVar.e();
        }
        for (qra qraVar2 : this.h) {
            if (qraVar2 != null) {
                qraVar2.e();
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final wqb getResourceProvider() {
        ora oraVar = this.e;
        if (oraVar == null) {
            final wqb resourceProvider = super.getResourceProvider();
            ?? r1 = new wqb() {
                @Override
                public final boolean a() {
                    return brb.I.o();
                }

                @Override
                public final void b(float f, float f2, int i, int i2) {
                    brb.q(f, f2, i, i2);
                }

                @Override
                public final ColorFilter c() {
                    return brb.v3;
                }

                @Override
                public final Paint d(String str) {
                    return brb.T0(str);
                }

                @Override
                public final boolean e() {
                    return rha.D0;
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
                    rra rraVar = rra.this;
                    boolean f0 = rraVar.f0();
                    wqb wqbVar = resourceProvider;
                    if (f0 && i == brb.N6) {
                        return brb.v0(brb.Fi, wqbVar);
                    }
                    if (rraVar.f0() && i == brb.L6) {
                        return co2.f(0.28f, brb.v0(brb.Fi, wqbVar), -1);
                    }
                    return brb.v0(i, wqbVar);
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
        return oraVar;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.V(this.r);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
