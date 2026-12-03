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
public abstract class eac extends FrameLayout implements ptb {
    public final int a;
    public final long b;
    public final e c;
    public final stb d;
    public final aj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public eac(cw1 cw1Var, stb stbVar, Activity activity) {
        super(activity);
        final int currentAccount = cw1Var.getCurrentAccount();
        final long a = cw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = cw1Var;
        this.d = stbVar;
        aj ajVar = new aj(activity, true, true, false, (byte) 4);
        this.e = ajVar;
        ajVar.b(0.3f, 450L, k63.h);
        ajVar.setTextSize(pl.M(14.0f));
        ajVar.setTypeface(pl.o());
        ajVar.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        ajVar.setGravity(1);
        ajVar.setIgnoreRTL(!qf6.a0);
        ajVar.n = false;
        final bt1 bt1Var = (bt1) this;
        ajVar.setOnClickListener(new gya(bt1Var, (byte) 23));
        addView(ajVar, sye.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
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
                TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-a));
                boolean p = ygc.h(i2).p();
                bt1 bt1Var2 = bt1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    cw1 cw1Var2 = bt1Var2.E;
                    i = ((e) cw1Var2).currentAccount;
                    SharedPreferences.Editor edit = ah7.s1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + cw1Var2.a(), 140).commit();
                    cw1Var2.zd(true);
                    return;
                }
                int i3 = bt1Var2.a;
                zac zacVar = ah7.s1(i3).l4;
                Context context = bt1Var2.getContext();
                stb stbVar2 = bt1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232587, 1, stbVar2, context);
                m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                uub.h(wtb.G8, stbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(bt1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(bt1Var2.getContext());
                scrollView.b = new um(350L, (View) scrollView, k63.h);
                LinearLayout linearLayout2 = new LinearLayout(bt1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                a8 a8Var = new a8(0, bt1Var2.d, bt1Var2.getContext(), true, false);
                a8Var.j(qf6.M0(2131743592, null), 2131232416, null);
                long j = bt1Var2.b;
                a8Var.setSubtext(p9c.z0(p9c.E0(zacVar.l(j), null, null)));
                a8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(0, bt1Var2.d, bt1Var2.getContext(), true, false);
                a8Var2.j(qf6.M0(2131753741, null), 2131231246, null);
                a8Var2.setOnClickListener(new hp1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(a8Var2);
                linearLayout.addView((View) scrollView, sye.o(-1, 420));
                String str = (String) zacVar.e.get(Long.valueOf(j));
                p9c.E0(str, null, null);
                boolean[] zArr = bt1Var2.r;
                String E0 = p9c.E0(str, zArr, null);
                String l = zacVar.l(j);
                ArrayList n = zac.n(l);
                ArrayList m = zac.m();
                linearLayout2.addView(new j8(bt1Var2.getContext(), stbVar2), sye.o(-1, 8));
                a8Var.setOnClickListener(new ie(new q75(bt1Var2, new boolean[1], l, linearLayout2, n, str, zacVar, m8Var, m), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (ygc.h(i3).p() && E0 != null) {
                    a8 a8Var3 = new a8(0, bt1Var2.d, bt1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = qf6.a0(null, null, 2131751314, E0);
                    } else {
                        a0 = qf6.a0(null, null, 2131751313, E0);
                    }
                    a8Var3.setMultiline(false);
                    a8Var3.j(gk5.b(a0, a8Var3.getTextView().getPaint()), 2131232076, null);
                    a8Var3.setOnClickListener(new vh(bt1Var2, str, zacVar, E0, m8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                }
                a8 a8Var4 = new a8(0, bt1Var2.d, bt1Var2.getContext(), false, false);
                a8Var4.j(qf6.M0(2131749071, null), 2131232095, null);
                a8Var4.setOnClickListener(new vz4(bt1Var2, zacVar, m8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(bt1Var2.getContext(), stbVar2), sye.o(-1, 8));
                oa6 oa6Var = new oa6(bt1Var2.getContext(), null);
                oa6Var.setPadding(pl.M(13.0f), pl.M(8.33f), pl.M(13.0f), pl.M(8.33f));
                oa6Var.setDisablePaddingsOffsetY(true);
                int i4 = wtb.j5;
                uub.X(oa6Var, i4, stbVar2);
                uub.G(oa6Var, wtb.Xc, stbVar2);
                oa6Var.setEmojiColor(wtb.v0(i4, stbVar2));
                CharSequence concat = TextUtils.concat(pl.U2(qf6.M0(2131751983, null)), " ", pl.P2(qf6.M0(2131751982, null), -1, 2, new ieb(bt1Var2, m8Var, (byte) 29), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new pm(5197252827247841976L, oa6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                oa6Var.setText(gk5.b(pl.I2(pl.I2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), oa6Var.getPaint()));
                int i5 = wtb.i6;
                fg0 Y = wtb.Y(wtb.v0(i5, stbVar2), 0, 12);
                qub M = uub.M(i5);
                oa6Var.setBackground(Y);
                uub.j(oa6Var, Y, null, M, stbVar2);
                oa6Var.setOnClickListener(new aob(bt1Var2, m8Var, (byte) 7));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(oa6Var);
                m8Var.e = true;
                m8Var.c = (short) 220;
                m8Var.setOutsideTouchable(true);
                m8Var.setClippingEnabled(true);
                m8Var.setAnimationStyle(2131755192);
                m8Var.setFocusable(true);
                m8Var.setInputMethodMode(2);
                m8Var.setSoftInputMode(0);
                ImageView imageView2 = bt1Var2.n;
                m8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - pl.M(8.0f));
            }
        });
        addView(imageView, sye.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, stb stbVar) {
        ly0 g = ep9.g(1, stbVar, context, false);
        g.u0 = false;
        g.t0 = false;
        ly0[] ly0VarArr = new ly0[1];
        LinearLayout i = ep9.i(context, 1);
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
        frameLayout.addView(linearLayout, sye.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, sye.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, sye.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder U2 = pl.U2(qf6.M0(2131751981, null));
        zdc[] zdcVarArr = (zdc[]) U2.getSpans(0, U2.length(), zdc.class);
        for (int i2 = 0; i2 < zdcVarArr.length; i2++) {
            U2.setSpan(new ForegroundColorSpan(-1), U2.getSpanStart(zdcVarArr[i2]), U2.getSpanEnd(zdcVarArr[i2]), U2.getSpanFlags(zdcVarArr[i2]));
        }
        textView.setText(U2);
        linearLayout.addView(textView, sye.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        i.addView(frameLayout, sye.c(-2.0f, -1));
        i.addView(new b6(context, 2131231867, qf6.M0(2131751991, null), pl.P2(qf6.M0(2131751993, null), -1, 0, new o3b(ly0VarArr, context, (byte) 1), null), stbVar), sye.t(-1, -2, 49, 32, 16, 32, 16));
        i.addView(new b6(context, 2131232386, qf6.M0(2131751989, null), qf6.M0(2131751990, null), stbVar), sye.t(-1, -2, 49, 32, 0, 32, 16));
        i.addView(new b6(context, 2131231834, qf6.M0(2131751986, null), pl.P2(qf6.M0(2131751988, null), -1, 0, new o3b(ly0VarArr, context, (byte) 2), null), stbVar), sye.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        uub.h(wtb.d7, stbVar, view);
        i.addView(view, sye.n(1.0f / pl.p, -1, 7, 24, 0, 24, 0));
        oa6 oa6Var = new oa6(context, null);
        oa6Var.setTextSize(1, 12.0f);
        uub.X(oa6Var, wtb.y6, stbVar);
        uub.G(oa6Var, wtb.Xc, stbVar);
        oa6Var.setGravity(17);
        oa6Var.setText(pl.P2(qf6.M0(2131751985, null), -1, 0, new o3b(ly0VarArr, context, (byte) 3), null));
        oa6Var.setPadding(0, pl.M(18.0f), 0, pl.M(18.0f));
        oa6Var.setDisablePaddingsOffsetY(true);
        i.addView(oa6Var, sye.t(-1, -2, 7, 32, 0, 32, 0));
        b61 i3 = zzb.i(24, stbVar, context, true);
        i3.setText(q0b.f2(qf6.M0(2131743527, null)));
        i3.setOnClickListener(new g5(ly0VarArr, (byte) 7));
        i.addView(i3, sye.t(-1, 48, 7, 16, 0, 16, 16));
        g.N = i;
        ly0VarArr[0] = g;
        g.F();
        ly0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Ye));
        hashSet.add(Integer.valueOf(wtb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        zac zacVar = ah7.s1(i2).l4;
        ah7 s1 = ah7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean A = zacVar.A(j);
        aj ajVar = this.e;
        SpannableString spannableString = this.h;
        if (A) {
            String E0 = p9c.E0((String) zacVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(E0)) {
                ajVar.setText(TextUtils.concat(spannableString, " ", qf6.a0(null, null, 2131745046, E0)));
            } else {
                ajVar.setText(TextUtils.concat(spannableString, " ", qf6.M0(2131745047, null)));
            }
        } else {
            String l = zacVar.l(j);
            if (l == null) {
                l = "en";
            }
            boolean[] zArr = this.r;
            String E02 = p9c.E0(l, zArr, null);
            if (zArr[0]) {
                a0 = qf6.a0(null, null, 2131743591, E02);
            } else {
                a0 = qf6.a0(null, null, 2131743590, E02);
            }
            ajVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!ygc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = wtb.Ye;
        stb stbVar = this.d;
        int v0 = wtb.v0(i, stbVar);
        int i2 = wtb.i6;
        int v02 = wtb.v0(i2, stbVar);
        int i3 = wtb.Ue;
        int v03 = wtb.v0(i3, stbVar);
        if (this.y && v0 == this.s && v02 == this.w && v03 == this.x) {
            return;
        }
        this.y = true;
        this.s = v0;
        this.w = v02;
        this.x = v03;
        int v04 = wtb.v0(i, stbVar);
        aj ajVar = this.e;
        ajVar.setTextColor(v04);
        int v05 = wtb.v0(i, stbVar) & 436207615;
        int M = pl.M(3.0f);
        ajVar.setBackground(wtb.W(pl.M(15.0f), v05, M, M, M, M));
        fg0 N = wtb.N(wtb.v0(i2, stbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int v06 = wtb.v0(i3, stbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(v06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(wtb.v0(i, stbVar), mode));
    }
}
