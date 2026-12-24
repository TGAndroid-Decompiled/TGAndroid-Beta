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
public final class g8b extends uuc {
    public LinearLayout H;
    public d8b e;
    public String[] f;
    public f8b h;
    public f8b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public g8b(String str) {
        this.n = new f8b[0];
        this.r = new String[0];
        this.x = new c8b(this, (byte) 0);
        this.s = str;
    }

    public static boolean l0(java.lang.String r5, java.util.ArrayList r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8b.l0(java.lang.String, java.util.ArrayList):boolean");
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        f8b f8bVar = new f8b(context, null, xo6.M0(2131744786, null), false, true);
        this.h = f8bVar;
        f8bVar.setOnClickListener(new e8b(this, (byte) 0));
        m0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        ju3.k();
        n0();
        o0();
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(cn.M(21.0f), cn.M(16.0f), cn.M(21.0f), cn.M(13.0f));
            FrameLayout k0 = k0(2131232785, xo6.M0(2131744770, null), xo6.M0(2131744771, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = l8c.k6;
            int u0 = l8c.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(xo6.M0(2131744764, null)).append((CharSequence) " >");
            pr2 pr2Var = new pr2(2131232074, 0);
            pr2Var.a(i2);
            pr2Var.c(cn.M(16.0f));
            pr2Var.I = cn.M(10.0f);
            pr2Var.r = -cn.M(4.5f);
            pr2Var.s = cn.M(1.0f);
            append.setSpan(pr2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(cn.M(6.75f), cn.M(3.0f), cn.M(5.0f), cn.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(cn.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(l8c.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new e8b(this, (byte) 1));
            ((LinearLayout) k0.getChildAt(1)).addView(textView, mgf.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(k0(2131232786, xo6.M0(2131744751, null), xo6.M0(2131744772, null)));
            linearLayout.addView(k0(2131232784, xo6.M0(2131744785, null), xo6.M0(2131744773, null)), mgf.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(k0, mgf.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(l8c.u0(l8c.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(htc.j(12, linearLayout));
        arrayList.add(htc.E(null));
        htc i3 = htc.i(6, xo6.M0(2131744759, null));
        i3.N(pq7.f1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(htc.E(xo6.M0(2131744758, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        sucVar.V();
        arrayList.add(htc.u(3, xo6.M0(2131744728, null)));
        htc y = htc.y(10, xo6.M0(2131744726, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(xo6.M0(2131744730, null)).append((CharSequence) "  *");
        b29 b29Var = d29.d().f;
        if (b29Var != null) {
            qn qnVar = new qn(cn.M(18.0f), cn.M(18.0f), b29Var);
            qnVar.setBounds(0, 0, cn.M(18.0f), cn.M(18.0f));
            append2.setSpan(new ImageSpan(qnVar, 2), append2.length() - 1, append2.length(), 33);
        }
        htc y2 = htc.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        sucVar.U();
        arrayList.add(htc.E(xo6.M0(2131744727, null)));
        sucVar.V();
        arrayList.add(htc.u(2, xo6.M0(2131744767, null)));
        f8b f8bVar = this.h;
        if (f8bVar != null) {
            arrayList.add(htc.j(1, f8bVar));
        }
        while (true) {
            f8b[] f8bVarArr = this.n;
            if (i >= f8bVarArr.length) {
                break;
            }
            f8b f8bVar2 = f8bVarArr[i];
            if (f8bVar2 != null) {
                arrayList.add(htc.j(i + 100, f8bVar2));
            }
            i++;
        }
        boolean z = g41.a;
        this.y = DictationAsr.s();
        f8b[] f8bVarArr2 = this.n;
        if (f8bVarArr2.length > 0 && f8bVarArr2[f8bVarArr2.length - 1] != null) {
            f8b f8bVar3 = f8bVarArr2[f8bVarArr2.length - 1];
            if (!f8bVar3.K) {
                f8bVar3.K = true;
                f8bVar3.requestLayout();
                f8bVar3.invalidate();
            }
        }
        if (this.y) {
            htc e = htc.e(4, xo6.M0(2131744784, null));
            e.s = true;
            arrayList.add(e);
        }
        htc e2 = htc.e(5, xo6.M0(2131744783, null));
        e2.s = true;
        arrayList.add(e2);
        sucVar.U();
        arrayList.add(htc.E(null));
        htc i4 = htc.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(htc.E(null));
        htc i5 = htc.i(13, xo6.M0(2131744753, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(htc.E(xo6.M0(2131744752, null)));
        q0();
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final h8c getResourceProvider() {
        d8b d8bVar = this.e;
        if (d8bVar == null) {
            final h8c resourceProvider = super.getResourceProvider();
            ?? r1 = new h8c() {
                @Override
                public final boolean a() {
                    return l8c.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return l8c.p3;
                }

                @Override
                public final Paint c(String str) {
                    return l8c.W0(str);
                }

                @Override
                public final mra d() {
                    return l8c.X;
                }

                @Override
                public final boolean e() {
                    return yxa.B0;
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
                    g8b g8bVar = g8b.this;
                    boolean p0 = g8bVar.p0();
                    h8c h8cVar = resourceProvider;
                    if (p0 && i == l8c.H6) {
                        return l8c.u0(l8c.xi, h8cVar);
                    }
                    if (g8bVar.p0() && i == l8c.F6) {
                        return or2.f(0.28f, l8c.u0(l8c.xi, h8cVar), -1);
                    }
                    return l8c.u0(i, h8cVar);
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
        return d8bVar;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131744754, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        boolean z;
        ft3[] k0;
        boolean z2;
        int i = htcVar.d;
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
                            if (!z2 && !hwc.h(this.currentAccount).p()) {
                                w51 J = d61.b0(this).J(2131624228, cn.W2(xo6.M0(2131744729, null)), xo6.M0(2131743006, null), 2750, false, new c8b(this, (byte) 1));
                                a51 a51Var = J.e;
                                if (a51Var instanceof d51) {
                                    ((d51) a51Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.T(this.currentAccount)) {
                                if (hwc.h(this.currentAccount).p()) {
                                    pq7.f1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (hwc.h(i2).o()) {
                                        j38.f(i2).k(j38.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean X = DictationAsr.X();
                            boolean z3 = !X;
                            if (z3 != DictationAsr.X()) {
                                pq7.f1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!X && DictationAsr.s()) {
                                    DictationAsr.H(true);
                                }
                                if (X) {
                                    for (ft3 ft3Var : DictationAsr.k0()) {
                                        synchronized (ft3Var) {
                                            DictationAsr.u0(ft3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        pq7.f1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
                    }
                } else {
                    pq7.f1().edit().putBoolean("asr_live_text", !pq7.f1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                LinkedHashSet linkedHashSet = o2d.l;
                pq7.f1().edit().putInt("videoCaptionsEpoch", pq7.f1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                qrb.M = null;
                qrb.N = null;
                o2d.l.clear();
                vb2.d();
                for (int i3 = 0; i3 < 4; i3++) {
                    if (hwc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        et7 a0 = et7.a0(i3);
                        a0.a.b(new ar7(a0, new va((byte) 7, this, z), (byte) 2));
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
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    public final FrameLayout k0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = l8c.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(l8c.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, mgf.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(l8c.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        vj6 vj6Var = new vj6(parentActivity, getResourceProvider());
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setTextColor(l8c.u0(l8c.v6, getResourceProvider()));
        vj6Var.setLineSpacing(cn.M(1.5f), 1.0f);
        vj6Var.setText(str2);
        linearLayout.addView(vj6Var, mgf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, mgf.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void m0(Context context) {
        boolean z;
        String str;
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = au3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        au3.d(linkedHashMap, i);
        au3.b(linkedHashMap);
        au3.e(linkedHashMap);
        if (context != null) {
            au3.c(linkedHashMap, context);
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
                    if (au3.i(str3, str2) && !l0(str3, arrayList)) {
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
        this.n = new f8b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            if (i4 < strArr.length - 1) {
                z = true;
            } else {
                z = false;
            }
            String t = ut3.t(strArr[i4]);
            f8b[] f8bVarArr = this.n;
            String str5 = strArr[i4];
            if (t != null) {
                str = t;
            } else {
                str = str5;
            }
            Context context2 = context;
            f8b f8bVar = new f8b(context2, str5, str, add, z);
            f8bVarArr[i4] = f8bVar;
            f8bVar.z0 = new aha(this, f8bVar, (byte) 28);
            f8bVar.A0 = new c8b(this, (byte) 2);
            f8bVar.setOnClickListener(new s69(this, f8bVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void n0() {
        int i;
        int I1;
        if (this.s != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.r;
                if (i2 < strArr.length) {
                    if (au3.i(strArr[i2], this.s)) {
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
                boolean z = this.a.getLayoutManager() instanceof di6;
                za zaVar = this.a;
                if (z) {
                    ((di6) zaVar.getLayoutManager()).g1(I1, cn.M(120.0f));
                } else {
                    zaVar.B0(I1);
                }
                cn.h3(new ds7(this, i, (byte) 23), 200L);
            }
        }
    }

    public final void o0() {
        za zaVar;
        int I1;
        byte b = this.w;
        if (b != 0 && (zaVar = this.a) != null && (I1 = zaVar.I1(b)) >= 0) {
            this.w = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof di6;
            za zaVar2 = this.a;
            if (z) {
                ((di6) zaVar2.getLayoutManager()).g1(I1, cn.M(120.0f));
            } else {
                zaVar2.B0(I1);
            }
            cn.h3(new kz1(this, b, (byte) 6), 200L);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        if (cn.B(l8c.u0(l8c.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void q0() {
        f8b[] f8bVarArr;
        f8b f8bVar = this.h;
        if (f8bVar != null) {
            f8bVar.f();
        }
        for (f8b f8bVar2 : this.n) {
            if (f8bVar2 != null) {
                f8bVar2.f();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public g8b() {
        this.n = new f8b[0];
        this.r = new String[0];
        this.x = new c8b(this, (byte) 0);
    }
}
