package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public abstract class pec extends FrameLayout implements zxb {
    public final int a;
    public final long b;
    public final e c;
    public final cyb d;
    public final mj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public pec(gw1 gw1Var, cyb cybVar, Activity activity) {
        super(activity);
        final int currentAccount = gw1Var.getCurrentAccount();
        final long a = gw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = gw1Var;
        this.d = cybVar;
        mj mjVar = new mj(activity, true, true, false, (byte) 4);
        this.e = mjVar;
        mjVar.b(0.3f, 450L, f73.h);
        mjVar.setTextSize(bm.M(14.0f));
        mjVar.setTypeface(bm.o());
        mjVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        mjVar.setGravity(1);
        mjVar.setIgnoreRTL(!ki6.a0);
        mjVar.n = false;
        final it1 it1Var = (it1) this;
        mjVar.setOnClickListener(new pra(it1Var, (byte) 27));
        addView(mjVar, l3f.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232418).mutate();
        this.f = mutate;
        mutate.setBounds(0, bm.M(-6.0f), bm.M(20.0f), bm.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232247);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                String a0;
                int i;
                int i2 = currentAccount;
                TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-a));
                boolean p = ilc.h(i2).p();
                it1 it1Var2 = it1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    gw1 gw1Var2 = it1Var2.E;
                    i = ((e) gw1Var2).currentAccount;
                    SharedPreferences.Editor edit = oj7.s1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + gw1Var2.a(), 140).commit();
                    gw1Var2.Ad(true);
                    return;
                }
                int i3 = it1Var2.a;
                lfc lfcVar = oj7.s1(i3).l4;
                Context context = it1Var2.getContext();
                cyb cybVar2 = it1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232593, 1, cybVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                izb.h(gyb.A8, cybVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(it1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(it1Var2.getContext());
                scrollView.b = new gn(350L, (View) scrollView, f73.h);
                LinearLayout linearLayout2 = new LinearLayout(it1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, it1Var2.d, it1Var2.getContext(), true, false);
                c8Var.k(ki6.M0(2131743511, null), 2131232418, null);
                long j = it1Var2.b;
                c8Var.setSubtext(bec.A0(bec.F0(lfcVar.m(j), null, null, false)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, it1Var2.d, it1Var2.getContext(), true, false);
                c8Var2.k(ki6.M0(2131753742, null), 2131231246, null);
                c8Var2.setOnClickListener(new np1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, l3f.o(-1, 420));
                String str = (String) lfcVar.e.get(Long.valueOf(j));
                bec.F0(str, null, null, false);
                boolean[] zArr = it1Var2.r;
                String F0 = bec.F0(str, zArr, null, false);
                String m = lfcVar.m(j);
                ArrayList o = lfc.o(m);
                ArrayList n = lfc.n();
                linearLayout2.addView(new l8(it1Var2.getContext(), cybVar2), l3f.o(-1, 8));
                c8Var.setOnClickListener(new ue(new ea5(it1Var2, new boolean[1], m, linearLayout2, o, str, lfcVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (ilc.h(i3).p() && F0 != null) {
                    c8 c8Var3 = new c8(0, it1Var2.d, it1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = ki6.a0(null, null, 2131751316, F0);
                    } else {
                        a0 = ki6.a0(null, null, 2131751315, F0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(xm5.b(a0, c8Var3.getTextView().getPaint()), 2131232078, null);
                    c8Var3.setOnClickListener(new hi(it1Var2, str, lfcVar, F0, o8Var, (byte) 16));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, it1Var2.d, it1Var2.getContext(), false, false);
                c8Var4.k(ki6.M0(2131749046, null), 2131232097, null);
                c8Var4.setOnClickListener(new wx4(it1Var2, lfcVar, o8Var, (byte) 26));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(it1Var2.getContext(), cybVar2), l3f.o(-1, 8));
                id6 id6Var = new id6(it1Var2.getContext(), null);
                id6Var.setPadding(bm.M(13.0f), bm.M(8.33f), bm.M(13.0f), bm.M(8.33f));
                id6Var.setDisablePaddingsOffsetY(true);
                int i4 = gyb.d5;
                izb.X(id6Var, i4, cybVar2);
                izb.G(id6Var, gyb.Rc, cybVar2);
                id6Var.setEmojiColor(gyb.u0(i4, cybVar2));
                CharSequence concat = TextUtils.concat(bm.V2(ki6.M0(2131751985, null)), " ", bm.Q2(ki6.M0(2131751984, null), -1, 2, new cpb(it1Var2, o8Var, (byte) 21), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new bn(5197252827247841976L, id6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                id6Var.setText(xm5.b(bm.J2(bm.J2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), id6Var.getPaint()));
                int i5 = gyb.c6;
                zv9 V = gyb.V(gyb.u0(i5, cybVar2), 0, 12);
                ezb M = izb.M(i5);
                id6Var.setBackground(V);
                izb.j(id6Var, V, null, M, cybVar2);
                id6Var.setOnClickListener(new msb(it1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(id6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(2131755192);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = it1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - bm.M(8.0f));
            }
        });
        addView(imageView, l3f.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, cyb cybVar) {
        vy0 g = ss9.g(1, cybVar, context, false);
        g.u0 = false;
        g.t0 = false;
        vy0[] vy0VarArr = new vy0[1];
        LinearLayout i = ss9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(bm.M(150.0f));
        float M = bm.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, l3f.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, l3f.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, l3f.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder V2 = bm.V2(ki6.M0(2131751983, null));
        hic[] hicVarArr = (hic[]) V2.getSpans(0, V2.length(), hic.class);
        for (int i2 = 0; i2 < hicVarArr.length; i2++) {
            V2.setSpan(new ForegroundColorSpan(-1), V2.getSpanStart(hicVarArr[i2]), V2.getSpanEnd(hicVarArr[i2]), V2.getSpanFlags(hicVarArr[i2]));
        }
        textView.setText(V2);
        linearLayout.addView(textView, l3f.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, l3f.c(-2.0f, -1));
        i.addView(new b6(context, 2131231868, ki6.M0(2131751993, null), bm.Q2(ki6.M0(2131751995, null), -1, 0, new s7b(vy0VarArr, context, (byte) 1), null), cybVar), l3f.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232388, ki6.M0(2131751991, null), ki6.M0(2131751992, null), cybVar), l3f.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231835, ki6.M0(2131751988, null), bm.Q2(ki6.M0(2131751990, null), -1, 0, new s7b(vy0VarArr, context, (byte) 2), null), cybVar), l3f.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        izb.h(gyb.X6, cybVar, view);
        i.addView(view, l3f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
        id6 id6Var = new id6(context, null);
        id6Var.setTextSize(1, 12.0f);
        izb.X(id6Var, gyb.s6, cybVar);
        izb.G(id6Var, gyb.Rc, cybVar);
        id6Var.setGravity(17);
        id6Var.setText(bm.Q2(ki6.M0(2131751987, null), -1, 0, new s7b(vy0VarArr, context, (byte) 3), null));
        id6Var.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        id6Var.setDisablePaddingsOffsetY(true);
        i.addView(id6Var, l3f.t(-1, -2, 7, 32, 0, 32, 0));
        o61 i3 = n4c.i(24, cybVar, context, true);
        i3.setText(v4b.g2(ki6.M0(2131743446, null)));
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 7));
        i.addView(i3, l3f.t(-1, 48, 7, 16, 0, 16, 16));
        g.N = i;
        vy0VarArr[0] = g;
        g.G();
        vy0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.Se));
        hashSet.add(Integer.valueOf(gyb.Oe));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        lfc lfcVar = oj7.s1(i2).l4;
        oj7 s1 = oj7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean B = lfcVar.B(j);
        mj mjVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String F0 = bec.F0((String) lfcVar.e.get(Long.valueOf(j)), null, null, false);
            if (!TextUtils.isEmpty(F0)) {
                mjVar.setText(TextUtils.concat(spannableString, " ", ki6.a0(null, null, 2131744967, F0)));
            } else {
                mjVar.setText(TextUtils.concat(spannableString, " ", ki6.M0(2131744968, null)));
            }
        } else {
            String m = lfcVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String F02 = bec.F0(m, zArr, null, false);
            if (zArr[0]) {
                a0 = ki6.a0(null, null, 2131743510, F02);
            } else {
                a0 = ki6.a0(null, null, 2131743509, F02);
            }
            mjVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!ilc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
            i = 2131232106;
        } else {
            i = 2131232247;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = gyb.Se;
        cyb cybVar = this.d;
        int u0 = gyb.u0(i, cybVar);
        int i2 = gyb.c6;
        int u02 = gyb.u0(i2, cybVar);
        int i3 = gyb.Oe;
        int u03 = gyb.u0(i3, cybVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = gyb.u0(i, cybVar);
        mj mjVar = this.e;
        mjVar.setTextColor(u04);
        int u05 = gyb.u0(i, cybVar) & 436207615;
        int M = bm.M(3.0f);
        mjVar.setBackground(gyb.T(bm.M(15.0f), u05, M, M, M, M));
        zv9 K = gyb.K(gyb.u0(i2, cybVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(K);
        int u06 = gyb.u0(i3, cybVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(gyb.u0(i, cybVar), mode));
    }
}
