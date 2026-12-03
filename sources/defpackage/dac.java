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
public abstract class dac extends FrameLayout implements otb {
    public final int a;
    public final long b;
    public final e c;
    public final rtb d;
    public final zi e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public dac(bw1 bw1Var, rtb rtbVar, Activity activity) {
        super(activity);
        final int currentAccount = bw1Var.getCurrentAccount();
        final long a = bw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = bw1Var;
        this.d = rtbVar;
        zi ziVar = new zi(activity, true, true, false, (byte) 4);
        this.e = ziVar;
        ziVar.b(0.3f, 450L, j63.h);
        ziVar.setTextSize(ol.M(14.0f));
        ziVar.setTypeface(ol.o());
        ziVar.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        ziVar.setGravity(1);
        ziVar.setIgnoreRTL(!of6.a0);
        ziVar.n = false;
        final at1 at1Var = (at1) this;
        ziVar.setOnClickListener(new fya(at1Var, (byte) 23));
        addView(ziVar, sye.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232416).mutate();
        this.f = mutate;
        mutate.setBounds(0, ol.M(-6.0f), ol.M(20.0f), ol.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                String a0;
                int i;
                int i2 = currentAccount;
                TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-a));
                boolean p = xgc.h(i2).p();
                at1 at1Var2 = at1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    bw1 bw1Var2 = at1Var2.E;
                    i = ((e) bw1Var2).currentAccount;
                    SharedPreferences.Editor edit = yg7.s1(i).X3.edit();
                    edit.putInt("dialog_show_translate_count" + bw1Var2.a(), 140).commit();
                    bw1Var2.zd(true);
                    return;
                }
                int i3 = at1Var2.a;
                yac yacVar = yg7.s1(i3).j4;
                Context context = at1Var2.getContext();
                rtb rtbVar2 = at1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232587, 1, rtbVar2, context);
                m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                uub.h(wtb.G8, rtbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(at1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(at1Var2.getContext());
                scrollView.b = new tm(350L, (View) scrollView, j63.h);
                LinearLayout linearLayout2 = new LinearLayout(at1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                a8 a8Var = new a8(0, at1Var2.d, at1Var2.getContext(), true, false);
                a8Var.j(of6.M0(2131743594, null), 2131232416, null);
                long j = at1Var2.b;
                a8Var.setSubtext(o9c.z0(o9c.E0(yacVar.l(j), null, null)));
                a8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(0, at1Var2.d, at1Var2.getContext(), true, false);
                a8Var2.j(of6.M0(2131753741, null), 2131231246, null);
                a8Var2.setOnClickListener(new ep1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(a8Var2);
                linearLayout.addView((View) scrollView, sye.o(-1, 420));
                String str = (String) yacVar.e.get(Long.valueOf(j));
                o9c.E0(str, null, null);
                boolean[] zArr = at1Var2.r;
                String E0 = o9c.E0(str, zArr, null);
                String l = yacVar.l(j);
                ArrayList n = yac.n(l);
                ArrayList m = yac.m();
                linearLayout2.addView(new j8(at1Var2.getContext(), rtbVar2), sye.o(-1, 8));
                a8Var.setOnClickListener(new he(new o75(at1Var2, new boolean[1], l, linearLayout2, n, str, yacVar, m8Var, m), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (xgc.h(i3).p() && E0 != null) {
                    a8 a8Var3 = new a8(0, at1Var2.d, at1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = of6.a0(null, null, 2131751314, E0);
                    } else {
                        a0 = of6.a0(null, null, 2131751313, E0);
                    }
                    a8Var3.setMultiline(false);
                    a8Var3.j(ek5.b(a0, a8Var3.getTextView().getPaint()), 2131232076, null);
                    a8Var3.setOnClickListener(new uh(at1Var2, str, yacVar, E0, m8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                }
                a8 a8Var4 = new a8(0, at1Var2.d, at1Var2.getContext(), false, false);
                a8Var4.j(of6.M0(2131749071, null), 2131232095, null);
                a8Var4.setOnClickListener(new tz4(at1Var2, yacVar, m8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(at1Var2.getContext(), rtbVar2), sye.o(-1, 8));
                ma6 ma6Var = new ma6(at1Var2.getContext(), null);
                ma6Var.setPadding(ol.M(13.0f), ol.M(8.33f), ol.M(13.0f), ol.M(8.33f));
                ma6Var.setDisablePaddingsOffsetY(true);
                int i4 = wtb.j5;
                uub.X(ma6Var, i4, rtbVar2);
                uub.G(ma6Var, wtb.Xc, rtbVar2);
                ma6Var.setEmojiColor(wtb.v0(i4, rtbVar2));
                CharSequence concat = TextUtils.concat(ol.T2(of6.M0(2131751983, null)), " ", ol.O2(of6.M0(2131751982, null), -1, 2, new heb(at1Var2, m8Var, (byte) 29), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new om(5197252827247841976L, ma6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                ma6Var.setText(ek5.b(ol.H2(ol.H2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), ma6Var.getPaint()));
                int i5 = wtb.i6;
                eg0 Y = wtb.Y(wtb.v0(i5, rtbVar2), 0, 12);
                qub M = uub.M(i5);
                ma6Var.setBackground(Y);
                uub.j(ma6Var, Y, null, M, rtbVar2);
                ma6Var.setOnClickListener(new znb(at1Var2, m8Var, (byte) 7));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ma6Var);
                m8Var.e = true;
                m8Var.c = (short) 220;
                m8Var.setOutsideTouchable(true);
                m8Var.setClippingEnabled(true);
                m8Var.setAnimationStyle(2131755192);
                m8Var.setFocusable(true);
                m8Var.setInputMethodMode(2);
                m8Var.setSoftInputMode(0);
                ImageView imageView2 = at1Var2.n;
                m8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - ol.M(8.0f));
            }
        });
        addView(imageView, sye.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, rtb rtbVar) {
        ky0 h = cn9.h(1, rtbVar, context, false);
        h.u0 = false;
        h.t0 = false;
        ky0[] ky0VarArr = new ky0[1];
        LinearLayout j = cn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(ol.M(150.0f));
        float M = ol.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, sye.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, sye.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, sye.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder T2 = ol.T2(of6.M0(2131751981, null));
        ydc[] ydcVarArr = (ydc[]) T2.getSpans(0, T2.length(), ydc.class);
        for (int i = 0; i < ydcVarArr.length; i++) {
            T2.setSpan(new ForegroundColorSpan(-1), T2.getSpanStart(ydcVarArr[i]), T2.getSpanEnd(ydcVarArr[i]), T2.getSpanFlags(ydcVarArr[i]));
        }
        textView.setText(T2);
        linearLayout.addView(textView, sye.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, sye.c(-2.0f, -1));
        j.addView(new b6(context, 2131231867, of6.M0(2131751991, null), ol.O2(of6.M0(2131751993, null), -1, 0, new n3b(ky0VarArr, context, (byte) 1), null), rtbVar), sye.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, 2131232386, of6.M0(2131751989, null), of6.M0(2131751990, null), rtbVar), sye.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, 2131231834, of6.M0(2131751986, null), ol.O2(of6.M0(2131751988, null), -1, 0, new n3b(ky0VarArr, context, (byte) 2), null), rtbVar), sye.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        uub.h(wtb.d7, rtbVar, view);
        j.addView(view, sye.n(1.0f / ol.p, -1, 7, 24, 0, 24, 0));
        ma6 ma6Var = new ma6(context, null);
        ma6Var.setTextSize(1, 12.0f);
        uub.X(ma6Var, wtb.y6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        ma6Var.setGravity(17);
        ma6Var.setText(ol.O2(of6.M0(2131751985, null), -1, 0, new n3b(ky0VarArr, context, (byte) 3), null));
        ma6Var.setPadding(0, ol.M(18.0f), 0, ol.M(18.0f));
        ma6Var.setDisablePaddingsOffsetY(true);
        j.addView(ma6Var, sye.t(-1, -2, 7, 32, 0, 32, 0));
        a61 i2 = ttb.i(24, rtbVar, context, true);
        i2.setText(p0b.f2(of6.M0(2131743529, null)));
        i2.setOnClickListener(new g5(ky0VarArr, (byte) 7));
        j.addView(i2, sye.t(-1, 48, 7, 16, 0, 16, 16));
        h.N = j;
        ky0VarArr[0] = h;
        h.F();
        ky0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Ye));
        hashSet.add(Integer.valueOf(wtb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        yac yacVar = yg7.s1(i2).j4;
        yg7 s1 = yg7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean A = yacVar.A(j);
        zi ziVar = this.e;
        SpannableString spannableString = this.h;
        if (A) {
            String E0 = o9c.E0((String) yacVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(E0)) {
                ziVar.setText(TextUtils.concat(spannableString, " ", of6.a0(null, null, 2131745048, E0)));
            } else {
                ziVar.setText(TextUtils.concat(spannableString, " ", of6.M0(2131745049, null)));
            }
        } else {
            String l = yacVar.l(j);
            if (l == null) {
                l = "en";
            }
            boolean[] zArr = this.r;
            String E02 = o9c.E0(l, zArr, null);
            if (zArr[0]) {
                a0 = of6.a0(null, null, 2131743593, E02);
            } else {
                a0 = of6.a0(null, null, 2131743592, E02);
            }
            ziVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!xgc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
            i = 2131232104;
        } else {
            i = 2131232245;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = wtb.Ye;
        rtb rtbVar = this.d;
        int v0 = wtb.v0(i, rtbVar);
        int i2 = wtb.i6;
        int v02 = wtb.v0(i2, rtbVar);
        int i3 = wtb.Ue;
        int v03 = wtb.v0(i3, rtbVar);
        if (this.y && v0 == this.s && v02 == this.w && v03 == this.x) {
            return;
        }
        this.y = true;
        this.s = v0;
        this.w = v02;
        this.x = v03;
        int v04 = wtb.v0(i, rtbVar);
        zi ziVar = this.e;
        ziVar.setTextColor(v04);
        int v05 = wtb.v0(i, rtbVar) & 436207615;
        int M = ol.M(3.0f);
        ziVar.setBackground(wtb.W(ol.M(15.0f), v05, M, M, M, M));
        eg0 N = wtb.N(wtb.v0(i2, rtbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int v06 = wtb.v0(i3, rtbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(v06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(wtb.v0(i, rtbVar), mode));
    }
}
