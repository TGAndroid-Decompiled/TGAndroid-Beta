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
public final class nua extends mfc {
    public kua e;
    public mua f;
    public mua[] h;
    public String[] n;
    public String r;
    public final Runnable s;
    public boolean w;
    public LinearLayout x;

    public nua(String str) {
        this.h = new mua[0];
        this.n = new String[0];
        this.s = new jua(this, (byte) 0);
        this.r = str;
    }

    @Override
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        LinearLayout linearLayout = this.x;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(ol.M(21.0f), ol.M(16.0f), ol.M(21.0f), ol.M(13.0f));
            FrameLayout d0 = d0(2131232773, of6.M0(2131744961, null), of6.M0(2131744962, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = wtb.q6;
            int v0 = wtb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(of6.M0(2131744955, null)).append((CharSequence) " >");
            mo2 mo2Var = new mo2(2131232067, 0);
            mo2Var.a(i);
            mo2Var.c(ol.M(16.0f));
            mo2Var.F = ol.M(10.0f);
            mo2Var.r = -ol.M(4.5f);
            mo2Var.s = ol.M(1.0f);
            append.setSpan(mo2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(ol.M(6.75f), ol.M(3.0f), ol.M(5.0f), ol.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(ol.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(wtb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new lua(this, (byte) 1));
            ((LinearLayout) d0.getChildAt(1)).addView(textView, sye.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(2131232774, of6.M0(2131744944, null), of6.M0(2131744963, null)));
            linearLayout.addView(d0(2131232772, of6.M0(2131744976, null), of6.M0(2131744964, null)), sye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, sye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(wtb.v0(wtb.d6, getResourceProvider()));
            this.x = linearLayout;
        }
        arrayList.add(bec.j(12, linearLayout));
        arrayList.add(bec.D(null));
        bec i2 = bec.i(6, of6.M0(2131744950, null));
        i2.M(yg7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(bec.D(of6.M0(2131744949, null)));
        kfcVar.V();
        cq1.o(2131744958, null, arrayList);
        mua muaVar = this.f;
        if (muaVar != null) {
            arrayList.add(bec.j(1, muaVar));
        }
        int i3 = 0;
        while (true) {
            mua[] muaVarArr = this.h;
            if (i3 >= muaVarArr.length) {
                break;
            }
            mua muaVar2 = muaVarArr[i3];
            if (muaVar2 != null) {
                arrayList.add(bec.j(i3 + 100, muaVar2));
            }
            i3++;
        }
        boolean z = d21.a;
        this.w = DictationAsr.l();
        mua[] muaVarArr2 = this.h;
        if (muaVarArr2.length > 0 && muaVarArr2[muaVarArr2.length - 1] != null) {
            mua muaVar3 = muaVarArr2[muaVarArr2.length - 1];
            if (!muaVar3.f) {
                muaVar3.f = true;
                muaVar3.requestLayout();
                muaVar3.invalidate();
            }
        }
        if (this.w) {
            bec e = bec.e(4, of6.M0(2131744975, null));
            e.s = true;
            arrayList.add(e);
        }
        bec e2 = bec.e(5, of6.M0(2131744974, null));
        e2.s = true;
        arrayList.add(e2);
        kfcVar.U();
        arrayList.add(bec.D(null));
        boolean E = DictationAsr.E(this.currentAccount);
        kfcVar.V();
        arrayList.add(bec.v(of6.M0(2131744921, null)));
        bec y = bec.y(10, of6.M0(2131744919, null));
        y.M(E);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(of6.M0(2131744923, null)).append((CharSequence) "  *");
        eq8 eq8Var = gq8.d().f;
        if (eq8Var != null) {
            cm cmVar = new cm(ol.M(18.0f), ol.M(18.0f), eq8Var);
            cmVar.setBounds(0, 0, ol.M(18.0f), ol.M(18.0f));
            append2.setSpan(new ImageSpan(cmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        bec y2 = bec.y(11, append2);
        y2.M(!E);
        arrayList.add(y2);
        kfcVar.U();
        arrayList.add(bec.D(of6.M0(2131744920, null)));
        bec i4 = bec.i(8, "Show Detected Languages");
        i4.M(DictationAsr.H());
        arrayList.add(i4);
        arrayList.add(bec.D(null));
        h0();
    }

    @Override
    public final CharSequence a0() {
        return of6.M0(2131744945, null);
    }

    @Override
    public final void b0(bec becVar, View view) {
        boolean z;
        boolean z2;
        int i = becVar.d;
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
                        if (!z2 && !xgc.h(this.currentAccount).p()) {
                            t31 J = b41.b0(this).J(2131624213, ol.T2(of6.M0(2131744922, null)), of6.M0(2131743201, null), 2750, false, new jua(this, (byte) 1));
                            x21 x21Var = J.e;
                            if (x21Var instanceof a31) {
                                ((a31) x21Var).b.setMaxLines(5);
                            }
                            J.j();
                            return;
                        } else if (z2 != DictationAsr.E(this.currentAccount)) {
                            if (xgc.h(this.currentAccount).p()) {
                                yg7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                            }
                            for (int i2 = 0; i2 < 4; i2++) {
                                if (xgc.h(i2).o()) {
                                    ds7.f(i2).k(ds7.E1, new Object[0]);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        yg7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.H()).apply();
                    }
                } else {
                    yg7.e1().edit().putBoolean("asr_live_text", !yg7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (xgc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        oj7 a0 = oj7.a0(i3);
                        a0.a.c(new vc7(a0, new sa((byte) 6, this, z), (byte) 16));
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
    public final boolean c0(bec becVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        mua muaVar = new mua(context, null, of6.M0(2131744977, null), false, true);
        this.f = muaVar;
        muaVar.setOnClickListener(new lua(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.s);
        qp3.j();
        f0();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = wtb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(wtb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, sye.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(wtb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        ma6 ma6Var = new ma6(parentActivity, getResourceProvider());
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setTextColor(wtb.v0(wtb.B6, getResourceProvider()));
        ma6Var.setLineSpacing(ol.M(1.5f), 1.0f);
        ma6Var.setText(str2);
        linearLayout.addView(ma6Var, sye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, sye.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void e0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] L = DictationAsr.L();
        this.n = L;
        this.h = new mua[L.length];
        int i = 0;
        while (i < L.length) {
            lo3 R = DictationAsr.R(L[i]);
            if (i != 0 && DictationAsr.R(L[i - 1]) == R) {
                z = false;
            } else {
                z = true;
            }
            if (i < L.length - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String t = cp3.t(L[i]);
            mua[] muaVarArr = this.h;
            String str2 = L[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            mua muaVar = new mua(context2, str2, str, z, z2);
            muaVarArr[i] = muaVar;
            muaVar.l0 = new jca(this, muaVar, (byte) 15);
            muaVar.m0 = new jua(this, (byte) 2);
            muaVar.setOnClickListener(new v29(this, muaVar, (byte) 14));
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
                    if (ip3.g(strArr[i2], this.r)) {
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
                boolean z = this.a.getLayoutManager() instanceof u86;
                wa waVar = this.a;
                if (z) {
                    ((u86) waVar.getLayoutManager()).g1(H1, ol.M(120.0f));
                } else {
                    waVar.z0(H1);
                }
                ol.e3(new mi7(this, i, (byte) 19), 200L);
            }
        }
    }

    public final boolean g0() {
        if (ol.B(wtb.v0(wtb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final rtb getResourceProvider() {
        kua kuaVar = this.e;
        if (kuaVar == null) {
            final rtb resourceProvider = super.getResourceProvider();
            ?? r1 = new rtb() {
                @Override
                public final boolean b() {
                    return wtb.I.o();
                }

                @Override
                public final void c(float f, float f2, int i, int i2) {
                    wtb.q(f, f2, i, i2);
                }

                @Override
                public final ColorFilter d() {
                    return wtb.v3;
                }

                @Override
                public final Paint e(String str) {
                    return wtb.T0(str);
                }

                @Override
                public final boolean f() {
                    return lka.C0;
                }

                @Override
                public final int g(int i) {
                    return i(i);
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
                public final int i(int i) {
                    nua nuaVar = nua.this;
                    boolean g0 = nuaVar.g0();
                    rtb rtbVar = resourceProvider;
                    if (g0 && i == wtb.N6) {
                        return wtb.v0(wtb.Fi, rtbVar);
                    }
                    if (nuaVar.g0() && i == wtb.L6) {
                        return lo2.f(0.28f, wtb.v0(wtb.Fi, rtbVar), -1);
                    }
                    return wtb.v0(i, rtbVar);
                }

                @Override
                public final int k(int i) {
                    return i(i);
                }

                @Override
                public final void j(int i, int i2) {
                }
            };
            this.e = r1;
            return r1;
        }
        return kuaVar;
    }

    public final void h0() {
        mua[] muaVarArr;
        mua muaVar = this.f;
        if (muaVar != null) {
            muaVar.e();
        }
        for (mua muaVar2 : this.h) {
            if (muaVar2 != null) {
                muaVar2.e();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.a0(this.s);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public nua() {
        this.h = new mua[0];
        this.n = new String[0];
        this.s = new jua(this, (byte) 0);
    }
}
