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
public final class rxa extends FrameLayout {
    public final hxa[] E;
    public final gm F;
    public final ixa G;
    public final LinearLayout H;
    public final in I;
    public final in J;
    public final s59 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public kz4[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public ni5 U;
    public final int[] V;
    public final int[] W;
    public final trb a;
    public int a0;
    public final qxa b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final st[] d;
    public String d0;
    public final st e;
    public ArrayList e0;
    public final nxa f;
    public igc f0;
    public ggc g0;
    public final lxa h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public s59 m0;
    public final pxa[] n;
    public SpannableStringBuilder n0;
    public final nta r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final hxa[] y;

    public rxa(Context context, trb trbVar) {
        super(context);
        st[] stVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{xrb.p1(0.08f, -1), xrb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = trbVar;
        qxa qxaVar = new qxa();
        this.b = qxaVar;
        Drawable e = b00.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        qxaVar.g = e;
        setBackground(qxaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, rwe.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232521);
        imageView.setBackground(new fya(hl.M(24.0f), xrb.p1(0.08f, -1)));
        frameLayout.addView(imageView, rwe.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new gxa(this, (byte) 0));
        c3f.a(imageView);
        ImageView k = se4.k(context, 2131232104);
        k.setBackground(new fya(hl.M(24.0f), xrb.p1(0.08f, -1)));
        frameLayout.addView(k, rwe.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new gxa(this, (byte) 1));
        c3f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(xd6.M0(2131749696, null));
        addView(textView, rwe.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, rwe.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, rwe.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, rwe.e(-1, -1, 119));
        nta ntaVar = new nta(context);
        this.r = ntaVar;
        ntaVar.setGravity(17);
        ntaVar.setTextSize(1, 13.0f);
        ntaVar.setTextColor(-1);
        frameLayout2.addView(ntaVar, rwe.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        v43 v43Var = v43.h;
        layoutTransition.setInterpolator(2, v43Var);
        layoutTransition.setInterpolator(3, v43Var);
        layoutTransition.setInterpolator(0, v43Var);
        layoutTransition.setInterpolator(1, v43Var);
        layoutTransition.setInterpolator(4, v43Var);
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
        layoutTransition2.setInterpolator(2, v43Var);
        layoutTransition2.setInterpolator(3, v43Var);
        layoutTransition2.setInterpolator(0, v43Var);
        layoutTransition2.setInterpolator(1, v43Var);
        layoutTransition2.setInterpolator(4, v43Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new hxa[4];
        this.E = new hxa[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            hxa[] hxaVarArr = this.y;
            hxa hxaVar = new hxa(context);
            hxaVarArr[i3] = hxaVar;
            linearLayout3.addView(hxaVar, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new gxa(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            hxa[] hxaVarArr2 = this.E;
            hxa hxaVar2 = new hxa(context);
            hxaVarArr2[i4] = hxaVar2;
            linearLayout4.addView(hxaVar2, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new gxa(this, (byte) 3));
        }
        this.n = new pxa[4];
        this.d = new st[6];
        int i5 = 0;
        while (true) {
            stVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            st stVar = new st(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new fya(hl.M(24.0f), xrb.p1(0.08f, -1)));
            stVar.addView(frameLayout5, rwe.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            de0 de0Var = new de0(context);
            de0Var.setImageResource(2131231612);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            de0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(de0Var, rwe.e(i, i, 17));
            if (z) {
                de0Var.setTranslationX(hl.M(-4.0f));
                mxa mxaVar = new mxa(context);
                stVar.c = mxaVar;
                mxaVar.e = hl.M(37.0f);
                mxaVar.a.setStrokeWidth(hl.O(4.66f));
                frameLayout5.addView(mxaVar, rwe.e(90, 90, 17));
                in inVar = new in(context, false, false, false);
                stVar.b = inVar;
                inVar.getDrawable().r(false, true);
                inVar.setTypeface(hl.o());
                inVar.setTextColor(-1);
                inVar.setTextSize(hl.M(14.0f));
                inVar.setGravity(17);
                inVar.setText("0%");
                frameLayout5.addView(inVar, rwe.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            stVarArr[i5] = stVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = stVarArr[5];
        nxa nxaVar = new nxa(context);
        this.f = nxaVar;
        nxaVar.setVisibility(8);
        nxaVar.setAlpha(0.0f);
        addView(nxaVar, rwe.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        lxa lxaVar = new lxa(context, this.d);
        this.h = lxaVar;
        addView(lxaVar, rwe.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        gm gmVar = new gm(context);
        this.F = gmVar;
        gmVar.setTextSize(1, 12.0f);
        gmVar.setTypeface(hl.o());
        gmVar.setText(hl.F2(xd6.M0(2131749692, null), false, hl.M(1.0f), hl.M(1.0f)));
        gmVar.setPadding(hl.M(9.0f), 0, hl.M(9.0f), 0);
        gmVar.setGravity(17);
        gmVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        gmVar.setAlpha(f);
        gmVar.setBackground(new fya(hl.M(14.0f), xrb.p1(0.08f, -1)));
        c3f.b(gmVar, 0.02f, 1.2f);
        this.R.addView(gmVar, rwe.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        gmVar.setOnClickListener(new b19(this, trbVar, (byte) 20));
        this.R.addView(this.w, rwe.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, rwe.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        ixa ixaVar = new ixa();
        this.G = ixaVar;
        linearLayout5.setBackground(ixaVar);
        ixaVar.a(xrb.p1(0.08f, -1), xrb.p1(0.08f, -1));
        c3f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, rwe.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new gxa(this, (byte) 4));
        in inVar2 = new in(context, false, false, false);
        this.I = inVar2;
        inVar2.setTypeface(hl.o());
        inVar2.setGravity(17);
        inVar2.setTextColor(xrb.p1(0.75f, -1));
        inVar2.setText(xd6.M0(2131749735, null));
        inVar2.setTextSize(hl.M(14.0f));
        linearLayout5.addView(inVar2, rwe.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        in inVar3 = new in(context, false, false, false);
        this.J = inVar3;
        inVar3.getDrawable().r(true, false);
        inVar3.setGravity(17);
        inVar3.setTextColor(xrb.p1(0.75f, -1));
        inVar3.setText(hl.T2(xd6.a0(null, null, 2131749704, "0%")));
        inVar3.setTextSize(hl.M(12.0f));
        linearLayout5.addView(inVar3, rwe.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624036, 30, 30, null);
        linearLayout6.addView((View) imageView2, rwe.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(hl.o());
        textView2.setGravity(17);
        textView2.setText(xd6.M0(2131749712, null));
        linearLayout6.addView(textView2, rwe.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, rwe.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(xrb.p1(0.5f, -1));
        textView3.setTypeface(hl.o());
        textView3.setGravity(17);
        TextView l = tn8.l(this.S, textView3, rwe.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(hl.o());
        l.setGravity(17);
        l.setPadding(hl.M(9.0f), 0, hl.M(9.0f), 0);
        l.setBackground(new fya(hl.M(14.0f), xrb.p1(0.08f, -1)));
        TextView l2 = tn8.l(this.S, l, rwe.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(xrb.p1(0.5f, -1));
        jl9.p(l2, 17, null, 2131749713);
        TextView l3 = tn8.l(this.S, l2, rwe.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(xd6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(hl.o());
        l3.setGravity(17);
        TextView l4 = tn8.l(this.T, l3, rwe.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, rwe.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, rwe.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        pxa[] pxaVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            pxaVarArr = this.n;
            if (i2 >= pxaVarArr.length) {
                break;
            }
            pxa pxaVar = pxaVarArr[i2];
            if (pxaVar != null) {
                hl.C2(pxaVar);
            }
            i2++;
        }
        lxa lxaVar = this.h;
        View[] viewArr = lxaVar.a;
        kxa kxaVar = lxaVar.I;
        if (kxaVar != null) {
            kxaVar.e = true;
            kxaVar.l = false;
            kxaVar.a.I = null;
            lxaVar.I = null;
        }
        ValueAnimator valueAnimator = lxaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            lxaVar.H = null;
        }
        lxaVar.G = -1;
        lxaVar.F = 0.0f;
        lxaVar.w.clear();
        lxaVar.x.clear();
        lxaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            lxaVar.E[i3] = 0.0f;
        }
        lxaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            lxaVar.addView(viewArr[i4], rwe.e(108, 108, 17));
        }
        Matrix.setIdentityM(lxaVar.c, 0);
        lxaVar.e = 0.0f;
        lxaVar.d = 0.0f;
        lxaVar.f = true;
        pxa pxaVar2 = new pxa(getContext());
        pxaVarArr[0] = pxaVar2;
        addView(pxaVar2, rwe.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        pxa pxaVar3 = new pxa(getContext());
        pxaVarArr[1] = pxaVar3;
        addView(pxaVar3, rwe.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        pxa pxaVar4 = new pxa(getContext());
        pxaVarArr[2] = pxaVar4;
        addView(pxaVar4, rwe.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        pxa pxaVar5 = new pxa(getContext());
        pxaVarArr[3] = pxaVar5;
        addView(pxaVar5, rwe.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < pxaVarArr.length; i5++) {
            c3f.a(pxaVarArr[i5]);
            pxaVarArr[i5].setClickable(true);
            pxaVarArr[i5].setOnClickListener(new gxa(this, (byte) 5));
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
        nxa nxaVar = this.f;
        nxaVar.setVisibility(8);
        nxaVar.setAlpha(0.0f);
        String M0 = xd6.M0(2131749735, null);
        in inVar = this.I;
        inVar.setText(M0);
        inVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        gx4.c(i).j(j, new um1(this, j, j, (byte) 2));
    }

    public final void b(hxa hxaVar) {
        if (hxaVar.d != null) {
            c(hxaVar, hl.T2(xd6.G(Math.round(hxaVar.f * 100.0f), "GiftCraftBackdropChance", hxaVar.d.name)));
        } else if (hxaVar.e != null) {
            c(hxaVar, hl.T2(xd6.G(Math.round(hxaVar.f * 100.0f), "GiftCraftSymbolChance", hxaVar.e.name)));
        }
    }

    public final void c(hxa hxaVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        ni5 ni5Var = this.U;
        View view = null;
        if (ni5Var != null) {
            ni5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (hxaVar.getParent() instanceof View) {
                view = (View) hxaVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = hxaVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = hxaVar.getY() + f2;
            ni5 ni5Var2 = new ni5(getContext(), 3);
            this.U = ni5Var2;
            ni5Var2.q(true);
            this.U.u(spannableStringBuilder);
            ni5 ni5Var3 = this.U;
            ni5Var3.h = ni5.a(ni5Var3.getText(), this.U.getTextPaint());
            ni5 ni5Var4 = this.U;
            ni5Var4.L = Layout.Alignment.ALIGN_CENTER;
            ni5Var4.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
            addView(this.U, rwe.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - hl.M(100.0f));
            this.U.p(0.0f, ((hxaVar.getWidth() / 2.0f) + x) - hl.M(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rxa.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            pxa[] pxaVarArr = this.n;
            if (i >= pxaVarArr.length) {
                return null;
            }
            pxa pxaVar = pxaVarArr[i];
            if (pxaVar != null) {
                TL_stars.StarGift starGift2 = pxaVar.h;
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
            pxa[] pxaVarArr = this.n;
            if (i < pxaVarArr.length) {
                pxa pxaVar = pxaVarArr[i];
                if (pxaVar != null) {
                    TL_stars.StarGift starGift = pxaVar.h;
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
            pxa[] pxaVarArr = this.n;
            if (i < pxaVarArr.length) {
                pxa pxaVar = pxaVarArr[i];
                if (pxaVar != null) {
                    TL_stars.StarGift starGift2 = pxaVar.h;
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

    public void setOnAddGift(ggc ggcVar) {
        this.g0 = ggcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(igc igcVar) {
        this.f0 = igcVar;
    }
}
