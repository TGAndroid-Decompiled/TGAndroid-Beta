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
import org.telegram.ui.LocalTranslate.LocalTranslate;
public abstract class ebf extends FrameLayout implements tue {
    public final int a;
    public final long b;
    public final e c;
    public final wue d;
    public final ek e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ebf(wu1 wu1Var, wue wueVar, Activity activity) {
        super(activity);
        final int currentAccount = wu1Var.getCurrentAccount();
        final long a = wu1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = wu1Var;
        this.d = wueVar;
        ek ekVar = new ek(activity, true, true, false, (byte) 4);
        this.e = ekVar;
        ekVar.b(0.3f, 450L, t43.h);
        ekVar.setTextSize(pm.M(14.0f));
        ekVar.setTypeface(pm.o());
        ekVar.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        ekVar.setGravity(1);
        ekVar.setIgnoreRTL(!rf6.a0);
        ekVar.n = false;
        final hs1 hs1Var = (hs1) this;
        ekVar.setOnClickListener(new p4f(hs1Var, (byte) 2));
        addView(ekVar, g2i.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232423).mutate();
        this.f = mutate;
        mutate.setBounds(0, pm.M(-6.0f), pm.M(20.0f), pm.M(14.0f));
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
                boolean s = gg7.w1(currentAccount).o4.s(a);
                final hs1 hs1Var2 = hs1.this;
                if (s) {
                    int i2 = hs1Var2.a;
                    ecf ecfVar = gg7.w1(i2).o4;
                    Context context = hs1Var2.getContext();
                    wue wueVar2 = hs1Var2.d;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 1, wueVar2, context);
                    final o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                    bwe.h(ave.A8, wueVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    LinearLayout linearLayout = new LinearLayout(hs1Var2.getContext());
                    linearLayout.setOrientation(1);
                    ?? scrollView = new ScrollView(hs1Var2.getContext());
                    scrollView.b = new un(350L, (View) scrollView, t43.h);
                    LinearLayout linearLayout2 = new LinearLayout(hs1Var2.getContext());
                    scrollView.addView(linearLayout2);
                    linearLayout2.setOrientation(1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                    c8 c8Var = new c8(0, hs1Var2.d, hs1Var2.getContext(), true, false);
                    c8Var.k(rf6.M0(2131743366, null), 2131232423, null);
                    long j = hs1Var2.b;
                    c8Var.setSubtext(paf.A0(paf.H0(ecfVar.o(j), null, null)));
                    c8Var.setItemHeight(56);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8 c8Var2 = new c8(0, hs1Var2.d, hs1Var2.getContext(), true, false);
                    c8Var2.k(rf6.M0(2131753710, null), 2131231249, null);
                    c8Var2.setOnClickListener(new ap1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                    linearLayout.addView(c8Var2);
                    linearLayout.addView((View) scrollView, g2i.o(-1, 420));
                    String str = (String) ecfVar.e.get(Long.valueOf(j));
                    paf.H0(str, null, null);
                    boolean[] zArr = hs1Var2.r;
                    String H0 = paf.H0(str, zArr, null);
                    String o = ecfVar.o(j);
                    ArrayList q = ecf.q(o);
                    ArrayList p = ecf.p();
                    linearLayout2.addView(new l8(hs1Var2.getContext(), wueVar2), g2i.o(-1, 8));
                    c8Var.setOnClickListener(new ag(new y85(hs1Var2, new boolean[1], o, linearLayout2, q, str, ecfVar, o8Var, p), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                    if ((zhf.h(i2).p() || LocalTranslate.g()) && H0 != null) {
                        c8 c8Var3 = new c8(0, hs1Var2.d, hs1Var2.getContext(), false, false);
                        if (zArr[0]) {
                            a0 = rf6.a0(null, null, 2131751280, H0);
                        } else {
                            a0 = rf6.a0(null, null, 2131751279, H0);
                        }
                        c8Var3.setMultiline(false);
                        c8Var3.k(wj5.b(a0, c8Var3.getTextView().getPaint()), 2131232083, null);
                        c8Var3.setOnClickListener(new bj(hs1Var2, str, ecfVar, H0, o8Var, (byte) 15));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                    }
                    c8 c8Var4 = new c8(0, hs1Var2.d, hs1Var2.getContext(), false, false);
                    c8Var4.k(rf6.M0(2131745018, null), 2131232376, null);
                    c8Var4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r3;
                            o8 o8Var2 = o8Var;
                            hs1 hs1Var3 = hs1Var2;
                            switch (b2) {
                                case 0:
                                    o8Var2.d(true);
                                    e eVar = hs1Var3.c;
                                    if (eVar != null) {
                                        eVar.presentFragment(new ute());
                                        return;
                                    }
                                    return;
                                default:
                                    o8Var2.d(true);
                                    ebf.a(hs1Var3.getContext(), hs1Var3.d);
                                    return;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                    c8 c8Var5 = new c8(0, hs1Var2.d, hs1Var2.getContext(), false, false);
                    c8Var5.k(rf6.M0(2131748967, null), 2131232102, null);
                    c8Var5.setOnClickListener(new v05(hs1Var2, ecfVar, o8Var, (byte) 24));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(hs1Var2.getContext(), wueVar2), g2i.o(-1, 8));
                    aa6 aa6Var = new aa6(hs1Var2.getContext(), null);
                    aa6Var.setPadding(pm.M(13.0f), pm.M(8.33f), pm.M(13.0f), pm.M(8.33f));
                    aa6Var.setDisablePaddingsOffsetY(true);
                    int i3 = ave.d5;
                    bwe.X(aa6Var, i3, wueVar2);
                    bwe.G(aa6Var, ave.Rc, wueVar2);
                    aa6Var.setEmojiColor(ave.u0(i3, wueVar2));
                    CharSequence concat = TextUtils.concat(pm.X2(rf6.M0(2131751949, null)), " ", pm.S2(rf6.M0(2131751948, null), -1, 2, new mwe(hs1Var2, o8Var, (byte) 18), null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                    spannableStringBuilder.setSpan(new pn(5197252827247841976L, aa6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) " ");
                    aa6Var.setText(wj5.b(pm.L2(pm.L2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), aa6Var.getPaint()));
                    int i4 = ave.c6;
                    rq9 W = ave.W(ave.u0(i4, wueVar2), 0, 12);
                    xve M = bwe.M(i4);
                    aa6Var.setBackground(W);
                    bwe.j(aa6Var, W, null, M, wueVar2);
                    aa6Var.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r3;
                            o8 o8Var2 = o8Var;
                            hs1 hs1Var3 = hs1Var2;
                            switch (b2) {
                                case 0:
                                    o8Var2.d(true);
                                    e eVar = hs1Var3.c;
                                    if (eVar != null) {
                                        eVar.presentFragment(new ute());
                                        return;
                                    }
                                    return;
                                default:
                                    o8Var2.d(true);
                                    ebf.a(hs1Var3.getContext(), hs1Var3.d);
                                    return;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(aa6Var);
                    o8Var.e = true;
                    o8Var.c = (short) 220;
                    o8Var.setOutsideTouchable(true);
                    o8Var.setClippingEnabled(true);
                    o8Var.setAnimationStyle(2131755192);
                    o8Var.setFocusable(true);
                    o8Var.setInputMethodMode(2);
                    o8Var.setSoftInputMode(0);
                    ImageView imageView2 = hs1Var2.n;
                    o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - pm.M(8.0f));
                    return;
                }
                wu1 wu1Var2 = hs1Var2.H;
                i = ((e) wu1Var2).currentAccount;
                SharedPreferences.Editor edit = gg7.w1(i).c4.edit();
                edit.putInt("dialog_show_translate_count" + wu1Var2.a(), 140).commit();
                wu1Var2.Ud(true);
            }
        });
        addView(imageView, g2i.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, wue wueVar) {
        sy0 g = dd8.g(1, wueVar, context, false);
        g.x0 = false;
        g.w0 = false;
        sy0[] sy0VarArr = new sy0[1];
        LinearLayout j = dd8.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(pm.M(150.0f));
        float M = pm.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, g2i.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231013);
        linearLayout.addView(imageView, g2i.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231014);
        linearLayout.addView(imageView2, g2i.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder X2 = pm.X2(rf6.M0(2131751947, null));
        xef[] xefVarArr = (xef[]) X2.getSpans(0, X2.length(), xef.class);
        for (int i = 0; i < xefVarArr.length; i++) {
            X2.setSpan(new ForegroundColorSpan(-1), X2.getSpanStart(xefVarArr[i]), X2.getSpanEnd(xefVarArr[i]), X2.getSpanFlags(xefVarArr[i]));
        }
        textView.setText(X2);
        linearLayout.addView(textView, g2i.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, g2i.c(-2.0f, -1));
        j.addView(new c6(context, 2131231873, rf6.M0(2131751957, null), pm.S2(rf6.M0(2131751959, null), -1, 0, new x0b(sy0VarArr, context, (byte) 1), null), wueVar), g2i.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new c6(context, 2131232393, rf6.M0(2131751955, null), rf6.M0(2131751956, null), wueVar), g2i.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new c6(context, 2131231840, rf6.M0(2131751952, null), pm.S2(rf6.M0(2131751954, null), -1, 0, new x0b(sy0VarArr, context, (byte) 2), null), wueVar), g2i.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        bwe.h(ave.X6, wueVar, view);
        j.addView(view, g2i.n(1.0f / pm.p, -1, 7, 24, 0, 24, 0));
        aa6 aa6Var = new aa6(context, null);
        aa6Var.setTextSize(1, 12.0f);
        bwe.X(aa6Var, ave.s6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setGravity(17);
        aa6Var.setText(pm.S2(rf6.M0(2131751951, null), -1, 0, new x0b(sy0VarArr, context, (byte) 3), null));
        aa6Var.setPadding(0, pm.M(18.0f), 0, pm.M(18.0f));
        aa6Var.setDisablePaddingsOffsetY(true);
        j.addView(aa6Var, g2i.t(-1, -2, 7, 32, 0, 32, 0));
        k61 i2 = loa.i(24, wueVar, context, true);
        i2.setText(zxa.l2(rf6.M0(2131743301, null)));
        i2.setOnClickListener(new i5(sy0VarArr, (byte) 7));
        j.addView(i2, g2i.t(-1, 48, 7, 16, 0, 16, 16));
        g.Q = j;
        sy0VarArr[0] = g;
        g.D();
        sy0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Se));
        hashSet.add(Integer.valueOf(ave.Oe));
    }

    public final void b() {
        String a0;
        int i;
        ecf ecfVar = gg7.w1(this.a).o4;
        long j = this.b;
        boolean F = ecfVar.F(j);
        ek ekVar = this.e;
        SpannableString spannableString = this.h;
        if (F) {
            String H0 = paf.H0((String) ecfVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(H0)) {
                ekVar.setText(TextUtils.concat(spannableString, " ", rf6.a0(null, null, 2131744856, H0)));
            } else {
                ekVar.setText(TextUtils.concat(spannableString, " ", rf6.M0(2131744857, null)));
            }
        } else {
            String o = ecfVar.o(j);
            if (o == null) {
                o = "en";
            }
            boolean[] zArr = this.r;
            String H02 = paf.H0(o, zArr, null);
            if (zArr[0]) {
                a0 = rf6.a0(null, null, 2131743365, H02);
            } else {
                a0 = rf6.a0(null, null, 2131743364, H02);
            }
            ekVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (ecfVar.s(j)) {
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
        int i = ave.Se;
        wue wueVar = this.d;
        int u0 = ave.u0(i, wueVar);
        int i2 = ave.c6;
        int u02 = ave.u0(i2, wueVar);
        int i3 = ave.Oe;
        int u03 = ave.u0(i3, wueVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = ave.u0(i, wueVar);
        ek ekVar = this.e;
        ekVar.setTextColor(u04);
        int u05 = ave.u0(i, wueVar) & 436207615;
        int M = pm.M(3.0f);
        ekVar.setBackground(ave.U(pm.M(15.0f), u05, M, M, M, M));
        rq9 L = ave.L(ave.u0(i2, wueVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = ave.u0(i3, wueVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(ave.u0(i, wueVar), mode));
    }
}
