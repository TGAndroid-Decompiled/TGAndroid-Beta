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
public abstract class f9c extends FrameLayout implements ssb {
    public final int a;
    public final long b;
    public final e c;
    public final vsb d;
    public final ri e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public f9c(ov1 ov1Var, vsb vsbVar, Activity activity) {
        super(activity);
        final int currentAccount = ov1Var.getCurrentAccount();
        final long a = ov1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = ov1Var;
        this.d = vsbVar;
        ri riVar = new ri(activity, true, true, false, (byte) 4);
        this.e = riVar;
        riVar.b(0.3f, 450L, q53.h);
        riVar.setTextSize(gl.M(14.0f));
        riVar.setTypeface(gl.o());
        riVar.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        riVar.setGravity(1);
        riVar.setIgnoreRTL(!ue6.a0);
        riVar.n = false;
        final ns1 ns1Var = (ns1) this;
        riVar.setOnClickListener(new jxa(ns1Var, (byte) 23));
        addView(riVar, rxe.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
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
                boolean p = yfc.h(i2).p();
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
                aac aacVar = fg7.s1(i3).j4;
                Context context = ns1Var2.getContext();
                vsb vsbVar2 = ns1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232586, 1, vsbVar2, context);
                m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                xtb.h(zsb.G8, vsbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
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
                a8Var.j(ue6.M0(2131743600, null), 2131232416, null);
                long j = ns1Var2.b;
                a8Var.setSubtext(r8c.z0(r8c.E0(aacVar.l(j), null, null)));
                a8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(0, ns1Var2.d, ns1Var2.getContext(), true, false);
                a8Var2.j(ue6.M0(2131753741, null), 2131231246, null);
                a8Var2.setOnClickListener(new ro1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(a8Var2);
                linearLayout.addView((View) scrollView, rxe.o(-1, 420));
                String str = (String) aacVar.e.get(Long.valueOf(j));
                r8c.E0(str, null, null);
                boolean[] zArr = ns1Var2.r;
                String E0 = r8c.E0(str, zArr, null);
                String l = aacVar.l(j);
                ArrayList n = aac.n(l);
                ArrayList m = aac.m();
                linearLayout2.addView(new j8(ns1Var2.getContext(), vsbVar2), rxe.o(-1, 8));
                a8Var.setOnClickListener(new zd(new u65(ns1Var2, new boolean[1], l, linearLayout2, n, str, aacVar, m8Var, m), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (yfc.h(i3).p() && E0 != null) {
                    a8 a8Var3 = new a8(0, ns1Var2.d, ns1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = ue6.a0(null, null, 2131751314, E0);
                    } else {
                        a0 = ue6.a0(null, null, 2131751313, E0);
                    }
                    a8Var3.setMultiline(false);
                    a8Var3.j(kj5.b(a0, a8Var3.getTextView().getPaint()), 2131232076, null);
                    a8Var3.setOnClickListener(new mh(ns1Var2, str, aacVar, E0, m8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                }
                a8 a8Var4 = new a8(0, ns1Var2.d, ns1Var2.getContext(), false, false);
                a8Var4.j(ue6.M0(2131749071, null), 2131232095, null);
                a8Var4.setOnClickListener(new zy4(ns1Var2, aacVar, m8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(ns1Var2.getContext(), vsbVar2), rxe.o(-1, 8));
                t96 t96Var = new t96(ns1Var2.getContext(), null);
                t96Var.setPadding(gl.M(13.0f), gl.M(8.33f), gl.M(13.0f), gl.M(8.33f));
                t96Var.setDisablePaddingsOffsetY(true);
                int i4 = zsb.j5;
                xtb.X(t96Var, i4, vsbVar2);
                xtb.G(t96Var, zsb.Xc, vsbVar2);
                t96Var.setEmojiColor(zsb.v0(i4, vsbVar2));
                CharSequence concat = TextUtils.concat(gl.T2(ue6.M0(2131751983, null)), " ", gl.O2(ue6.M0(2131751982, null), -1, 2, new pdb(ns1Var2, m8Var, (byte) 28), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new gm(5197252827247841976L, t96Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                t96Var.setText(kj5.b(gl.H2(gl.H2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), t96Var.getPaint()));
                int i5 = zsb.i6;
                rf0 Y = zsb.Y(zsb.v0(i5, vsbVar2), 0, 12);
                ttb M = xtb.M(i5);
                t96Var.setBackground(Y);
                xtb.j(t96Var, Y, null, M, vsbVar2);
                t96Var.setOnClickListener(new dnb(ns1Var2, m8Var, (byte) 7));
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
        addView(imageView, rxe.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, vsb vsbVar) {
        yx0 h = jm9.h(1, vsbVar, context, false);
        h.u0 = false;
        h.t0 = false;
        yx0[] yx0VarArr = new yx0[1];
        LinearLayout i = jm9.i(context, 1);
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
        frameLayout.addView(linearLayout, rxe.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, rxe.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, rxe.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder T2 = gl.T2(ue6.M0(2131751981, null));
        zcc[] zccVarArr = (zcc[]) T2.getSpans(0, T2.length(), zcc.class);
        for (int i2 = 0; i2 < zccVarArr.length; i2++) {
            T2.setSpan(new ForegroundColorSpan(-1), T2.getSpanStart(zccVarArr[i2]), T2.getSpanEnd(zccVarArr[i2]), T2.getSpanFlags(zccVarArr[i2]));
        }
        textView.setText(T2);
        linearLayout.addView(textView, rxe.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, rxe.c(-2.0f, -1));
        i.addView(new b6(context, 2131231867, ue6.M0(2131751991, null), gl.O2(ue6.M0(2131751993, null), -1, 0, new r2b(yx0VarArr, context, (byte) 1), null), vsbVar), rxe.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232386, ue6.M0(2131751989, null), ue6.M0(2131751990, null), vsbVar), rxe.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231834, ue6.M0(2131751986, null), gl.O2(ue6.M0(2131751988, null), -1, 0, new r2b(yx0VarArr, context, (byte) 2), null), vsbVar), rxe.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        xtb.h(zsb.d7, vsbVar, view);
        i.addView(view, rxe.n(1.0f / gl.p, -1, 7, 24, 0, 24, 0));
        t96 t96Var = new t96(context, null);
        t96Var.setTextSize(1, 12.0f);
        xtb.X(t96Var, zsb.y6, vsbVar);
        xtb.G(t96Var, zsb.Xc, vsbVar);
        t96Var.setGravity(17);
        t96Var.setText(gl.O2(ue6.M0(2131751985, null), -1, 0, new r2b(yx0VarArr, context, (byte) 3), null));
        t96Var.setPadding(0, gl.M(18.0f), 0, gl.M(18.0f));
        t96Var.setDisablePaddingsOffsetY(true);
        i.addView(t96Var, rxe.t(-1, -2, 7, 32, 0, 32, 0));
        o51 i3 = ksb.i(24, vsbVar, context, true);
        i3.setText(tza.f2(ue6.M0(2131743535, null)));
        i3.setOnClickListener(new g5(yx0VarArr, (byte) 7));
        i.addView(i3, rxe.t(-1, 48, 7, 16, 0, 16, 16));
        h.N = i;
        yx0VarArr[0] = h;
        h.G();
        yx0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.Ye));
        hashSet.add(Integer.valueOf(zsb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        aac aacVar = fg7.s1(i2).j4;
        fg7 s1 = fg7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean A = aacVar.A(j);
        ri riVar = this.e;
        SpannableString spannableString = this.h;
        if (A) {
            String E0 = r8c.E0((String) aacVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(E0)) {
                riVar.setText(TextUtils.concat(spannableString, " ", ue6.a0(null, null, 2131745053, E0)));
            } else {
                riVar.setText(TextUtils.concat(spannableString, " ", ue6.M0(2131745054, null)));
            }
        } else {
            String l = aacVar.l(j);
            if (l == null) {
                l = "en";
            }
            boolean[] zArr = this.r;
            String E02 = r8c.E0(l, zArr, null);
            if (zArr[0]) {
                a0 = ue6.a0(null, null, 2131743599, E02);
            } else {
                a0 = ue6.a0(null, null, 2131743598, E02);
            }
            riVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!yfc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = zsb.Ye;
        vsb vsbVar = this.d;
        int v0 = zsb.v0(i, vsbVar);
        int i2 = zsb.i6;
        int v02 = zsb.v0(i2, vsbVar);
        int i3 = zsb.Ue;
        int v03 = zsb.v0(i3, vsbVar);
        if (this.y && v0 == this.s && v02 == this.w && v03 == this.x) {
            return;
        }
        this.y = true;
        this.s = v0;
        this.w = v02;
        this.x = v03;
        int v04 = zsb.v0(i, vsbVar);
        ri riVar = this.e;
        riVar.setTextColor(v04);
        int v05 = zsb.v0(i, vsbVar) & 436207615;
        int M = gl.M(3.0f);
        riVar.setBackground(zsb.W(gl.M(15.0f), v05, M, M, M, M));
        rf0 N = zsb.N(zsb.v0(i2, vsbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int v06 = zsb.v0(i3, vsbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(v06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(zsb.v0(i, vsbVar), mode));
    }
}
