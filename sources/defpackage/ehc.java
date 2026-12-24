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
public abstract class ehc extends FrameLayout implements h0c {
    public final int a;
    public final long b;
    public final e c;
    public final k0c d;
    public final mj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ehc(zv1 zv1Var, k0c k0cVar, Activity activity) {
        super(activity);
        final int currentAccount = zv1Var.getCurrentAccount();
        final long a = zv1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = zv1Var;
        this.d = k0cVar;
        mj mjVar = new mj(activity, true, true, false, (byte) 4);
        this.e = mjVar;
        mjVar.b(0.3f, 450L, a73.h);
        mjVar.setTextSize(bm.M(14.0f));
        mjVar.setTypeface(bm.o());
        mjVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        mjVar.setGravity(1);
        mjVar.setIgnoreRTL(!wi6.a0);
        mjVar.n = false;
        final bt1 bt1Var = (bt1) this;
        mjVar.setOnClickListener(new wsa(bt1Var, (byte) 29));
        addView(mjVar, o6f.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232422).mutate();
        this.f = mutate;
        mutate.setBounds(0, bm.M(-6.0f), bm.M(20.0f), bm.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232251);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                String a0;
                int i;
                int i2 = currentAccount;
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-a));
                boolean p = znc.h(i2).p();
                bt1 bt1Var2 = bt1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    zv1 zv1Var2 = bt1Var2.E;
                    i = ((e) zv1Var2).currentAccount;
                    SharedPreferences.Editor edit = pk7.u1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + zv1Var2.a(), 140).commit();
                    zv1Var2.Ed(true);
                    return;
                }
                int i3 = bt1Var2.a;
                bic bicVar = pk7.u1(i3).l4;
                Context context = bt1Var2.getContext();
                k0c k0cVar2 = bt1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232597, 1, k0cVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                r1c.h(p0c.A8, k0cVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(bt1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(bt1Var2.getContext());
                scrollView.b = new gn(350L, (View) scrollView, a73.h);
                LinearLayout linearLayout2 = new LinearLayout(bt1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, bt1Var2.d, bt1Var2.getContext(), true, false);
                c8Var.k(wi6.M0(2131743430, null), 2131232422, null);
                long j = bt1Var2.b;
                c8Var.setSubtext(qgc.B0(qgc.G0(bicVar.m(j), null, null)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, bt1Var2.d, bt1Var2.getContext(), true, false);
                c8Var2.k(wi6.M0(2131753742, null), 2131231248, null);
                c8Var2.setOnClickListener(new kp1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, o6f.o(-1, 420));
                String str = (String) bicVar.e.get(Long.valueOf(j));
                qgc.G0(str, null, null);
                boolean[] zArr = bt1Var2.r;
                String G0 = qgc.G0(str, zArr, null);
                String m = bicVar.m(j);
                ArrayList o = bic.o(m);
                ArrayList n = bic.n();
                linearLayout2.addView(new l8(bt1Var2.getContext(), k0cVar2), o6f.o(-1, 8));
                c8Var.setOnClickListener(new ue(new la5(bt1Var2, new boolean[1], m, linearLayout2, o, str, bicVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (znc.h(i3).p() && G0 != null) {
                    c8 c8Var3 = new c8(0, bt1Var2.d, bt1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = wi6.a0(null, null, 2131751313, G0);
                    } else {
                        a0 = wi6.a0(null, null, 2131751312, G0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(in5.b(a0, c8Var3.getTextView().getPaint()), 2131232082, null);
                    c8Var3.setOnClickListener(new hi(bt1Var2, str, bicVar, G0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, bt1Var2.d, bt1Var2.getContext(), false, false);
                c8Var4.k(wi6.M0(2131748997, null), 2131232101, null);
                c8Var4.setOnClickListener(new p25(bt1Var2, bicVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(bt1Var2.getContext(), k0cVar2), o6f.o(-1, 8));
                ud6 ud6Var = new ud6(bt1Var2.getContext(), null);
                ud6Var.setPadding(bm.M(13.0f), bm.M(8.33f), bm.M(13.0f), bm.M(8.33f));
                ud6Var.setDisablePaddingsOffsetY(true);
                int i4 = p0c.d5;
                r1c.X(ud6Var, i4, k0cVar2);
                r1c.G(ud6Var, p0c.Rc, k0cVar2);
                ud6Var.setEmojiColor(p0c.u0(i4, k0cVar2));
                CharSequence concat = TextUtils.concat(bm.W2(wi6.M0(2131751982, null)), " ", bm.R2(wi6.M0(2131751981, null), -1, 2, new pfc(bt1Var2, o8Var, (byte) 2), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new bn(5197252827247841976L, ud6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                ud6Var.setText(in5.b(bm.K2(bm.K2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), ud6Var.getPaint()));
                int i5 = p0c.c6;
                tx9 W = p0c.W(p0c.u0(i5, k0cVar2), 0, 12);
                n1c M = r1c.M(i5);
                ud6Var.setBackground(W);
                r1c.j(ud6Var, W, null, M, k0cVar2);
                ud6Var.setOnClickListener(new sub(bt1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ud6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(2131755192);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = bt1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - bm.M(8.0f));
            }
        });
        addView(imageView, o6f.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, k0c k0cVar) {
        ry0 g = nu9.g(1, k0cVar, context, false);
        g.u0 = false;
        g.t0 = false;
        ry0[] ry0VarArr = new ry0[1];
        LinearLayout i = nu9.i(context, 1);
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
        frameLayout.addView(linearLayout, o6f.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, o6f.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, o6f.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder W2 = bm.W2(wi6.M0(2131751980, null));
        vkc[] vkcVarArr = (vkc[]) W2.getSpans(0, W2.length(), vkc.class);
        for (int i2 = 0; i2 < vkcVarArr.length; i2++) {
            W2.setSpan(new ForegroundColorSpan(-1), W2.getSpanStart(vkcVarArr[i2]), W2.getSpanEnd(vkcVarArr[i2]), W2.getSpanFlags(vkcVarArr[i2]));
        }
        textView.setText(W2);
        linearLayout.addView(textView, o6f.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, o6f.c(-2.0f, -1));
        i.addView(new b6(context, 2131231872, wi6.M0(2131751990, null), bm.R2(wi6.M0(2131751992, null), -1, 0, new m9b(ry0VarArr, context, (byte) 1), null), k0cVar), o6f.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232392, wi6.M0(2131751988, null), wi6.M0(2131751989, null), k0cVar), o6f.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231839, wi6.M0(2131751985, null), bm.R2(wi6.M0(2131751987, null), -1, 0, new m9b(ry0VarArr, context, (byte) 2), null), k0cVar), o6f.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        r1c.h(p0c.X6, k0cVar, view);
        i.addView(view, o6f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
        ud6 ud6Var = new ud6(context, null);
        ud6Var.setTextSize(1, 12.0f);
        r1c.X(ud6Var, p0c.s6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setGravity(17);
        ud6Var.setText(bm.R2(wi6.M0(2131751984, null), -1, 0, new m9b(ry0VarArr, context, (byte) 3), null));
        ud6Var.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        ud6Var.setDisablePaddingsOffsetY(true);
        i.addView(ud6Var, o6f.t(-1, -2, 7, 32, 0, 32, 0));
        l61 i3 = m0c.i(24, k0cVar, context, true);
        i3.setText(o6b.k2(wi6.M0(2131743365, null)));
        i3.setOnClickListener(new g5(ry0VarArr, (byte) 7));
        i.addView(i3, o6f.t(-1, 48, 7, 16, 0, 16, 16));
        g.N = i;
        ry0VarArr[0] = g;
        g.F();
        ry0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Se));
        hashSet.add(Integer.valueOf(p0c.Oe));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        bic bicVar = pk7.u1(i2).l4;
        pk7 u1 = pk7.u1(i2);
        long j = this.b;
        TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
        boolean B = bicVar.B(j);
        mj mjVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String G0 = qgc.G0((String) bicVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(G0)) {
                mjVar.setText(TextUtils.concat(spannableString, " ", wi6.a0(null, null, 2131744917, G0)));
            } else {
                mjVar.setText(TextUtils.concat(spannableString, " ", wi6.M0(2131744918, null)));
            }
        } else {
            String m = bicVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String G02 = qgc.G0(m, zArr, null);
            if (zArr[0]) {
                a0 = wi6.a0(null, null, 2131743429, G02);
            } else {
                a0 = wi6.a0(null, null, 2131743428, G02);
            }
            mjVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!znc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
            i = 2131232110;
        } else {
            i = 2131232251;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = p0c.Se;
        k0c k0cVar = this.d;
        int u0 = p0c.u0(i, k0cVar);
        int i2 = p0c.c6;
        int u02 = p0c.u0(i2, k0cVar);
        int i3 = p0c.Oe;
        int u03 = p0c.u0(i3, k0cVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = p0c.u0(i, k0cVar);
        mj mjVar = this.e;
        mjVar.setTextColor(u04);
        int u05 = p0c.u0(i, k0cVar) & 436207615;
        int M = bm.M(3.0f);
        mjVar.setBackground(p0c.U(bm.M(15.0f), u05, M, M, M, M));
        tx9 L = p0c.L(p0c.u0(i2, k0cVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = p0c.u0(i3, k0cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(p0c.u0(i, k0cVar), mode));
    }
}
