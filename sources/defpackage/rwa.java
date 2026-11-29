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
public final class rwa extends FrameLayout {
    public final hwa[] E;
    public final gn F;
    public final iwa G;
    public final LinearLayout H;
    public final jo I;
    public final jo J;
    public final t49 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public lz4[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public ei5 U;
    public final int[] V;
    public final int[] W;
    public final wqb a;
    public int a0;
    public final qwa b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final su[] d;
    public String d0;
    public final su e;
    public ArrayList e0;
    public final nwa f;
    public mfc f0;
    public kfc g0;
    public final lwa h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public t49 m0;
    public final pwa[] n;
    public SpannableStringBuilder n0;
    public final osa r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final hwa[] y;

    public rwa(Context context, wqb wqbVar) {
        super(context);
        su[] suVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{brb.p1(0.08f, -1), brb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = wqbVar;
        qwa qwaVar = new qwa();
        this.b = qwaVar;
        Drawable e = b10.e(context, 2131231114);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        qwaVar.g = e;
        setBackground(qwaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, dve.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232519);
        imageView.setBackground(new fxa(hm.L(24.0f), brb.p1(0.08f, -1)));
        frameLayout.addView(imageView, dve.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new fwa(this, (byte) 0));
        s1f.a(imageView);
        ImageView k = te4.k(context, 2131232102);
        k.setBackground(new fxa(hm.L(24.0f), brb.p1(0.08f, -1)));
        frameLayout.addView(k, dve.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new fwa(this, (byte) 1));
        s1f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(nd6.M0(2131749672, null));
        addView(textView, dve.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, dve.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, dve.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, dve.e(-1, -1, 119));
        osa osaVar = new osa(context);
        this.r = osaVar;
        osaVar.setGravity(17);
        osaVar.setTextSize(1, 13.0f);
        osaVar.setTextColor(-1);
        frameLayout2.addView(osaVar, dve.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        r53 r53Var = r53.h;
        layoutTransition.setInterpolator(2, r53Var);
        layoutTransition.setInterpolator(3, r53Var);
        layoutTransition.setInterpolator(0, r53Var);
        layoutTransition.setInterpolator(1, r53Var);
        layoutTransition.setInterpolator(4, r53Var);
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
        layoutTransition2.setInterpolator(2, r53Var);
        layoutTransition2.setInterpolator(3, r53Var);
        layoutTransition2.setInterpolator(0, r53Var);
        layoutTransition2.setInterpolator(1, r53Var);
        layoutTransition2.setInterpolator(4, r53Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new hwa[4];
        this.E = new hwa[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            hwa[] hwaVarArr = this.y;
            hwa hwaVar = new hwa(context);
            hwaVarArr[i3] = hwaVar;
            linearLayout3.addView(hwaVar, dve.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new fwa(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            hwa[] hwaVarArr2 = this.E;
            hwa hwaVar2 = new hwa(context);
            hwaVarArr2[i4] = hwaVar2;
            linearLayout4.addView(hwaVar2, dve.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new fwa(this, (byte) 3));
        }
        this.n = new pwa[4];
        this.d = new su[6];
        int i5 = 0;
        while (true) {
            suVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            su suVar = new su(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new fxa(hm.L(24.0f), brb.p1(0.08f, -1)));
            suVar.addView(frameLayout5, dve.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            df0 df0Var = new df0(context);
            df0Var.setImageResource(2131231610);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            df0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(df0Var, dve.e(i, i, 17));
            if (z) {
                df0Var.setTranslationX(hm.L(-4.0f));
                mwa mwaVar = new mwa(context);
                suVar.c = mwaVar;
                mwaVar.e = hm.L(37.0f);
                mwaVar.a.setStrokeWidth(hm.N(4.66f));
                frameLayout5.addView(mwaVar, dve.e(90, 90, 17));
                jo joVar = new jo(context, false, false, false);
                suVar.b = joVar;
                joVar.getDrawable().r(false, true);
                joVar.setTypeface(hm.o());
                joVar.setTextColor(-1);
                joVar.setTextSize(hm.L(14.0f));
                joVar.setGravity(17);
                joVar.setText("0%");
                frameLayout5.addView(joVar, dve.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            suVarArr[i5] = suVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = suVarArr[5];
        nwa nwaVar = new nwa(context);
        this.f = nwaVar;
        nwaVar.setVisibility(8);
        nwaVar.setAlpha(0.0f);
        addView(nwaVar, dve.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        lwa lwaVar = new lwa(context, this.d);
        this.h = lwaVar;
        addView(lwaVar, dve.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        gn gnVar = new gn(context);
        this.F = gnVar;
        gnVar.setTextSize(1, 12.0f);
        gnVar.setTypeface(hm.o());
        gnVar.setText(hm.E2(nd6.M0(2131749668, null), false, hm.L(1.0f), hm.L(1.0f)));
        gnVar.setPadding(hm.L(9.0f), 0, hm.L(9.0f), 0);
        gnVar.setGravity(17);
        gnVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        gnVar.setAlpha(f);
        gnVar.setBackground(new fxa(hm.L(14.0f), brb.p1(0.08f, -1)));
        s1f.b(gnVar, 0.02f, 1.2f);
        this.R.addView(gnVar, dve.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        gnVar.setOnClickListener(new y09(this, wqbVar, (byte) 19));
        this.R.addView(this.w, dve.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, dve.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        iwa iwaVar = new iwa();
        this.G = iwaVar;
        linearLayout5.setBackground(iwaVar);
        iwaVar.a(brb.p1(0.08f, -1), brb.p1(0.08f, -1));
        s1f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, dve.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new fwa(this, (byte) 4));
        jo joVar2 = new jo(context, false, false, false);
        this.I = joVar2;
        joVar2.setTypeface(hm.o());
        joVar2.setGravity(17);
        joVar2.setTextColor(brb.p1(0.75f, -1));
        joVar2.setText(nd6.M0(2131749711, null));
        joVar2.setTextSize(hm.L(14.0f));
        linearLayout5.addView(joVar2, dve.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.J = joVar3;
        joVar3.getDrawable().r(true, false);
        joVar3.setGravity(17);
        joVar3.setTextColor(brb.p1(0.75f, -1));
        joVar3.setText(hm.S2(nd6.a0(null, null, 2131749680, "0%")));
        joVar3.setTextSize(hm.L(12.0f));
        linearLayout5.addView(joVar3, dve.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624036, 30, 30, null);
        linearLayout6.addView((View) imageView2, dve.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(hm.o());
        textView2.setGravity(17);
        textView2.setText(nd6.M0(2131749688, null));
        linearLayout6.addView(textView2, dve.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, dve.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(brb.p1(0.5f, -1));
        textView3.setTypeface(hm.o());
        textView3.setGravity(17);
        TextView l = um8.l(this.S, textView3, dve.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(hm.o());
        l.setGravity(17);
        l.setPadding(hm.L(9.0f), 0, hm.L(9.0f), 0);
        l.setBackground(new fxa(hm.L(14.0f), brb.p1(0.08f, -1)));
        TextView l2 = um8.l(this.S, l, dve.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(brb.p1(0.5f, -1));
        mk9.q(l2, 17, null, 2131749689);
        TextView l3 = um8.l(this.S, l2, dve.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(nd6.M0(2131749702, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(hm.o());
        l3.setGravity(17);
        TextView l4 = um8.l(this.T, l3, dve.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, dve.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, dve.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        pwa[] pwaVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            pwaVarArr = this.n;
            if (i2 >= pwaVarArr.length) {
                break;
            }
            pwa pwaVar = pwaVarArr[i2];
            if (pwaVar != null) {
                hm.B2(pwaVar);
            }
            i2++;
        }
        lwa lwaVar = this.h;
        View[] viewArr = lwaVar.a;
        kwa kwaVar = lwaVar.I;
        if (kwaVar != null) {
            kwaVar.e = true;
            kwaVar.l = false;
            kwaVar.a.I = null;
            lwaVar.I = null;
        }
        ValueAnimator valueAnimator = lwaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            lwaVar.H = null;
        }
        lwaVar.G = -1;
        lwaVar.F = 0.0f;
        lwaVar.w.clear();
        lwaVar.x.clear();
        lwaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            lwaVar.E[i3] = 0.0f;
        }
        lwaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            lwaVar.addView(viewArr[i4], dve.e(108, 108, 17));
        }
        Matrix.setIdentityM(lwaVar.c, 0);
        lwaVar.e = 0.0f;
        lwaVar.d = 0.0f;
        lwaVar.f = true;
        pwa pwaVar2 = new pwa(getContext());
        pwaVarArr[0] = pwaVar2;
        addView(pwaVar2, dve.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        pwa pwaVar3 = new pwa(getContext());
        pwaVarArr[1] = pwaVar3;
        addView(pwaVar3, dve.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        pwa pwaVar4 = new pwa(getContext());
        pwaVarArr[2] = pwaVar4;
        addView(pwaVar4, dve.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        pwa pwaVar5 = new pwa(getContext());
        pwaVarArr[3] = pwaVar5;
        addView(pwaVar5, dve.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < pwaVarArr.length; i5++) {
            s1f.a(pwaVarArr[i5]);
            pwaVarArr[i5].setClickable(true);
            pwaVarArr[i5].setOnClickListener(new fwa(this, (byte) 5));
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
        nwa nwaVar = this.f;
        nwaVar.setVisibility(8);
        nwaVar.setAlpha(0.0f);
        String M0 = nd6.M0(2131749711, null);
        jo joVar = this.I;
        joVar.setText(M0);
        joVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        gx4.c(i).j(j, new sn1(this, j, j, (byte) 2));
    }

    public final void b(hwa hwaVar) {
        if (hwaVar.d != null) {
            c(hwaVar, hm.S2(nd6.G(Math.round(hwaVar.f * 100.0f), "GiftCraftBackdropChance", hwaVar.d.name)));
        } else if (hwaVar.e != null) {
            c(hwaVar, hm.S2(nd6.G(Math.round(hwaVar.f * 100.0f), "GiftCraftSymbolChance", hwaVar.e.name)));
        }
    }

    public final void c(hwa hwaVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        ei5 ei5Var = this.U;
        View view = null;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (hwaVar.getParent() instanceof View) {
                view = (View) hwaVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = hwaVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = hwaVar.getY() + f2;
            ei5 ei5Var2 = new ei5(getContext(), 3);
            this.U = ei5Var2;
            ei5Var2.q(true);
            this.U.u(spannableStringBuilder);
            ei5 ei5Var3 = this.U;
            ei5Var3.h = ei5.a(ei5Var3.getText(), this.U.getTextPaint());
            ei5 ei5Var4 = this.U;
            ei5Var4.L = Layout.Alignment.ALIGN_CENTER;
            ei5Var4.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
            addView(this.U, dve.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - hm.L(100.0f));
            this.U.p(0.0f, ((hwaVar.getWidth() / 2.0f) + x) - hm.L(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rwa.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            pwa[] pwaVarArr = this.n;
            if (i >= pwaVarArr.length) {
                return null;
            }
            pwa pwaVar = pwaVarArr[i];
            if (pwaVar != null) {
                TL_stars.StarGift starGift2 = pwaVar.h;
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
            pwa[] pwaVarArr = this.n;
            if (i < pwaVarArr.length) {
                pwa pwaVar = pwaVarArr[i];
                if (pwaVar != null) {
                    TL_stars.StarGift starGift = pwaVar.h;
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
            pwa[] pwaVarArr = this.n;
            if (i < pwaVarArr.length) {
                pwa pwaVar = pwaVarArr[i];
                if (pwaVar != null) {
                    TL_stars.StarGift starGift2 = pwaVar.h;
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

    public void setOnAddGift(kfc kfcVar) {
        this.g0 = kfcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(mfc mfcVar) {
        this.f0 = mfcVar;
    }
}
