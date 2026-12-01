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
public abstract class i9c extends FrameLayout implements vsb {
    public final int a;
    public final long b;
    public final e c;
    public final ysb d;
    public final ri e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public i9c(ov1 ov1Var, ysb ysbVar, Activity activity) {
        super(activity);
        final int currentAccount = ov1Var.getCurrentAccount();
        final long a = ov1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = ov1Var;
        this.d = ysbVar;
        ri riVar = new ri(activity, true, true, false, (byte) 4);
        this.e = riVar;
        riVar.b(0.3f, 450L, q53.h);
        riVar.setTextSize(gl.M(14.0f));
        riVar.setTypeface(gl.o());
        riVar.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        riVar.setGravity(1);
        riVar.setIgnoreRTL(!ve6.a0);
        riVar.n = false;
        final ns1 ns1Var = (ns1) this;
        riVar.setOnClickListener(new mxa(ns1Var, (byte) 23));
        addView(riVar, uxe.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232416).mutate();
        this.f = mutate;
        mutate.setBounds(0, gl.M(-6.0f), gl.M(20.0f), gl.M(14.0f));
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
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-a));
                boolean p = bgc.h(i2).p();
                ns1 ns1Var2 = ns1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    ov1 ov1Var2 = ns1Var2.E;
                    i = ((e) ov1Var2).currentAccount;
                    SharedPreferences.Editor edit = fg7.s1(i).X3.edit();
                    edit.putInt("dialog_show_translate_count" + ov1Var2.a(), 140).commit();
                    ov1Var2.xd(true);
                    return;
                }
                int i3 = ns1Var2.a;
                dac dacVar = fg7.s1(i3).j4;
                Context context = ns1Var2.getContext();
                ysb ysbVar2 = ns1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232586, 1, ysbVar2, context);
                m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                aub.h(ctb.G8, ysbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(ns1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(ns1Var2.getContext());
                scrollView.b = new lm(350L, (View) scrollView, q53.h);
                LinearLayout linearLayout2 = new LinearLayout(ns1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                a8 a8Var = new a8(0, ns1Var2.d, ns1Var2.getContext(), true, false);
                a8Var.j(ve6.M0(2131743600, null), 2131232416, null);
                long j = ns1Var2.b;
                a8Var.setSubtext(u8c.z0(u8c.E0(dacVar.l(j), null, null)));
                a8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(0, ns1Var2.d, ns1Var2.getContext(), true, false);
                a8Var2.j(ve6.M0(2131753741, null), 2131231246, null);
                a8Var2.setOnClickListener(new ro1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(a8Var2);
                linearLayout.addView((View) scrollView, uxe.o(-1, 420));
                String str = (String) dacVar.e.get(Long.valueOf(j));
                u8c.E0(str, null, null);
                boolean[] zArr = ns1Var2.r;
                String E0 = u8c.E0(str, zArr, null);
                String l = dacVar.l(j);
                ArrayList n = dac.n(l);
                ArrayList m = dac.m();
                linearLayout2.addView(new j8(ns1Var2.getContext(), ysbVar2), uxe.o(-1, 8));
                a8Var.setOnClickListener(new zd(new v65(ns1Var2, new boolean[1], l, linearLayout2, n, str, dacVar, m8Var, m), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (bgc.h(i3).p() && E0 != null) {
                    a8 a8Var3 = new a8(0, ns1Var2.d, ns1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = ve6.a0(null, null, 2131751314, E0);
                    } else {
                        a0 = ve6.a0(null, null, 2131751313, E0);
                    }
                    a8Var3.setMultiline(false);
                    a8Var3.j(lj5.b(a0, a8Var3.getTextView().getPaint()), 2131232076, null);
                    a8Var3.setOnClickListener(new mh(ns1Var2, str, dacVar, E0, m8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                }
                a8 a8Var4 = new a8(0, ns1Var2.d, ns1Var2.getContext(), false, false);
                a8Var4.j(ve6.M0(2131749071, null), 2131232095, null);
                a8Var4.setOnClickListener(new az4(ns1Var2, dacVar, m8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(ns1Var2.getContext(), ysbVar2), uxe.o(-1, 8));
                t96 t96Var = new t96(ns1Var2.getContext(), null);
                t96Var.setPadding(gl.M(13.0f), gl.M(8.33f), gl.M(13.0f), gl.M(8.33f));
                t96Var.setDisablePaddingsOffsetY(true);
                int i4 = ctb.j5;
                aub.X(t96Var, i4, ysbVar2);
                aub.G(t96Var, ctb.Xc, ysbVar2);
                t96Var.setEmojiColor(ctb.v0(i4, ysbVar2));
                CharSequence concat = TextUtils.concat(gl.T2(ve6.M0(2131751983, null)), " ", gl.O2(ve6.M0(2131751982, null), -1, 2, new sdb(ns1Var2, m8Var, (byte) 28), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new gm(5197252827247841976L, t96Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                t96Var.setText(lj5.b(gl.H2(gl.H2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), t96Var.getPaint()));
                int i5 = ctb.i6;
                rf0 Y = ctb.Y(ctb.v0(i5, ysbVar2), 0, 12);
                wtb M = aub.M(i5);
                t96Var.setBackground(Y);
                aub.j(t96Var, Y, null, M, ysbVar2);
                t96Var.setOnClickListener(new gnb(ns1Var2, m8Var, (byte) 7));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(t96Var);
                m8Var.e = true;
                m8Var.c = (short) 220;
                m8Var.setOutsideTouchable(true);
                m8Var.setClippingEnabled(true);
                m8Var.setAnimationStyle(2131755192);
                m8Var.setFocusable(true);
                m8Var.setInputMethodMode(2);
                m8Var.setSoftInputMode(0);
                ImageView imageView2 = ns1Var2.n;
                m8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - gl.M(8.0f));
            }
        });
        addView(imageView, uxe.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, ysb ysbVar) {
        yx0 h = mm9.h(1, ysbVar, context, false);
        h.u0 = false;
        h.t0 = false;
        yx0[] yx0VarArr = new yx0[1];
        LinearLayout i = mm9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(gl.M(150.0f));
        float M = gl.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, uxe.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, uxe.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, uxe.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder T2 = gl.T2(ve6.M0(2131751981, null));
        cdc[] cdcVarArr = (cdc[]) T2.getSpans(0, T2.length(), cdc.class);
        for (int i2 = 0; i2 < cdcVarArr.length; i2++) {
            T2.setSpan(new ForegroundColorSpan(-1), T2.getSpanStart(cdcVarArr[i2]), T2.getSpanEnd(cdcVarArr[i2]), T2.getSpanFlags(cdcVarArr[i2]));
        }
        textView.setText(T2);
        linearLayout.addView(textView, uxe.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, uxe.c(-2.0f, -1));
        i.addView(new b6(context, 2131231867, ve6.M0(2131751991, null), gl.O2(ve6.M0(2131751993, null), -1, 0, new u2b(yx0VarArr, context, (byte) 1), null), ysbVar), uxe.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232386, ve6.M0(2131751989, null), ve6.M0(2131751990, null), ysbVar), uxe.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231834, ve6.M0(2131751986, null), gl.O2(ve6.M0(2131751988, null), -1, 0, new u2b(yx0VarArr, context, (byte) 2), null), ysbVar), uxe.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        aub.h(ctb.d7, ysbVar, view);
        i.addView(view, uxe.n(1.0f / gl.p, -1, 7, 24, 0, 24, 0));
        t96 t96Var = new t96(context, null);
        t96Var.setTextSize(1, 12.0f);
        aub.X(t96Var, ctb.y6, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        t96Var.setGravity(17);
        t96Var.setText(gl.O2(ve6.M0(2131751985, null), -1, 0, new u2b(yx0VarArr, context, (byte) 3), null));
        t96Var.setPadding(0, gl.M(18.0f), 0, gl.M(18.0f));
        t96Var.setDisablePaddingsOffsetY(true);
        i.addView(t96Var, uxe.t(-1, -2, 7, 32, 0, 32, 0));
        o51 i3 = nsb.i(24, ysbVar, context, true);
        i3.setText(wza.f2(ve6.M0(2131743535, null)));
        i3.setOnClickListener(new g5(yx0VarArr, (byte) 7));
        i.addView(i3, uxe.t(-1, 48, 7, 16, 0, 16, 16));
        h.N = i;
        yx0VarArr[0] = h;
        h.G();
        yx0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Ye));
        hashSet.add(Integer.valueOf(ctb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        dac dacVar = fg7.s1(i2).j4;
        fg7 s1 = fg7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean A = dacVar.A(j);
        ri riVar = this.e;
        SpannableString spannableString = this.h;
        if (A) {
            String E0 = u8c.E0((String) dacVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(E0)) {
                riVar.setText(TextUtils.concat(spannableString, " ", ve6.a0(null, null, 2131745053, E0)));
            } else {
                riVar.setText(TextUtils.concat(spannableString, " ", ve6.M0(2131745054, null)));
            }
        } else {
            String l = dacVar.l(j);
            if (l == null) {
                l = "en";
            }
            boolean[] zArr = this.r;
            String E02 = u8c.E0(l, zArr, null);
            if (zArr[0]) {
                a0 = ve6.a0(null, null, 2131743599, E02);
            } else {
                a0 = ve6.a0(null, null, 2131743598, E02);
            }
            riVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!bgc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = ctb.Ye;
        ysb ysbVar = this.d;
        int v0 = ctb.v0(i, ysbVar);
        int i2 = ctb.i6;
        int v02 = ctb.v0(i2, ysbVar);
        int i3 = ctb.Ue;
        int v03 = ctb.v0(i3, ysbVar);
        if (this.y && v0 == this.s && v02 == this.w && v03 == this.x) {
            return;
        }
        this.y = true;
        this.s = v0;
        this.w = v02;
        this.x = v03;
        int v04 = ctb.v0(i, ysbVar);
        ri riVar = this.e;
        riVar.setTextColor(v04);
        int v05 = ctb.v0(i, ysbVar) & 436207615;
        int M = gl.M(3.0f);
        riVar.setBackground(ctb.W(gl.M(15.0f), v05, M, M, M, M));
        rf0 N = ctb.N(ctb.v0(i2, ysbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int v06 = ctb.v0(i3, ysbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(v06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(ctb.v0(i, ysbVar), mode));
    }
}
