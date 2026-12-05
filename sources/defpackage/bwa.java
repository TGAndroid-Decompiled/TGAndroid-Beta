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
public final class bwa extends chc {
    public yva e;
    public awa f;
    public awa[] h;
    public String[] n;
    public String r;
    public byte s;
    public final Runnable w;
    public boolean x;
    public LinearLayout y;

    public bwa(String str) {
        this.h = new awa[0];
        this.n = new String[0];
        this.w = new xva(this, (byte) 0);
        this.r = str;
    }

    @Override
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        LinearLayout linearLayout = this.y;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(pl.M(21.0f), pl.M(16.0f), pl.M(21.0f), pl.M(13.0f));
            FrameLayout d0 = d0(2131232777, ag6.M0(2131744918, null), ag6.M0(2131744919, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = lvb.q6;
            int v0 = lvb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(ag6.M0(2131744912, null)).append((CharSequence) " >");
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
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(lvb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new zva(this, (byte) 1));
            ((LinearLayout) d0.getChildAt(1)).addView(textView, j0f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(2131232778, ag6.M0(2131744899, null), ag6.M0(2131744920, null)));
            linearLayout.addView(d0(2131232776, ag6.M0(2131744933, null), ag6.M0(2131744921, null)), j0f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, j0f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(lvb.v0(lvb.d6, getResourceProvider()));
            this.y = linearLayout;
        }
        arrayList.add(rfc.j(12, linearLayout));
        arrayList.add(rfc.D(null));
        rfc i2 = rfc.i(6, ag6.M0(2131744907, null));
        i2.M(kh7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(rfc.D(ag6.M0(2131744906, null)));
        ahcVar.V();
        arrayList.add(rfc.u(2, ag6.M0(2131744915, null)));
        awa awaVar = this.f;
        if (awaVar != null) {
            arrayList.add(rfc.j(1, awaVar));
        }
        int i3 = 0;
        while (true) {
            awa[] awaVarArr = this.h;
            if (i3 >= awaVarArr.length) {
                break;
            }
            awa awaVar2 = awaVarArr[i3];
            if (awaVar2 != null) {
                arrayList.add(rfc.j(i3 + 100, awaVar2));
            }
            i3++;
        }
        boolean z = e21.a;
        this.x = DictationAsr.m();
        awa[] awaVarArr2 = this.h;
        if (awaVarArr2.length > 0 && awaVarArr2[awaVarArr2.length - 1] != null) {
            awa awaVar3 = awaVarArr2[awaVarArr2.length - 1];
            if (!awaVar3.f) {
                awaVar3.f = true;
                awaVar3.requestLayout();
                awaVar3.invalidate();
            }
        }
        if (this.x) {
            rfc e = rfc.e(4, ag6.M0(2131744932, null));
            e.s = true;
            arrayList.add(e);
        }
        rfc e2 = rfc.e(5, ag6.M0(2131744931, null));
        e2.s = true;
        arrayList.add(e2);
        ahcVar.U();
        arrayList.add(rfc.D(null));
        boolean G = DictationAsr.G(this.currentAccount);
        ahcVar.V();
        arrayList.add(rfc.u(3, ag6.M0(2131744876, null)));
        rfc y = rfc.y(10, ag6.M0(2131744874, null));
        y.M(G);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(ag6.M0(2131744878, null)).append((CharSequence) "  *");
        or8 or8Var = qr8.d().f;
        if (or8Var != null) {
            dm dmVar = new dm(pl.M(18.0f), pl.M(18.0f), or8Var);
            dmVar.setBounds(0, 0, pl.M(18.0f), pl.M(18.0f));
            append2.setSpan(new ImageSpan(dmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        rfc y2 = rfc.y(11, append2);
        y2.M(!G);
        arrayList.add(y2);
        ahcVar.U();
        arrayList.add(rfc.D(ag6.M0(2131744875, null)));
        rfc i4 = rfc.i(8, "Show Detected Languages");
        i4.M(DictationAsr.L());
        arrayList.add(i4);
        arrayList.add(rfc.D(null));
        rfc i5 = rfc.i(13, ag6.M0(2131744901, null));
        i5.M(DictationAsr.K());
        arrayList.add(i5);
        arrayList.add(rfc.D(ag6.M0(2131744900, null)));
        i0();
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131744902, null);
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
        boolean z;
        mo3[] W;
        boolean z2;
        int i = rfcVar.d;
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
                            if (!z2 && !nic.h(this.currentAccount).p()) {
                                u31 J = c41.b0(this).J(2131624213, pl.U2(ag6.M0(2131744877, null)), ag6.M0(2131743156, null), 2750, false, new xva(this, (byte) 1));
                                y21 y21Var = J.e;
                                if (y21Var instanceof b31) {
                                    ((b31) y21Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.G(this.currentAccount)) {
                                if (nic.h(this.currentAccount).p()) {
                                    kh7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (nic.h(i2).o()) {
                                        rt7.f(i2).k(rt7.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean K = DictationAsr.K();
                            boolean z3 = !K;
                            if (z3 != DictationAsr.K()) {
                                kh7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!K && DictationAsr.m()) {
                                    DictationAsr.x(true);
                                }
                                if (K) {
                                    for (mo3 mo3Var : DictationAsr.W()) {
                                        synchronized (mo3Var) {
                                            DictationAsr.f0(mo3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        kh7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.L()).apply();
                    }
                } else {
                    kh7.e1().edit().putBoolean("asr_live_text", !kh7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (nic.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ak7 a0 = ak7.a0(i3);
                        a0.a.b(new fd7(a0, new sa((byte) 6, this, z), (byte) 20));
                    }
                }
                return;
            }
        } else {
            DictationAsr.r();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        awa awaVar = new awa(context, null, ag6.M0(2131744934, null), false, true);
        this.f = awaVar;
        awaVar.setOnClickListener(new zva(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.j(this.w);
        rp3.k();
        f0();
        g0();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = lvb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(lvb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, j0f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(lvb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        ya6 ya6Var = new ya6(parentActivity, getResourceProvider());
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setTextColor(lvb.v0(lvb.B6, getResourceProvider()));
        ya6Var.setLineSpacing(pl.M(1.5f), 1.0f);
        ya6Var.setText(str2);
        linearLayout.addView(ya6Var, j0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, j0f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void e0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] P = DictationAsr.P();
        this.n = P;
        this.h = new awa[P.length];
        int i = 0;
        while (i < P.length) {
            mo3 V = DictationAsr.V(P[i]);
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
            String t = dp3.t(P[i]);
            awa[] awaVarArr = this.h;
            String str2 = P[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            awa awaVar = new awa(context2, str2, str, z, z2);
            awaVarArr[i] = awaVar;
            awaVar.l0 = new r3a(this, awaVar, (byte) 26);
            awaVar.m0 = new xva(this, (byte) 2);
            awaVar.setOnClickListener(new o39(this, awaVar, (byte) 15));
            i++;
            context = context2;
        }
    }

    public final void f0() {
        int i;
        int G1;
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
            if (i2 >= 0 && (G1 = this.a.G1((i = i2 + 100))) >= 0) {
                this.r = null;
                boolean z = this.a.getLayoutManager() instanceof g96;
                wa waVar = this.a;
                if (z) {
                    ((g96) waVar.getLayoutManager()).g1(G1, pl.M(120.0f));
                } else {
                    waVar.z0(G1);
                }
                pl.f3(new yi7(this, i, (byte) 22), 200L);
            }
        }
    }

    public final void g0() {
        wa waVar;
        int G1;
        byte b = this.s;
        if (b != 0 && (waVar = this.a) != null && (G1 = waVar.G1(b)) >= 0) {
            this.s = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof g96;
            wa waVar2 = this.a;
            if (z) {
                ((g96) waVar2.getLayoutManager()).g1(G1, pl.M(120.0f));
            } else {
                waVar2.z0(G1);
            }
            pl.f3(new ix1(this, b, (byte) 6), 200L);
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final hvb getResourceProvider() {
        yva yvaVar = this.e;
        if (yvaVar == null) {
            final hvb resourceProvider = super.getResourceProvider();
            ?? r1 = new hvb() {
                @Override
                public final boolean b() {
                    return lvb.I.o();
                }

                @Override
                public final void c(float f, float f2, int i, int i2) {
                    lvb.q(f, f2, i, i2);
                }

                @Override
                public final ColorFilter d() {
                    return lvb.v3;
                }

                @Override
                public final Paint e(String str) {
                    return lvb.T0(str);
                }

                @Override
                public final boolean f() {
                    return tla.C0;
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
                    bwa bwaVar = bwa.this;
                    boolean h0 = bwaVar.h0();
                    hvb hvbVar = resourceProvider;
                    if (h0 && i == lvb.N6) {
                        return lvb.v0(lvb.Fi, hvbVar);
                    }
                    if (bwaVar.h0() && i == lvb.L6) {
                        return mo2.f(0.28f, lvb.v0(lvb.Fi, hvbVar), -1);
                    }
                    return lvb.v0(i, hvbVar);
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
        return yvaVar;
    }

    public final boolean h0() {
        if (pl.B(lvb.v0(lvb.d6, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void i0() {
        awa[] awaVarArr;
        awa awaVar = this.f;
        if (awaVar != null) {
            awaVar.e();
        }
        for (awa awaVar2 : this.h) {
            if (awaVar2 != null) {
                awaVar2.e();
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

    public bwa() {
        this.h = new awa[0];
        this.n = new String[0];
        this.w = new xva(this, (byte) 0);
    }
}
