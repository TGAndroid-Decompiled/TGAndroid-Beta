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
public abstract class lpc extends FrameLayout implements e8c {
    public final int a;
    public final long b;
    public final e c;
    public final h8c d;
    public final nk e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public lpc(yx1 yx1Var, h8c h8cVar, Activity activity) {
        super(activity);
        final int currentAccount = yx1Var.getCurrentAccount();
        final long a = yx1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = yx1Var;
        this.d = h8cVar;
        nk nkVar = new nk(activity, true, true, false, (byte) 4);
        this.e = nkVar;
        nkVar.b(0.3f, 450L, m93.h);
        nkVar.setTextSize(cn.M(14.0f));
        nkVar.setTypeface(cn.o());
        nkVar.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        nkVar.setGravity(1);
        nkVar.setIgnoreRTL(!xo6.a0);
        nkVar.n = false;
        final xu1 xu1Var = (xu1) this;
        nkVar.setOnClickListener(new hpc(xu1Var, (byte) 0));
        addView(nkVar, mgf.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232423).mutate();
        this.f = mutate;
        mutate.setBounds(0, cn.M(-6.0f), cn.M(20.0f), cn.M(14.0f));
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
                String a0;
                int i;
                int i2 = currentAccount;
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-a));
                boolean p = hwc.h(i2).p();
                xu1 xu1Var2 = xu1.this;
                if (!p && (N0 == null || !N0.autotranslation)) {
                    yx1 yx1Var2 = xu1Var2.H;
                    i = ((e) yx1Var2).currentAccount;
                    SharedPreferences.Editor edit = pq7.v1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + yx1Var2.a(), 140).commit();
                    yx1Var2.Nd(true);
                    return;
                }
                int i3 = xu1Var2.a;
                hqc hqcVar = pq7.v1(i3).o4;
                Context context = xu1Var2.getContext();
                h8c h8cVar2 = xu1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 1, h8cVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                n9c.h(l8c.A8, h8cVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(xu1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(xu1Var2.getContext());
                scrollView.b = new io(350L, (View) scrollView, m93.h);
                LinearLayout linearLayout2 = new LinearLayout(xu1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, xu1Var2.d, xu1Var2.getContext(), true, false);
                c8Var.k(xo6.M0(2131743399, null), 2131232423, null);
                long j = xu1Var2.b;
                c8Var.setSubtext(voc.B0(voc.G0(hqcVar.m(j), null, null)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, xu1Var2.d, xu1Var2.getContext(), true, false);
                c8Var2.k(xo6.M0(2131753710, null), 2131231249, null);
                c8Var2.setOnClickListener(new fr1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, mgf.o(-1, 420));
                String str = (String) hqcVar.e.get(Long.valueOf(j));
                voc.G0(str, null, null);
                boolean[] zArr = xu1Var2.r;
                String G0 = voc.G0(str, zArr, null);
                String m = hqcVar.m(j);
                ArrayList o = hqc.o(m);
                ArrayList n = hqc.n();
                linearLayout2.addView(new l8(xu1Var2.getContext(), h8cVar2), mgf.o(-1, 8));
                c8Var.setOnClickListener(new wf(new cg5(xu1Var2, new boolean[1], m, linearLayout2, o, str, hqcVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (hwc.h(i3).p() && G0 != null) {
                    c8 c8Var3 = new c8(0, xu1Var2.d, xu1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = xo6.a0(null, null, 2131751280, G0);
                    } else {
                        a0 = xo6.a0(null, null, 2131751279, G0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(ws5.b(a0, c8Var3.getTextView().getPaint()), 2131232083, null);
                    c8Var3.setOnClickListener(new ij(xu1Var2, str, hqcVar, G0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, xu1Var2.d, xu1Var2.getContext(), false, false);
                c8Var4.k(xo6.M0(2131748964, null), 2131232102, null);
                c8Var4.setOnClickListener(new r75(xu1Var2, hqcVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(xu1Var2.getContext(), h8cVar2), mgf.o(-1, 8));
                vj6 vj6Var = new vj6(xu1Var2.getContext(), null);
                vj6Var.setPadding(cn.M(13.0f), cn.M(8.33f), cn.M(13.0f), cn.M(8.33f));
                vj6Var.setDisablePaddingsOffsetY(true);
                int i4 = l8c.d5;
                n9c.X(vj6Var, i4, h8cVar2);
                n9c.G(vj6Var, l8c.Rc, h8cVar2);
                vj6Var.setEmojiColor(l8c.u0(i4, h8cVar2));
                CharSequence concat = TextUtils.concat(cn.W2(xo6.M0(2131751949, null)), " ", cn.R2(xo6.M0(2131751948, null), -1, 2, new y9c(xu1Var2, o8Var, (byte) 17), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new co(5197252827247841976L, vj6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                vj6Var.setText(ws5.b(cn.K2(cn.K2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), vj6Var.getPaint()));
                int i5 = l8c.c6;
                l4a W = l8c.W(l8c.u0(i5, h8cVar2), 0, 12);
                j9c M = n9c.M(i5);
                vj6Var.setBackground(W);
                n9c.j(vj6Var, W, null, M, h8cVar2);
                vj6Var.setOnClickListener(new o2c(xu1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(vj6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(2131755192);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = xu1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - cn.M(8.0f));
            }
        });
        addView(imageView, mgf.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, h8c h8cVar) {
        i01 h = dg9.h(1, h8cVar, context, false);
        h.x0 = false;
        h.w0 = false;
        i01[] i01VarArr = new i01[1];
        LinearLayout j = dg9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(cn.M(150.0f));
        float M = cn.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, mgf.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231013);
        linearLayout.addView(imageView, mgf.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231014);
        linearLayout.addView(imageView2, mgf.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder W2 = cn.W2(xo6.M0(2131751947, null));
        etc[] etcVarArr = (etc[]) W2.getSpans(0, W2.length(), etc.class);
        for (int i = 0; i < etcVarArr.length; i++) {
            W2.setSpan(new ForegroundColorSpan(-1), W2.getSpanStart(etcVarArr[i]), W2.getSpanEnd(etcVarArr[i]), W2.getSpanFlags(etcVarArr[i]));
        }
        textView.setText(W2);
        linearLayout.addView(textView, mgf.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, mgf.c(-2.0f, -1));
        j.addView(new b6(context, 2131231873, xo6.M0(2131751957, null), cn.R2(xo6.M0(2131751959, null), -1, 0, new khb(i01VarArr, context, (byte) 1), null), h8cVar), mgf.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, 2131232393, xo6.M0(2131751955, null), xo6.M0(2131751956, null), h8cVar), mgf.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, 2131231840, xo6.M0(2131751952, null), cn.R2(xo6.M0(2131751954, null), -1, 0, new khb(i01VarArr, context, (byte) 2), null), h8cVar), mgf.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        n9c.h(l8c.X6, h8cVar, view);
        j.addView(view, mgf.n(1.0f / cn.p, -1, 7, 24, 0, 24, 0));
        vj6 vj6Var = new vj6(context, null);
        vj6Var.setTextSize(1, 12.0f);
        n9c.X(vj6Var, l8c.s6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        vj6Var.setGravity(17);
        vj6Var.setText(cn.R2(xo6.M0(2131751951, null), -1, 0, new khb(i01VarArr, context, (byte) 3), null));
        vj6Var.setPadding(0, cn.M(18.0f), 0, cn.M(18.0f));
        vj6Var.setDisablePaddingsOffsetY(true);
        j.addView(vj6Var, mgf.t(-1, -2, 7, 32, 0, 32, 0));
        f81 g = xyb.g(24, h8cVar, context, true);
        g.setText(meb.k2(xo6.M0(2131743334, null)));
        g.setOnClickListener(new g5(i01VarArr, (byte) 7));
        j.addView(g, mgf.t(-1, 48, 7, 16, 0, 16, 16));
        h.Q = j;
        i01VarArr[0] = h;
        h.E();
        i01VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.Se));
        hashSet.add(Integer.valueOf(l8c.Oe));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        hqc hqcVar = pq7.v1(i2).o4;
        pq7 v1 = pq7.v1(i2);
        long j = this.b;
        TLRPC.Chat N0 = v1.N0(Long.valueOf(-j));
        boolean B = hqcVar.B(j);
        nk nkVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String G0 = voc.G0((String) hqcVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(G0)) {
                nkVar.setText(TextUtils.concat(spannableString, " ", xo6.a0(null, null, 2131744886, G0)));
            } else {
                nkVar.setText(TextUtils.concat(spannableString, " ", xo6.M0(2131744887, null)));
            }
        } else {
            String m = hqcVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String G02 = voc.G0(m, zArr, null);
            if (zArr[0]) {
                a0 = xo6.a0(null, null, 2131743398, G02);
            } else {
                a0 = xo6.a0(null, null, 2131743397, G02);
            }
            nkVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!hwc.h(i2).p() && (N0 == null || !N0.autotranslation)) {
            i = 2131232111;
        } else {
            i = 2131232252;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = l8c.Se;
        h8c h8cVar = this.d;
        int u0 = l8c.u0(i, h8cVar);
        int i2 = l8c.c6;
        int u02 = l8c.u0(i2, h8cVar);
        int i3 = l8c.Oe;
        int u03 = l8c.u0(i3, h8cVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = l8c.u0(i, h8cVar);
        nk nkVar = this.e;
        nkVar.setTextColor(u04);
        int u05 = l8c.u0(i, h8cVar) & 436207615;
        int M = cn.M(3.0f);
        nkVar.setBackground(l8c.U(cn.M(15.0f), u05, M, M, M, M));
        l4a L = l8c.L(l8c.u0(i2, h8cVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = l8c.u0(i3, h8cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(l8c.u0(i, h8cVar), mode));
    }
}
