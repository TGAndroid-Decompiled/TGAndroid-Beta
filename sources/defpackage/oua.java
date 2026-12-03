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
public final class oua extends nfc {
    public lua e;
    public nua f;
    public nua[] h;
    public String[] n;
    public String r;
    public byte s;
    public final Runnable w;
    public boolean x;
    public LinearLayout y;

    public oua(String str) {
        this.h = new nua[0];
        this.n = new String[0];
        this.w = new kua(this, (byte) 0);
        this.r = str;
    }

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        LinearLayout linearLayout = this.y;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(pl.M(21.0f), pl.M(16.0f), pl.M(21.0f), pl.M(13.0f));
            FrameLayout d0 = d0(2131232773, qf6.M0(2131744958, null), qf6.M0(2131744959, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = wtb.q6;
            int v0 = wtb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(qf6.M0(2131744952, null)).append((CharSequence) " >");
            no2 no2Var = new no2(2131232067, 0);
            no2Var.a(i);
            no2Var.c(pl.M(16.0f));
            no2Var.F = pl.M(10.0f);
            no2Var.r = -pl.M(4.5f);
            no2Var.s = pl.M(1.0f);
            append.setSpan(no2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(pl.M(6.75f), pl.M(3.0f), pl.M(5.0f), pl.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(pl.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(wtb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new mua(this, (byte) 1));
            ((LinearLayout) d0.getChildAt(1)).addView(textView, sye.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(2131232774, qf6.M0(2131744941, null), qf6.M0(2131744960, null)));
            linearLayout.addView(d0(2131232772, qf6.M0(2131744973, null), qf6.M0(2131744961, null)), sye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, sye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(wtb.v0(wtb.d6, getResourceProvider()));
            this.y = linearLayout;
        }
        arrayList.add(cec.j(12, linearLayout));
        arrayList.add(cec.D(null));
        cec i2 = cec.i(6, qf6.M0(2131744947, null));
        i2.M(ah7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(cec.D(qf6.M0(2131744946, null)));
        lfcVar.V();
        arrayList.add(cec.u(2, qf6.M0(2131744955, null)));
        nua nuaVar = this.f;
        if (nuaVar != null) {
            arrayList.add(cec.j(1, nuaVar));
        }
        int i3 = 0;
        while (true) {
            nua[] nuaVarArr = this.h;
            if (i3 >= nuaVarArr.length) {
                break;
            }
            nua nuaVar2 = nuaVarArr[i3];
            if (nuaVar2 != null) {
                arrayList.add(cec.j(i3 + 100, nuaVar2));
            }
            i3++;
        }
        boolean z = e21.a;
        this.x = DictationAsr.l();
        nua[] nuaVarArr2 = this.h;
        if (nuaVarArr2.length > 0 && nuaVarArr2[nuaVarArr2.length - 1] != null) {
            nua nuaVar3 = nuaVarArr2[nuaVarArr2.length - 1];
            if (!nuaVar3.f) {
                nuaVar3.f = true;
                nuaVar3.requestLayout();
                nuaVar3.invalidate();
            }
        }
        if (this.x) {
            cec e = cec.e(4, qf6.M0(2131744972, null));
            e.s = true;
            arrayList.add(e);
        }
        cec e2 = cec.e(5, qf6.M0(2131744971, null));
        e2.s = true;
        arrayList.add(e2);
        lfcVar.U();
        arrayList.add(cec.D(null));
        boolean E = DictationAsr.E(this.currentAccount);
        lfcVar.V();
        arrayList.add(cec.u(3, qf6.M0(2131744918, null)));
        cec y = cec.y(10, qf6.M0(2131744916, null));
        y.M(E);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(qf6.M0(2131744920, null)).append((CharSequence) "  *");
        fq8 fq8Var = hq8.d().f;
        if (fq8Var != null) {
            dm dmVar = new dm(pl.M(18.0f), pl.M(18.0f), fq8Var);
            dmVar.setBounds(0, 0, pl.M(18.0f), pl.M(18.0f));
            append2.setSpan(new ImageSpan(dmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        cec y2 = cec.y(11, append2);
        y2.M(!E);
        arrayList.add(y2);
        lfcVar.U();
        arrayList.add(cec.D(qf6.M0(2131744917, null)));
        cec i4 = cec.i(8, "Show Detected Languages");
        i4.M(DictationAsr.I());
        arrayList.add(i4);
        arrayList.add(cec.D(null));
        i0();
    }

    @Override
    public final CharSequence a0() {
        return qf6.M0(2131744942, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        boolean z;
        boolean z2;
        int i = cecVar.d;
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
                        if (!z2 && !ygc.h(this.currentAccount).p()) {
                            u31 J = c41.b0(this).J(2131624213, pl.U2(qf6.M0(2131744919, null)), qf6.M0(2131743198, null), 2750, false, new kua(this, (byte) 1));
                            y21 y21Var = J.e;
                            if (y21Var instanceof b31) {
                                ((b31) y21Var).b.setMaxLines(5);
                            }
                            J.j();
                            return;
                        } else if (z2 != DictationAsr.E(this.currentAccount)) {
                            if (ygc.h(this.currentAccount).p()) {
                                ah7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                            }
                            for (int i2 = 0; i2 < 4; i2++) {
                                if (ygc.h(i2).o()) {
                                    es7.f(i2).k(es7.E1, new Object[0]);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        ah7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.I()).apply();
                    }
                } else {
                    ah7.e1().edit().putBoolean("asr_live_text", !ah7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (ygc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        pj7 a0 = pj7.a0(i3);
                        a0.a.b(new hd7(a0, new sa((byte) 6, this, z), (byte) 17));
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
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        nua nuaVar = new nua(context, null, qf6.M0(2131744974, null), false, true);
        this.f = nuaVar;
        nuaVar.setOnClickListener(new mua(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.w);
        rp3.j();
        f0();
        g0();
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
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(wtb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        oa6 oa6Var = new oa6(parentActivity, getResourceProvider());
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setTextColor(wtb.v0(wtb.B6, getResourceProvider()));
        oa6Var.setLineSpacing(pl.M(1.5f), 1.0f);
        oa6Var.setText(str2);
        linearLayout.addView(oa6Var, sye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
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
        String[] M = DictationAsr.M();
        this.n = M;
        this.h = new nua[M.length];
        int i = 0;
        while (i < M.length) {
            mo3 S = DictationAsr.S(M[i]);
            if (i != 0 && DictationAsr.S(M[i - 1]) == S) {
                z = false;
            } else {
                z = true;
            }
            if (i < M.length - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String t = dp3.t(M[i]);
            nua[] nuaVarArr = this.h;
            String str2 = M[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            nua nuaVar = new nua(context2, str2, str, z, z2);
            nuaVarArr[i] = nuaVar;
            nuaVar.l0 = new kca(this, nuaVar, (byte) 15);
            nuaVar.m0 = new kua(this, (byte) 2);
            nuaVar.setOnClickListener(new w29(this, nuaVar, (byte) 14));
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
                    if (jp3.g(strArr[i2], this.r)) {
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
                boolean z = this.a.getLayoutManager() instanceof w86;
                wa waVar = this.a;
                if (z) {
                    ((w86) waVar.getLayoutManager()).g1(H1, pl.M(120.0f));
                } else {
                    waVar.z0(H1);
                }
                pl.f3(new oi7(this, i, (byte) 19), 200L);
            }
        }
    }

    public final void g0() {
        wa waVar;
        int H1;
        byte b = this.s;
        if (b != 0 && (waVar = this.a) != null && (H1 = waVar.H1(b)) >= 0) {
            this.s = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof w86;
            wa waVar2 = this.a;
            if (z) {
                ((w86) waVar2.getLayoutManager()).g1(H1, pl.M(120.0f));
            } else {
                waVar2.z0(H1);
            }
            pl.f3(new jx1(this, b, (byte) 6), 200L);
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final stb getResourceProvider() {
        lua luaVar = this.e;
        if (luaVar == null) {
            final stb resourceProvider = super.getResourceProvider();
            ?? r1 = new stb() {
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
                    return mka.C0;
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
                    oua ouaVar = oua.this;
                    boolean h0 = ouaVar.h0();
                    stb stbVar = resourceProvider;
                    if (h0 && i == wtb.N6) {
                        return wtb.v0(wtb.Fi, stbVar);
                    }
                    if (ouaVar.h0() && i == wtb.L6) {
                        return mo2.f(0.28f, wtb.v0(wtb.Fi, stbVar), -1);
                    }
                    return wtb.v0(i, stbVar);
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
        return luaVar;
    }

    public final boolean h0() {
        if (pl.B(wtb.v0(wtb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void i0() {
        nua[] nuaVarArr;
        nua nuaVar = this.f;
        if (nuaVar != null) {
            nuaVar.e();
        }
        for (nua nuaVar2 : this.h) {
            if (nuaVar2 != null) {
                nuaVar2.e();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.b0(this.w);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public oua() {
        this.h = new nua[0];
        this.n = new String[0];
        this.w = new kua(this, (byte) 0);
    }
}
