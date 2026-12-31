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
public final class asa extends mgf {
    public LinearLayout H;
    public xra e;
    public String[] f;
    public zra h;
    public zra[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public asa(String str) {
        this.n = new zra[0];
        this.r = new String[0];
        this.x = new wra(this, (byte) 0);
        this.s = str;
    }

    public static boolean l0(java.lang.String r5, java.util.ArrayList r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asa.l0(java.lang.String, java.util.ArrayList):boolean");
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        zra zraVar = new zra(context, null, rf6.M0(2131744754, null), false, true);
        this.h = zraVar;
        zraVar.setOnClickListener(new yra(this, (byte) 0));
        m0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        np3.k();
        n0();
        o0();
        return this.fragmentView;
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(pm.M(21.0f), pm.M(16.0f), pm.M(21.0f), pm.M(13.0f));
            FrameLayout k0 = k0(2131232785, rf6.M0(2131744738, null), rf6.M0(2131744739, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = ave.k6;
            int u0 = ave.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(rf6.M0(2131744732, null)).append((CharSequence) " >");
            fn2 fn2Var = new fn2(2131232074, 0);
            fn2Var.a(i2);
            fn2Var.c(pm.M(16.0f));
            fn2Var.I = pm.M(10.0f);
            fn2Var.r = -pm.M(4.5f);
            fn2Var.s = pm.M(1.0f);
            append.setSpan(fn2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(pm.M(6.75f), pm.M(3.0f), pm.M(5.0f), pm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(pm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(ave.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new yra(this, (byte) 1));
            ((LinearLayout) k0.getChildAt(1)).addView(textView, g2i.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(k0(2131232786, rf6.M0(2131744719, null), rf6.M0(2131744740, null)));
            linearLayout.addView(k0(2131232784, rf6.M0(2131744753, null), rf6.M0(2131744741, null)), g2i.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(k0, g2i.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(ave.u0(ave.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(aff.j(12, linearLayout));
        arrayList.add(aff.E(null));
        aff i3 = aff.i(6, rf6.M0(2131744727, null));
        i3.N(gg7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(aff.E(rf6.M0(2131744726, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        kgfVar.V();
        arrayList.add(aff.u(3, rf6.M0(2131744696, null)));
        aff y = aff.y(10, rf6.M0(2131744694, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(rf6.M0(2131744698, null)).append((CharSequence) "  *");
        iq8 iq8Var = kq8.d().f;
        if (iq8Var != null) {
            dn dnVar = new dn(pm.M(18.0f), pm.M(18.0f), iq8Var);
            dnVar.setBounds(0, 0, pm.M(18.0f), pm.M(18.0f));
            append2.setSpan(new ImageSpan(dnVar, 2), append2.length() - 1, append2.length(), 33);
        }
        aff y2 = aff.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        kgfVar.U();
        arrayList.add(aff.E(rf6.M0(2131744695, null)));
        kgfVar.V();
        arrayList.add(aff.u(2, rf6.M0(2131744735, null)));
        zra zraVar = this.h;
        if (zraVar != null) {
            arrayList.add(aff.j(1, zraVar));
        }
        while (true) {
            zra[] zraVarArr = this.n;
            if (i >= zraVarArr.length) {
                break;
            }
            zra zraVar2 = zraVarArr[i];
            if (zraVar2 != null) {
                arrayList.add(aff.j(i + 100, zraVar2));
            }
            i++;
        }
        boolean z = n21.a;
        this.y = DictationAsr.s();
        zra[] zraVarArr2 = this.n;
        if (zraVarArr2.length > 0 && zraVarArr2[zraVarArr2.length - 1] != null) {
            zra zraVar3 = zraVarArr2[zraVarArr2.length - 1];
            if (!zraVar3.K) {
                zraVar3.K = true;
                zraVar3.requestLayout();
                zraVar3.invalidate();
            }
        }
        if (this.y) {
            aff e = aff.e(4, rf6.M0(2131744752, null));
            e.s = true;
            arrayList.add(e);
        }
        aff e2 = aff.e(5, rf6.M0(2131744751, null));
        e2.s = true;
        arrayList.add(e2);
        kgfVar.U();
        arrayList.add(aff.E(null));
        aff i4 = aff.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(aff.E(null));
        aff i5 = aff.i(13, rf6.M0(2131744721, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(aff.E(rf6.M0(2131744720, null)));
        q0();
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131744722, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final wue getResourceProvider() {
        xra xraVar = this.e;
        if (xraVar == null) {
            final wue resourceProvider = super.getResourceProvider();
            ?? r1 = new wue() {
                @Override
                public final boolean a() {
                    return ave.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return ave.p3;
                }

                @Override
                public final Paint c(String str) {
                    return ave.W0(str);
                }

                @Override
                public final oca d() {
                    return ave.X;
                }

                @Override
                public final boolean e() {
                    return oia.B0;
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
                    asa asaVar = asa.this;
                    boolean p0 = asaVar.p0();
                    wue wueVar = resourceProvider;
                    if (p0 && i == ave.H6) {
                        return ave.u0(ave.xi, wueVar);
                    }
                    if (asaVar.p0() && i == ave.F6) {
                        return en2.f(0.28f, ave.u0(ave.xi, wueVar), -1);
                    }
                    return ave.u0(i, wueVar);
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
        return xraVar;
    }

    @Override
    public final void i0(aff affVar, View view) {
        boolean z;
        io3[] k0;
        boolean z2;
        int i = affVar.d;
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
                            if (!z2 && !zhf.h(this.currentAccount).p()) {
                                c41 J = j41.b0(this).J(2131624228, pm.X2(rf6.M0(2131744697, null)), rf6.M0(2131742972, null), 2750, false, new wra(this, (byte) 1));
                                h31 h31Var = J.e;
                                if (h31Var instanceof j31) {
                                    ((j31) h31Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.T(this.currentAccount)) {
                                if (zhf.h(this.currentAccount).p()) {
                                    gg7.g1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (zhf.h(i2).o()) {
                                        ws7.f(i2).k(ws7.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean X = DictationAsr.X();
                            boolean z3 = !X;
                            if (z3 != DictationAsr.X()) {
                                gg7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!X && DictationAsr.s()) {
                                    DictationAsr.H(true);
                                }
                                if (X) {
                                    for (io3 io3Var : DictationAsr.k0()) {
                                        synchronized (io3Var) {
                                            DictationAsr.u0(io3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        gg7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
                    }
                } else {
                    gg7.g1().edit().putBoolean("asr_live_text", !gg7.g1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                LinkedHashSet linkedHashSet = dof.o;
                gg7.g1().edit().putInt("videoCaptionsEpoch", gg7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                qab.T = null;
                qab.U = null;
                dof.o.clear();
                g82.f();
                for (int i3 = 0; i3 < 4; i3++) {
                    if (zhf.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wi7 c0 = wi7.c0(i3);
                        c0.a.b(new zf7(c0, new va(this, z, (byte) 7), (byte) 5));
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final FrameLayout k0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = ave.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(ave.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, g2i.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(ave.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        aa6 aa6Var = new aa6(parentActivity, getResourceProvider());
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setTextColor(ave.u0(ave.v6, getResourceProvider()));
        aa6Var.setLineSpacing(pm.M(1.5f), 1.0f);
        aa6Var.setText(str2);
        linearLayout.addView(aa6Var, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, g2i.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void m0(Context context) {
        boolean z;
        String str;
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = dp3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        dp3.d(linkedHashMap, i);
        dp3.b(linkedHashMap);
        dp3.e(linkedHashMap);
        if (context != null) {
            dp3.c(linkedHashMap, context);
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
                    if (dp3.i(str3, str2) && !l0(str3, arrayList)) {
                        arrayList.add(str3);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str4 : c0) {
            if (!l0(str4, arrayList)) {
                arrayList.add(str4);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new zra[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            if (i4 < strArr.length - 1) {
                z = true;
            } else {
                z = false;
            }
            String u = xo3.u(strArr[i4]);
            zra[] zraVarArr = this.n;
            String str5 = strArr[i4];
            if (u != null) {
                str = u;
            } else {
                str = str5;
            }
            Context context2 = context;
            zra zraVar = new zra(context2, str5, str, add, z);
            zraVarArr[i4] = zraVar;
            zraVar.z0 = new s2a(this, zraVar, (byte) 28);
            zraVar.A0 = new wra(this, (byte) 2);
            zraVar.setOnClickListener(new su8(this, zraVar, (byte) 15));
            i4++;
            context = context2;
        }
    }

    public final void n0() {
        int i;
        int J1;
        if (this.s != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.r;
                if (i2 < strArr.length) {
                    if (dp3.i(strArr[i2], this.s)) {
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
                boolean z = this.a.getLayoutManager() instanceof l86;
                za zaVar = this.a;
                if (z) {
                    ((l86) zaVar.getLayoutManager()).g1(J1, pm.M(120.0f));
                } else {
                    zaVar.B0(J1);
                }
                pm.i3(new uh7(this, i, (byte) 23), 200L);
            }
        }
    }

    public final void o0() {
        za zaVar;
        int J1;
        byte b = this.w;
        if (b != 0 && (zaVar = this.a) != null && (J1 = zaVar.J1(b)) >= 0) {
            this.w = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof l86;
            za zaVar2 = this.a;
            if (z) {
                ((l86) zaVar2.getLayoutManager()).g1(J1, pm.M(120.0f));
            } else {
                zaVar2.B0(J1);
            }
            pm.i3(new hw1(this, b, (byte) 6), 200L);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        if (pm.B(ave.u0(ave.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void q0() {
        zra[] zraVarArr;
        zra zraVar = this.h;
        if (zraVar != null) {
            zraVar.f();
        }
        for (zra zraVar2 : this.n) {
            if (zraVar2 != null) {
                zraVar2.f();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public asa() {
        this.n = new zra[0];
        this.r = new String[0];
        this.x = new wra(this, (byte) 0);
    }
}
