package defpackage;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.opengl.Matrix;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class l1b extends FrameLayout {
    public final b1b[] E;
    public final tm F;
    public final c1b G;
    public final LinearLayout H;
    public final ao I;
    public final ao J;
    public final g99 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public q15[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public uk5 U;
    public final int[] V;
    public final int[] W;
    public final nvb a;
    public int a0;
    public final k1b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final ku[] d;
    public String d0;
    public final ku e;
    public ArrayList e0;
    public final h1b f;
    public hkc f0;
    public fkc g0;
    public final f1b h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public g99 m0;
    public final j1b[] n;
    public SpannableStringBuilder n0;
    public final hxa r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final b1b[] y;

    public l1b(Context context, nvb nvbVar) {
        super(context);
        ku[] kuVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{svb.r1(0.08f, -1), svb.r1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = nvbVar;
        k1b k1bVar = new k1b();
        this.b = k1bVar;
        Drawable e = f10.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        k1bVar.g = e;
        setBackground(k1bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, n0f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232526);
        imageView.setBackground(new z1b(ul.M(24.0f), svb.r1(0.08f, -1)));
        frameLayout.addView(imageView, n0f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new a1b(this, (byte) 0));
        b7f.a(imageView);
        ImageView k = xg4.k(context, 2131232104);
        k.setBackground(new z1b(ul.M(24.0f), svb.r1(0.08f, -1)));
        frameLayout.addView(k, n0f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new a1b(this, (byte) 1));
        b7f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(fg6.M0(2131749697, null));
        addView(textView, n0f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, n0f.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, n0f.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, n0f.e(-1, -1, 119));
        hxa hxaVar = new hxa(context);
        this.r = hxaVar;
        hxaVar.setGravity(17);
        hxaVar.setTextSize(1, 13.0f);
        hxaVar.setTextColor(-1);
        frameLayout2.addView(hxaVar, n0f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        n63 n63Var = n63.h;
        layoutTransition.setInterpolator(2, n63Var);
        layoutTransition.setInterpolator(3, n63Var);
        layoutTransition.setInterpolator(0, n63Var);
        layoutTransition.setInterpolator(1, n63Var);
        layoutTransition.setInterpolator(4, n63Var);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        LayoutTransition layoutTransition2 = new LayoutTransition();
        layoutTransition2.setDuration(2, 320L);
        layoutTransition2.setDuration(3, 320L);
        layoutTransition2.setDuration(0, 320L);
        layoutTransition2.setDuration(1, 320L);
        layoutTransition2.setDuration(4, 320L);
        layoutTransition2.setInterpolator(2, n63Var);
        layoutTransition2.setInterpolator(3, n63Var);
        layoutTransition2.setInterpolator(0, n63Var);
        layoutTransition2.setInterpolator(1, n63Var);
        layoutTransition2.setInterpolator(4, n63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new b1b[4];
        this.E = new b1b[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            b1b[] b1bVarArr = this.y;
            b1b b1bVar = new b1b(context);
            b1bVarArr[i3] = b1bVar;
            linearLayout3.addView(b1bVar, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new a1b(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            b1b[] b1bVarArr2 = this.E;
            b1b b1bVar2 = new b1b(context);
            b1bVarArr2[i4] = b1bVar2;
            linearLayout4.addView(b1bVar2, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new a1b(this, (byte) 3));
        }
        this.n = new j1b[4];
        this.d = new ku[6];
        int i5 = 0;
        while (true) {
            kuVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            ku kuVar = new ku(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new z1b(ul.M(24.0f), svb.r1(0.08f, -1)));
            kuVar.addView(frameLayout5, n0f.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            gf0 gf0Var = new gf0(context);
            gf0Var.setImageResource(2131231612);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            gf0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(gf0Var, n0f.e(i, i, 17));
            if (z) {
                gf0Var.setTranslationX(ul.M(-4.0f));
                g1b g1bVar = new g1b(context);
                kuVar.c = g1bVar;
                g1bVar.e = ul.M(37.0f);
                g1bVar.a.setStrokeWidth(ul.O(4.66f));
                frameLayout5.addView(g1bVar, n0f.e(90, 90, 17));
                ao aoVar = new ao(context, false, false, false);
                kuVar.b = aoVar;
                aoVar.getDrawable().r(false, true);
                aoVar.setTypeface(ul.o());
                aoVar.setTextColor(-1);
                aoVar.setTextSize(ul.M(14.0f));
                aoVar.setGravity(17);
                aoVar.setText("0%");
                frameLayout5.addView(aoVar, n0f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            kuVarArr[i5] = kuVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = kuVarArr[5];
        h1b h1bVar = new h1b(context);
        this.f = h1bVar;
        h1bVar.setVisibility(8);
        h1bVar.setAlpha(0.0f);
        addView(h1bVar, n0f.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        f1b f1bVar = new f1b(context, this.d);
        this.h = f1bVar;
        addView(f1bVar, n0f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        tm tmVar = new tm(context);
        this.F = tmVar;
        tmVar.setTextSize(1, 12.0f);
        tmVar.setTypeface(ul.o());
        tmVar.setText(ul.G2(fg6.M0(2131749693, null), false, ul.M(1.0f), ul.M(1.0f)));
        tmVar.setPadding(ul.M(9.0f), 0, ul.M(9.0f), 0);
        tmVar.setGravity(17);
        tmVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        tmVar.setAlpha(f);
        tmVar.setBackground(new z1b(ul.M(14.0f), svb.r1(0.08f, -1)));
        b7f.b(tmVar, 0.02f, 1.2f);
        this.R.addView(tmVar, n0f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        tmVar.setOnClickListener(new x39(this, nvbVar, (byte) 22));
        this.R.addView(this.w, n0f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, n0f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        c1b c1bVar = new c1b();
        this.G = c1bVar;
        linearLayout5.setBackground(c1bVar);
        c1bVar.a(svb.r1(0.08f, -1), svb.r1(0.08f, -1));
        b7f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, n0f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new a1b(this, (byte) 4));
        ao aoVar2 = new ao(context, false, false, false);
        this.I = aoVar2;
        aoVar2.setTypeface(ul.o());
        aoVar2.setGravity(17);
        aoVar2.setTextColor(svb.r1(0.75f, -1));
        aoVar2.setText(fg6.M0(2131749736, null));
        aoVar2.setTextSize(ul.M(14.0f));
        linearLayout5.addView(aoVar2, n0f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        ao aoVar3 = new ao(context, false, false, false);
        this.J = aoVar3;
        aoVar3.getDrawable().r(true, false);
        aoVar3.setGravity(17);
        aoVar3.setTextColor(svb.r1(0.75f, -1));
        aoVar3.setText(ul.U2(fg6.a0(null, null, 2131749705, "0%")));
        aoVar3.setTextSize(ul.M(12.0f));
        linearLayout5.addView(aoVar3, n0f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624037, 30, 30, null);
        linearLayout6.addView((View) imageView2, n0f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(ul.o());
        textView2.setGravity(17);
        textView2.setText(fg6.M0(2131749713, null));
        linearLayout6.addView(textView2, n0f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, n0f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(svb.r1(0.5f, -1));
        textView3.setTypeface(ul.o());
        textView3.setGravity(17);
        TextView l = er8.l(this.S, textView3, n0f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(ul.o());
        l.setGravity(17);
        l.setPadding(ul.M(9.0f), 0, ul.M(9.0f), 0);
        l.setBackground(new z1b(ul.M(14.0f), svb.r1(0.08f, -1)));
        TextView l2 = er8.l(this.S, l, n0f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(svb.r1(0.5f, -1));
        to9.q(l2, 17, null, 2131749714);
        TextView l3 = er8.l(this.S, l2, n0f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(fg6.M0(2131749727, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(ul.o());
        l3.setGravity(17);
        TextView l4 = er8.l(this.T, l3, n0f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, n0f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, n0f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        j1b[] j1bVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            j1bVarArr = this.n;
            if (i2 >= j1bVarArr.length) {
                break;
            }
            j1b j1bVar = j1bVarArr[i2];
            if (j1bVar != null) {
                ul.D2(j1bVar);
            }
            i2++;
        }
        f1b f1bVar = this.h;
        View[] viewArr = f1bVar.a;
        e1b e1bVar = f1bVar.I;
        if (e1bVar != null) {
            e1bVar.e = true;
            e1bVar.l = false;
            e1bVar.a.I = null;
            f1bVar.I = null;
        }
        ValueAnimator valueAnimator = f1bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            f1bVar.H = null;
        }
        f1bVar.G = -1;
        f1bVar.F = 0.0f;
        f1bVar.w.clear();
        f1bVar.x.clear();
        f1bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            f1bVar.E[i3] = 0.0f;
        }
        f1bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            f1bVar.addView(viewArr[i4], n0f.e(108, 108, 17));
        }
        Matrix.setIdentityM(f1bVar.c, 0);
        f1bVar.e = 0.0f;
        f1bVar.d = 0.0f;
        f1bVar.f = true;
        j1b j1bVar2 = new j1b(getContext());
        j1bVarArr[0] = j1bVar2;
        addView(j1bVar2, n0f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        j1b j1bVar3 = new j1b(getContext());
        j1bVarArr[1] = j1bVar3;
        addView(j1bVar3, n0f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        j1b j1bVar4 = new j1b(getContext());
        j1bVarArr[2] = j1bVar4;
        addView(j1bVar4, n0f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        j1b j1bVar5 = new j1b(getContext());
        j1bVarArr[3] = j1bVar5;
        addView(j1bVar5, n0f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < j1bVarArr.length; i5++) {
            b7f.a(j1bVarArr[i5]);
            j1bVarArr[i5].setClickable(true);
            j1bVarArr[i5].setOnClickListener(new a1b(this, (byte) 5));
        }
        d(false);
        this.i0 = false;
        FrameLayout frameLayout = this.R;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.H;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.S;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.T;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.Q;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        if (this.s) {
            f = 0.0f;
        } else if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        this.F.setAlpha(f);
        h1b h1bVar = this.f;
        h1bVar.setVisibility(8);
        h1bVar.setAlpha(0.0f);
        String M0 = fg6.M0(2131749736, null);
        ao aoVar = this.I;
        aoVar.setText(M0);
        aoVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        mz4.c(i).j(j, new mo1(this, j, j, (byte) 2));
    }

    public final void b(b1b b1bVar) {
        if (b1bVar.d != null) {
            c(b1bVar, ul.U2(fg6.G(Math.round(b1bVar.f * 100.0f), "GiftCraftBackdropChance", b1bVar.d.name)));
        } else if (b1bVar.e != null) {
            c(b1bVar, ul.U2(fg6.G(Math.round(b1bVar.f * 100.0f), "GiftCraftSymbolChance", b1bVar.e.name)));
        }
    }

    public final void c(b1b b1bVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        uk5 uk5Var = this.U;
        View view = null;
        if (uk5Var != null) {
            uk5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (b1bVar.getParent() instanceof View) {
                view = (View) b1bVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = b1bVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = b1bVar.getY() + f2;
            uk5 uk5Var2 = new uk5(getContext(), 3);
            this.U = uk5Var2;
            uk5Var2.q(true);
            this.U.u(spannableStringBuilder);
            uk5 uk5Var3 = this.U;
            uk5Var3.h = uk5.a(uk5Var3.getText(), this.U.getTextPaint());
            uk5 uk5Var4 = this.U;
            uk5Var4.L = Layout.Alignment.ALIGN_CENTER;
            uk5Var4.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
            addView(this.U, n0f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - ul.M(100.0f));
            this.U.p(0.0f, ((b1bVar.getWidth() / 2.0f) + x) - ul.M(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l1b.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            j1b[] j1bVarArr = this.n;
            if (i >= j1bVarArr.length) {
                return null;
            }
            j1b j1bVar = j1bVarArr[i];
            if (j1bVar != null) {
                TL_stars.StarGift starGift2 = j1bVar.h;
                if (starGift2 != null) {
                    starGift = starGift2;
                } else {
                    starGift = null;
                }
                if (starGift != null) {
                    if (starGift2 == null) {
                        return null;
                    }
                    return starGift2;
                }
            }
            i++;
        }
    }

    public int getGiftsSelectedCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            j1b[] j1bVarArr = this.n;
            if (i < j1bVarArr.length) {
                j1b j1bVar = j1bVarArr[i];
                if (j1bVar != null) {
                    TL_stars.StarGift starGift = j1bVar.h;
                    if (starGift == null) {
                        starGift = null;
                    }
                    if (starGift != null) {
                        i2++;
                    }
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public int getGiftsSuccessChance() {
        TL_stars.StarGift starGift;
        int i = 0;
        int i2 = 0;
        while (true) {
            j1b[] j1bVarArr = this.n;
            if (i < j1bVarArr.length) {
                j1b j1bVar = j1bVarArr[i];
                if (j1bVar != null) {
                    TL_stars.StarGift starGift2 = j1bVar.h;
                    if (starGift2 != null) {
                        starGift = starGift2;
                    } else {
                        starGift = null;
                    }
                    if (starGift != null) {
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        i2 += starGift2.craft_chance_permille;
                    }
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setOnAddGift(fkc fkcVar) {
        this.g0 = fkcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(hkc hkcVar) {
        this.f0 = hkcVar;
    }
}
