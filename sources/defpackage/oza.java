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
public final class oza extends FrameLayout {
    public final eza[] E;
    public final nm F;
    public final fza G;
    public final LinearLayout H;
    public final un I;
    public final un J;
    public final n79 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public a15[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public ek5 U;
    public final int[] V;
    public final int[] W;
    public final rtb a;
    public int a0;
    public final nza b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final eu[] d;
    public String d0;
    public final eu e;
    public ArrayList e0;
    public final kza f;
    public kic f0;
    public iic g0;
    public final iza h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public n79 m0;
    public final mza[] n;
    public SpannableStringBuilder n0;
    public final kva r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final eza[] y;

    public oza(Context context, rtb rtbVar) {
        super(context);
        eu[] euVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{wtb.p1(0.08f, -1), wtb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = rtbVar;
        nza nzaVar = new nza();
        this.b = nzaVar;
        Drawable e = z00.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        nzaVar.g = e;
        setBackground(nzaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, sye.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232522);
        imageView.setBackground(new c0b(ol.M(24.0f), wtb.p1(0.08f, -1)));
        frameLayout.addView(imageView, sye.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new dza(this, (byte) 0));
        d5f.a(imageView);
        ImageView k = ig4.k(context, 2131232104);
        k.setBackground(new c0b(ol.M(24.0f), wtb.p1(0.08f, -1)));
        frameLayout.addView(k, sye.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new dza(this, (byte) 1));
        d5f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(of6.M0(2131749696, null));
        addView(textView, sye.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, sye.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, sye.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, sye.e(-1, -1, 119));
        kva kvaVar = new kva(context);
        this.r = kvaVar;
        kvaVar.setGravity(17);
        kvaVar.setTextSize(1, 13.0f);
        kvaVar.setTextColor(-1);
        frameLayout2.addView(kvaVar, sye.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        j63 j63Var = j63.h;
        layoutTransition.setInterpolator(2, j63Var);
        layoutTransition.setInterpolator(3, j63Var);
        layoutTransition.setInterpolator(0, j63Var);
        layoutTransition.setInterpolator(1, j63Var);
        layoutTransition.setInterpolator(4, j63Var);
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
        layoutTransition2.setInterpolator(2, j63Var);
        layoutTransition2.setInterpolator(3, j63Var);
        layoutTransition2.setInterpolator(0, j63Var);
        layoutTransition2.setInterpolator(1, j63Var);
        layoutTransition2.setInterpolator(4, j63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new eza[4];
        this.E = new eza[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            eza[] ezaVarArr = this.y;
            eza ezaVar = new eza(context);
            ezaVarArr[i3] = ezaVar;
            linearLayout3.addView(ezaVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new dza(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            eza[] ezaVarArr2 = this.E;
            eza ezaVar2 = new eza(context);
            ezaVarArr2[i4] = ezaVar2;
            linearLayout4.addView(ezaVar2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new dza(this, (byte) 3));
        }
        this.n = new mza[4];
        this.d = new eu[6];
        int i5 = 0;
        while (true) {
            euVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            eu euVar = new eu(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new c0b(ol.M(24.0f), wtb.p1(0.08f, -1)));
            euVar.addView(frameLayout5, sye.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            af0 af0Var = new af0(context);
            af0Var.setImageResource(2131231612);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            af0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(af0Var, sye.e(i, i, 17));
            if (z) {
                af0Var.setTranslationX(ol.M(-4.0f));
                jza jzaVar = new jza(context);
                euVar.c = jzaVar;
                jzaVar.e = ol.M(37.0f);
                jzaVar.a.setStrokeWidth(ol.O(4.66f));
                frameLayout5.addView(jzaVar, sye.e(90, 90, 17));
                un unVar = new un(context, false, false, false);
                euVar.b = unVar;
                unVar.getDrawable().r(false, true);
                unVar.setTypeface(ol.o());
                unVar.setTextColor(-1);
                unVar.setTextSize(ol.M(14.0f));
                unVar.setGravity(17);
                unVar.setText("0%");
                frameLayout5.addView(unVar, sye.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            euVarArr[i5] = euVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = euVarArr[5];
        kza kzaVar = new kza(context);
        this.f = kzaVar;
        kzaVar.setVisibility(8);
        kzaVar.setAlpha(0.0f);
        addView(kzaVar, sye.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        iza izaVar = new iza(context, this.d);
        this.h = izaVar;
        addView(izaVar, sye.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        nm nmVar = new nm(context);
        this.F = nmVar;
        nmVar.setTextSize(1, 12.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setText(ol.F2(of6.M0(2131749692, null), false, ol.M(1.0f), ol.M(1.0f)));
        nmVar.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        nmVar.setGravity(17);
        nmVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        nmVar.setAlpha(f);
        nmVar.setBackground(new c0b(ol.M(14.0f), wtb.p1(0.08f, -1)));
        d5f.b(nmVar, 0.02f, 1.2f);
        this.R.addView(nmVar, sye.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        nmVar.setOnClickListener(new v29(this, rtbVar, (byte) 21));
        this.R.addView(this.w, sye.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, sye.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        fza fzaVar = new fza();
        this.G = fzaVar;
        linearLayout5.setBackground(fzaVar);
        fzaVar.a(wtb.p1(0.08f, -1), wtb.p1(0.08f, -1));
        d5f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, sye.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new dza(this, (byte) 4));
        un unVar2 = new un(context, false, false, false);
        this.I = unVar2;
        unVar2.setTypeface(ol.o());
        unVar2.setGravity(17);
        unVar2.setTextColor(wtb.p1(0.75f, -1));
        unVar2.setText(of6.M0(2131749735, null));
        unVar2.setTextSize(ol.M(14.0f));
        linearLayout5.addView(unVar2, sye.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        un unVar3 = new un(context, false, false, false);
        this.J = unVar3;
        unVar3.getDrawable().r(true, false);
        unVar3.setGravity(17);
        unVar3.setTextColor(wtb.p1(0.75f, -1));
        unVar3.setText(ol.T2(of6.a0(null, null, 2131749704, "0%")));
        unVar3.setTextSize(ol.M(12.0f));
        linearLayout5.addView(unVar3, sye.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624036, 30, 30, null);
        linearLayout6.addView((View) imageView2, sye.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(ol.o());
        textView2.setGravity(17);
        textView2.setText(of6.M0(2131749712, null));
        linearLayout6.addView(textView2, sye.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, sye.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(wtb.p1(0.5f, -1));
        textView3.setTypeface(ol.o());
        textView3.setGravity(17);
        TextView l = np8.l(this.S, textView3, sye.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(ol.o());
        l.setGravity(17);
        l.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        l.setBackground(new c0b(ol.M(14.0f), wtb.p1(0.08f, -1)));
        TextView l2 = np8.l(this.S, l, sye.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(wtb.p1(0.5f, -1));
        cn9.q(l2, 17, null, 2131749713);
        TextView l3 = np8.l(this.S, l2, sye.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(of6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(ol.o());
        l3.setGravity(17);
        TextView l4 = np8.l(this.T, l3, sye.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, sye.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, sye.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        mza[] mzaVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            mzaVarArr = this.n;
            if (i2 >= mzaVarArr.length) {
                break;
            }
            mza mzaVar = mzaVarArr[i2];
            if (mzaVar != null) {
                ol.C2(mzaVar);
            }
            i2++;
        }
        iza izaVar = this.h;
        View[] viewArr = izaVar.a;
        hza hzaVar = izaVar.I;
        if (hzaVar != null) {
            hzaVar.e = true;
            hzaVar.l = false;
            hzaVar.a.I = null;
            izaVar.I = null;
        }
        ValueAnimator valueAnimator = izaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            izaVar.H = null;
        }
        izaVar.G = -1;
        izaVar.F = 0.0f;
        izaVar.w.clear();
        izaVar.x.clear();
        izaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            izaVar.E[i3] = 0.0f;
        }
        izaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            izaVar.addView(viewArr[i4], sye.e(108, 108, 17));
        }
        Matrix.setIdentityM(izaVar.c, 0);
        izaVar.e = 0.0f;
        izaVar.d = 0.0f;
        izaVar.f = true;
        mza mzaVar2 = new mza(getContext());
        mzaVarArr[0] = mzaVar2;
        addView(mzaVar2, sye.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        mza mzaVar3 = new mza(getContext());
        mzaVarArr[1] = mzaVar3;
        addView(mzaVar3, sye.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        mza mzaVar4 = new mza(getContext());
        mzaVarArr[2] = mzaVar4;
        addView(mzaVar4, sye.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        mza mzaVar5 = new mza(getContext());
        mzaVarArr[3] = mzaVar5;
        addView(mzaVar5, sye.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < mzaVarArr.length; i5++) {
            d5f.a(mzaVarArr[i5]);
            mzaVarArr[i5].setClickable(true);
            mzaVarArr[i5].setOnClickListener(new dza(this, (byte) 5));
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
        kza kzaVar = this.f;
        kzaVar.setVisibility(8);
        kzaVar.setAlpha(0.0f);
        String M0 = of6.M0(2131749735, null);
        un unVar = this.I;
        unVar.setText(M0);
        unVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        wy4.c(i).j(j, new tn1(this, j, j, (byte) 2));
    }

    public final void b(eza ezaVar) {
        if (ezaVar.d != null) {
            c(ezaVar, ol.T2(of6.G(Math.round(ezaVar.f * 100.0f), "GiftCraftBackdropChance", ezaVar.d.name)));
        } else if (ezaVar.e != null) {
            c(ezaVar, ol.T2(of6.G(Math.round(ezaVar.f * 100.0f), "GiftCraftSymbolChance", ezaVar.e.name)));
        }
    }

    public final void c(eza ezaVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        ek5 ek5Var = this.U;
        View view = null;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (ezaVar.getParent() instanceof View) {
                view = (View) ezaVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = ezaVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = ezaVar.getY() + f2;
            ek5 ek5Var2 = new ek5(getContext(), 3);
            this.U = ek5Var2;
            ek5Var2.q(true);
            this.U.u(spannableStringBuilder);
            ek5 ek5Var3 = this.U;
            ek5Var3.h = ek5.a(ek5Var3.getText(), this.U.getTextPaint());
            ek5 ek5Var4 = this.U;
            ek5Var4.L = Layout.Alignment.ALIGN_CENTER;
            ek5Var4.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
            addView(this.U, sye.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - ol.M(100.0f));
            this.U.p(0.0f, ((ezaVar.getWidth() / 2.0f) + x) - ol.M(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oza.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            mza[] mzaVarArr = this.n;
            if (i >= mzaVarArr.length) {
                return null;
            }
            mza mzaVar = mzaVarArr[i];
            if (mzaVar != null) {
                TL_stars.StarGift starGift2 = mzaVar.h;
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
            mza[] mzaVarArr = this.n;
            if (i < mzaVarArr.length) {
                mza mzaVar = mzaVarArr[i];
                if (mzaVar != null) {
                    TL_stars.StarGift starGift = mzaVar.h;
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
            mza[] mzaVarArr = this.n;
            if (i < mzaVarArr.length) {
                mza mzaVar = mzaVarArr[i];
                if (mzaVar != null) {
                    TL_stars.StarGift starGift2 = mzaVar.h;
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

    public void setOnAddGift(iic iicVar) {
        this.g0 = iicVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(kic kicVar) {
        this.f0 = kicVar;
    }
}
