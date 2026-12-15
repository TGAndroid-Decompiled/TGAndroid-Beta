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
public final class iya extends mjc {
    public fya e;
    public hya f;
    public hya[] h;
    public String[] n;
    public String r;
    public byte s;
    public final Runnable w;
    public boolean x;
    public LinearLayout y;

    public iya(String str) {
        this.h = new hya[0];
        this.n = new String[0];
        this.w = new eya(this, (byte) 0);
        this.r = str;
    }

    @Override
    public final void a0(ArrayList arrayList, kjc kjcVar) {
        LinearLayout linearLayout = this.y;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(21.0f), bm.M(16.0f), bm.M(21.0f), bm.M(13.0f));
            FrameLayout e0 = e0(2131232780, fi6.M0(2131744880, null), fi6.M0(2131744881, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = vxb.k6;
            int u0 = vxb.u0(i, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(fi6.M0(2131744874, null)).append((CharSequence) " >");
            ip2 ip2Var = new ip2(2131232069, 0);
            ip2Var.a(i);
            ip2Var.c(bm.M(16.0f));
            ip2Var.F = bm.M(10.0f);
            ip2Var.r = -bm.M(4.5f);
            ip2Var.s = bm.M(1.0f);
            append.setSpan(ip2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(bm.M(6.75f), bm.M(3.0f), bm.M(5.0f), bm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(bm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(vxb.p1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new gya(this, (byte) 1));
            ((LinearLayout) e0.getChildAt(1)).addView(textView, x2f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(e0(2131232781, fi6.M0(2131744861, null), fi6.M0(2131744882, null)));
            linearLayout.addView(e0(2131232779, fi6.M0(2131744895, null), fi6.M0(2131744883, null)), x2f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(e0, x2f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(vxb.u0(vxb.X5, getResourceProvider()));
            this.y = linearLayout;
        }
        arrayList.add(zhc.j(12, linearLayout));
        arrayList.add(zhc.E(null));
        zhc i2 = zhc.i(6, fi6.M0(2131744869, null));
        i2.N(ij7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(zhc.E(fi6.M0(2131744868, null)));
        kjcVar.V();
        arrayList.add(zhc.u(2, fi6.M0(2131744877, null)));
        hya hyaVar = this.f;
        if (hyaVar != null) {
            arrayList.add(zhc.j(1, hyaVar));
        }
        int i3 = 0;
        while (true) {
            hya[] hyaVarArr = this.h;
            if (i3 >= hyaVarArr.length) {
                break;
            }
            hya hyaVar2 = hyaVarArr[i3];
            if (hyaVar2 != null) {
                arrayList.add(zhc.j(i3 + 100, hyaVar2));
            }
            i3++;
        }
        boolean z = o21.a;
        this.x = DictationAsr.m();
        hya[] hyaVarArr2 = this.h;
        if (hyaVarArr2.length > 0 && hyaVarArr2[hyaVarArr2.length - 1] != null) {
            hya hyaVar3 = hyaVarArr2[hyaVarArr2.length - 1];
            if (!hyaVar3.f) {
                hyaVar3.f = true;
                hyaVar3.requestLayout();
                hyaVar3.invalidate();
            }
        }
        if (this.x) {
            zhc e = zhc.e(4, fi6.M0(2131744894, null));
            e.s = true;
            arrayList.add(e);
        }
        zhc e2 = zhc.e(5, fi6.M0(2131744893, null));
        e2.s = true;
        arrayList.add(e2);
        kjcVar.U();
        arrayList.add(zhc.E(null));
        boolean H = DictationAsr.H(this.currentAccount);
        kjcVar.V();
        arrayList.add(zhc.u(3, fi6.M0(2131744838, null)));
        zhc y = zhc.y(10, fi6.M0(2131744836, null));
        y.N(H);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(fi6.M0(2131744840, null)).append((CharSequence) "  *");
        qt8 qt8Var = st8.d().f;
        if (qt8Var != null) {
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), qt8Var);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            append2.setSpan(new ImageSpan(pmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        zhc y2 = zhc.y(11, append2);
        y2.N(!H);
        arrayList.add(y2);
        kjcVar.U();
        arrayList.add(zhc.E(fi6.M0(2131744837, null)));
        zhc i4 = zhc.i(8, "Show Detected Languages");
        i4.N(DictationAsr.M());
        arrayList.add(i4);
        arrayList.add(zhc.E(null));
        zhc i5 = zhc.i(13, fi6.M0(2131744863, null));
        i5.N(DictationAsr.L());
        arrayList.add(i5);
        arrayList.add(zhc.E(fi6.M0(2131744862, null)));
        j0();
    }

    @Override
    public final CharSequence b0() {
        return fi6.M0(2131744864, null);
    }

    @Override
    public final void c0(zhc zhcVar, View view) {
        boolean z;
        hp3[] X;
        boolean z2;
        int i = zhcVar.d;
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
                            if (!z2 && !wkc.h(this.currentAccount).p()) {
                                e41 J = m41.b0(this).J(2131624214, bm.V2(fi6.M0(2131744839, null)), fi6.M0(2131743118, null), 2750, false, new eya(this, (byte) 1));
                                i31 i31Var = J.e;
                                if (i31Var instanceof l31) {
                                    ((l31) i31Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.H(this.currentAccount)) {
                                if (wkc.h(this.currentAccount).p()) {
                                    ij7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (wkc.h(i2).o()) {
                                        ov7.f(i2).k(ov7.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean L = DictationAsr.L();
                            boolean z3 = !L;
                            if (z3 != DictationAsr.L()) {
                                ij7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!L && DictationAsr.m()) {
                                    DictationAsr.x(true);
                                }
                                if (L) {
                                    for (hp3 hp3Var : DictationAsr.X()) {
                                        synchronized (hp3Var) {
                                            DictationAsr.g0(hp3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        ij7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.M()).apply();
                    }
                } else {
                    ij7.e1().edit().putBoolean("asr_live_text", !ij7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                for (int i3 = 0; i3 < 4; i3++) {
                    if (wkc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wl7 a0 = wl7.a0(i3);
                        a0.a.b(new xe7(a0, new va((byte) 7, this, z), (byte) 22));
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
    public final View createView(Context context) {
        setHasOwnBackground(true);
        hya hyaVar = new hya(context, null, fi6.M0(2131744896, null), false, true);
        this.f = hyaVar;
        hyaVar.setOnClickListener(new gya(this, (byte) 0));
        f0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.j(this.w);
        lq3.k();
        g0();
        h0();
        return this.fragmentView;
    }

    @Override
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    public final FrameLayout e0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = vxb.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(vxb.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, x2f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(vxb.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        dd6 dd6Var = new dd6(parentActivity, getResourceProvider());
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setTextColor(vxb.u0(vxb.v6, getResourceProvider()));
        dd6Var.setLineSpacing(bm.M(1.5f), 1.0f);
        dd6Var.setText(str2);
        linearLayout.addView(dd6Var, x2f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, x2f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void f0(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] Q = DictationAsr.Q();
        this.n = Q;
        this.h = new hya[Q.length];
        int i = 0;
        while (i < Q.length) {
            hp3 W = DictationAsr.W(Q[i]);
            if (i != 0 && DictationAsr.W(Q[i - 1]) == W) {
                z = false;
            } else {
                z = true;
            }
            if (i < Q.length - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String t = xp3.t(Q[i]);
            hya[] hyaVarArr = this.h;
            String str2 = Q[i];
            if (t != null) {
                str = t;
            } else {
                str = str2;
            }
            Context context2 = context;
            hya hyaVar = new hya(context2, str2, str, z, z2);
            hyaVarArr[i] = hyaVar;
            hyaVar.l0 = new hra(this, hyaVar, (byte) 4);
            hyaVar.m0 = new eya(this, (byte) 2);
            hyaVar.setOnClickListener(new gy8(this, hyaVar, (byte) 16));
            i++;
            context = context2;
        }
    }

    public final void g0() {
        int i;
        int H1;
        if (this.r != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.n;
                if (i2 < strArr.length) {
                    if (dq3.g(strArr[i2], this.r)) {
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
                boolean z = this.a.getLayoutManager() instanceof lb6;
                za zaVar = this.a;
                if (z) {
                    ((lb6) zaVar.getLayoutManager()).g1(H1, bm.M(120.0f));
                } else {
                    zaVar.A0(H1);
                }
                bm.g3(new gi7(this, i, (byte) 23), 200L);
            }
        }
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final rxb getResourceProvider() {
        fya fyaVar = this.e;
        if (fyaVar == null) {
            final rxb resourceProvider = super.getResourceProvider();
            ?? r1 = new rxb() {
                @Override
                public final boolean a() {
                    return vxb.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return vxb.p3;
                }

                @Override
                public final Paint c(String str) {
                    return vxb.U0(str);
                }

                @Override
                public final sha d() {
                    return vxb.X;
                }

                @Override
                public final boolean e() {
                    return doa.C0;
                }

                @Override
                public final int f(int i) {
                    return i(i);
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
                public final int i(int i) {
                    iya iyaVar = iya.this;
                    boolean i0 = iyaVar.i0();
                    rxb rxbVar = resourceProvider;
                    if (i0 && i == vxb.H6) {
                        return vxb.u0(vxb.xi, rxbVar);
                    }
                    if (iyaVar.i0() && i == vxb.F6) {
                        return hp2.f(0.28f, vxb.u0(vxb.xi, rxbVar), -1);
                    }
                    return vxb.u0(i, rxbVar);
                }

                @Override
                public final int k(int i) {
                    return i(i);
                }

                @Override
                public final rxb h() {
                    return this;
                }

                @Override
                public final void j(int i, int i2) {
                }
            };
            this.e = r1;
            return r1;
        }
        return fyaVar;
    }

    public final void h0() {
        za zaVar;
        int H1;
        byte b = this.s;
        if (b != 0 && (zaVar = this.a) != null && (H1 = zaVar.H1(b)) >= 0) {
            this.s = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof lb6;
            za zaVar2 = this.a;
            if (z) {
                ((lb6) zaVar2.getLayoutManager()).g1(H1, bm.M(120.0f));
            } else {
                zaVar2.A0(H1);
            }
            bm.g3(new nx1(this, b, (byte) 5), 200L);
        }
    }

    public final boolean i0() {
        if (bm.B(vxb.u0(vxb.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        hya[] hyaVarArr;
        hya hyaVar = this.f;
        if (hyaVar != null) {
            hyaVar.e();
        }
        for (hya hyaVar2 : this.h) {
            if (hyaVar2 != null) {
                hyaVar2.e();
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.f0(this.w);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public iya() {
        this.h = new hya[0];
        this.n = new String[0];
        this.w = new eya(this, (byte) 0);
    }
}
