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
public final class g2b extends FrameLayout {
    public final w1b[] E;
    public final an F;
    public final x1b G;
    public final LinearLayout H;
    public final io I;
    public final io J;
    public final la9 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public u25[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public yl5 U;
    public final int[] V;
    public final int[] W;
    public final iwb a;
    public int a0;
    public final f2b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final pu[] d;
    public String d0;
    public final pu e;
    public ArrayList e0;
    public final c2b f;
    public blc f0;
    public zkc g0;
    public final a2b h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public la9 m0;
    public final e2b[] n;
    public SpannableStringBuilder n0;
    public final dya r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final w1b[] y;

    public g2b(Context context, iwb iwbVar) {
        super(context);
        pu[] puVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{nwb.r1(0.08f, -1), nwb.r1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = iwbVar;
        f2b f2bVar = new f2b();
        this.b = f2bVar;
        Drawable e = k10.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        f2bVar.g = e;
        setBackground(f2bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, k1f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232528);
        imageView.setBackground(new u2b(bm.M(24.0f), nwb.r1(0.08f, -1)));
        frameLayout.addView(imageView, k1f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new v1b(this, (byte) 0));
        w7f.a(imageView);
        ImageView k = bh4.k(context, 2131232106);
        k.setBackground(new u2b(bm.M(24.0f), nwb.r1(0.08f, -1)));
        frameLayout.addView(k, k1f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new v1b(this, (byte) 1));
        w7f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(kh6.M0(2131749698, null));
        addView(textView, k1f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, k1f.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, k1f.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, k1f.e(-1, -1, 119));
        dya dyaVar = new dya(context);
        this.r = dyaVar;
        dyaVar.setGravity(17);
        dyaVar.setTextSize(1, 13.0f);
        dyaVar.setTextColor(-1);
        frameLayout2.addView(dyaVar, k1f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        t63 t63Var = t63.h;
        layoutTransition.setInterpolator(2, t63Var);
        layoutTransition.setInterpolator(3, t63Var);
        layoutTransition.setInterpolator(0, t63Var);
        layoutTransition.setInterpolator(1, t63Var);
        layoutTransition.setInterpolator(4, t63Var);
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
        layoutTransition2.setInterpolator(2, t63Var);
        layoutTransition2.setInterpolator(3, t63Var);
        layoutTransition2.setInterpolator(0, t63Var);
        layoutTransition2.setInterpolator(1, t63Var);
        layoutTransition2.setInterpolator(4, t63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new w1b[4];
        this.E = new w1b[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            w1b[] w1bVarArr = this.y;
            w1b w1bVar = new w1b(context);
            w1bVarArr[i3] = w1bVar;
            linearLayout3.addView(w1bVar, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new v1b(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            w1b[] w1bVarArr2 = this.E;
            w1b w1bVar2 = new w1b(context);
            w1bVarArr2[i4] = w1bVar2;
            linearLayout4.addView(w1bVar2, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new v1b(this, (byte) 3));
        }
        this.n = new e2b[4];
        this.d = new pu[6];
        int i5 = 0;
        while (true) {
            puVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            pu puVar = new pu(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new u2b(bm.M(24.0f), nwb.r1(0.08f, -1)));
            puVar.addView(frameLayout5, k1f.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            lf0 lf0Var = new lf0(context);
            lf0Var.setImageResource(2131231612);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            lf0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(lf0Var, k1f.e(i, i, 17));
            if (z) {
                lf0Var.setTranslationX(bm.M(-4.0f));
                b2b b2bVar = new b2b(context);
                puVar.c = b2bVar;
                b2bVar.e = bm.M(37.0f);
                b2bVar.a.setStrokeWidth(bm.O(4.66f));
                frameLayout5.addView(b2bVar, k1f.e(90, 90, 17));
                io ioVar = new io(context, false, false, false);
                puVar.b = ioVar;
                ioVar.getDrawable().r(false, true);
                ioVar.setTypeface(bm.o());
                ioVar.setTextColor(-1);
                ioVar.setTextSize(bm.M(14.0f));
                ioVar.setGravity(17);
                ioVar.setText("0%");
                frameLayout5.addView(ioVar, k1f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            puVarArr[i5] = puVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = puVarArr[5];
        c2b c2bVar = new c2b(context);
        this.f = c2bVar;
        c2bVar.setVisibility(8);
        c2bVar.setAlpha(0.0f);
        addView(c2bVar, k1f.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        a2b a2bVar = new a2b(context, this.d);
        this.h = a2bVar;
        addView(a2bVar, k1f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.F = anVar;
        anVar.setTextSize(1, 12.0f);
        anVar.setTypeface(bm.o());
        anVar.setText(bm.H2(kh6.M0(2131749694, null), false, bm.M(1.0f), bm.M(1.0f)));
        anVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        anVar.setGravity(17);
        anVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        anVar.setAlpha(f);
        anVar.setBackground(new u2b(bm.M(14.0f), nwb.r1(0.08f, -1)));
        w7f.b(anVar, 0.02f, 1.2f);
        this.R.addView(anVar, k1f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        anVar.setOnClickListener(new px8(this, iwbVar, (byte) 24));
        this.R.addView(this.w, k1f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, k1f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        x1b x1bVar = new x1b();
        this.G = x1bVar;
        linearLayout5.setBackground(x1bVar);
        x1bVar.a(nwb.r1(0.08f, -1), nwb.r1(0.08f, -1));
        w7f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, k1f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new v1b(this, (byte) 4));
        io ioVar2 = new io(context, false, false, false);
        this.I = ioVar2;
        ioVar2.setTypeface(bm.o());
        ioVar2.setGravity(17);
        ioVar2.setTextColor(nwb.r1(0.75f, -1));
        ioVar2.setText(kh6.M0(2131749737, null));
        ioVar2.setTextSize(bm.M(14.0f));
        linearLayout5.addView(ioVar2, k1f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        io ioVar3 = new io(context, false, false, false);
        this.J = ioVar3;
        ioVar3.getDrawable().r(true, false);
        ioVar3.setGravity(17);
        ioVar3.setTextColor(nwb.r1(0.75f, -1));
        ioVar3.setText(bm.V2(kh6.a0(null, null, 2131749706, "0%")));
        ioVar3.setTextSize(bm.M(12.0f));
        linearLayout5.addView(ioVar3, k1f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624037, 30, 30, null);
        linearLayout6.addView((View) imageView2, k1f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setText(kh6.M0(2131749714, null));
        linearLayout6.addView(textView2, k1f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, k1f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(nwb.r1(0.5f, -1));
        textView3.setTypeface(bm.o());
        textView3.setGravity(17);
        TextView l = js8.l(this.S, textView3, k1f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setGravity(17);
        l.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        l.setBackground(new u2b(bm.M(14.0f), nwb.r1(0.08f, -1)));
        TextView l2 = js8.l(this.S, l, k1f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(nwb.r1(0.5f, -1));
        op9.q(l2, 17, null, 2131749715);
        TextView l3 = js8.l(this.S, l2, k1f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(kh6.M0(2131749728, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(bm.o());
        l3.setGravity(17);
        TextView l4 = js8.l(this.T, l3, k1f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, k1f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, k1f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        e2b[] e2bVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            e2bVarArr = this.n;
            if (i2 >= e2bVarArr.length) {
                break;
            }
            e2b e2bVar = e2bVarArr[i2];
            if (e2bVar != null) {
                bm.E2(e2bVar);
            }
            i2++;
        }
        a2b a2bVar = this.h;
        View[] viewArr = a2bVar.a;
        z1b z1bVar = a2bVar.I;
        if (z1bVar != null) {
            z1bVar.e = true;
            z1bVar.l = false;
            z1bVar.a.I = null;
            a2bVar.I = null;
        }
        ValueAnimator valueAnimator = a2bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            a2bVar.H = null;
        }
        a2bVar.G = -1;
        a2bVar.F = 0.0f;
        a2bVar.w.clear();
        a2bVar.x.clear();
        a2bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            a2bVar.E[i3] = 0.0f;
        }
        a2bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            a2bVar.addView(viewArr[i4], k1f.e(108, 108, 17));
        }
        Matrix.setIdentityM(a2bVar.c, 0);
        a2bVar.e = 0.0f;
        a2bVar.d = 0.0f;
        a2bVar.f = true;
        e2b e2bVar2 = new e2b(getContext());
        e2bVarArr[0] = e2bVar2;
        addView(e2bVar2, k1f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        e2b e2bVar3 = new e2b(getContext());
        e2bVarArr[1] = e2bVar3;
        addView(e2bVar3, k1f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        e2b e2bVar4 = new e2b(getContext());
        e2bVarArr[2] = e2bVar4;
        addView(e2bVar4, k1f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        e2b e2bVar5 = new e2b(getContext());
        e2bVarArr[3] = e2bVar5;
        addView(e2bVar5, k1f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < e2bVarArr.length; i5++) {
            w7f.a(e2bVarArr[i5]);
            e2bVarArr[i5].setClickable(true);
            e2bVarArr[i5].setOnClickListener(new v1b(this, (byte) 5));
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
        c2b c2bVar = this.f;
        c2bVar.setVisibility(8);
        c2bVar.setAlpha(0.0f);
        String M0 = kh6.M0(2131749737, null);
        io ioVar = this.I;
        ioVar.setText(M0);
        ioVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        qz4.c(i).j(j, new ro1(this, j, j, (byte) 2));
    }

    public final void b(w1b w1bVar) {
        if (w1bVar.d != null) {
            c(w1bVar, bm.V2(kh6.G(Math.round(w1bVar.f * 100.0f), "GiftCraftBackdropChance", w1bVar.d.name)));
        } else if (w1bVar.e != null) {
            c(w1bVar, bm.V2(kh6.G(Math.round(w1bVar.f * 100.0f), "GiftCraftSymbolChance", w1bVar.e.name)));
        }
    }

    public final void c(w1b w1bVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        yl5 yl5Var = this.U;
        View view = null;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (w1bVar.getParent() instanceof View) {
                view = (View) w1bVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = w1bVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = w1bVar.getY() + f2;
            yl5 yl5Var2 = new yl5(getContext(), 3);
            this.U = yl5Var2;
            yl5Var2.q(true);
            this.U.u(spannableStringBuilder);
            yl5 yl5Var3 = this.U;
            yl5Var3.h = yl5.a(yl5Var3.getText(), this.U.getTextPaint());
            yl5 yl5Var4 = this.U;
            yl5Var4.L = Layout.Alignment.ALIGN_CENTER;
            yl5Var4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
            addView(this.U, k1f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - bm.M(100.0f));
            this.U.p(0.0f, ((w1bVar.getWidth() / 2.0f) + x) - bm.M(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g2b.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            e2b[] e2bVarArr = this.n;
            if (i >= e2bVarArr.length) {
                return null;
            }
            e2b e2bVar = e2bVarArr[i];
            if (e2bVar != null) {
                TL_stars.StarGift starGift2 = e2bVar.h;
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
            e2b[] e2bVarArr = this.n;
            if (i < e2bVarArr.length) {
                e2b e2bVar = e2bVarArr[i];
                if (e2bVar != null) {
                    TL_stars.StarGift starGift = e2bVar.h;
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
            e2b[] e2bVarArr = this.n;
            if (i < e2bVarArr.length) {
                e2b e2bVar = e2bVarArr[i];
                if (e2bVar != null) {
                    TL_stars.StarGift starGift2 = e2bVar.h;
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

    public void setOnAddGift(zkc zkcVar) {
        this.g0 = zkcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(blc blcVar) {
        this.f0 = blcVar;
    }
}
