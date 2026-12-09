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
public abstract class rcc extends FrameLayout implements fwb {
    public final int a;
    public final long b;
    public final e c;
    public final iwb d;
    public final mj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public rcc(kw1 kw1Var, iwb iwbVar, Activity activity) {
        super(activity);
        final int currentAccount = kw1Var.getCurrentAccount();
        final long a = kw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = kw1Var;
        this.d = iwbVar;
        mj mjVar = new mj(activity, true, true, false, (byte) 4);
        this.e = mjVar;
        mjVar.b(0.3f, 450L, t63.h);
        mjVar.setTextSize(bm.M(14.0f));
        mjVar.setTypeface(bm.o());
        mjVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        mjVar.setGravity(1);
        mjVar.setIgnoreRTL(!kh6.a0);
        mjVar.n = false;
        final lt1 lt1Var = (lt1) this;
        mjVar.setOnClickListener(new lra(lt1Var, (byte) 27));
        addView(mjVar, k1f.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232418).mutate();
        this.f = mutate;
        mutate.setBounds(0, bm.M(-6.0f), bm.M(20.0f), bm.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232247);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                String a0;
                int i;
                int i2 = currentAccount;
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-a));
                boolean p = njc.h(i2).p();
                lt1 lt1Var2 = lt1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    kw1 kw1Var2 = lt1Var2.E;
                    i = ((e) kw1Var2).currentAccount;
                    SharedPreferences.Editor edit = xi7.s1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + kw1Var2.a(), 140).commit();
                    kw1Var2.Bd(true);
                    return;
                }
                int i3 = lt1Var2.a;
                ndc ndcVar = xi7.s1(i3).l4;
                Context context = lt1Var2.getContext();
                iwb iwbVar2 = lt1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232593, 1, iwbVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                lxb.h(nwb.G8, iwbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(lt1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(lt1Var2.getContext());
                scrollView.b = new gn(350L, (View) scrollView, t63.h);
                LinearLayout linearLayout2 = new LinearLayout(lt1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, lt1Var2.d, lt1Var2.getContext(), true, false);
                c8Var.k(kh6.M0(2131743541, null), 2131232418, null);
                long j = lt1Var2.b;
                c8Var.setSubtext(dcc.A0(dcc.F0(ndcVar.m(j), null, null, false)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, lt1Var2.d, lt1Var2.getContext(), true, false);
                c8Var2.k(kh6.M0(2131753741, null), 2131231246, null);
                c8Var2.setOnClickListener(new qp1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, k1f.o(-1, 420));
                String str = (String) ndcVar.e.get(Long.valueOf(j));
                dcc.F0(str, null, null, false);
                boolean[] zArr = lt1Var2.r;
                String F0 = dcc.F0(str, zArr, null, false);
                String m = ndcVar.m(j);
                ArrayList o = ndc.o(m);
                ArrayList n = ndc.n();
                linearLayout2.addView(new l8(lt1Var2.getContext(), iwbVar2), k1f.o(-1, 8));
                c8Var.setOnClickListener(new ue(new j95(lt1Var2, new boolean[1], m, linearLayout2, o, str, ndcVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (njc.h(i3).p() && F0 != null) {
                    c8 c8Var3 = new c8(0, lt1Var2.d, lt1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = kh6.a0(null, null, 2131751315, F0);
                    } else {
                        a0 = kh6.a0(null, null, 2131751314, F0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(yl5.b(a0, c8Var3.getTextView().getPaint()), 2131232078, null);
                    c8Var3.setOnClickListener(new hi(lt1Var2, str, ndcVar, F0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, lt1Var2.d, lt1Var2.getContext(), false, false);
                c8Var4.k(kh6.M0(2131749063, null), 2131232097, null);
                c8Var4.setOnClickListener(new n15(lt1Var2, ndcVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(lt1Var2.getContext(), iwbVar2), k1f.o(-1, 8));
                ic6 ic6Var = new ic6(lt1Var2.getContext(), null);
                ic6Var.setPadding(bm.M(13.0f), bm.M(8.33f), bm.M(13.0f), bm.M(8.33f));
                ic6Var.setDisablePaddingsOffsetY(true);
                int i4 = nwb.j5;
                lxb.X(ic6Var, i4, iwbVar2);
                lxb.G(ic6Var, nwb.Xc, iwbVar2);
                ic6Var.setEmojiColor(nwb.w0(i4, iwbVar2));
                CharSequence concat = TextUtils.concat(bm.V2(kh6.M0(2131751984, null)), " ", bm.Q2(kh6.M0(2131751983, null), -1, 2, new rqb(lt1Var2, o8Var, (byte) 20), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new bn(5197252827247841976L, ic6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                ic6Var.setText(yl5.b(bm.J2(bm.J2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), ic6Var.getPaint()));
                int i5 = nwb.i6;
                pg0 Y = nwb.Y(nwb.w0(i5, iwbVar2), 0, 12);
                hxb M = lxb.M(i5);
                ic6Var.setBackground(Y);
                lxb.j(ic6Var, Y, null, M, iwbVar2);
                ic6Var.setOnClickListener(new ahb(lt1Var2, o8Var, (byte) 10));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ic6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(2131755192);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = lt1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - bm.M(8.0f));
            }
        });
        addView(imageView, k1f.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, iwb iwbVar) {
        vy0 h = op9.h(1, iwbVar, context, false);
        h.u0 = false;
        h.t0 = false;
        vy0[] vy0VarArr = new vy0[1];
        LinearLayout j = op9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(bm.M(150.0f));
        float M = bm.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, k1f.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, k1f.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, k1f.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder V2 = bm.V2(kh6.M0(2131751982, null));
        pgc[] pgcVarArr = (pgc[]) V2.getSpans(0, V2.length(), pgc.class);
        for (int i = 0; i < pgcVarArr.length; i++) {
            V2.setSpan(new ForegroundColorSpan(-1), V2.getSpanStart(pgcVarArr[i]), V2.getSpanEnd(pgcVarArr[i]), V2.getSpanFlags(pgcVarArr[i]));
        }
        textView.setText(V2);
        linearLayout.addView(textView, k1f.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, k1f.c(-2.0f, -1));
        j.addView(new b6(context, 2131231868, kh6.M0(2131751992, null), bm.Q2(kh6.M0(2131751994, null), -1, 0, new e6b(vy0VarArr, context, (byte) 1), null), iwbVar), k1f.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, 2131232388, kh6.M0(2131751990, null), kh6.M0(2131751991, null), iwbVar), k1f.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, 2131231835, kh6.M0(2131751987, null), bm.Q2(kh6.M0(2131751989, null), -1, 0, new e6b(vy0VarArr, context, (byte) 2), null), iwbVar), k1f.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        lxb.h(nwb.d7, iwbVar, view);
        j.addView(view, k1f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
        ic6 ic6Var = new ic6(context, null);
        ic6Var.setTextSize(1, 12.0f);
        lxb.X(ic6Var, nwb.y6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        ic6Var.setGravity(17);
        ic6Var.setText(bm.Q2(kh6.M0(2131751986, null), -1, 0, new e6b(vy0VarArr, context, (byte) 3), null));
        ic6Var.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        ic6Var.setDisablePaddingsOffsetY(true);
        j.addView(ic6Var, k1f.t(-1, -2, 7, 32, 0, 32, 0));
        l61 i2 = kwb.i(24, iwbVar, context, true);
        i2.setText(h3b.f2(kh6.M0(2131743476, null)));
        i2.setOnClickListener(new g5(vy0VarArr, (byte) 7));
        j.addView(i2, k1f.t(-1, 48, 7, 16, 0, 16, 16));
        h.N = j;
        vy0VarArr[0] = h;
        h.G();
        vy0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Ye));
        hashSet.add(Integer.valueOf(nwb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        ndc ndcVar = xi7.s1(i2).l4;
        xi7 s1 = xi7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean B = ndcVar.B(j);
        mj mjVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String F0 = dcc.F0((String) ndcVar.e.get(Long.valueOf(j)), null, null, false);
            if (!TextUtils.isEmpty(F0)) {
                mjVar.setText(TextUtils.concat(spannableString, " ", kh6.a0(null, null, 2131744997, F0)));
            } else {
                mjVar.setText(TextUtils.concat(spannableString, " ", kh6.M0(2131744998, null)));
            }
        } else {
            String m = ndcVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String F02 = dcc.F0(m, zArr, null, false);
            if (zArr[0]) {
                a0 = kh6.a0(null, null, 2131743540, F02);
            } else {
                a0 = kh6.a0(null, null, 2131743539, F02);
            }
            mjVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!njc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
            i = 2131232106;
        } else {
            i = 2131232247;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = nwb.Ye;
        iwb iwbVar = this.d;
        int w0 = nwb.w0(i, iwbVar);
        int i2 = nwb.i6;
        int w02 = nwb.w0(i2, iwbVar);
        int i3 = nwb.Ue;
        int w03 = nwb.w0(i3, iwbVar);
        if (this.y && w0 == this.s && w02 == this.w && w03 == this.x) {
            return;
        }
        this.y = true;
        this.s = w0;
        this.w = w02;
        this.x = w03;
        int w04 = nwb.w0(i, iwbVar);
        mj mjVar = this.e;
        mjVar.setTextColor(w04);
        int w05 = nwb.w0(i, iwbVar) & 436207615;
        int M = bm.M(3.0f);
        mjVar.setBackground(nwb.W(bm.M(15.0f), w05, M, M, M, M));
        pg0 N = nwb.N(nwb.w0(i2, iwbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int w06 = nwb.w0(i3, iwbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(w06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(nwb.w0(i, iwbVar), mode));
    }
}
