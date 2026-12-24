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
public final class m0b extends lmc {
    public LinearLayout E;
    public j0b e;
    public String[] f;
    public l0b h;
    public l0b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public m0b(String str) {
        this.n = new l0b[0];
        this.r = new String[0];
        this.x = new i0b(this, (byte) 0);
        this.s = str;
    }

    public static boolean e0(java.lang.String r5, java.util.ArrayList r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0b.e0(java.lang.String, java.util.ArrayList):boolean");
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        LinearLayout linearLayout = this.E;
        int i = 0;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(21.0f), bm.M(16.0f), bm.M(21.0f), bm.M(13.0f));
            FrameLayout d0 = d0(2131232784, wi6.M0(2131744801, null), wi6.M0(2131744802, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = p0c.k6;
            int u0 = p0c.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(wi6.M0(2131744795, null)).append((CharSequence) " >");
            gp2 gp2Var = new gp2(2131232073, 0);
            gp2Var.a(i2);
            gp2Var.c(bm.M(16.0f));
            gp2Var.F = bm.M(10.0f);
            gp2Var.r = -bm.M(4.5f);
            gp2Var.s = bm.M(1.0f);
            append.setSpan(gp2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(bm.M(6.75f), bm.M(3.0f), bm.M(5.0f), bm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(bm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(p0c.p1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new k0b(this, (byte) 1));
            ((LinearLayout) d0.getChildAt(1)).addView(textView, n6f.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(2131232785, wi6.M0(2131744782, null), wi6.M0(2131744803, null)));
            linearLayout.addView(d0(2131232783, wi6.M0(2131744816, null), wi6.M0(2131744804, null)), n6f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, n6f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(p0c.u0(p0c.X5, getResourceProvider()));
            this.E = linearLayout;
        }
        arrayList.add(ykc.j(12, linearLayout));
        arrayList.add(ykc.E(null));
        ykc i3 = ykc.i(6, wi6.M0(2131744790, null));
        i3.N(pk7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(ykc.E(wi6.M0(2131744789, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        jmcVar.V();
        arrayList.add(ykc.u(3, wi6.M0(2131744759, null)));
        ykc y = ykc.y(10, wi6.M0(2131744757, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(wi6.M0(2131744761, null)).append((CharSequence) "  *");
        nv8 nv8Var = pv8.d().f;
        if (nv8Var != null) {
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), nv8Var);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            append2.setSpan(new ImageSpan(pmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        ykc y2 = ykc.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        jmcVar.U();
        arrayList.add(ykc.E(wi6.M0(2131744758, null)));
        jmcVar.V();
        arrayList.add(ykc.u(2, wi6.M0(2131744798, null)));
        l0b l0bVar = this.h;
        if (l0bVar != null) {
            arrayList.add(ykc.j(1, l0bVar));
        }
        while (true) {
            l0b[] l0bVarArr = this.n;
            if (i >= l0bVarArr.length) {
                break;
            }
            l0b l0bVar2 = l0bVarArr[i];
            if (l0bVar2 != null) {
                arrayList.add(ykc.j(i + 100, l0bVar2));
            }
            i++;
        }
        boolean z = l21.a;
        this.y = DictationAsr.s();
        l0b[] l0bVarArr2 = this.n;
        if (l0bVarArr2.length > 0 && l0bVarArr2[l0bVarArr2.length - 1] != null) {
            l0b l0bVar3 = l0bVarArr2[l0bVarArr2.length - 1];
            if (!l0bVar3.H) {
                l0bVar3.H = true;
                l0bVar3.requestLayout();
                l0bVar3.invalidate();
            }
        }
        if (this.y) {
            ykc e = ykc.e(4, wi6.M0(2131744815, null));
            e.s = true;
            arrayList.add(e);
        }
        ykc e2 = ykc.e(5, wi6.M0(2131744814, null));
        e2.s = true;
        arrayList.add(e2);
        jmcVar.U();
        arrayList.add(ykc.E(null));
        ykc i4 = ykc.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(ykc.E(null));
        ykc i5 = ykc.i(13, wi6.M0(2131744784, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(ykc.E(wi6.M0(2131744783, null)));
        j0();
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131744785, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        boolean z;
        np3[] k0;
        boolean z2;
        int i = ykcVar.d;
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
                            if (!z2 && !znc.h(this.currentAccount).p()) {
                                b41 J = j41.b0(this).J(2131624215, bm.W2(wi6.M0(2131744760, null)), wi6.M0(2131743037, null), 2750, false, new i0b(this, (byte) 1));
                                f31 f31Var = J.e;
                                if (f31Var instanceof i31) {
                                    ((i31) f31Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.T(this.currentAccount)) {
                                if (znc.h(this.currentAccount).p()) {
                                    pk7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (znc.h(i2).o()) {
                                        xw7.f(i2).k(xw7.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean X = DictationAsr.X();
                            boolean z3 = !X;
                            if (z3 != DictationAsr.X()) {
                                pk7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!X && DictationAsr.s()) {
                                    DictationAsr.H(true);
                                }
                                if (X) {
                                    for (np3 np3Var : DictationAsr.k0()) {
                                        synchronized (np3Var) {
                                            DictationAsr.u0(np3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        pk7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
                    }
                } else {
                    pk7.e1().edit().putBoolean("asr_live_text", !pk7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                LinkedHashSet linkedHashSet = ftc.l;
                pk7.e1().edit().putInt("videoCaptionsEpoch", pk7.e1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                wjb.M = null;
                wjb.N = null;
                ftc.l.clear();
                q92.d();
                for (int i3 = 0; i3 < 4; i3++) {
                    if (znc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        en7 a0 = en7.a0(i3);
                        a0.a.b(new uf7(a0, new va((byte) 7, this, z), (byte) 23));
                    }
                }
                return;
            }
        } else {
            DictationAsr.A();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        l0b l0bVar = new l0b(context, null, wi6.M0(2131744817, null), false, true);
        this.h = l0bVar;
        l0bVar.setOnClickListener(new k0b(this, (byte) 0));
        f0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        rq3.k();
        g0();
        h0();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = p0c.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(p0c.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, n6f.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(p0c.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        ud6 ud6Var = new ud6(parentActivity, getResourceProvider());
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setTextColor(p0c.u0(p0c.v6, getResourceProvider()));
        ud6Var.setLineSpacing(bm.M(1.5f), 1.0f);
        ud6Var.setText(str2);
        linearLayout.addView(ud6Var, n6f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, n6f.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void f0(Context context) {
        boolean z;
        String str;
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = iq3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        iq3.d(linkedHashMap, i);
        iq3.b(linkedHashMap);
        iq3.e(linkedHashMap);
        if (context != null) {
            iq3.c(linkedHashMap, context);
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
                    if (iq3.i(str3, str2) && !e0(str3, arrayList)) {
                        arrayList.add(str3);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str4 : c0) {
            if (!e0(str4, arrayList)) {
                arrayList.add(str4);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new l0b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            if (i4 < strArr.length - 1) {
                z = true;
            } else {
                z = false;
            }
            String t = cq3.t(strArr[i4]);
            l0b[] l0bVarArr = this.n;
            String str5 = strArr[i4];
            if (t != null) {
                str = t;
            } else {
                str = str5;
            }
            Context context2 = context;
            l0b l0bVar = new l0b(context2, str5, str, add, z);
            l0bVarArr[i4] = l0bVar;
            l0bVar.w0 = new qma(this, l0bVar, (byte) 14);
            l0bVar.x0 = new i0b(this, (byte) 2);
            l0bVar.setOnClickListener(new b09(this, l0bVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void g0() {
        int i;
        int I1;
        if (this.s != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.r;
                if (i2 < strArr.length) {
                    if (iq3.i(strArr[i2], this.s)) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0 && (I1 = this.a.I1((i = i2 + 100))) >= 0) {
                this.s = null;
                boolean z = this.a.getLayoutManager() instanceof cc6;
                za zaVar = this.a;
                if (z) {
                    ((cc6) zaVar.getLayoutManager()).g1(I1, bm.M(120.0f));
                } else {
                    zaVar.B0(I1);
                }
                bm.h3(new cm7(this, i, (byte) 23), 200L);
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final k0c getResourceProvider() {
        j0b j0bVar = this.e;
        if (j0bVar == null) {
            final k0c resourceProvider = super.getResourceProvider();
            ?? r1 = new k0c() {
                @Override
                public final boolean a() {
                    return p0c.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return p0c.p3;
                }

                @Override
                public final Paint c(String str) {
                    return p0c.V0(str);
                }

                @Override
                public final uja d() {
                    return p0c.X;
                }

                @Override
                public final boolean e() {
                    return hqa.B0;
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
                    m0b m0bVar = m0b.this;
                    boolean i0 = m0bVar.i0();
                    k0c k0cVar = resourceProvider;
                    if (i0 && i == p0c.H6) {
                        return p0c.u0(p0c.xi, k0cVar);
                    }
                    if (m0bVar.i0() && i == p0c.F6) {
                        return fp2.f(0.28f, p0c.u0(p0c.xi, k0cVar), -1);
                    }
                    return p0c.u0(i, k0cVar);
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
        return j0bVar;
    }

    public final void h0() {
        za zaVar;
        int I1;
        byte b = this.w;
        if (b != 0 && (zaVar = this.a) != null && (I1 = zaVar.I1(b)) >= 0) {
            this.w = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof cc6;
            za zaVar2 = this.a;
            if (z) {
                ((cc6) zaVar2.getLayoutManager()).g1(I1, bm.M(120.0f));
            } else {
                zaVar2.B0(I1);
            }
            bm.h3(new hx1(this, b, (byte) 6), 200L);
        }
    }

    public final boolean i0() {
        if (bm.B(p0c.u0(p0c.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        l0b[] l0bVarArr;
        l0b l0bVar = this.h;
        if (l0bVar != null) {
            l0bVar.f();
        }
        for (l0b l0bVar2 : this.n) {
            if (l0bVar2 != null) {
                l0bVar2.f();
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public m0b() {
        this.n = new l0b[0];
        this.r = new String[0];
        this.x = new i0b(this, (byte) 0);
    }
}
