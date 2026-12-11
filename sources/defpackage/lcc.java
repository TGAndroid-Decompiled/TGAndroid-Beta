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
public abstract class lcc extends FrameLayout implements bwb {
    public final int a;
    public final long b;
    public final e c;
    public final ewb d;
    public final lj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public lcc(hw1 hw1Var, ewb ewbVar, Activity activity) {
        super(activity);
        final int currentAccount = hw1Var.getCurrentAccount();
        final long a = hw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = hw1Var;
        this.d = ewbVar;
        lj ljVar = new lj(activity, true, true, false, (byte) 4);
        this.e = ljVar;
        ljVar.b(0.3f, 450L, r63.h);
        ljVar.setTextSize(am.M(14.0f));
        ljVar.setTypeface(am.o());
        ljVar.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        ljVar.setGravity(1);
        ljVar.setIgnoreRTL(!jh6.a0);
        ljVar.n = false;
        final it1 it1Var = (it1) this;
        ljVar.setOnClickListener(new opa(it1Var, (byte) 29));
        addView(ljVar, b1f.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232418).mutate();
        this.f = mutate;
        mutate.setBounds(0, am.M(-6.0f), am.M(20.0f), am.M(14.0f));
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
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-a));
                boolean p = djc.h(i2).p();
                it1 it1Var2 = it1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    hw1 hw1Var2 = it1Var2.E;
                    i = ((e) hw1Var2).currentAccount;
                    SharedPreferences.Editor edit = li7.s1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + hw1Var2.a(), 140).commit();
                    hw1Var2.Cd(true);
                    return;
                }
                int i3 = it1Var2.a;
                hdc hdcVar = li7.s1(i3).l4;
                Context context = it1Var2.getContext();
                ewb ewbVar2 = it1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232593, 1, ewbVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                hxb.h(jwb.G8, ewbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(it1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(it1Var2.getContext());
                scrollView.b = new fn(350L, (View) scrollView, r63.h);
                LinearLayout linearLayout2 = new LinearLayout(it1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, it1Var2.d, it1Var2.getContext(), true, false);
                c8Var.k(jh6.M0(2131743527, null), 2131232418, null);
                long j = it1Var2.b;
                c8Var.setSubtext(xbc.A0(xbc.F0(hdcVar.m(j), null, null, false)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, it1Var2.d, it1Var2.getContext(), true, false);
                c8Var2.k(jh6.M0(2131753742, null), 2131231246, null);
                c8Var2.setOnClickListener(new op1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, b1f.o(-1, 420));
                String str = (String) hdcVar.e.get(Long.valueOf(j));
                xbc.F0(str, null, null, false);
                boolean[] zArr = it1Var2.r;
                String F0 = xbc.F0(str, zArr, null, false);
                String m = hdcVar.m(j);
                ArrayList o = hdc.o(m);
                ArrayList n = hdc.n();
                linearLayout2.addView(new l8(it1Var2.getContext(), ewbVar2), b1f.o(-1, 8));
                c8Var.setOnClickListener(new te(new i95(it1Var2, new boolean[1], m, linearLayout2, o, str, hdcVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (djc.h(i3).p() && F0 != null) {
                    c8 c8Var3 = new c8(0, it1Var2.d, it1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = jh6.a0(null, null, 2131751316, F0);
                    } else {
                        a0 = jh6.a0(null, null, 2131751315, F0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(xl5.b(a0, c8Var3.getTextView().getPaint()), 2131232078, null);
                    c8Var3.setOnClickListener(new gi(it1Var2, str, hdcVar, F0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, it1Var2.d, it1Var2.getContext(), false, false);
                c8Var4.k(jh6.M0(2131749055, null), 2131232097, null);
                c8Var4.setOnClickListener(new n15(it1Var2, hdcVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(it1Var2.getContext(), ewbVar2), b1f.o(-1, 8));
                hc6 hc6Var = new hc6(it1Var2.getContext(), null);
                hc6Var.setPadding(am.M(13.0f), am.M(8.33f), am.M(13.0f), am.M(8.33f));
                hc6Var.setDisablePaddingsOffsetY(true);
                int i4 = jwb.j5;
                hxb.X(hc6Var, i4, ewbVar2);
                hxb.G(hc6Var, jwb.Xc, ewbVar2);
                hc6Var.setEmojiColor(jwb.w0(i4, ewbVar2));
                CharSequence concat = TextUtils.concat(am.V2(jh6.M0(2131751985, null)), " ", am.Q2(jh6.M0(2131751984, null), -1, 2, new nqb(it1Var2, o8Var, (byte) 20), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new an(5197252827247841976L, hc6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                hc6Var.setText(xl5.b(am.J2(am.J2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), hc6Var.getPaint()));
                int i5 = jwb.i6;
                pg0 Y = jwb.Y(jwb.w0(i5, ewbVar2), 0, 12);
                dxb M = hxb.M(i5);
                hc6Var.setBackground(Y);
                hxb.j(hc6Var, Y, null, M, ewbVar2);
                hc6Var.setOnClickListener(new tib(it1Var2, o8Var, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(hc6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(2131755192);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = it1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - am.M(8.0f));
            }
        });
        addView(imageView, b1f.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, ewb ewbVar) {
        vy0 h = gp9.h(1, ewbVar, context, false);
        h.u0 = false;
        h.t0 = false;
        vy0[] vy0VarArr = new vy0[1];
        LinearLayout j = gp9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(am.M(150.0f));
        float M = am.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, b1f.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, b1f.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, b1f.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder V2 = am.V2(jh6.M0(2131751983, null));
        dgc[] dgcVarArr = (dgc[]) V2.getSpans(0, V2.length(), dgc.class);
        for (int i = 0; i < dgcVarArr.length; i++) {
            V2.setSpan(new ForegroundColorSpan(-1), V2.getSpanStart(dgcVarArr[i]), V2.getSpanEnd(dgcVarArr[i]), V2.getSpanFlags(dgcVarArr[i]));
        }
        textView.setText(V2);
        linearLayout.addView(textView, b1f.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, b1f.c(-2.0f, -1));
        j.addView(new b6(context, 2131231868, jh6.M0(2131751993, null), am.Q2(jh6.M0(2131751995, null), -1, 0, new a6b(vy0VarArr, context, (byte) 1), null), ewbVar), b1f.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, 2131232388, jh6.M0(2131751991, null), jh6.M0(2131751992, null), ewbVar), b1f.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, 2131231835, jh6.M0(2131751988, null), am.Q2(jh6.M0(2131751990, null), -1, 0, new a6b(vy0VarArr, context, (byte) 2), null), ewbVar), b1f.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        hxb.h(jwb.d7, ewbVar, view);
        j.addView(view, b1f.n(1.0f / am.p, -1, 7, 24, 0, 24, 0));
        hc6 hc6Var = new hc6(context, null);
        hc6Var.setTextSize(1, 12.0f);
        hxb.X(hc6Var, jwb.y6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hc6Var.setGravity(17);
        hc6Var.setText(am.Q2(jh6.M0(2131751987, null), -1, 0, new a6b(vy0VarArr, context, (byte) 3), null));
        hc6Var.setPadding(0, am.M(18.0f), 0, am.M(18.0f));
        hc6Var.setDisablePaddingsOffsetY(true);
        j.addView(hc6Var, b1f.t(-1, -2, 7, 32, 0, 32, 0));
        l61 i2 = gwb.i(24, ewbVar, context, true);
        i2.setText(d3b.h2(jh6.M0(2131743462, null)));
        i2.setOnClickListener(new g5(vy0VarArr, (byte) 7));
        j.addView(i2, b1f.t(-1, 48, 7, 16, 0, 16, 16));
        h.N = j;
        vy0VarArr[0] = h;
        h.F();
        vy0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Ye));
        hashSet.add(Integer.valueOf(jwb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        hdc hdcVar = li7.s1(i2).l4;
        li7 s1 = li7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean B = hdcVar.B(j);
        lj ljVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String F0 = xbc.F0((String) hdcVar.e.get(Long.valueOf(j)), null, null, false);
            if (!TextUtils.isEmpty(F0)) {
                ljVar.setText(TextUtils.concat(spannableString, " ", jh6.a0(null, null, 2131744983, F0)));
            } else {
                ljVar.setText(TextUtils.concat(spannableString, " ", jh6.M0(2131744984, null)));
            }
        } else {
            String m = hdcVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String F02 = xbc.F0(m, zArr, null, false);
            if (zArr[0]) {
                a0 = jh6.a0(null, null, 2131743526, F02);
            } else {
                a0 = jh6.a0(null, null, 2131743525, F02);
            }
            ljVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!djc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = jwb.Ye;
        ewb ewbVar = this.d;
        int w0 = jwb.w0(i, ewbVar);
        int i2 = jwb.i6;
        int w02 = jwb.w0(i2, ewbVar);
        int i3 = jwb.Ue;
        int w03 = jwb.w0(i3, ewbVar);
        if (this.y && w0 == this.s && w02 == this.w && w03 == this.x) {
            return;
        }
        this.y = true;
        this.s = w0;
        this.w = w02;
        this.x = w03;
        int w04 = jwb.w0(i, ewbVar);
        lj ljVar = this.e;
        ljVar.setTextColor(w04);
        int w05 = jwb.w0(i, ewbVar) & 436207615;
        int M = am.M(3.0f);
        ljVar.setBackground(jwb.W(am.M(15.0f), w05, M, M, M, M));
        pg0 N = jwb.N(jwb.w0(i2, ewbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int w06 = jwb.w0(i3, ewbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(w06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(jwb.w0(i, ewbVar), mode));
    }
}
