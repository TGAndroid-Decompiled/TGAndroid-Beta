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
public final class jwa extends FrameLayout {
    public final zva[] E;
    public final fm F;
    public final awa G;
    public final LinearLayout H;
    public final hn I;
    public final hn J;
    public final m49 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public py4[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public jh5 U;
    public final int[] V;
    public final int[] W;
    public final kqb a;
    public int a0;
    public final iwa b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final st[] d;
    public String d0;
    public final st e;
    public ArrayList e0;
    public final fwa f;
    public bfc f0;
    public zec g0;
    public final dwa h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public m49 m0;
    public final hwa[] n;
    public SpannableStringBuilder n0;
    public final fsa r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final zva[] y;

    public jwa(Context context, kqb kqbVar) {
        super(context);
        st[] stVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{pqb.p1(0.08f, -1), pqb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = kqbVar;
        iwa iwaVar = new iwa();
        this.b = iwaVar;
        Drawable e = b00.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        iwaVar.g = e;
        setBackground(iwaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, que.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232521);
        imageView.setBackground(new xwa(gl.M(24.0f), pqb.p1(0.08f, -1)));
        frameLayout.addView(imageView, que.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new yva(this, (byte) 0));
        g1f.a(imageView);
        ImageView k = me4.k(context, 2131232104);
        k.setBackground(new xwa(gl.M(24.0f), pqb.p1(0.08f, -1)));
        frameLayout.addView(k, que.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new yva(this, (byte) 1));
        g1f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(sc6.M0(2131749696, null));
        addView(textView, que.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, que.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, que.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, que.e(-1, -1, 119));
        fsa fsaVar = new fsa(context);
        this.r = fsaVar;
        fsaVar.setGravity(17);
        fsaVar.setTextSize(1, 13.0f);
        fsaVar.setTextColor(-1);
        frameLayout2.addView(fsaVar, que.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        t43 t43Var = t43.h;
        layoutTransition.setInterpolator(2, t43Var);
        layoutTransition.setInterpolator(3, t43Var);
        layoutTransition.setInterpolator(0, t43Var);
        layoutTransition.setInterpolator(1, t43Var);
        layoutTransition.setInterpolator(4, t43Var);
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
        layoutTransition2.setInterpolator(2, t43Var);
        layoutTransition2.setInterpolator(3, t43Var);
        layoutTransition2.setInterpolator(0, t43Var);
        layoutTransition2.setInterpolator(1, t43Var);
        layoutTransition2.setInterpolator(4, t43Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new zva[4];
        this.E = new zva[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            zva[] zvaVarArr = this.y;
            zva zvaVar = new zva(context);
            zvaVarArr[i3] = zvaVar;
            linearLayout3.addView(zvaVar, que.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new yva(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            zva[] zvaVarArr2 = this.E;
            zva zvaVar2 = new zva(context);
            zvaVarArr2[i4] = zvaVar2;
            linearLayout4.addView(zvaVar2, que.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new yva(this, (byte) 3));
        }
        this.n = new hwa[4];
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
            frameLayout5.setBackground(new xwa(gl.M(24.0f), pqb.p1(0.08f, -1)));
            stVar.addView(frameLayout5, que.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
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
            frameLayout5.addView(de0Var, que.e(i, i, 17));
            if (z) {
                de0Var.setTranslationX(gl.M(-4.0f));
                ewa ewaVar = new ewa(context);
                stVar.c = ewaVar;
                ewaVar.e = gl.M(37.0f);
                ewaVar.a.setStrokeWidth(gl.O(4.66f));
                frameLayout5.addView(ewaVar, que.e(90, 90, 17));
                hn hnVar = new hn(context, false, false, false);
                stVar.b = hnVar;
                hnVar.getDrawable().r(false, true);
                hnVar.setTypeface(gl.o());
                hnVar.setTextColor(-1);
                hnVar.setTextSize(gl.M(14.0f));
                hnVar.setGravity(17);
                hnVar.setText("0%");
                frameLayout5.addView(hnVar, que.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            stVarArr[i5] = stVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = stVarArr[5];
        fwa fwaVar = new fwa(context);
        this.f = fwaVar;
        fwaVar.setVisibility(8);
        fwaVar.setAlpha(0.0f);
        addView(fwaVar, que.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        dwa dwaVar = new dwa(context, this.d);
        this.h = dwaVar;
        addView(dwaVar, que.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.F = fmVar;
        fmVar.setTextSize(1, 12.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setText(gl.F2(sc6.M0(2131749692, null), false, gl.M(1.0f), gl.M(1.0f)));
        fmVar.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        fmVar.setGravity(17);
        fmVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        fmVar.setAlpha(f);
        fmVar.setBackground(new xwa(gl.M(14.0f), pqb.p1(0.08f, -1)));
        g1f.b(fmVar, 0.02f, 1.2f);
        this.R.addView(fmVar, que.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        fmVar.setOnClickListener(new sz8(this, kqbVar, (byte) 20));
        this.R.addView(this.w, que.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, que.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        awa awaVar = new awa();
        this.G = awaVar;
        linearLayout5.setBackground(awaVar);
        awaVar.a(pqb.p1(0.08f, -1), pqb.p1(0.08f, -1));
        g1f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, que.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new yva(this, (byte) 4));
        hn hnVar2 = new hn(context, false, false, false);
        this.I = hnVar2;
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        hnVar2.setTextColor(pqb.p1(0.75f, -1));
        hnVar2.setText(sc6.M0(2131749735, null));
        hnVar2.setTextSize(gl.M(14.0f));
        linearLayout5.addView(hnVar2, que.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.J = hnVar3;
        hnVar3.getDrawable().r(true, false);
        hnVar3.setGravity(17);
        hnVar3.setTextColor(pqb.p1(0.75f, -1));
        hnVar3.setText(gl.T2(sc6.a0(null, null, 2131749704, "0%")));
        hnVar3.setTextSize(gl.M(12.0f));
        linearLayout5.addView(hnVar3, que.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624036, 30, 30, null);
        linearLayout6.addView((View) imageView2, que.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setGravity(17);
        textView2.setText(sc6.M0(2131749712, null));
        linearLayout6.addView(textView2, que.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, que.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(pqb.p1(0.5f, -1));
        textView3.setTypeface(gl.o());
        textView3.setGravity(17);
        TextView l = km8.l(this.S, textView3, que.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setGravity(17);
        l.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        l.setBackground(new xwa(gl.M(14.0f), pqb.p1(0.08f, -1)));
        TextView l2 = km8.l(this.S, l, que.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(pqb.p1(0.5f, -1));
        ck9.q(l2, 17, null, 2131749713);
        TextView l3 = km8.l(this.S, l2, que.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(sc6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(gl.o());
        l3.setGravity(17);
        TextView l4 = km8.l(this.T, l3, que.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, que.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, que.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        hwa[] hwaVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            hwaVarArr = this.n;
            if (i2 >= hwaVarArr.length) {
                break;
            }
            hwa hwaVar = hwaVarArr[i2];
            if (hwaVar != null) {
                gl.C2(hwaVar);
            }
            i2++;
        }
        dwa dwaVar = this.h;
        View[] viewArr = dwaVar.a;
        cwa cwaVar = dwaVar.I;
        if (cwaVar != null) {
            cwaVar.e = true;
            cwaVar.l = false;
            cwaVar.a.I = null;
            dwaVar.I = null;
        }
        ValueAnimator valueAnimator = dwaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            dwaVar.H = null;
        }
        dwaVar.G = -1;
        dwaVar.F = 0.0f;
        dwaVar.w.clear();
        dwaVar.x.clear();
        dwaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            dwaVar.E[i3] = 0.0f;
        }
        dwaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            dwaVar.addView(viewArr[i4], que.e(108, 108, 17));
        }
        Matrix.setIdentityM(dwaVar.c, 0);
        dwaVar.e = 0.0f;
        dwaVar.d = 0.0f;
        dwaVar.f = true;
        hwa hwaVar2 = new hwa(getContext());
        hwaVarArr[0] = hwaVar2;
        addView(hwaVar2, que.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        hwa hwaVar3 = new hwa(getContext());
        hwaVarArr[1] = hwaVar3;
        addView(hwaVar3, que.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        hwa hwaVar4 = new hwa(getContext());
        hwaVarArr[2] = hwaVar4;
        addView(hwaVar4, que.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        hwa hwaVar5 = new hwa(getContext());
        hwaVarArr[3] = hwaVar5;
        addView(hwaVar5, que.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < hwaVarArr.length; i5++) {
            g1f.a(hwaVarArr[i5]);
            hwaVarArr[i5].setClickable(true);
            hwaVarArr[i5].setOnClickListener(new yva(this, (byte) 5));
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
        fwa fwaVar = this.f;
        fwaVar.setVisibility(8);
        fwaVar.setAlpha(0.0f);
        String M0 = sc6.M0(2131749735, null);
        hn hnVar = this.I;
        hnVar.setText(M0);
        hnVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        lw4.c(i).j(j, new um1(this, j, j, (byte) 2));
    }

    public final void b(zva zvaVar) {
        if (zvaVar.d != null) {
            c(zvaVar, gl.T2(sc6.G(Math.round(zvaVar.f * 100.0f), "GiftCraftBackdropChance", zvaVar.d.name)));
        } else if (zvaVar.e != null) {
            c(zvaVar, gl.T2(sc6.G(Math.round(zvaVar.f * 100.0f), "GiftCraftSymbolChance", zvaVar.e.name)));
        }
    }

    public final void c(zva zvaVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        jh5 jh5Var = this.U;
        View view = null;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.U = null;
        }
        if (!this.i0 && !this.k0) {
            if (zvaVar.getParent() instanceof View) {
                view = (View) zvaVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = zvaVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = zvaVar.getY() + f2;
            jh5 jh5Var2 = new jh5(getContext(), 3);
            this.U = jh5Var2;
            jh5Var2.q(true);
            this.U.u(spannableStringBuilder);
            jh5 jh5Var3 = this.U;
            jh5Var3.h = jh5.a(jh5Var3.getText(), this.U.getTextPaint());
            jh5 jh5Var4 = this.U;
            jh5Var4.L = Layout.Alignment.ALIGN_CENTER;
            jh5Var4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
            addView(this.U, que.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - gl.M(100.0f));
            this.U.p(0.0f, ((zvaVar.getWidth() / 2.0f) + x) - gl.M(2.0f));
            this.U.w();
        }
    }

    public final void d(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jwa.d(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            hwa[] hwaVarArr = this.n;
            if (i >= hwaVarArr.length) {
                return null;
            }
            hwa hwaVar = hwaVarArr[i];
            if (hwaVar != null) {
                TL_stars.StarGift starGift2 = hwaVar.h;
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
            hwa[] hwaVarArr = this.n;
            if (i < hwaVarArr.length) {
                hwa hwaVar = hwaVarArr[i];
                if (hwaVar != null) {
                    TL_stars.StarGift starGift = hwaVar.h;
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
            hwa[] hwaVarArr = this.n;
            if (i < hwaVarArr.length) {
                hwa hwaVar = hwaVarArr[i];
                if (hwaVar != null) {
                    TL_stars.StarGift starGift2 = hwaVar.h;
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

    public void setOnAddGift(zec zecVar) {
        this.g0 = zecVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(bfc bfcVar) {
        this.f0 = bfcVar;
    }
}
