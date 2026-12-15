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
public abstract class nec extends FrameLayout implements xxb {
    public final int a;
    public final long b;
    public final e c;
    public final ayb d;
    public final mj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public nec(gw1 gw1Var, ayb aybVar, Activity activity) {
        super(activity);
        final int currentAccount = gw1Var.getCurrentAccount();
        final long a = gw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = gw1Var;
        this.d = aybVar;
        mj mjVar = new mj(activity, true, true, false, (byte) 4);
        this.e = mjVar;
        mjVar.b(0.3f, 450L, f73.h);
        mjVar.setTextSize(bm.M(14.0f));
        mjVar.setTypeface(bm.o());
        mjVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        mjVar.setGravity(1);
        mjVar.setIgnoreRTL(!ii6.a0);
        mjVar.n = false;
        final it1 it1Var = (it1) this;
        mjVar.setOnClickListener(new nra(it1Var, (byte) 27));
        addView(mjVar, j3f.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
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
                TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-a));
                boolean p = glc.h(i2).p();
                it1 it1Var2 = it1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    gw1 gw1Var2 = it1Var2.E;
                    i = ((e) gw1Var2).currentAccount;
                    SharedPreferences.Editor edit = mj7.s1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + gw1Var2.a(), 140).commit();
                    gw1Var2.Ad(true);
                    return;
                }
                int i3 = it1Var2.a;
                jfc jfcVar = mj7.s1(i3).l4;
                Context context = it1Var2.getContext();
                ayb aybVar2 = it1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232593, 1, aybVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                gzb.h(eyb.A8, aybVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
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
                c8Var.k(ii6.M0(2131743511, null), 2131232418, null);
                long j = it1Var2.b;
                c8Var.setSubtext(zdc.A0(zdc.F0(jfcVar.m(j), null, null, false)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, it1Var2.d, it1Var2.getContext(), true, false);
                c8Var2.k(ii6.M0(2131753742, null), 2131231246, null);
                c8Var2.setOnClickListener(new np1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, j3f.o(-1, 420));
                String str = (String) jfcVar.e.get(Long.valueOf(j));
                zdc.F0(str, null, null, false);
                boolean[] zArr = it1Var2.r;
                String F0 = zdc.F0(str, zArr, null, false);
                String m = jfcVar.m(j);
                ArrayList o = jfc.o(m);
                ArrayList n = jfc.n();
                linearLayout2.addView(new l8(it1Var2.getContext(), aybVar2), j3f.o(-1, 8));
                c8Var.setOnClickListener(new ue(new ca5(it1Var2, new boolean[1], m, linearLayout2, o, str, jfcVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (glc.h(i3).p() && F0 != null) {
                    c8 c8Var3 = new c8(0, it1Var2.d, it1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = ii6.a0(null, null, 2131751316, F0);
                    } else {
                        a0 = ii6.a0(null, null, 2131751315, F0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(vm5.b(a0, c8Var3.getTextView().getPaint()), 2131232078, null);
                    c8Var3.setOnClickListener(new hi(it1Var2, str, jfcVar, F0, o8Var, (byte) 16));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, it1Var2.d, it1Var2.getContext(), false, false);
                c8Var4.k(ii6.M0(2131749046, null), 2131232097, null);
                c8Var4.setOnClickListener(new ux4(it1Var2, jfcVar, o8Var, (byte) 26));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(it1Var2.getContext(), aybVar2), j3f.o(-1, 8));
                gd6 gd6Var = new gd6(it1Var2.getContext(), null);
                gd6Var.setPadding(bm.M(13.0f), bm.M(8.33f), bm.M(13.0f), bm.M(8.33f));
                gd6Var.setDisablePaddingsOffsetY(true);
                int i4 = eyb.d5;
                gzb.X(gd6Var, i4, aybVar2);
                gzb.G(gd6Var, eyb.Rc, aybVar2);
                gd6Var.setEmojiColor(eyb.u0(i4, aybVar2));
                CharSequence concat = TextUtils.concat(bm.V2(ii6.M0(2131751985, null)), " ", bm.Q2(ii6.M0(2131751984, null), -1, 2, new apb(it1Var2, o8Var, (byte) 21), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new bn(5197252827247841976L, gd6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                gd6Var.setText(vm5.b(bm.J2(bm.J2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), gd6Var.getPaint()));
                int i5 = eyb.c6;
                xv9 V = eyb.V(eyb.u0(i5, aybVar2), 0, 12);
                czb M = gzb.M(i5);
                gd6Var.setBackground(V);
                gzb.j(gd6Var, V, null, M, aybVar2);
                gd6Var.setOnClickListener(new jsb(it1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(gd6Var);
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
        addView(imageView, j3f.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, ayb aybVar) {
        vy0 g = qs9.g(1, aybVar, context, false);
        g.u0 = false;
        g.t0 = false;
        vy0[] vy0VarArr = new vy0[1];
        LinearLayout i = qs9.i(context, 1);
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
        frameLayout.addView(linearLayout, j3f.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, j3f.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, j3f.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder V2 = bm.V2(ii6.M0(2131751983, null));
        fic[] ficVarArr = (fic[]) V2.getSpans(0, V2.length(), fic.class);
        for (int i2 = 0; i2 < ficVarArr.length; i2++) {
            V2.setSpan(new ForegroundColorSpan(-1), V2.getSpanStart(ficVarArr[i2]), V2.getSpanEnd(ficVarArr[i2]), V2.getSpanFlags(ficVarArr[i2]));
        }
        textView.setText(V2);
        linearLayout.addView(textView, j3f.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, j3f.c(-2.0f, -1));
        i.addView(new b6(context, 2131231868, ii6.M0(2131751993, null), bm.Q2(ii6.M0(2131751995, null), -1, 0, new q7b(vy0VarArr, context, (byte) 1), null), aybVar), j3f.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232388, ii6.M0(2131751991, null), ii6.M0(2131751992, null), aybVar), j3f.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231835, ii6.M0(2131751988, null), bm.Q2(ii6.M0(2131751990, null), -1, 0, new q7b(vy0VarArr, context, (byte) 2), null), aybVar), j3f.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        gzb.h(eyb.X6, aybVar, view);
        i.addView(view, j3f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
        gd6 gd6Var = new gd6(context, null);
        gd6Var.setTextSize(1, 12.0f);
        gzb.X(gd6Var, eyb.s6, aybVar);
        gzb.G(gd6Var, eyb.Rc, aybVar);
        gd6Var.setGravity(17);
        gd6Var.setText(bm.Q2(ii6.M0(2131751987, null), -1, 0, new q7b(vy0VarArr, context, (byte) 3), null));
        gd6Var.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        gd6Var.setDisablePaddingsOffsetY(true);
        i.addView(gd6Var, j3f.t(-1, -2, 7, 32, 0, 32, 0));
        o61 i3 = l4c.i(24, aybVar, context, true);
        i3.setText(t4b.g2(ii6.M0(2131743446, null)));
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 7));
        i.addView(i3, j3f.t(-1, 48, 7, 16, 0, 16, 16));
        g.N = i;
        vy0VarArr[0] = g;
        g.G();
        vy0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.Se));
        hashSet.add(Integer.valueOf(eyb.Oe));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        jfc jfcVar = mj7.s1(i2).l4;
        mj7 s1 = mj7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean B = jfcVar.B(j);
        mj mjVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String F0 = zdc.F0((String) jfcVar.e.get(Long.valueOf(j)), null, null, false);
            if (!TextUtils.isEmpty(F0)) {
                mjVar.setText(TextUtils.concat(spannableString, " ", ii6.a0(null, null, 2131744967, F0)));
            } else {
                mjVar.setText(TextUtils.concat(spannableString, " ", ii6.M0(2131744968, null)));
            }
        } else {
            String m = jfcVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String F02 = zdc.F0(m, zArr, null, false);
            if (zArr[0]) {
                a0 = ii6.a0(null, null, 2131743510, F02);
            } else {
                a0 = ii6.a0(null, null, 2131743509, F02);
            }
            mjVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!glc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = eyb.Se;
        ayb aybVar = this.d;
        int u0 = eyb.u0(i, aybVar);
        int i2 = eyb.c6;
        int u02 = eyb.u0(i2, aybVar);
        int i3 = eyb.Oe;
        int u03 = eyb.u0(i3, aybVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = eyb.u0(i, aybVar);
        mj mjVar = this.e;
        mjVar.setTextColor(u04);
        int u05 = eyb.u0(i, aybVar) & 436207615;
        int M = bm.M(3.0f);
        mjVar.setBackground(eyb.T(bm.M(15.0f), u05, M, M, M, M));
        xv9 K = eyb.K(eyb.u0(i2, aybVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(K);
        int u06 = eyb.u0(i3, aybVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(eyb.u0(i, aybVar), mode));
    }
}
