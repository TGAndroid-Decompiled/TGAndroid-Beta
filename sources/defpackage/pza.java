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
public final class pza extends FrameLayout {
    public final fza[] E;
    public final nm F;
    public final gza G;
    public final LinearLayout H;
    public final un I;
    public final un J;
    public final o79 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public b15[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public fk5 U;
    public final int[] V;
    public final int[] W;
    public final stb a;
    public int a0;
    public final oza b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final eu[] d;
    public String d0;
    public final eu e;
    public ArrayList e0;
    public final lza f;
    public lic f0;
    public jic g0;
    public final jza h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public o79 m0;
    public final nza[] n;
    public SpannableStringBuilder n0;
    public final lva r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final fza[] y;

    public pza(Context context, stb stbVar) {
        super(context);
        eu[] euVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{xtb.p1(0.08f, -1), xtb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = stbVar;
        oza ozaVar = new oza();
        this.b = ozaVar;
        Drawable e = z00.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        ozaVar.g = e;
        setBackground(ozaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, tye.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232522);
        imageView.setBackground(new d0b(ol.M(24.0f), xtb.p1(0.08f, -1)));
        frameLayout.addView(imageView, tye.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new eza(this, (byte) 0));
        e5f.a(imageView);
        ImageView k = jg4.k(context, 2131232104);
        k.setBackground(new d0b(ol.M(24.0f), xtb.p1(0.08f, -1)));
        frameLayout.addView(k, tye.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new eza(this, (byte) 1));
        e5f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(pf6.M0(2131749696, null));
        addView(textView, tye.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, tye.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, tye.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, tye.e(-1, -1, 119));
        lva lvaVar = new lva(context);
        this.r = lvaVar;
        lvaVar.setGravity(17);
        lvaVar.setTextSize(1, 13.0f);
        lvaVar.setTextColor(-1);
        frameLayout2.addView(lvaVar, tye.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        this.y = new fza[4];
        this.E = new fza[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            fza[] fzaVarArr = this.y;
            fza fzaVar = new fza(context);
            fzaVarArr[i3] = fzaVar;
            linearLayout3.addView(fzaVar, tye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new eza(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            fza[] fzaVarArr2 = this.E;
            fza fzaVar2 = new fza(context);
            fzaVarArr2[i4] = fzaVar2;
            linearLayout4.addView(fzaVar2, tye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new eza(this, (byte) 3));
        }
        this.n = new nza[4];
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
            frameLayout5.setBackground(new d0b(ol.M(24.0f), xtb.p1(0.08f, -1)));
            euVar.addView(frameLayout5, tye.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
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
            frameLayout5.addView(af0Var, tye.e(i, i, 17));
            if (z) {
                af0Var.setTranslationX(ol.M(-4.0f));
                kza kzaVar = new kza(context);
                euVar.c = kzaVar;
                kzaVar.e = ol.M(37.0f);
                kzaVar.a.setStrokeWidth(ol.O(4.66f));
                frameLayout5.addView(kzaVar, tye.e(90, 90, 17));
                un unVar = new un(context, false, false, false);
                euVar.b = unVar;
                unVar.getDrawable().r(false, true);
                unVar.setTypeface(ol.o());
                unVar.setTextColor(-1);
                unVar.setTextSize(ol.M(14.0f));
                unVar.setGravity(17);
                unVar.setText("0%");
                frameLayout5.addView(unVar, tye.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            euVarArr[i5] = euVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = euVarArr[5];
        lza lzaVar = new lza(context);
        this.f = lzaVar;
        lzaVar.setVisibility(8);
        lzaVar.setAlpha(0.0f);
        addView(lzaVar, tye.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        jza jzaVar = new jza(context, this.d);
        this.h = jzaVar;
        addView(jzaVar, tye.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        nm nmVar = new nm(context);
        this.F = nmVar;
        nmVar.setTextSize(1, 12.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setText(ol.F2(pf6.M0(2131749692, null), false, ol.M(1.0f), ol.M(1.0f)));
        nmVar.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        nmVar.setGravity(17);
        nmVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        nmVar.setAlpha(f);
        nmVar.setBackground(new d0b(ol.M(14.0f), xtb.p1(0.08f, -1)));
        e5f.b(nmVar, 0.02f, 1.2f);
        this.R.addView(nmVar, tye.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        nmVar.setOnClickListener(new w29(this, stbVar, (byte) 21));
        this.R.addView(this.w, tye.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, tye.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        gza gzaVar = new gza();
        this.G = gzaVar;
        linearLayout5.setBackground(gzaVar);
        gzaVar.a(xtb.p1(0.08f, -1), xtb.p1(0.08f, -1));
        e5f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, tye.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new eza(this, (byte) 4));
        un unVar2 = new un(context, false, false, false);
        this.I = unVar2;
        unVar2.setTypeface(ol.o());
        unVar2.setGravity(17);
        unVar2.setTextColor(xtb.p1(0.75f, -1));
        unVar2.setText(pf6.M0(2131749735, null));
        unVar2.setTextSize(ol.M(14.0f));
        linearLayout5.addView(unVar2, tye.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        un unVar3 = new un(context, false, false, false);
        this.J = unVar3;
        unVar3.getDrawable().r(true, false);
        unVar3.setGravity(17);
        unVar3.setTextColor(xtb.p1(0.75f, -1));
        unVar3.setText(ol.T2(pf6.a0(null, null, 2131749704, "0%")));
        unVar3.setTextSize(ol.M(12.0f));
        linearLayout5.addView(unVar3, tye.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624036, 30, 30, null);
        linearLayout6.addView((View) imageView2, tye.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(ol.o());
        textView2.setGravity(17);
        textView2.setText(pf6.M0(2131749712, null));
        linearLayout6.addView(textView2, tye.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, tye.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(xtb.p1(0.5f, -1));
        textView3.setTypeface(ol.o());
        textView3.setGravity(17);
        TextView l = op8.l(this.S, textView3, tye.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(ol.o());
        l.setGravity(17);
        l.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        l.setBackground(new d0b(ol.M(14.0f), xtb.p1(0.08f, -1)));
        TextView l2 = op8.l(this.S, l, tye.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(xtb.p1(0.5f, -1));
        dn9.q(l2, 17, null, 2131749713);
        TextView l3 = op8.l(this.S, l2, tye.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(pf6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(ol.o());
        l3.setGravity(17);
        TextView l4 = op8.l(this.T, l3, tye.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, tye.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, tye.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        nza[] nzaVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            nzaVarArr = this.n;
            if (i2 >= nzaVarArr.length) {
                break;
            }
            nza nzaVar = nzaVarArr[i2];
            if (nzaVar != null) {
                ol.C2(nzaVar);
            }
            i2++;
        }
        jza jzaVar = this.h;
        View[] viewArr = jzaVar.a;
        iza izaVar = jzaVar.I;
        if (izaVar != null) {
            izaVar.e = true;
            izaVar.l = false;
            izaVar.a.I = null;
            jzaVar.I = null;
        }
        ValueAnimator valueAnimator = jzaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            jzaVar.H = null;
        }
        jzaVar.G = -1;
        jzaVar.F = 0.0f;
        jzaVar.w.clear();
        jzaVar.x.clear();
        jzaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            jzaVar.E[i3] = 0.0f;
        }
        jzaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            jzaVar.addView(viewArr[i4], tye.e(108, 108, 17));
        }
        Matrix.setIdentityM(jzaVar.c, 0);
        jzaVar.e = 0.0f;
        jzaVar.d = 0.0f;
        jzaVar.f = true;
        nza nzaVar2 = new nza(getContext());
        nzaVarArr[0] = nzaVar2;
        addView(nzaVar2, tye.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        nza nzaVar3 = new nza(getContext());
        nzaVarArr[1] = nzaVar3;
        addView(nzaVar3, tye.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        nza nzaVar4 = new nza(getContext());
        nzaVarArr[2] = nzaVar4;
        addView(nzaVar4, tye.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        nza nzaVar5 = new nza(getContext());
        nzaVarArr[3] = nzaVar5;
        addView(nzaVar5, tye.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < nzaVarArr.length; i5++) {
            e5f.a(nzaVarArr[i5]);
            nzaVarArr[i5].setClickable(true);
            nzaVarArr[i5].setOnClickListener(new eza(this, (byte) 5));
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
        lza lzaVar = this.f;
        lzaVar.setVisibility(8);
        lzaVar.setAlpha(0.0f);
        String M0 = pf6.M0(2131749735, null);
        un unVar = this.I;
        unVar.setText(M0);
        unVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        xy4.c(i).j(j, new tn1(this, j, j, (byte) 2));
    }

    public final void b(fza fzaVar) {
        if (fzaVar.d != null) {
            c(fzaVar, ol.T2(pf6.G(Math.round(fzaVar.f * 100.0f), "GiftCraftBackdropChance", fzaVar.d.name)));
        } else if (fzaVar.e != null) {
            c(fzaVar, ol.T2(pf6.G(Math.round(fzaVar.f * 100.0f), "GiftCraftSymbolChance", fzaVar.e.name)));
        }
    }

    public final void c(fza fzaVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        fk5 fk5Var = this.U;
        View view = null;
        if (fk5Var != null) {
            fk5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (fzaVar.getParent() instanceof View) {
                view = (View) fzaVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = fzaVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = fzaVar.getY() + f2;
            fk5 fk5Var2 = new fk5(getContext(), 3);
            this.U = fk5Var2;
            fk5Var2.q(true);
            this.U.u(spannableStringBuilder);
            fk5 fk5Var3 = this.U;
            fk5Var3.h = fk5.a(fk5Var3.getText(), this.U.getTextPaint());
            fk5 fk5Var4 = this.U;
            fk5Var4.L = Layout.Alignment.ALIGN_CENTER;
            fk5Var4.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
            addView(this.U, tye.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - ol.M(100.0f));
            this.U.p(0.0f, ((fzaVar.getWidth() / 2.0f) + x) - ol.M(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pza.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            nza[] nzaVarArr = this.n;
            if (i >= nzaVarArr.length) {
                return null;
            }
            nza nzaVar = nzaVarArr[i];
            if (nzaVar != null) {
                TL_stars.StarGift starGift2 = nzaVar.h;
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
            nza[] nzaVarArr = this.n;
            if (i < nzaVarArr.length) {
                nza nzaVar = nzaVarArr[i];
                if (nzaVar != null) {
                    TL_stars.StarGift starGift = nzaVar.h;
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
            nza[] nzaVarArr = this.n;
            if (i < nzaVarArr.length) {
                nza nzaVar = nzaVarArr[i];
                if (nzaVar != null) {
                    TL_stars.StarGift starGift2 = nzaVar.h;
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

    public void setOnAddGift(jic jicVar) {
        this.g0 = jicVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(lic licVar) {
        this.f0 = licVar;
    }
}
