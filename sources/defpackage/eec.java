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
public abstract class eec extends FrameLayout implements oxb {
    public final int a;
    public final long b;
    public final e c;
    public final rxb d;
    public final mj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public eec(gw1 gw1Var, rxb rxbVar, Activity activity) {
        super(activity);
        final int currentAccount = gw1Var.getCurrentAccount();
        final long a = gw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = gw1Var;
        this.d = rxbVar;
        mj mjVar = new mj(activity, true, true, false, (byte) 4);
        this.e = mjVar;
        mjVar.b(0.3f, 450L, f73.h);
        mjVar.setTextSize(bm.M(14.0f));
        mjVar.setTypeface(bm.o());
        mjVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        mjVar.setGravity(1);
        mjVar.setIgnoreRTL(!fi6.a0);
        mjVar.n = false;
        final it1 it1Var = (it1) this;
        mjVar.setOnClickListener(new jra(it1Var, (byte) 27));
        addView(mjVar, x2f.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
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
                TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-a));
                boolean p = wkc.h(i2).p();
                it1 it1Var2 = it1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    gw1 gw1Var2 = it1Var2.E;
                    i = ((e) gw1Var2).currentAccount;
                    SharedPreferences.Editor edit = ij7.s1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + gw1Var2.a(), 140).commit();
                    gw1Var2.Ad(true);
                    return;
                }
                int i3 = it1Var2.a;
                afc afcVar = ij7.s1(i3).l4;
                Context context = it1Var2.getContext();
                rxb rxbVar2 = it1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232593, 1, rxbVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                xyb.h(vxb.A8, rxbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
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
                c8Var.k(fi6.M0(2131743511, null), 2131232418, null);
                long j = it1Var2.b;
                c8Var.setSubtext(qdc.A0(qdc.F0(afcVar.m(j), null, null, false)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, it1Var2.d, it1Var2.getContext(), true, false);
                c8Var2.k(fi6.M0(2131753742, null), 2131231246, null);
                c8Var2.setOnClickListener(new np1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, x2f.o(-1, 420));
                String str = (String) afcVar.e.get(Long.valueOf(j));
                qdc.F0(str, null, null, false);
                boolean[] zArr = it1Var2.r;
                String F0 = qdc.F0(str, zArr, null, false);
                String m = afcVar.m(j);
                ArrayList o = afc.o(m);
                ArrayList n = afc.n();
                linearLayout2.addView(new l8(it1Var2.getContext(), rxbVar2), x2f.o(-1, 8));
                c8Var.setOnClickListener(new ue(new z95(it1Var2, new boolean[1], m, linearLayout2, o, str, afcVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (wkc.h(i3).p() && F0 != null) {
                    c8 c8Var3 = new c8(0, it1Var2.d, it1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = fi6.a0(null, null, 2131751316, F0);
                    } else {
                        a0 = fi6.a0(null, null, 2131751315, F0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(sm5.b(a0, c8Var3.getTextView().getPaint()), 2131232078, null);
                    c8Var3.setOnClickListener(new hi(it1Var2, str, afcVar, F0, o8Var, (byte) 16));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, it1Var2.d, it1Var2.getContext(), false, false);
                c8Var4.k(fi6.M0(2131749046, null), 2131232097, null);
                c8Var4.setOnClickListener(new rx4(it1Var2, afcVar, o8Var, (byte) 26));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(it1Var2.getContext(), rxbVar2), x2f.o(-1, 8));
                dd6 dd6Var = new dd6(it1Var2.getContext(), null);
                dd6Var.setPadding(bm.M(13.0f), bm.M(8.33f), bm.M(13.0f), bm.M(8.33f));
                dd6Var.setDisablePaddingsOffsetY(true);
                int i4 = vxb.d5;
                xyb.X(dd6Var, i4, rxbVar2);
                xyb.G(dd6Var, vxb.Rc, rxbVar2);
                dd6Var.setEmojiColor(vxb.u0(i4, rxbVar2));
                CharSequence concat = TextUtils.concat(bm.V2(fi6.M0(2131751985, null)), " ", bm.Q2(fi6.M0(2131751984, null), -1, 2, new zrb(it1Var2, o8Var, (byte) 20), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new bn(5197252827247841976L, dd6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                dd6Var.setText(sm5.b(bm.J2(bm.J2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), dd6Var.getPaint()));
                int i5 = vxb.c6;
                tv9 V = vxb.V(vxb.u0(i5, rxbVar2), 0, 12);
                tyb M = xyb.M(i5);
                dd6Var.setBackground(V);
                xyb.j(dd6Var, V, null, M, rxbVar2);
                dd6Var.setOnClickListener(new yrb(it1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(dd6Var);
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
        addView(imageView, x2f.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, rxb rxbVar) {
        vy0 g = ms9.g(1, rxbVar, context, false);
        g.u0 = false;
        g.t0 = false;
        vy0[] vy0VarArr = new vy0[1];
        LinearLayout i = ms9.i(context, 1);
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
        frameLayout.addView(linearLayout, x2f.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, x2f.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, x2f.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder V2 = bm.V2(fi6.M0(2131751983, null));
        whc[] whcVarArr = (whc[]) V2.getSpans(0, V2.length(), whc.class);
        for (int i2 = 0; i2 < whcVarArr.length; i2++) {
            V2.setSpan(new ForegroundColorSpan(-1), V2.getSpanStart(whcVarArr[i2]), V2.getSpanEnd(whcVarArr[i2]), V2.getSpanFlags(whcVarArr[i2]));
        }
        textView.setText(V2);
        linearLayout.addView(textView, x2f.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, x2f.c(-2.0f, -1));
        i.addView(new b6(context, 2131231868, fi6.M0(2131751993, null), bm.Q2(fi6.M0(2131751995, null), -1, 0, new m7b(vy0VarArr, context, (byte) 1), null), rxbVar), x2f.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232388, fi6.M0(2131751991, null), fi6.M0(2131751992, null), rxbVar), x2f.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231835, fi6.M0(2131751988, null), bm.Q2(fi6.M0(2131751990, null), -1, 0, new m7b(vy0VarArr, context, (byte) 2), null), rxbVar), x2f.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        xyb.h(vxb.X6, rxbVar, view);
        i.addView(view, x2f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
        dd6 dd6Var = new dd6(context, null);
        dd6Var.setTextSize(1, 12.0f);
        xyb.X(dd6Var, vxb.s6, rxbVar);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        dd6Var.setGravity(17);
        dd6Var.setText(bm.Q2(fi6.M0(2131751987, null), -1, 0, new m7b(vy0VarArr, context, (byte) 3), null));
        dd6Var.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        dd6Var.setDisablePaddingsOffsetY(true);
        i.addView(dd6Var, x2f.t(-1, -2, 7, 32, 0, 32, 0));
        o61 i3 = c4c.i(24, rxbVar, context, true);
        i3.setText(p4b.g2(fi6.M0(2131743446, null)));
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 7));
        i.addView(i3, x2f.t(-1, 48, 7, 16, 0, 16, 16));
        g.N = i;
        vy0VarArr[0] = g;
        g.G();
        vy0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.Se));
        hashSet.add(Integer.valueOf(vxb.Oe));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        afc afcVar = ij7.s1(i2).l4;
        ij7 s1 = ij7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean B = afcVar.B(j);
        mj mjVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String F0 = qdc.F0((String) afcVar.e.get(Long.valueOf(j)), null, null, false);
            if (!TextUtils.isEmpty(F0)) {
                mjVar.setText(TextUtils.concat(spannableString, " ", fi6.a0(null, null, 2131744967, F0)));
            } else {
                mjVar.setText(TextUtils.concat(spannableString, " ", fi6.M0(2131744968, null)));
            }
        } else {
            String m = afcVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String F02 = qdc.F0(m, zArr, null, false);
            if (zArr[0]) {
                a0 = fi6.a0(null, null, 2131743510, F02);
            } else {
                a0 = fi6.a0(null, null, 2131743509, F02);
            }
            mjVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!wkc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = vxb.Se;
        rxb rxbVar = this.d;
        int u0 = vxb.u0(i, rxbVar);
        int i2 = vxb.c6;
        int u02 = vxb.u0(i2, rxbVar);
        int i3 = vxb.Oe;
        int u03 = vxb.u0(i3, rxbVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = vxb.u0(i, rxbVar);
        mj mjVar = this.e;
        mjVar.setTextColor(u04);
        int u05 = vxb.u0(i, rxbVar) & 436207615;
        int M = bm.M(3.0f);
        mjVar.setBackground(vxb.T(bm.M(15.0f), u05, M, M, M, M));
        tv9 K = vxb.K(vxb.u0(i2, rxbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(K);
        int u06 = vxb.u0(i3, rxbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(vxb.u0(i, rxbVar), mode));
    }
}
