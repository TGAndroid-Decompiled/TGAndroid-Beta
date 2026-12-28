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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public abstract class mze extends FrameLayout implements tie {
    public final int a;
    public final long b;
    public final e c;
    public final wie d;
    public final ck e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public mze(yv1 yv1Var, wie wieVar, Activity activity) {
        super(activity);
        final int currentAccount = yv1Var.getCurrentAccount();
        final long a = yv1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = yv1Var;
        this.d = wieVar;
        ck ckVar = new ck(activity, true, true, false, (byte) 4);
        this.e = ckVar;
        ckVar.b(0.3f, 450L, h63.h);
        ckVar.setTextSize(nm.M(14.0f));
        ckVar.setTypeface(nm.o());
        ckVar.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        ckVar.setGravity(1);
        ckVar.setIgnoreRTL(!ki6.a0);
        ckVar.n = false;
        final ct1 ct1Var = (ct1) this;
        ckVar.setOnClickListener(new kye(ct1Var, (byte) 1));
        addView(ckVar, nqh.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232423).mutate();
        this.f = mutate;
        mutate.setBounds(0, nm.M(-6.0f), nm.M(20.0f), nm.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232252);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i;
                String a0;
                boolean p = gj7.w1(currentAccount).o4.p(a);
                ct1 ct1Var2 = ct1.this;
                if (p) {
                    int i2 = ct1Var2.a;
                    i0f i0fVar = gj7.w1(i2).o4;
                    Context context = ct1Var2.getContext();
                    wie wieVar2 = ct1Var2.d;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 1, wieVar2, context);
                    m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                    cke.h(aje.A8, wieVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    LinearLayout linearLayout = new LinearLayout(ct1Var2.getContext());
                    linearLayout.setOrientation(1);
                    ?? scrollView = new ScrollView(ct1Var2.getContext());
                    scrollView.b = new sn(350L, (View) scrollView, h63.h);
                    LinearLayout linearLayout2 = new LinearLayout(ct1Var2.getContext());
                    scrollView.addView(linearLayout2);
                    linearLayout2.setOrientation(1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                    a8 a8Var = new a8(0, ct1Var2.d, ct1Var2.getContext(), true, false);
                    a8Var.k(ki6.M0(2131743402, null), 2131232423, null);
                    long j = ct1Var2.b;
                    a8Var.setSubtext(yye.B0(yye.G0(i0fVar.m(j), null, null)));
                    a8Var.setItemHeight(56);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8 a8Var2 = new a8(0, ct1Var2.d, ct1Var2.getContext(), true, false);
                    a8Var2.k(ki6.M0(2131753710, null), 2131231249, null);
                    a8Var2.setOnClickListener(new pp1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                    linearLayout.addView(a8Var2);
                    linearLayout.addView((View) scrollView, nqh.o(-1, 420));
                    String str = (String) i0fVar.e.get(Long.valueOf(j));
                    yye.G0(str, null, null);
                    boolean[] zArr = ct1Var2.r;
                    String G0 = yye.G0(str, zArr, null);
                    String m = i0fVar.m(j);
                    ArrayList o = i0f.o(m);
                    ArrayList n = i0f.n();
                    linearLayout2.addView(new j8(ct1Var2.getContext(), wieVar2), nqh.o(-1, 8));
                    a8Var.setOnClickListener(new yf(new qb5(ct1Var2, new boolean[1], m, linearLayout2, o, str, i0fVar, m8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                    if (b6f.h(i2).p() && G0 != null) {
                        a8 a8Var3 = new a8(0, ct1Var2.d, ct1Var2.getContext(), false, false);
                        if (zArr[0]) {
                            a0 = ki6.a0(null, null, 2131751280, G0);
                        } else {
                            a0 = ki6.a0(null, null, 2131751279, G0);
                        }
                        a8Var3.setMultiline(false);
                        a8Var3.k(ym5.b(a0, a8Var3.getTextView().getPaint()), 2131232083, null);
                        a8Var3.setOnClickListener(new yi(ct1Var2, str, i0fVar, G0, m8Var, (byte) 15));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                    }
                    a8 a8Var4 = new a8(0, ct1Var2.d, ct1Var2.getContext(), false, false);
                    a8Var4.k(ki6.M0(2131748967, null), 2131232102, null);
                    a8Var4.setOnClickListener(new k35(ct1Var2, i0fVar, m8Var, (byte) 25));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(ct1Var2.getContext(), wieVar2), nqh.o(-1, 8));
                    kd6 kd6Var = new kd6(ct1Var2.getContext(), null);
                    kd6Var.setPadding(nm.M(13.0f), nm.M(8.33f), nm.M(13.0f), nm.M(8.33f));
                    kd6Var.setDisablePaddingsOffsetY(true);
                    int i3 = aje.d5;
                    cke.X(kd6Var, i3, wieVar2);
                    cke.G(kd6Var, aje.Rc, wieVar2);
                    kd6Var.setEmojiColor(aje.u0(i3, wieVar2));
                    CharSequence concat = TextUtils.concat(nm.X2(ki6.M0(2131751949, null)), " ", nm.S2(ki6.M0(2131751948, null), -1, 2, new joe(ct1Var2, m8Var, (byte) 12), null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                    spannableStringBuilder.setSpan(new nn(5197252827247841976L, kd6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) " ");
                    kd6Var.setText(ym5.b(nm.L2(nm.L2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), kd6Var.getPaint()));
                    int i4 = aje.c6;
                    wu9 W = aje.W(aje.u0(i4, wieVar2), 0, 12);
                    yje M = cke.M(i4);
                    kd6Var.setBackground(W);
                    cke.j(kd6Var, W, null, M, wieVar2);
                    kd6Var.setOnClickListener(new lde(ct1Var2, m8Var, (byte) 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(kd6Var);
                    m8Var.e = true;
                    m8Var.c = (short) 220;
                    m8Var.setOutsideTouchable(true);
                    m8Var.setClippingEnabled(true);
                    m8Var.setAnimationStyle(2131755192);
                    m8Var.setFocusable(true);
                    m8Var.setInputMethodMode(2);
                    m8Var.setSoftInputMode(0);
                    ImageView imageView2 = ct1Var2.n;
                    m8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - nm.M(8.0f));
                    return;
                }
                yv1 yv1Var2 = ct1Var2.H;
                i = ((e) yv1Var2).currentAccount;
                SharedPreferences.Editor edit = gj7.w1(i).c4.edit();
                edit.putInt("dialog_show_translate_count" + yv1Var2.a(), 140).commit();
                yv1Var2.Sd(true);
            }
        });
        addView(imageView, nqh.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, wie wieVar) {
        dz0 h = g59.h(1, wieVar, context, false);
        h.x0 = false;
        h.w0 = false;
        dz0[] dz0VarArr = new dz0[1];
        LinearLayout j = g59.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(nm.M(150.0f));
        float M = nm.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, nqh.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231013);
        linearLayout.addView(imageView, nqh.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231014);
        linearLayout.addView(imageView2, nqh.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder X2 = nm.X2(ki6.M0(2131751947, null));
        a3f[] a3fVarArr = (a3f[]) X2.getSpans(0, X2.length(), a3f.class);
        for (int i = 0; i < a3fVarArr.length; i++) {
            X2.setSpan(new ForegroundColorSpan(-1), X2.getSpanStart(a3fVarArr[i]), X2.getSpanEnd(a3fVarArr[i]), X2.getSpanFlags(a3fVarArr[i]));
        }
        textView.setText(X2);
        linearLayout.addView(textView, nqh.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, nqh.c(-2.0f, -1));
        j.addView(new a6(context, 2131231873, ki6.M0(2131751957, null), nm.S2(ki6.M0(2131751959, null), -1, 0, new a6b(dz0VarArr, context, (byte) 1), null), wieVar), nqh.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new a6(context, 2131232393, ki6.M0(2131751955, null), ki6.M0(2131751956, null), wieVar), nqh.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new a6(context, 2131231840, ki6.M0(2131751952, null), nm.S2(ki6.M0(2131751954, null), -1, 0, new a6b(dz0VarArr, context, (byte) 2), null), wieVar), nqh.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        cke.h(aje.X6, wieVar, view);
        j.addView(view, nqh.n(1.0f / nm.p, -1, 7, 24, 0, 24, 0));
        kd6 kd6Var = new kd6(context, null);
        kd6Var.setTextSize(1, 12.0f);
        cke.X(kd6Var, aje.s6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setGravity(17);
        kd6Var.setText(nm.S2(ki6.M0(2131751951, null), -1, 0, new a6b(dz0VarArr, context, (byte) 3), null));
        kd6Var.setPadding(0, nm.M(18.0f), 0, nm.M(18.0f));
        kd6Var.setDisablePaddingsOffsetY(true);
        j.addView(kd6Var, nqh.t(-1, -2, 7, 32, 0, 32, 0));
        v61 h2 = emb.h(24, wieVar, context, true);
        h2.setText(c3b.k2(ki6.M0(2131743337, null)));
        h2.setOnClickListener(new g5(dz0VarArr, (byte) 7));
        j.addView(h2, nqh.t(-1, 48, 7, 16, 0, 16, 16));
        h.Q = j;
        dz0VarArr[0] = h;
        h.D();
        dz0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Se));
        hashSet.add(Integer.valueOf(aje.Oe));
    }

    public final void b() {
        String a0;
        int i;
        i0f i0fVar = gj7.w1(this.a).o4;
        long j = this.b;
        boolean C = i0fVar.C(j);
        ck ckVar = this.e;
        SpannableString spannableString = this.h;
        if (C) {
            String G0 = yye.G0((String) i0fVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(G0)) {
                ckVar.setText(TextUtils.concat(spannableString, " ", ki6.a0(null, null, 2131744889, G0)));
            } else {
                ckVar.setText(TextUtils.concat(spannableString, " ", ki6.M0(2131744890, null)));
            }
        } else {
            String m = i0fVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String G02 = yye.G0(m, zArr, null);
            if (zArr[0]) {
                a0 = ki6.a0(null, null, 2131743401, G02);
            } else {
                a0 = ki6.a0(null, null, 2131743400, G02);
            }
            ckVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (i0fVar.p(j)) {
            i = 2131232252;
        } else {
            i = 2131232111;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = aje.Se;
        wie wieVar = this.d;
        int u0 = aje.u0(i, wieVar);
        int i2 = aje.c6;
        int u02 = aje.u0(i2, wieVar);
        int i3 = aje.Oe;
        int u03 = aje.u0(i3, wieVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = aje.u0(i, wieVar);
        ck ckVar = this.e;
        ckVar.setTextColor(u04);
        int u05 = aje.u0(i, wieVar) & 436207615;
        int M = nm.M(3.0f);
        ckVar.setBackground(aje.U(nm.M(15.0f), u05, M, M, M, M));
        wu9 L = aje.L(aje.u0(i2, wieVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = aje.u0(i3, wieVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(aje.u0(i, wieVar), mode));
    }
}
