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
import org.telegram.ui.Dictation.DictationAsr;
public final class k6b extends msc {
    public LinearLayout H;
    public h6b e;
    public String[] f;
    public j6b h;
    public j6b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public k6b(String str) {
        this.n = new j6b[0];
        this.r = new String[0];
        this.x = new g6b(this, (byte) 0);
        this.s = str;
    }

    public static boolean l0(java.lang.String r5, java.util.ArrayList r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k6b.l0(java.lang.String, java.util.ArrayList):boolean");
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        j6b j6bVar = new j6b(context, null, on6.M0(2131744860, null), false, true);
        this.h = j6bVar;
        j6bVar.setOnClickListener(new i6b(this, (byte) 0));
        m0(context);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.j(this.x);
        ct3.k();
        n0();
        o0();
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(cm.M(21.0f), cm.M(16.0f), cm.M(21.0f), cm.M(13.0f));
            FrameLayout k0 = k0(2131232784, on6.M0(2131744844, null), on6.M0(2131744845, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = j6c.k6;
            int u0 = j6c.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(on6.M0(2131744838, null)).append((CharSequence) " >");
            mq2 mq2Var = new mq2(2131232073, 0);
            mq2Var.a(i2);
            mq2Var.c(cm.M(16.0f));
            mq2Var.I = cm.M(10.0f);
            mq2Var.r = -cm.M(4.5f);
            mq2Var.s = cm.M(1.0f);
            append.setSpan(mq2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(cm.M(6.75f), cm.M(3.0f), cm.M(5.0f), cm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(cm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(j6c.p1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new i6b(this, (byte) 1));
            ((LinearLayout) k0.getChildAt(1)).addView(textView, zdf.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(k0(2131232785, on6.M0(2131744825, null), on6.M0(2131744846, null)));
            linearLayout.addView(k0(2131232783, on6.M0(2131744859, null), on6.M0(2131744847, null)), zdf.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(k0, zdf.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(j6c.u0(j6c.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(zqc.j(12, linearLayout));
        arrayList.add(zqc.E(null));
        zqc i3 = zqc.i(6, on6.M0(2131744833, null));
        i3.N(ep7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(zqc.E(on6.M0(2131744832, null)));
        boolean J = DictationAsr.J(this.currentAccount);
        kscVar.V();
        arrayList.add(zqc.u(3, on6.M0(2131744802, null)));
        zqc y = zqc.y(10, on6.M0(2131744800, null));
        y.N(J);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(on6.M0(2131744804, null)).append((CharSequence) "  *");
        o09 o09Var = q09.d().f;
        if (o09Var != null) {
            qm qmVar = new qm(cm.M(18.0f), cm.M(18.0f), o09Var);
            qmVar.setBounds(0, 0, cm.M(18.0f), cm.M(18.0f));
            append2.setSpan(new ImageSpan(qmVar, 2), append2.length() - 1, append2.length(), 33);
        }
        zqc y2 = zqc.y(11, append2);
        y2.N(!J);
        arrayList.add(y2);
        kscVar.U();
        arrayList.add(zqc.E(on6.M0(2131744801, null)));
        kscVar.V();
        arrayList.add(zqc.u(2, on6.M0(2131744841, null)));
        j6b j6bVar = this.h;
        if (j6bVar != null) {
            arrayList.add(zqc.j(1, j6bVar));
        }
        while (true) {
            j6b[] j6bVarArr = this.n;
            if (i >= j6bVarArr.length) {
                break;
            }
            j6b j6bVar2 = j6bVarArr[i];
            if (j6bVar2 != null) {
                arrayList.add(zqc.j(i + 100, j6bVar2));
            }
            i++;
        }
        boolean z = g31.a;
        this.y = DictationAsr.m();
        j6b[] j6bVarArr2 = this.n;
        if (j6bVarArr2.length > 0 && j6bVarArr2[j6bVarArr2.length - 1] != null) {
            j6b j6bVar3 = j6bVarArr2[j6bVarArr2.length - 1];
            if (!j6bVar3.K) {
                j6bVar3.K = true;
                j6bVar3.requestLayout();
                j6bVar3.invalidate();
            }
        }
        if (this.y) {
            zqc e = zqc.e(4, on6.M0(2131744858, null));
            e.s = true;
            arrayList.add(e);
        }
        zqc e2 = zqc.e(5, on6.M0(2131744857, null));
        e2.s = true;
        arrayList.add(e2);
        kscVar.U();
        arrayList.add(zqc.E(null));
        zqc i4 = zqc.i(8, "Show Detected Languages");
        i4.N(DictationAsr.O());
        arrayList.add(i4);
        arrayList.add(zqc.E(null));
        zqc i5 = zqc.i(13, on6.M0(2131744827, null));
        i5.N(DictationAsr.N());
        arrayList.add(i5);
        arrayList.add(zqc.E(on6.M0(2131744826, null)));
        q0();
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final f6c getResourceProvider() {
        h6b h6bVar = this.e;
        if (h6bVar == null) {
            final f6c resourceProvider = super.getResourceProvider();
            ?? r1 = new f6c() {
                @Override
                public final boolean a() {
                    return j6c.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return j6c.p3;
                }

                @Override
                public final Paint c(String str) {
                    return j6c.U0(str);
                }

                @Override
                public final vpa d() {
                    return j6c.X;
                }

                @Override
                public final boolean e() {
                    return hwa.C0;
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
                    k6b k6bVar = k6b.this;
                    boolean p0 = k6bVar.p0();
                    f6c f6cVar = resourceProvider;
                    if (p0 && i == j6c.H6) {
                        return j6c.u0(j6c.xi, f6cVar);
                    }
                    if (k6bVar.p0() && i == j6c.F6) {
                        return lq2.f(0.28f, j6c.u0(j6c.xi, f6cVar), -1);
                    }
                    return j6c.u0(i, f6cVar);
                }

                @Override
                public final int k(int i) {
                    return i(i);
                }

                @Override
                public final f6c h() {
                    return this;
                }

                @Override
                public final void j(int i, int i2) {
                }
            };
            this.e = r1;
            return r1;
        }
        return h6bVar;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131744828, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        boolean z;
        yr3[] a0;
        boolean z2;
        int i = zqcVar.d;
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
                            if (!z2 && !ztc.h(this.currentAccount).p()) {
                                w41 J = d51.b0(this).J(2131624227, cm.V2(on6.M0(2131744803, null)), on6.M0(2131743082, null), 2750, false, new g6b(this, (byte) 1));
                                a41 a41Var = J.e;
                                if (a41Var instanceof d41) {
                                    ((d41) a41Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.J(this.currentAccount)) {
                                if (ztc.h(this.currentAccount).p()) {
                                    ep7.e1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (ztc.h(i2).o()) {
                                        v18.f(i2).k(v18.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean N = DictationAsr.N();
                            boolean z3 = !N;
                            if (z3 != DictationAsr.N()) {
                                ep7.e1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!N && DictationAsr.m()) {
                                    DictationAsr.y(true);
                                }
                                if (N) {
                                    for (yr3 yr3Var : DictationAsr.a0()) {
                                        synchronized (yr3Var) {
                                            DictationAsr.j0(yr3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        ep7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.O()).apply();
                    }
                } else {
                    ep7.e1().edit().putBoolean("asr_live_text", !ep7.e1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                ep7.e1().edit().putInt("videoCaptionsEpoch", ep7.e1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                ppb.L = null;
                ppb.M = null;
                for (int i3 = 0; i3 < 4; i3++) {
                    if (ztc.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sr7 a02 = sr7.a0(i3);
                        a02.a.b(new dq7(a02, new va((byte) 7, this, z), (byte) 0));
                    }
                }
                return;
            }
        } else {
            DictationAsr.r();
        }
        this.a.k3.O(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final FrameLayout k0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = j6c.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(j6c.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, zdf.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(j6c.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        mi6 mi6Var = new mi6(parentActivity, getResourceProvider());
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setTextColor(j6c.u0(j6c.v6, getResourceProvider()));
        mi6Var.setLineSpacing(cm.M(1.5f), 1.0f);
        mi6Var.setText(str2);
        linearLayout.addView(mi6Var, zdf.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, zdf.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void m0(Context context) {
        boolean z;
        String str;
        String[] S = DictationAsr.S();
        this.f = S;
        ArrayList arrayList = new ArrayList(S.length);
        int i = this.currentAccount;
        HashMap hashMap = ts3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ts3.d(linkedHashMap, i);
        ts3.b(linkedHashMap);
        ts3.e(linkedHashMap);
        if (context != null) {
            ts3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str2 = (String) obj;
            int length = S.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str3 = S[i3];
                    if (ts3.i(str3, str2) && !l0(str3, arrayList)) {
                        arrayList.add(str3);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str4 : S) {
            if (!l0(str4, arrayList)) {
                arrayList.add(str4);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new j6b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.Z(strArr[i4]));
            if (i4 < strArr.length - 1) {
                z = true;
            } else {
                z = false;
            }
            String t = ns3.t(strArr[i4]);
            j6b[] j6bVarArr = this.n;
            String str5 = strArr[i4];
            if (t != null) {
                str = t;
            } else {
                str = str5;
            }
            Context context2 = context;
            j6b j6bVar = new j6b(context2, str5, str, add, z);
            j6bVarArr[i4] = j6bVar;
            j6bVar.z0 = new gka(this, j6bVar, (byte) 20);
            j6bVar.A0 = new g6b(this, (byte) 2);
            j6bVar.setOnClickListener(new g59(this, j6bVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void n0() {
        int i;
        int H1;
        if (this.s != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.r;
                if (i2 < strArr.length) {
                    if (ts3.i(strArr[i2], this.s)) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0 && (H1 = this.a.H1((i = i2 + 100))) >= 0) {
                this.s = null;
                boolean z = this.a.getLayoutManager() instanceof ug6;
                za zaVar = this.a;
                if (z) {
                    ((ug6) zaVar.getLayoutManager()).g1(H1, cm.M(120.0f));
                } else {
                    zaVar.B0(H1);
                }
                cm.g3(new do7(this, i, (byte) 23), 200L);
            }
        }
    }

    public final void o0() {
        za zaVar;
        int H1;
        byte b = this.w;
        if (b != 0 && (zaVar = this.a) != null && (H1 = zaVar.H1(b)) >= 0) {
            this.w = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof ug6;
            za zaVar2 = this.a;
            if (z) {
                ((ug6) zaVar2.getLayoutManager()).g1(H1, cm.M(120.0f));
            } else {
                zaVar2.B0(H1);
            }
            cm.g3(new jy1(this, b, (byte) 5), 200L);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.i0(this.x);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        if (cm.B(j6c.u0(j6c.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void q0() {
        j6b[] j6bVarArr;
        j6b j6bVar = this.h;
        if (j6bVar != null) {
            j6bVar.f();
        }
        for (j6b j6bVar2 : this.n) {
            if (j6bVar2 != null) {
                j6bVar2.f();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public k6b() {
        this.n = new j6b[0];
        this.r = new String[0];
        this.x = new g6b(this, (byte) 0);
    }
}
