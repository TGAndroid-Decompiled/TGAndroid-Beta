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
public abstract class rbc extends FrameLayout implements evb {
    public final int a;
    public final long b;
    public final e c;
    public final hvb d;
    public final aj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public rbc(bw1 bw1Var, hvb hvbVar, Activity activity) {
        super(activity);
        final int currentAccount = bw1Var.getCurrentAccount();
        final long a = bw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = bw1Var;
        this.d = hvbVar;
        aj ajVar = new aj(activity, true, true, false, (byte) 4);
        this.e = ajVar;
        ajVar.b(0.3f, 450L, j63.h);
        ajVar.setTextSize(pl.M(14.0f));
        ajVar.setTypeface(pl.o());
        ajVar.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        ajVar.setGravity(1);
        ajVar.setIgnoreRTL(!ag6.a0);
        ajVar.n = false;
        final at1 at1Var = (at1) this;
        ajVar.setOnClickListener(new dya(at1Var, (byte) 24));
        addView(ajVar, j0f.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232416).mutate();
        this.f = mutate;
        mutate.setBounds(0, pl.M(-6.0f), pl.M(20.0f), pl.M(14.0f));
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
                TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-a));
                boolean p = nic.h(i2).p();
                at1 at1Var2 = at1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    bw1 bw1Var2 = at1Var2.E;
                    i = ((e) bw1Var2).currentAccount;
                    SharedPreferences.Editor edit = kh7.s1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + bw1Var2.a(), 140).commit();
                    bw1Var2.Ad(true);
                    return;
                }
                int i3 = at1Var2.a;
                ncc nccVar = kh7.s1(i3).l4;
                Context context = at1Var2.getContext();
                hvb hvbVar2 = at1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 1, hvbVar2, context);
                n8 n8Var = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                jwb.h(lvb.G8, hvbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(at1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(at1Var2.getContext());
                scrollView.b = new um(350L, (View) scrollView, j63.h);
                LinearLayout linearLayout2 = new LinearLayout(at1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                b8 b8Var = new b8(0, at1Var2.d, at1Var2.getContext(), true, false);
                b8Var.j(ag6.M0(2131743549, null), 2131232416, null);
                long j = at1Var2.b;
                b8Var.setSubtext(dbc.A0(dbc.F0(nccVar.m(j), null, null)));
                b8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                b8 b8Var2 = new b8(0, at1Var2.d, at1Var2.getContext(), true, false);
                b8Var2.j(ag6.M0(2131753741, null), 2131231246, null);
                b8Var2.setOnClickListener(new gp1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(b8Var2);
                linearLayout.addView((View) scrollView, j0f.o(-1, 420));
                String str = (String) nccVar.e.get(Long.valueOf(j));
                dbc.F0(str, null, null);
                boolean[] zArr = at1Var2.r;
                String F0 = dbc.F0(str, zArr, null);
                String m = nccVar.m(j);
                ArrayList o = ncc.o(m);
                ArrayList n = ncc.n();
                linearLayout2.addView(new k8(at1Var2.getContext(), hvbVar2), j0f.o(-1, 8));
                b8Var.setOnClickListener(new ie(new y75(at1Var2, new boolean[1], m, linearLayout2, o, str, nccVar, n8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (nic.h(i3).p() && F0 != null) {
                    b8 b8Var3 = new b8(0, at1Var2.d, at1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = ag6.a0(null, null, 2131751314, F0);
                    } else {
                        a0 = ag6.a0(null, null, 2131751313, F0);
                    }
                    b8Var3.setMultiline(false);
                    b8Var3.j(ok5.b(a0, b8Var3.getTextView().getPaint()), 2131232076, null);
                    b8Var3.setOnClickListener(new vh(at1Var2, str, nccVar, F0, n8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var3);
                }
                b8 b8Var4 = new b8(0, at1Var2.d, at1Var2.getContext(), false, false);
                b8Var4.j(ag6.M0(2131749071, null), 2131232095, null);
                b8Var4.setOnClickListener(new d05(at1Var2, nccVar, n8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new k8(at1Var2.getContext(), hvbVar2), j0f.o(-1, 8));
                ya6 ya6Var = new ya6(at1Var2.getContext(), null);
                ya6Var.setPadding(pl.M(13.0f), pl.M(8.33f), pl.M(13.0f), pl.M(8.33f));
                ya6Var.setDisablePaddingsOffsetY(true);
                int i4 = lvb.j5;
                jwb.X(ya6Var, i4, hvbVar2);
                jwb.G(ya6Var, lvb.Xc, hvbVar2);
                ya6Var.setEmojiColor(lvb.v0(i4, hvbVar2));
                CharSequence concat = TextUtils.concat(pl.U2(ag6.M0(2131751983, null)), " ", pl.P2(ag6.M0(2131751982, null), -1, 2, new q0c(at1Var2, n8Var, (byte) 10), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new pm(5197252827247841976L, ya6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                ya6Var.setText(ok5.b(pl.I2(pl.I2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), ya6Var.getPaint()));
                int i5 = lvb.i6;
                fg0 Y = lvb.Y(lvb.v0(i5, hvbVar2), 0, 12);
                fwb M = jwb.M(i5);
                ya6Var.setBackground(Y);
                jwb.j(ya6Var, Y, null, M, hvbVar2);
                ya6Var.setOnClickListener(new npb(at1Var2, n8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ya6Var);
                n8Var.e = true;
                n8Var.c = (short) 220;
                n8Var.setOutsideTouchable(true);
                n8Var.setClippingEnabled(true);
                n8Var.setAnimationStyle(2131755192);
                n8Var.setFocusable(true);
                n8Var.setInputMethodMode(2);
                n8Var.setSoftInputMode(0);
                ImageView imageView2 = at1Var2.n;
                n8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - pl.M(8.0f));
            }
        });
        addView(imageView, j0f.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, hvb hvbVar) {
        ly0 h = io9.h(1, hvbVar, context, false);
        h.u0 = false;
        h.t0 = false;
        ly0[] ly0VarArr = new ly0[1];
        LinearLayout i = io9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(pl.M(150.0f));
        float M = pl.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, j0f.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, j0f.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, j0f.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder U2 = pl.U2(ag6.M0(2131751981, null));
        ofc[] ofcVarArr = (ofc[]) U2.getSpans(0, U2.length(), ofc.class);
        for (int i2 = 0; i2 < ofcVarArr.length; i2++) {
            U2.setSpan(new ForegroundColorSpan(-1), U2.getSpanStart(ofcVarArr[i2]), U2.getSpanEnd(ofcVarArr[i2]), U2.getSpanFlags(ofcVarArr[i2]));
        }
        textView.setText(U2);
        linearLayout.addView(textView, j0f.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, j0f.c(-2.0f, -1));
        i.addView(new b6(context, 2131231867, ag6.M0(2131751991, null), pl.P2(ag6.M0(2131751993, null), -1, 0, new a5b(ly0VarArr, context, (byte) 1), null), hvbVar), j0f.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232386, ag6.M0(2131751989, null), ag6.M0(2131751990, null), hvbVar), j0f.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231834, ag6.M0(2131751986, null), pl.P2(ag6.M0(2131751988, null), -1, 0, new a5b(ly0VarArr, context, (byte) 2), null), hvbVar), j0f.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        jwb.h(lvb.d7, hvbVar, view);
        i.addView(view, j0f.n(1.0f / pl.p, -1, 7, 24, 0, 24, 0));
        ya6 ya6Var = new ya6(context, null);
        ya6Var.setTextSize(1, 12.0f);
        jwb.X(ya6Var, lvb.y6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        ya6Var.setGravity(17);
        ya6Var.setText(pl.P2(ag6.M0(2131751985, null), -1, 0, new a5b(ly0VarArr, context, (byte) 3), null));
        ya6Var.setPadding(0, pl.M(18.0f), 0, pl.M(18.0f));
        ya6Var.setDisablePaddingsOffsetY(true);
        i.addView(ya6Var, j0f.t(-1, -2, 7, 32, 0, 32, 0));
        b61 i3 = wub.i(24, hvbVar, context, true);
        i3.setText(d2b.f2(ag6.M0(2131743484, null)));
        i3.setOnClickListener(new g5(ly0VarArr, (byte) 7));
        i.addView(i3, j0f.t(-1, 48, 7, 16, 0, 16, 16));
        h.N = i;
        ly0VarArr[0] = h;
        h.F();
        ly0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Ye));
        hashSet.add(Integer.valueOf(lvb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        ncc nccVar = kh7.s1(i2).l4;
        kh7 s1 = kh7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean B = nccVar.B(j);
        aj ajVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String F0 = dbc.F0((String) nccVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(F0)) {
                ajVar.setText(TextUtils.concat(spannableString, " ", ag6.a0(null, null, 2131745005, F0)));
            } else {
                ajVar.setText(TextUtils.concat(spannableString, " ", ag6.M0(2131745006, null)));
            }
        } else {
            String m = nccVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String F02 = dbc.F0(m, zArr, null);
            if (zArr[0]) {
                a0 = ag6.a0(null, null, 2131743548, F02);
            } else {
                a0 = ag6.a0(null, null, 2131743547, F02);
            }
            ajVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!nic.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = lvb.Ye;
        hvb hvbVar = this.d;
        int v0 = lvb.v0(i, hvbVar);
        int i2 = lvb.i6;
        int v02 = lvb.v0(i2, hvbVar);
        int i3 = lvb.Ue;
        int v03 = lvb.v0(i3, hvbVar);
        if (this.y && v0 == this.s && v02 == this.w && v03 == this.x) {
            return;
        }
        this.y = true;
        this.s = v0;
        this.w = v02;
        this.x = v03;
        int v04 = lvb.v0(i, hvbVar);
        aj ajVar = this.e;
        ajVar.setTextColor(v04);
        int v05 = lvb.v0(i, hvbVar) & 436207615;
        int M = pl.M(3.0f);
        ajVar.setBackground(lvb.W(pl.M(15.0f), v05, M, M, M, M));
        fg0 N = lvb.N(lvb.v0(i2, hvbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int v06 = lvb.v0(i3, hvbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(v06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(lvb.v0(i, hvbVar), mode));
    }
}
