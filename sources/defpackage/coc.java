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
public abstract class coc extends FrameLayout implements w6c {
    public final int a;
    public final long b;
    public final e c;
    public final z6c d;
    public final nk e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public coc(wx1 wx1Var, z6c z6cVar, Activity activity) {
        super(activity);
        final int currentAccount = wx1Var.getCurrentAccount();
        final long a = wx1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = wx1Var;
        this.d = z6cVar;
        nk nkVar = new nk(activity, true, true, false, (byte) 4);
        this.e = nkVar;
        nkVar.b(0.3f, 450L, k93.h);
        nkVar.setTextSize(cn.M(14.0f));
        nkVar.setTypeface(cn.o());
        nkVar.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        nkVar.setGravity(1);
        nkVar.setIgnoreRTL(!uo6.a0);
        nkVar.n = false;
        final vu1 vu1Var = (vu1) this;
        nkVar.setOnClickListener(new wmc(vu1Var, (byte) 1));
        addView(nkVar, eff.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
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
                TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-a));
                boolean p = yuc.h(i2).p();
                vu1 vu1Var2 = vu1.this;
                if (!p && (O0 == null || !O0.autotranslation)) {
                    wx1 wx1Var2 = vu1Var2.H;
                    i = ((e) wx1Var2).currentAccount;
                    SharedPreferences.Editor edit = cq7.w1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + wx1Var2.a(), 140).commit();
                    wx1Var2.Od(true);
                    return;
                }
                int i3 = vu1Var2.a;
                yoc yocVar = cq7.w1(i3).o4;
                Context context = vu1Var2.getContext();
                z6c z6cVar2 = vu1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 1, z6cVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                f8c.h(d7c.A8, z6cVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(vu1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(vu1Var2.getContext());
                scrollView.b = new io(350L, (View) scrollView, k93.h);
                LinearLayout linearLayout2 = new LinearLayout(vu1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, vu1Var2.d, vu1Var2.getContext(), true, false);
                c8Var.k(uo6.M0(2131743402, null), 2131232423, null);
                long j = vu1Var2.b;
                c8Var.setSubtext(onc.B0(onc.G0(yocVar.m(j), null, null)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, vu1Var2.d, vu1Var2.getContext(), true, false);
                c8Var2.k(uo6.M0(2131753710, null), 2131231249, null);
                c8Var2.setOnClickListener(new dr1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, eff.o(-1, 420));
                String str = (String) yocVar.e.get(Long.valueOf(j));
                onc.G0(str, null, null);
                boolean[] zArr = vu1Var2.r;
                String G0 = onc.G0(str, zArr, null);
                String m = yocVar.m(j);
                ArrayList o = yoc.o(m);
                ArrayList n = yoc.n();
                linearLayout2.addView(new l8(vu1Var2.getContext(), z6cVar2), eff.o(-1, 8));
                c8Var.setOnClickListener(new wf(new yf5(vu1Var2, new boolean[1], m, linearLayout2, o, str, yocVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (yuc.h(i3).p() && G0 != null) {
                    c8 c8Var3 = new c8(0, vu1Var2.d, vu1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = uo6.a0(null, null, 2131751280, G0);
                    } else {
                        a0 = uo6.a0(null, null, 2131751279, G0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(ss5.b(a0, c8Var3.getTextView().getPaint()), 2131232083, null);
                    c8Var3.setOnClickListener(new ij(vu1Var2, str, yocVar, G0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, vu1Var2.d, vu1Var2.getContext(), false, false);
                c8Var4.k(uo6.M0(2131748967, null), 2131232102, null);
                c8Var4.setOnClickListener(new o75(vu1Var2, yocVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(vu1Var2.getContext(), z6cVar2), eff.o(-1, 8));
                tj6 tj6Var = new tj6(vu1Var2.getContext(), null);
                tj6Var.setPadding(cn.M(13.0f), cn.M(8.33f), cn.M(13.0f), cn.M(8.33f));
                tj6Var.setDisablePaddingsOffsetY(true);
                int i4 = d7c.d5;
                f8c.X(tj6Var, i4, z6cVar2);
                f8c.G(tj6Var, d7c.Rc, z6cVar2);
                tj6Var.setEmojiColor(d7c.u0(i4, z6cVar2));
                CharSequence concat = TextUtils.concat(cn.W2(uo6.M0(2131751949, null)), " ", cn.R2(uo6.M0(2131751948, null), -1, 2, new wbc(vu1Var2, o8Var, (byte) 13), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new co(5197252827247841976L, tj6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                tj6Var.setText(ss5.b(cn.K2(cn.K2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), tj6Var.getPaint()));
                int i5 = d7c.c6;
                k3a W = d7c.W(d7c.u0(i5, z6cVar2), 0, 12);
                b8c M = f8c.M(i5);
                tj6Var.setBackground(W);
                f8c.j(tj6Var, W, null, M, z6cVar2);
                tj6Var.setOnClickListener(new i1c(vu1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(tj6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(2131755192);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = vu1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - cn.M(8.0f));
            }
        });
        addView(imageView, eff.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, z6c z6cVar) {
        h01 h = hd9.h(1, z6cVar, context, false);
        h.x0 = false;
        h.w0 = false;
        h01[] h01VarArr = new h01[1];
        LinearLayout j = hd9.j(context, 1);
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
        frameLayout.addView(linearLayout, eff.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231013);
        linearLayout.addView(imageView, eff.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231014);
        linearLayout.addView(imageView2, eff.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder W2 = cn.W2(uo6.M0(2131751947, null));
        vrc[] vrcVarArr = (vrc[]) W2.getSpans(0, W2.length(), vrc.class);
        for (int i = 0; i < vrcVarArr.length; i++) {
            W2.setSpan(new ForegroundColorSpan(-1), W2.getSpanStart(vrcVarArr[i]), W2.getSpanEnd(vrcVarArr[i]), W2.getSpanFlags(vrcVarArr[i]));
        }
        textView.setText(W2);
        linearLayout.addView(textView, eff.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, eff.c(-2.0f, -1));
        j.addView(new b6(context, 2131231873, uo6.M0(2131751957, null), cn.R2(uo6.M0(2131751959, null), -1, 0, new lgb(h01VarArr, context, (byte) 1), null), z6cVar), eff.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, 2131232393, uo6.M0(2131751955, null), uo6.M0(2131751956, null), z6cVar), eff.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, 2131231840, uo6.M0(2131751952, null), cn.R2(uo6.M0(2131751954, null), -1, 0, new lgb(h01VarArr, context, (byte) 2), null), z6cVar), eff.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        f8c.h(d7c.X6, z6cVar, view);
        j.addView(view, eff.n(1.0f / cn.p, -1, 7, 24, 0, 24, 0));
        tj6 tj6Var = new tj6(context, null);
        tj6Var.setTextSize(1, 12.0f);
        f8c.X(tj6Var, d7c.s6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        tj6Var.setGravity(17);
        tj6Var.setText(cn.R2(uo6.M0(2131751951, null), -1, 0, new lgb(h01VarArr, context, (byte) 3), null));
        tj6Var.setPadding(0, cn.M(18.0f), 0, cn.M(18.0f));
        tj6Var.setDisablePaddingsOffsetY(true);
        j.addView(tj6Var, eff.t(-1, -2, 7, 32, 0, 32, 0));
        d81 g = bxb.g(24, z6cVar, context, true);
        g.setText(ndb.k2(uo6.M0(2131743337, null)));
        g.setOnClickListener(new g5(h01VarArr, (byte) 7));
        j.addView(g, eff.t(-1, 48, 7, 16, 0, 16, 16));
        h.Q = j;
        h01VarArr[0] = h;
        h.E();
        h01VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Se));
        hashSet.add(Integer.valueOf(d7c.Oe));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        yoc yocVar = cq7.w1(i2).o4;
        cq7 w1 = cq7.w1(i2);
        long j = this.b;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        boolean B = yocVar.B(j);
        nk nkVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String G0 = onc.G0((String) yocVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(G0)) {
                nkVar.setText(TextUtils.concat(spannableString, " ", uo6.a0(null, null, 2131744889, G0)));
            } else {
                nkVar.setText(TextUtils.concat(spannableString, " ", uo6.M0(2131744890, null)));
            }
        } else {
            String m = yocVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String G02 = onc.G0(m, zArr, null);
            if (zArr[0]) {
                a0 = uo6.a0(null, null, 2131743401, G02);
            } else {
                a0 = uo6.a0(null, null, 2131743400, G02);
            }
            nkVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!yuc.h(i2).p() && (O0 == null || !O0.autotranslation)) {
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
        int i = d7c.Se;
        z6c z6cVar = this.d;
        int u0 = d7c.u0(i, z6cVar);
        int i2 = d7c.c6;
        int u02 = d7c.u0(i2, z6cVar);
        int i3 = d7c.Oe;
        int u03 = d7c.u0(i3, z6cVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = d7c.u0(i, z6cVar);
        nk nkVar = this.e;
        nkVar.setTextColor(u04);
        int u05 = d7c.u0(i, z6cVar) & 436207615;
        int M = cn.M(3.0f);
        nkVar.setBackground(d7c.U(cn.M(15.0f), u05, M, M, M, M));
        k3a L = d7c.L(d7c.u0(i2, z6cVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = d7c.u0(i3, z6cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(d7c.u0(i, z6cVar), mode));
    }
}
