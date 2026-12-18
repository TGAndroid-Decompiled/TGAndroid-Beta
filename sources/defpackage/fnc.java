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
public abstract class fnc extends FrameLayout implements c6c {
    public final int a;
    public final long b;
    public final e c;
    public final f6c d;
    public final nj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public fnc(zw1 zw1Var, f6c f6cVar, Activity activity) {
        super(activity);
        final int currentAccount = zw1Var.getCurrentAccount();
        final long a = zw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = zw1Var;
        this.d = f6cVar;
        nj njVar = new nj(activity, true, true, false, (byte) 4);
        this.e = njVar;
        njVar.b(0.3f, 450L, i83.h);
        njVar.setTextSize(cm.M(14.0f));
        njVar.setTypeface(cm.o());
        njVar.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        njVar.setGravity(1);
        njVar.setIgnoreRTL(!on6.a0);
        njVar.n = false;
        final au1 au1Var = (au1) this;
        njVar.setOnClickListener(new wya(au1Var, (byte) 28));
        addView(njVar, zdf.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232422).mutate();
        this.f = mutate;
        mutate.setBounds(0, cm.M(-6.0f), cm.M(20.0f), cm.M(14.0f));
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
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-a));
                boolean p = ztc.h(i2).p();
                au1 au1Var2 = au1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    zw1 zw1Var2 = au1Var2.H;
                    i = ((e) zw1Var2).currentAccount;
                    SharedPreferences.Editor edit = ep7.s1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + zw1Var2.a(), 140).commit();
                    zw1Var2.Hd(true);
                    return;
                }
                int i3 = au1Var2.a;
                boc bocVar = ep7.s1(i3).o4;
                Context context = au1Var2.getContext();
                f6c f6cVar2 = au1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232597, 1, f6cVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                m7c.h(j6c.A8, f6cVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(au1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(au1Var2.getContext());
                scrollView.b = new hn(350L, (View) scrollView, i83.h);
                LinearLayout linearLayout2 = new LinearLayout(au1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, au1Var2.d, au1Var2.getContext(), true, false);
                c8Var.k(on6.M0(2131743475, null), 2131232422, null);
                long j = au1Var2.b;
                c8Var.setSubtext(rmc.A0(rmc.F0(bocVar.m(j), null, null, false)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, au1Var2.d, au1Var2.getContext(), true, false);
                c8Var2.k(on6.M0(2131753742, null), 2131231248, null);
                c8Var2.setOnClickListener(new jq1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, zdf.o(-1, 420));
                String str = (String) bocVar.e.get(Long.valueOf(j));
                rmc.F0(str, null, null, false);
                boolean[] zArr = au1Var2.r;
                String F0 = rmc.F0(str, zArr, null, false);
                String m = bocVar.m(j);
                ArrayList o = boc.o(m);
                ArrayList n = boc.n();
                linearLayout2.addView(new l8(au1Var2.getContext(), f6cVar2), zdf.o(-1, 8));
                c8Var.setOnClickListener(new ve(new se5(au1Var2, new boolean[1], m, linearLayout2, o, str, bocVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (ztc.h(i3).p() && F0 != null) {
                    c8 c8Var3 = new c8(0, au1Var2.d, au1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = on6.a0(null, null, 2131751316, F0);
                    } else {
                        a0 = on6.a0(null, null, 2131751315, F0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(pr5.b(a0, c8Var3.getTextView().getPaint()), 2131232082, null);
                    c8Var3.setOnClickListener(new ii(au1Var2, str, bocVar, F0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, au1Var2.d, au1Var2.getContext(), false, false);
                c8Var4.k(on6.M0(2131749010, null), 2131232101, null);
                c8Var4.setOnClickListener(new i65(au1Var2, bocVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(au1Var2.getContext(), f6cVar2), zdf.o(-1, 8));
                mi6 mi6Var = new mi6(au1Var2.getContext(), null);
                mi6Var.setPadding(cm.M(13.0f), cm.M(8.33f), cm.M(13.0f), cm.M(8.33f));
                mi6Var.setDisablePaddingsOffsetY(true);
                int i4 = j6c.d5;
                m7c.X(mi6Var, i4, f6cVar2);
                m7c.G(mi6Var, j6c.Rc, f6cVar2);
                mi6Var.setEmojiColor(j6c.u0(i4, f6cVar2));
                CharSequence concat = TextUtils.concat(cm.V2(on6.M0(2131751985, null)), " ", cm.Q2(on6.M0(2131751984, null), -1, 2, new nic(au1Var2, o8Var, (byte) 7), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new cn(5197252827247841976L, mi6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                mi6Var.setText(pr5.b(cm.J2(cm.J2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), mi6Var.getPaint()));
                int i5 = j6c.c6;
                w2a V = j6c.V(j6c.u0(i5, f6cVar2), 0, 12);
                i7c M = m7c.M(i5);
                mi6Var.setBackground(V);
                m7c.j(mi6Var, V, null, M, f6cVar2);
                mi6Var.setOnClickListener(new n0c(au1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(mi6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(2131755192);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = au1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - cm.M(8.0f));
            }
        });
        addView(imageView, zdf.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, f6c f6cVar) {
        jz0 i = le9.i(1, f6cVar, context, false);
        i.x0 = false;
        i.w0 = false;
        jz0[] jz0VarArr = new jz0[1];
        LinearLayout k = le9.k(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(cm.M(150.0f));
        float M = cm.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, zdf.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, zdf.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, zdf.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder V2 = cm.V2(on6.M0(2131751983, null));
        wqc[] wqcVarArr = (wqc[]) V2.getSpans(0, V2.length(), wqc.class);
        for (int i2 = 0; i2 < wqcVarArr.length; i2++) {
            V2.setSpan(new ForegroundColorSpan(-1), V2.getSpanStart(wqcVarArr[i2]), V2.getSpanEnd(wqcVarArr[i2]), V2.getSpanFlags(wqcVarArr[i2]));
        }
        textView.setText(V2);
        linearLayout.addView(textView, zdf.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        k.addView(frameLayout, zdf.c(-2.0f, -1));
        k.addView(new b6(context, 2131231872, on6.M0(2131751993, null), cm.Q2(on6.M0(2131751995, null), -1, 0, new mfb(jz0VarArr, context, (byte) 1), null), f6cVar), zdf.t(-1, -2, 49, 32, 16, 32, 16));
        k.addView(new b6(context, 2131232392, on6.M0(2131751991, null), on6.M0(2131751992, null), f6cVar), zdf.t(-1, -2, 49, 32, 0, 32, 16));
        k.addView(new b6(context, 2131231839, on6.M0(2131751988, null), cm.Q2(on6.M0(2131751990, null), -1, 0, new mfb(jz0VarArr, context, (byte) 2), null), f6cVar), zdf.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        m7c.h(j6c.X6, f6cVar, view);
        k.addView(view, zdf.n(1.0f / cm.p, -1, 7, 24, 0, 24, 0));
        mi6 mi6Var = new mi6(context, null);
        mi6Var.setTextSize(1, 12.0f);
        m7c.X(mi6Var, j6c.s6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setGravity(17);
        mi6Var.setText(cm.Q2(on6.M0(2131751987, null), -1, 0, new mfb(jz0VarArr, context, (byte) 3), null));
        mi6Var.setPadding(0, cm.M(18.0f), 0, cm.M(18.0f));
        mi6Var.setDisablePaddingsOffsetY(true);
        k.addView(mi6Var, zdf.t(-1, -2, 7, 32, 0, 32, 0));
        f71 f = cyb.f(24, f6cVar, context, true);
        f.setText(pcb.h2(on6.M0(2131743410, null)));
        f.setOnClickListener(new g5(jz0VarArr, (byte) 7));
        k.addView(f, zdf.t(-1, 48, 7, 16, 0, 16, 16));
        i.Q = k;
        jz0VarArr[0] = i;
        i.D();
        jz0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Se));
        hashSet.add(Integer.valueOf(j6c.Oe));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        boc bocVar = ep7.s1(i2).o4;
        ep7 s1 = ep7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean B = bocVar.B(j);
        nj njVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String F0 = rmc.F0((String) bocVar.e.get(Long.valueOf(j)), null, null, false);
            if (!TextUtils.isEmpty(F0)) {
                njVar.setText(TextUtils.concat(spannableString, " ", on6.a0(null, null, 2131744931, F0)));
            } else {
                njVar.setText(TextUtils.concat(spannableString, " ", on6.M0(2131744932, null)));
            }
        } else {
            String m = bocVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String F02 = rmc.F0(m, zArr, null, false);
            if (zArr[0]) {
                a0 = on6.a0(null, null, 2131743474, F02);
            } else {
                a0 = on6.a0(null, null, 2131743473, F02);
            }
            njVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!ztc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = j6c.Se;
        f6c f6cVar = this.d;
        int u0 = j6c.u0(i, f6cVar);
        int i2 = j6c.c6;
        int u02 = j6c.u0(i2, f6cVar);
        int i3 = j6c.Oe;
        int u03 = j6c.u0(i3, f6cVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = j6c.u0(i, f6cVar);
        nj njVar = this.e;
        njVar.setTextColor(u04);
        int u05 = j6c.u0(i, f6cVar) & 436207615;
        int M = cm.M(3.0f);
        njVar.setBackground(j6c.T(cm.M(15.0f), u05, M, M, M, M));
        w2a K = j6c.K(j6c.u0(i2, f6cVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(K);
        int u06 = j6c.u0(i3, f6cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(j6c.u0(i, f6cVar), mode));
    }
}
