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
public abstract class d8c extends FrameLayout implements qrb {
    public final int a;
    public final long b;
    public final e c;
    public final trb d;
    public final si e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public d8c(cv1 cv1Var, trb trbVar, Activity activity) {
        super(activity);
        final int currentAccount = cv1Var.getCurrentAccount();
        final long a = cv1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = cv1Var;
        this.d = trbVar;
        si siVar = new si(activity, true, true, false, (byte) 4);
        this.e = siVar;
        siVar.b(0.3f, 450L, v43.h);
        siVar.setTextSize(hl.M(14.0f));
        siVar.setTypeface(hl.o());
        siVar.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        siVar.setGravity(1);
        siVar.setIgnoreRTL(!xd6.a0);
        siVar.n = false;
        final cs1 cs1Var = (cs1) this;
        siVar.setOnClickListener(new iwa(cs1Var, (byte) 23));
        addView(siVar, rwe.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232416).mutate();
        this.f = mutate;
        mutate.setBounds(0, hl.M(-6.0f), hl.M(20.0f), hl.M(14.0f));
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
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-a));
                boolean p = wec.h(i2).p();
                cs1 cs1Var2 = cs1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    cv1 cv1Var2 = cs1Var2.E;
                    i = ((e) cv1Var2).currentAccount;
                    SharedPreferences.Editor edit = ef7.s1(i).X3.edit();
                    edit.putInt("dialog_show_translate_count" + cv1Var2.a(), 140).commit();
                    cv1Var2.yd(true);
                    return;
                }
                int i3 = cs1Var2.a;
                y8c y8cVar = ef7.s1(i3).j4;
                Context context = cs1Var2.getContext();
                trb trbVar2 = cs1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232586, 1, trbVar2, context);
                m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                vsb.h(xrb.G8, trbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(cs1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(cs1Var2.getContext());
                scrollView.b = new mm(350L, (View) scrollView, v43.h);
                LinearLayout linearLayout2 = new LinearLayout(cs1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                a8 a8Var = new a8(0, cs1Var2.d, cs1Var2.getContext(), true, false);
                a8Var.j(xd6.M0(2131743600, null), 2131232416, null);
                long j = cs1Var2.b;
                a8Var.setSubtext(p7c.F0(p7c.K0(y8cVar.l(j), null, null)));
                a8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(0, cs1Var2.d, cs1Var2.getContext(), true, false);
                a8Var2.j(xd6.M0(2131753741, null), 2131231246, null);
                a8Var2.setOnClickListener(new eo1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(a8Var2);
                linearLayout.addView((View) scrollView, rwe.o(-1, 420));
                String str = (String) y8cVar.e.get(Long.valueOf(j));
                p7c.K0(str, null, null);
                boolean[] zArr = cs1Var2.r;
                String K0 = p7c.K0(str, zArr, null);
                String l = y8cVar.l(j);
                ArrayList n = y8c.n(l);
                ArrayList m = y8c.m();
                linearLayout2.addView(new j8(cs1Var2.getContext(), trbVar2), rwe.o(-1, 8));
                a8Var.setOnClickListener(new ae(new x55(cs1Var2, new boolean[1], l, linearLayout2, n, str, y8cVar, m8Var, m), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 18));
                if (wec.h(i3).p() && K0 != null) {
                    a8 a8Var3 = new a8(0, cs1Var2.d, cs1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = xd6.a0(null, null, 2131751314, K0);
                    } else {
                        a0 = xd6.a0(null, null, 2131751313, K0);
                    }
                    a8Var3.setMultiline(false);
                    a8Var3.j(ni5.b(a0, a8Var3.getTextView().getPaint()), 2131232076, null);
                    a8Var3.setOnClickListener(new nh(cs1Var2, str, y8cVar, K0, m8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                }
                a8 a8Var4 = new a8(0, cs1Var2.d, cs1Var2.getContext(), false, false);
                a8Var4.j(xd6.M0(2131749071, null), 2131232095, null);
                a8Var4.setOnClickListener(new dy4(cs1Var2, y8cVar, m8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(cs1Var2.getContext(), trbVar2), rwe.o(-1, 8));
                v86 v86Var = new v86(cs1Var2.getContext(), null);
                v86Var.setPadding(hl.M(13.0f), hl.M(8.33f), hl.M(13.0f), hl.M(8.33f));
                v86Var.setDisablePaddingsOffsetY(true);
                int i4 = xrb.j5;
                vsb.X(v86Var, i4, trbVar2);
                vsb.G(v86Var, xrb.Xc, trbVar2);
                v86Var.setEmojiColor(xrb.v0(i4, trbVar2));
                CharSequence concat = TextUtils.concat(hl.T2(xd6.M0(2131751983, null)), " ", hl.O2(xd6.M0(2131751982, null), -1, 2, new pcb(cs1Var2, m8Var, (byte) 28), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new hm(5197252827247841976L, v86Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                v86Var.setText(ni5.b(hl.H2(hl.H2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), v86Var.getPaint()));
                int i5 = xrb.i6;
                hf0 Y = xrb.Y(xrb.v0(i5, trbVar2), 0, 12);
                rsb M = vsb.M(i5);
                v86Var.setBackground(Y);
                vsb.j(v86Var, Y, null, M, trbVar2);
                v86Var.setOnClickListener(new anb(cs1Var2, m8Var, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(v86Var);
                m8Var.e = true;
                m8Var.c = (short) 220;
                m8Var.setOutsideTouchable(true);
                m8Var.setClippingEnabled(true);
                m8Var.setAnimationStyle(2131755192);
                m8Var.setFocusable(true);
                m8Var.setInputMethodMode(2);
                m8Var.setSoftInputMode(0);
                ImageView imageView2 = cs1Var2.n;
                m8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - hl.M(8.0f));
            }
        });
        addView(imageView, rwe.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, trb trbVar) {
        nx0 h = jl9.h(1, trbVar, context, false);
        h.w0 = false;
        h.v0 = false;
        nx0[] nx0VarArr = new nx0[1];
        LinearLayout i = jl9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(hl.M(150.0f));
        float M = hl.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, rwe.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, rwe.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, rwe.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder T2 = hl.T2(xd6.M0(2131751981, null));
        xbc[] xbcVarArr = (xbc[]) T2.getSpans(0, T2.length(), xbc.class);
        for (int i2 = 0; i2 < xbcVarArr.length; i2++) {
            T2.setSpan(new ForegroundColorSpan(-1), T2.getSpanStart(xbcVarArr[i2]), T2.getSpanEnd(xbcVarArr[i2]), T2.getSpanFlags(xbcVarArr[i2]));
        }
        textView.setText(T2);
        linearLayout.addView(textView, rwe.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, rwe.c(-2.0f, -1));
        i.addView(new b6(context, 2131231867, xd6.M0(2131751991, null), hl.O2(xd6.M0(2131751993, null), -1, 0, new q1b(nx0VarArr, context, (byte) 1), null), trbVar), rwe.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232386, xd6.M0(2131751989, null), xd6.M0(2131751990, null), trbVar), rwe.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231834, xd6.M0(2131751986, null), hl.O2(xd6.M0(2131751988, null), -1, 0, new q1b(nx0VarArr, context, (byte) 2), null), trbVar), rwe.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        vsb.h(xrb.d7, trbVar, view);
        i.addView(view, rwe.n(1.0f / hl.p, -1, 7, 24, 0, 24, 0));
        v86 v86Var = new v86(context, null);
        v86Var.setTextSize(1, 12.0f);
        vsb.X(v86Var, xrb.y6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        v86Var.setGravity(17);
        v86Var.setText(hl.O2(xd6.M0(2131751985, null), -1, 0, new q1b(nx0VarArr, context, (byte) 3), null));
        v86Var.setPadding(0, hl.M(18.0f), 0, hl.M(18.0f));
        v86Var.setDisablePaddingsOffsetY(true);
        i.addView(v86Var, rwe.t(-1, -2, 7, 32, 0, 32, 0));
        d51 i3 = irb.i(24, trbVar, context, true);
        i3.setText(sya.l2(xd6.M0(2131743535, null)));
        i3.setOnClickListener(new g5(nx0VarArr, (byte) 7));
        i.addView(i3, rwe.t(-1, 48, 7, 16, 0, 16, 16));
        h.O = i;
        nx0VarArr[0] = h;
        h.J();
        nx0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Ye));
        hashSet.add(Integer.valueOf(xrb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        y8c y8cVar = ef7.s1(i2).j4;
        ef7 s1 = ef7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean A = y8cVar.A(j);
        si siVar = this.e;
        SpannableString spannableString = this.h;
        if (A) {
            String K0 = p7c.K0((String) y8cVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(K0)) {
                siVar.setText(TextUtils.concat(spannableString, " ", xd6.a0(null, null, 2131745053, K0)));
            } else {
                siVar.setText(TextUtils.concat(spannableString, " ", xd6.M0(2131745054, null)));
            }
        } else {
            String l = y8cVar.l(j);
            if (l == null) {
                l = "en";
            }
            boolean[] zArr = this.r;
            String K02 = p7c.K0(l, zArr, null);
            if (zArr[0]) {
                a0 = xd6.a0(null, null, 2131743599, K02);
            } else {
                a0 = xd6.a0(null, null, 2131743598, K02);
            }
            siVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!wec.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = xrb.Ye;
        trb trbVar = this.d;
        int v0 = xrb.v0(i, trbVar);
        int i2 = xrb.i6;
        int v02 = xrb.v0(i2, trbVar);
        int i3 = xrb.Ue;
        int v03 = xrb.v0(i3, trbVar);
        if (this.y && v0 == this.s && v02 == this.w && v03 == this.x) {
            return;
        }
        this.y = true;
        this.s = v0;
        this.w = v02;
        this.x = v03;
        int v04 = xrb.v0(i, trbVar);
        si siVar = this.e;
        siVar.setTextColor(v04);
        int v05 = xrb.v0(i, trbVar) & 436207615;
        int M = hl.M(3.0f);
        siVar.setBackground(xrb.W(hl.M(15.0f), v05, M, M, M, M));
        hf0 N = xrb.N(xrb.v0(i2, trbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int v06 = xrb.v0(i3, trbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(v06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(xrb.v0(i, trbVar), mode));
    }
}
