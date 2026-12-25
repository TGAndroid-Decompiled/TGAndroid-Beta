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
public final class h7b extends ltc {
    public LinearLayout H;
    public e7b e;
    public String[] f;
    public g7b h;
    public g7b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public h7b(String str) {
        this.n = new g7b[0];
        this.r = new String[0];
        this.x = new d7b(this, (byte) 0);
        this.s = str;
    }

    public static boolean l0(java.lang.String r5, java.util.ArrayList r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7b.l0(java.lang.String, java.util.ArrayList):boolean");
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        g7b g7bVar = new g7b(context, null, uo6.M0(2131744789, null), false, true);
        this.h = g7bVar;
        g7bVar.setOnClickListener(new f7b(this, (byte) 0));
        m0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        hu3.k();
        n0();
        o0();
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(cn.M(21.0f), cn.M(16.0f), cn.M(21.0f), cn.M(13.0f));
            FrameLayout k0 = k0(2131232785, uo6.M0(2131744773, null), uo6.M0(2131744774, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = d7c.k6;
            int u0 = d7c.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(uo6.M0(2131744767, null)).append((CharSequence) " >");
            nr2 nr2Var = new nr2(2131232074, 0);
            nr2Var.a(i2);
            nr2Var.c(cn.M(16.0f));
            nr2Var.I = cn.M(10.0f);
            nr2Var.r = -cn.M(4.5f);
            nr2Var.s = cn.M(1.0f);
            append.setSpan(nr2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(cn.M(6.75f), cn.M(3.0f), cn.M(5.0f), cn.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(cn.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(d7c.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new f7b(this, (byte) 1));
            ((LinearLayout) k0.getChildAt(1)).addView(textView, eff.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(k0(2131232786, uo6.M0(2131744754, null), uo6.M0(2131744775, null)));
            linearLayout.addView(k0(2131232784, uo6.M0(2131744788, null), uo6.M0(2131744776, null)), eff.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(k0, eff.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(d7c.u0(d7c.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(yrc.j(12, linearLayout));
        arrayList.add(yrc.E(null));
        yrc i3 = yrc.i(6, uo6.M0(2131744762, null));
        i3.N(cq7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(yrc.E(uo6.M0(2131744761, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        jtcVar.V();
        arrayList.add(yrc.u(3, uo6.M0(2131744731, null)));
        yrc y = yrc.y(10, uo6.M0(2131744729, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(uo6.M0(2131744733, null)).append((CharSequence) "  *");
        c19 c19Var = e19.d().f;
        if (c19Var != null) {
            qn qnVar = new qn(cn.M(18.0f), cn.M(18.0f), c19Var);
            qnVar.setBounds(0, 0, cn.M(18.0f), cn.M(18.0f));
            append2.setSpan(new ImageSpan(qnVar, 2), append2.length() - 1, append2.length(), 33);
        }
        yrc y2 = yrc.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        jtcVar.U();
        arrayList.add(yrc.E(uo6.M0(2131744730, null)));
        jtcVar.V();
        arrayList.add(yrc.u(2, uo6.M0(2131744770, null)));
        g7b g7bVar = this.h;
        if (g7bVar != null) {
            arrayList.add(yrc.j(1, g7bVar));
        }
        while (true) {
            g7b[] g7bVarArr = this.n;
            if (i >= g7bVarArr.length) {
                break;
            }
            g7b g7bVar2 = g7bVarArr[i];
            if (g7bVar2 != null) {
                arrayList.add(yrc.j(i + 100, g7bVar2));
            }
            i++;
        }
        boolean z = e41.a;
        this.y = DictationAsr.s();
        g7b[] g7bVarArr2 = this.n;
        if (g7bVarArr2.length > 0 && g7bVarArr2[g7bVarArr2.length - 1] != null) {
            g7b g7bVar3 = g7bVarArr2[g7bVarArr2.length - 1];
            if (!g7bVar3.K) {
                g7bVar3.K = true;
                g7bVar3.requestLayout();
                g7bVar3.invalidate();
            }
        }
        if (this.y) {
            yrc e = yrc.e(4, uo6.M0(2131744787, null));
            e.s = true;
            arrayList.add(e);
        }
        yrc e2 = yrc.e(5, uo6.M0(2131744786, null));
        e2.s = true;
        arrayList.add(e2);
        jtcVar.U();
        arrayList.add(yrc.E(null));
        yrc i4 = yrc.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(yrc.E(null));
        yrc i5 = yrc.i(13, uo6.M0(2131744756, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(yrc.E(uo6.M0(2131744755, null)));
        q0();
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final z6c getResourceProvider() {
        e7b e7bVar = this.e;
        if (e7bVar == null) {
            final z6c resourceProvider = super.getResourceProvider();
            ?? r1 = new z6c() {
                @Override
                public final boolean a() {
                    return d7c.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return d7c.p3;
                }

                @Override
                public final Paint c(String str) {
                    return d7c.W0(str);
                }

                @Override
                public final mqa d() {
                    return d7c.X;
                }

                @Override
                public final boolean e() {
                    return xwa.B0;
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
                    h7b h7bVar = h7b.this;
                    boolean p0 = h7bVar.p0();
                    z6c z6cVar = resourceProvider;
                    if (p0 && i == d7c.H6) {
                        return d7c.u0(d7c.xi, z6cVar);
                    }
                    if (h7bVar.p0() && i == d7c.F6) {
                        return mr2.f(0.28f, d7c.u0(d7c.xi, z6cVar), -1);
                    }
                    return d7c.u0(i, z6cVar);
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
        return e7bVar;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131744757, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        boolean z;
        dt3[] k0;
        boolean z2;
        int i = yrcVar.d;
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
                            if (!z2 && !yuc.h(this.currentAccount).p()) {
                                u51 J = b61.b0(this).J(2131624228, cn.W2(uo6.M0(2131744732, null)), uo6.M0(2131743009, null), 2750, false, new d7b(this, (byte) 1));
                                y41 y41Var = J.e;
                                if (y41Var instanceof b51) {
                                    ((b51) y41Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.T(this.currentAccount)) {
                                if (yuc.h(this.currentAccount).p()) {
                                    cq7.g1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (yuc.h(i2).o()) {
                                        v28.f(i2).k(v28.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean X = DictationAsr.X();
                            boolean z3 = !X;
                            if (z3 != DictationAsr.X()) {
                                cq7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!X && DictationAsr.s()) {
                                    DictationAsr.H(true);
                                }
                                if (X) {
                                    for (dt3 dt3Var : DictationAsr.k0()) {
                                        synchronized (dt3Var) {
                                            DictationAsr.u0(dt3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        cq7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
                    }
                } else {
                    cq7.g1().edit().putBoolean("asr_live_text", !cq7.g1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                LinkedHashSet linkedHashSet = c1d.l;
                cq7.g1().edit().putInt("videoCaptionsEpoch", cq7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                rqb.M = null;
                rqb.N = null;
                c1d.l.clear();
                tb2.d();
                for (int i3 = 0; i3 < 4; i3++) {
                    if (yuc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qs7 a0 = qs7.a0(i3);
                        a0.a.b(new wq7(a0, new va((byte) 7, this, z), (byte) 1));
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
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final FrameLayout k0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = d7c.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(d7c.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, eff.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(d7c.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        tj6 tj6Var = new tj6(parentActivity, getResourceProvider());
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setTextColor(d7c.u0(d7c.v6, getResourceProvider()));
        tj6Var.setLineSpacing(cn.M(1.5f), 1.0f);
        tj6Var.setText(str2);
        linearLayout.addView(tj6Var, eff.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, eff.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void m0(Context context) {
        boolean z;
        String str;
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = yt3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        yt3.d(linkedHashMap, i);
        yt3.b(linkedHashMap);
        yt3.e(linkedHashMap);
        if (context != null) {
            yt3.c(linkedHashMap, context);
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
                    if (yt3.i(str3, str2) && !l0(str3, arrayList)) {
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
        this.n = new g7b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            if (i4 < strArr.length - 1) {
                z = true;
            } else {
                z = false;
            }
            String t = st3.t(strArr[i4]);
            g7b[] g7bVarArr = this.n;
            String str5 = strArr[i4];
            if (t != null) {
                str = t;
            } else {
                str = str5;
            }
            Context context2 = context;
            g7b g7bVar = new g7b(context2, str5, str, add, z);
            g7bVarArr[i4] = g7bVar;
            g7bVar.z0 = new yka(this, g7bVar, (byte) 24);
            g7bVar.A0 = new d7b(this, (byte) 2);
            g7bVar.setOnClickListener(new t59(this, g7bVar, (byte) 16));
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
                    if (yt3.i(strArr[i2], this.s)) {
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
                boolean z = this.a.getLayoutManager() instanceof bi6;
                za zaVar = this.a;
                if (z) {
                    ((bi6) zaVar.getLayoutManager()).g1(J1, cn.M(120.0f));
                } else {
                    zaVar.B0(J1);
                }
                cn.h3(new pr7(this, i, (byte) 23), 200L);
            }
        }
    }

    public final void o0() {
        za zaVar;
        int J1;
        byte b = this.w;
        if (b != 0 && (zaVar = this.a) != null && (J1 = zaVar.J1(b)) >= 0) {
            this.w = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof bi6;
            za zaVar2 = this.a;
            if (z) {
                ((bi6) zaVar2.getLayoutManager()).g1(J1, cn.M(120.0f));
            } else {
                zaVar2.B0(J1);
            }
            cn.h3(new iz1(this, b, (byte) 6), 200L);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        if (cn.B(d7c.u0(d7c.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void q0() {
        g7b[] g7bVarArr;
        g7b g7bVar = this.h;
        if (g7bVar != null) {
            g7bVar.f();
        }
        for (g7b g7bVar2 : this.n) {
            if (g7bVar2 != null) {
                g7bVar2.f();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public h7b() {
        this.n = new g7b[0];
        this.r = new String[0];
        this.x = new d7b(this, (byte) 0);
    }
}
