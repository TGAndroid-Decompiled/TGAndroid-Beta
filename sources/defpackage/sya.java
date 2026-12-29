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
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
public final class sya extends i8f {
    public LinearLayout H;
    public pya e;
    public String[] f;
    public rya h;
    public rya[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public sya(String str) {
        this.n = new rya[0];
        this.r = new String[0];
        this.x = new oya(this, (byte) 0);
        this.s = str;
    }

    public static boolean m0(java.lang.String r5, java.util.ArrayList r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sya.m0(java.lang.String, java.util.ArrayList):boolean");
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        rya ryaVar = new rya(context, null, fj6.M0(2131744756, null), false, true);
        this.h = ryaVar;
        ryaVar.setOnClickListener(new qya(this, (byte) 0));
        n0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        dr3.k();
        o0();
        p0();
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ule getResourceProvider() {
        pya pyaVar = this.e;
        if (pyaVar == null) {
            final ule resourceProvider = super.getResourceProvider();
            ?? r1 = new ule() {
                @Override
                public final boolean a() {
                    return yle.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return yle.p3;
                }

                @Override
                public final Paint c(String str) {
                    return yle.W0(str);
                }

                @Override
                public final via d() {
                    return yle.X;
                }

                @Override
                public final boolean e() {
                    return apa.B0;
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
                    sya syaVar = sya.this;
                    boolean q0 = syaVar.q0();
                    ule uleVar = resourceProvider;
                    if (q0 && i == yle.H6) {
                        return yle.u0(yle.xi, uleVar);
                    }
                    if (syaVar.q0() && i == yle.F6) {
                        return so2.f(0.28f, yle.u0(yle.xi, uleVar), -1);
                    }
                    return yle.u0(i, uleVar);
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
        return pyaVar;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(nm.M(21.0f), nm.M(16.0f), nm.M(21.0f), nm.M(13.0f));
            FrameLayout l0 = l0(2131232785, fj6.M0(2131744740, null), fj6.M0(2131744741, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = yle.k6;
            int u0 = yle.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(fj6.M0(2131744734, null)).append((CharSequence) " >");
            to2 to2Var = new to2(2131232074, 0);
            to2Var.a(i2);
            to2Var.c(nm.M(16.0f));
            to2Var.I = nm.M(10.0f);
            to2Var.r = -nm.M(4.5f);
            to2Var.s = nm.M(1.0f);
            append.setSpan(to2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(nm.M(6.75f), nm.M(3.0f), nm.M(5.0f), nm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(nm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(yle.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new qya(this, (byte) 1));
            ((LinearLayout) l0.getChildAt(1)).addView(textView, euh.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(l0(2131232786, fj6.M0(2131744721, null), fj6.M0(2131744742, null)));
            linearLayout.addView(l0(2131232784, fj6.M0(2131744755, null), fj6.M0(2131744743, null)), euh.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(l0, euh.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(yle.u0(yle.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(v6f.j(12, linearLayout));
        arrayList.add(v6f.E(null));
        v6f i3 = v6f.i(6, fj6.M0(2131744729, null));
        i3.N(mk7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(v6f.E(fj6.M0(2131744728, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        f8fVar.V();
        arrayList.add(v6f.u(3, fj6.M0(2131744698, null)));
        v6f y = v6f.y(10, fj6.M0(2131744696, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(fj6.M0(2131744700, null)).append((CharSequence) "  *");
        fv8 fv8Var = hv8.d().f;
        if (fv8Var != null) {
            bn bnVar = new bn(nm.M(18.0f), nm.M(18.0f), fv8Var);
            bnVar.setBounds(0, 0, nm.M(18.0f), nm.M(18.0f));
            append2.setSpan(new ImageSpan(bnVar, 2), append2.length() - 1, append2.length(), 33);
        }
        v6f y2 = v6f.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        f8fVar.U();
        arrayList.add(v6f.E(fj6.M0(2131744697, null)));
        f8fVar.V();
        arrayList.add(v6f.u(2, fj6.M0(2131744737, null)));
        rya ryaVar = this.h;
        if (ryaVar != null) {
            arrayList.add(v6f.j(1, ryaVar));
        }
        while (true) {
            rya[] ryaVarArr = this.n;
            if (i >= ryaVarArr.length) {
                break;
            }
            rya ryaVar2 = ryaVarArr[i];
            if (ryaVar2 != null) {
                arrayList.add(v6f.j(i + 100, ryaVar2));
            }
            i++;
        }
        boolean z = z21.a;
        this.y = DictationAsr.s();
        rya[] ryaVarArr2 = this.n;
        if (ryaVarArr2.length > 0 && ryaVarArr2[ryaVarArr2.length - 1] != null) {
            rya ryaVar3 = ryaVarArr2[ryaVarArr2.length - 1];
            if (!ryaVar3.K) {
                ryaVar3.K = true;
                ryaVar3.requestLayout();
                ryaVar3.invalidate();
            }
        }
        if (this.y) {
            v6f e = v6f.e(4, fj6.M0(2131744754, null));
            e.s = true;
            arrayList.add(e);
        }
        v6f e2 = v6f.e(5, fj6.M0(2131744753, null));
        e2.s = true;
        arrayList.add(e2);
        f8fVar.U();
        arrayList.add(v6f.E(null));
        v6f i4 = v6f.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(v6f.E(null));
        v6f i5 = v6f.i(13, fj6.M0(2131744723, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(v6f.E(fj6.M0(2131744722, null)));
        r0();
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131744724, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        boolean z;
        yp3[] k0;
        boolean z2;
        int i = v6fVar.d;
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
                            if (!z2 && !t9f.h(this.currentAccount).p()) {
                                o41 J = v41.b0(this).J(2131624228, nm.X2(fj6.M0(2131744699, null)), fj6.M0(2131742974, null), 2750, false, new oya(this, (byte) 1));
                                t31 t31Var = J.e;
                                if (t31Var instanceof v31) {
                                    ((v31) t31Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.T(this.currentAccount)) {
                                if (t9f.h(this.currentAccount).p()) {
                                    mk7.g1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (t9f.h(i2).o()) {
                                        ex7.f(i2).k(ex7.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean X = DictationAsr.X();
                            boolean z3 = !X;
                            if (z3 != DictationAsr.X()) {
                                mk7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!X && DictationAsr.s()) {
                                    DictationAsr.H(true);
                                }
                                if (X) {
                                    for (yp3 yp3Var : DictationAsr.k0()) {
                                        synchronized (yp3Var) {
                                            DictationAsr.u0(yp3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        mk7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
                    }
                } else {
                    mk7.g1().edit().putBoolean("asr_live_text", !mk7.g1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                LinkedHashSet linkedHashSet = bgf.o;
                mk7.g1().edit().putInt("videoCaptionsEpoch", mk7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                uhb.T = null;
                uhb.U = null;
                bgf.o.clear();
                n92.f();
                for (int i3 = 0; i3 < 4; i3++) {
                    if (t9f.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cn7 c0 = cn7.c0(i3);
                        c0.a.b(new fk7(c0, new ta(this, z, (byte) 7), (byte) 5));
                    }
                }
                return;
            }
        } else {
            DictationAsr.A();
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final FrameLayout l0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = yle.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(yle.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, euh.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(yle.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        od6 od6Var = new od6(parentActivity, getResourceProvider());
        od6Var.setTextSize(1, 14.0f);
        od6Var.setTextColor(yle.u0(yle.v6, getResourceProvider()));
        od6Var.setLineSpacing(nm.M(1.5f), 1.0f);
        od6Var.setText(str2);
        linearLayout.addView(od6Var, euh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, euh.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void n0(Context context) {
        boolean z;
        String str;
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = tq3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        tq3.d(linkedHashMap, i);
        tq3.b(linkedHashMap);
        tq3.e(linkedHashMap);
        if (context != null) {
            tq3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str2 = (String) obj;
            int length = c0.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str3 = c0[i3];
                    if (tq3.i(str3, str2) && !m0(str3, arrayList)) {
                        arrayList.add(str3);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str4 : c0) {
            if (!m0(str4, arrayList)) {
                arrayList.add(str4);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new rya[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            if (i4 < strArr.length - 1) {
                z = true;
            } else {
                z = false;
            }
            String s = nq3.s(strArr[i4]);
            rya[] ryaVarArr = this.n;
            String str5 = strArr[i4];
            if (s != null) {
                str = s;
            } else {
                str = str5;
            }
            Context context2 = context;
            rya ryaVar = new rya(context2, str5, str, add, z);
            ryaVarArr[i4] = ryaVar;
            ryaVar.z0 = new t8a(this, ryaVar, (byte) 28);
            ryaVar.A0 = new oya(this, (byte) 2);
            ryaVar.setOnClickListener(new rz8(this, ryaVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void o0() {
        int i;
        int J1;
        if (this.s != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.r;
                if (i2 < strArr.length) {
                    if (tq3.i(strArr[i2], this.s)) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0 && (J1 = this.a.J1((i = i2 + 100))) >= 0) {
                this.s = null;
                boolean z = this.a.getLayoutManager() instanceof xb6;
                xa xaVar = this.a;
                if (z) {
                    ((xb6) xaVar.getLayoutManager()).g1(J1, nm.M(120.0f));
                } else {
                    xaVar.B0(J1);
                }
                nm.i3(new yl7(this, i, (byte) 23), 200L);
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final void p0() {
        xa xaVar;
        int J1;
        byte b = this.w;
        if (b != 0 && (xaVar = this.a) != null && (J1 = xaVar.J1(b)) >= 0) {
            this.w = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof xb6;
            xa xaVar2 = this.a;
            if (z) {
                ((xb6) xaVar2.getLayoutManager()).g1(J1, nm.M(120.0f));
            } else {
                xaVar2.B0(J1);
            }
            nm.i3(new jx1(this, b, (byte) 6), 200L);
        }
    }

    public final boolean q0() {
        if (nm.B(yle.u0(yle.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void r0() {
        rya[] ryaVarArr;
        rya ryaVar = this.h;
        if (ryaVar != null) {
            ryaVar.f();
        }
        for (rya ryaVar2 : this.n) {
            if (ryaVar2 != null) {
                ryaVar2.f();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public sya() {
        this.n = new rya[0];
        this.r = new String[0];
        this.x = new oya(this, (byte) 0);
    }
}
