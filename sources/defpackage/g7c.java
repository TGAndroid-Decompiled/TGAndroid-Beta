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
public abstract class g7c extends FrameLayout implements tqb {
    public final int a;
    public final long b;
    public final e c;
    public final wqb d;
    public final sj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public g7c(zv1 zv1Var, wqb wqbVar, Activity activity) {
        super(activity);
        final int currentAccount = zv1Var.getCurrentAccount();
        final long a = zv1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = zv1Var;
        this.d = wqbVar;
        sj sjVar = new sj(activity, true, true, false, (byte) 4);
        this.e = sjVar;
        sjVar.b(0.3f, 450L, r53.h);
        sjVar.setTextSize(hm.L(14.0f));
        sjVar.setTypeface(hm.o());
        sjVar.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        sjVar.setGravity(1);
        sjVar.setIgnoreRTL(!nd6.a0);
        sjVar.n = false;
        final at1 at1Var = (at1) this;
        sjVar.setOnClickListener(new ama(at1Var, (byte) 26));
        addView(sjVar, dve.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232414).mutate();
        this.f = mutate;
        mutate.setBounds(0, hm.L(-6.0f), hm.L(20.0f), hm.L(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232243);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                String a0;
                int i;
                int i2 = currentAccount;
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-a));
                boolean p = aec.h(i2).p();
                at1 at1Var2 = at1.this;
                if (!p && (N0 == null || !N0.autotranslation)) {
                    zv1 zv1Var2 = at1Var2.E;
                    i = ((e) zv1Var2).currentAccount;
                    SharedPreferences.Editor edit = ye7.t1(i).X3.edit();
                    edit.putInt("dialog_show_translate_count" + zv1Var2.a(), 140).commit();
                    zv1Var2.Ad(true);
                    return;
                }
                int i3 = at1Var2.a;
                b8c b8cVar = ye7.t1(i3).j4;
                Context context = at1Var2.getContext();
                wqb wqbVar2 = at1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 1, wqbVar2, context);
                m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                asb.h(brb.G8, wqbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(at1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(at1Var2.getContext());
                scrollView.b = new mn(350L, (View) scrollView, r53.h);
                LinearLayout linearLayout2 = new LinearLayout(at1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                a8 a8Var = new a8(0, at1Var2.d, at1Var2.getContext(), true, false);
                a8Var.j(nd6.M0(2131743576, null), 2131232414, null);
                long j = at1Var2.b;
                a8Var.setSubtext(s6c.F0(s6c.K0(b8cVar.l(j), null, null)));
                a8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(0, at1Var2.d, at1Var2.getContext(), true, false);
                a8Var2.j(nd6.M0(2131753717, null), 2131231244, null);
                a8Var2.setOnClickListener(new dp1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(a8Var2);
                linearLayout.addView((View) scrollView, dve.o(-1, 420));
                String str = (String) b8cVar.e.get(Long.valueOf(j));
                s6c.K0(str, null, null);
                boolean[] zArr = at1Var2.r;
                String K0 = s6c.K0(str, zArr, null);
                String l = b8cVar.l(j);
                ArrayList n = b8c.n(l);
                ArrayList m = b8c.m();
                linearLayout2.addView(new j8(at1Var2.getContext(), wqbVar2), dve.o(-1, 8));
                a8Var.setOnClickListener(new af(new p55(at1Var2, new boolean[1], l, linearLayout2, n, str, b8cVar, m8Var, m), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 18));
                if (aec.h(i3).p() && K0 != null) {
                    a8 a8Var3 = new a8(0, at1Var2.d, at1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = nd6.a0(null, null, 2131751290, K0);
                    } else {
                        a0 = nd6.a0(null, null, 2131751289, K0);
                    }
                    a8Var3.setMultiline(false);
                    a8Var3.j(ei5.b(a0, a8Var3.getTextView().getPaint()), 2131232074, null);
                    a8Var3.setOnClickListener(new ni(at1Var2, str, b8cVar, K0, m8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                }
                a8 a8Var4 = new a8(0, at1Var2.d, at1Var2.getContext(), false, false);
                a8Var4.j(nd6.M0(2131749047, null), 2131232093, null);
                a8Var4.setOnClickListener(new ey4(at1Var2, b8cVar, m8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(at1Var2.getContext(), wqbVar2), dve.o(-1, 8));
                n86 n86Var = new n86(at1Var2.getContext(), null);
                n86Var.setPadding(hm.L(13.0f), hm.L(8.33f), hm.L(13.0f), hm.L(8.33f));
                n86Var.setDisablePaddingsOffsetY(true);
                int i4 = brb.j5;
                asb.X(n86Var, i4, wqbVar2);
                asb.G(n86Var, brb.Xc, wqbVar2);
                n86Var.setEmojiColor(brb.v0(i4, wqbVar2));
                CharSequence concat = TextUtils.concat(hm.S2(nd6.M0(2131751959, null)), " ", hm.N2(nd6.M0(2131751958, null), -1, 2, new wbb(at1Var2, m8Var, (byte) 25), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new hn(5197252827247841976L, n86Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                n86Var.setText(ei5.b(hm.G2(hm.G2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), n86Var.getPaint()));
                int i5 = brb.i6;
                hg0 Y = brb.Y(brb.v0(i5, wqbVar2), 0, 12);
                wrb M = asb.M(i5);
                n86Var.setBackground(Y);
                asb.j(n86Var, Y, null, M, wqbVar2);
                n86Var.setOnClickListener(new jmb(at1Var2, m8Var, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(n86Var);
                m8Var.e = true;
                m8Var.c = (short) 220;
                m8Var.setOutsideTouchable(true);
                m8Var.setClippingEnabled(true);
                m8Var.setAnimationStyle(2131755192);
                m8Var.setFocusable(true);
                m8Var.setInputMethodMode(2);
                m8Var.setSoftInputMode(0);
                ImageView imageView2 = at1Var2.n;
                m8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - hm.L(8.0f));
            }
        });
        addView(imageView, dve.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, wqb wqbVar) {
        my0 h = mk9.h(1, wqbVar, context, false);
        h.w0 = false;
        h.v0 = false;
        my0[] my0VarArr = new my0[1];
        LinearLayout j = mk9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(hm.L(150.0f));
        float L = hm.L(12.0f);
        gradientDrawable.setCornerRadii(new float[]{L, L, L, L, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, dve.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231010);
        linearLayout.addView(imageView, dve.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231011);
        linearLayout.addView(imageView2, dve.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder S2 = hm.S2(nd6.M0(2131751957, null));
        bbc[] bbcVarArr = (bbc[]) S2.getSpans(0, S2.length(), bbc.class);
        for (int i = 0; i < bbcVarArr.length; i++) {
            S2.setSpan(new ForegroundColorSpan(-1), S2.getSpanStart(bbcVarArr[i]), S2.getSpanEnd(bbcVarArr[i]), S2.getSpanFlags(bbcVarArr[i]));
        }
        textView.setText(S2);
        linearLayout.addView(textView, dve.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, dve.c(-2.0f, -1));
        j.addView(new b6(context, 2131231865, nd6.M0(2131751967, null), hm.N2(nd6.M0(2131751969, null), -1, 0, new q0b(my0VarArr, context, (byte) 1), null), wqbVar), dve.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, 2131232384, nd6.M0(2131751965, null), nd6.M0(2131751966, null), wqbVar), dve.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, 2131231832, nd6.M0(2131751962, null), hm.N2(nd6.M0(2131751964, null), -1, 0, new q0b(my0VarArr, context, (byte) 2), null), wqbVar), dve.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        asb.h(brb.d7, wqbVar, view);
        j.addView(view, dve.n(1.0f / hm.p, -1, 7, 24, 0, 24, 0));
        n86 n86Var = new n86(context, null);
        n86Var.setTextSize(1, 12.0f);
        asb.X(n86Var, brb.y6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setGravity(17);
        n86Var.setText(hm.N2(nd6.M0(2131751961, null), -1, 0, new q0b(my0VarArr, context, (byte) 3), null));
        n86Var.setPadding(0, hm.L(18.0f), 0, hm.L(18.0f));
        n86Var.setDisablePaddingsOffsetY(true);
        j.addView(n86Var, dve.t(-1, -2, 7, 32, 0, 32, 0));
        c61 i2 = yqb.i(24, wqbVar, context, true);
        i2.setText(sxa.l2(nd6.M0(2131743511, null)));
        i2.setOnClickListener(new g5(my0VarArr, (byte) 7));
        j.addView(i2, dve.t(-1, 48, 7, 16, 0, 16, 16));
        h.O = j;
        my0VarArr[0] = h;
        h.J();
        my0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Ye));
        hashSet.add(Integer.valueOf(brb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        b8c b8cVar = ye7.t1(i2).j4;
        ye7 t1 = ye7.t1(i2);
        long j = this.b;
        TLRPC.Chat N0 = t1.N0(Long.valueOf(-j));
        boolean A = b8cVar.A(j);
        sj sjVar = this.e;
        SpannableString spannableString = this.h;
        if (A) {
            String K0 = s6c.K0((String) b8cVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(K0)) {
                sjVar.setText(TextUtils.concat(spannableString, " ", nd6.a0(null, null, 2131745029, K0)));
            } else {
                sjVar.setText(TextUtils.concat(spannableString, " ", nd6.M0(2131745030, null)));
            }
        } else {
            String l = b8cVar.l(j);
            if (l == null) {
                l = "en";
            }
            boolean[] zArr = this.r;
            String K02 = s6c.K0(l, zArr, null);
            if (zArr[0]) {
                a0 = nd6.a0(null, null, 2131743575, K02);
            } else {
                a0 = nd6.a0(null, null, 2131743574, K02);
            }
            sjVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!aec.h(i2).p() && (N0 == null || !N0.autotranslation)) {
            i = 2131232102;
        } else {
            i = 2131232243;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = brb.Ye;
        wqb wqbVar = this.d;
        int v0 = brb.v0(i, wqbVar);
        int i2 = brb.i6;
        int v02 = brb.v0(i2, wqbVar);
        int i3 = brb.Ue;
        int v03 = brb.v0(i3, wqbVar);
        if (this.y && v0 == this.s && v02 == this.w && v03 == this.x) {
            return;
        }
        this.y = true;
        this.s = v0;
        this.w = v02;
        this.x = v03;
        int v04 = brb.v0(i, wqbVar);
        sj sjVar = this.e;
        sjVar.setTextColor(v04);
        int v05 = brb.v0(i, wqbVar) & 436207615;
        int L = hm.L(3.0f);
        sjVar.setBackground(brb.W(hm.L(15.0f), v05, L, L, L, L));
        hg0 N = brb.N(brb.v0(i2, wqbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int v06 = brb.v0(i3, wqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(v06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(brb.v0(i, wqbVar), mode));
    }
}
