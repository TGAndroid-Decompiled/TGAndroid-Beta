package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class g35 extends dz0 {
    public boolean A1;
    public final e35 B1;
    public final TL_stars.TL_starGiftUnique C1;
    public final long D1;
    public f35 E1;
    public boolean F1;
    public final y4b k1;
    public final lwf l1;
    public final f75 m1;
    public final kn0 n1;
    public final via o1;
    public final ub2 p1;
    public final j4g q1;
    public final c35 r1;
    public final FrameLayout s1;
    public final ki2 t1;
    public final TextView u1;
    public final vo v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public g35(Context context, ule uleVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((ule) null, context, true, true);
        boolean z;
        yv1 yv1Var;
        this.l1 = new lwf();
        this.o1 = new via();
        j4g j4gVar = new j4g(new y25(this, (byte) 0));
        this.q1 = j4gVar;
        this.A1 = true;
        nm.T(getWindow());
        this.C1 = tL_starGiftUnique;
        this.D1 = j;
        this.y1 = mk7.w1(this.a).r4.W1.f();
        a35 a35Var = new a35(this, uleVar);
        ?? obj = new Object();
        this.m1 = obj;
        kn0 kn0Var = new kn0(obj, obj, obj);
        this.n1 = kn0Var;
        b35 b35Var = new b35(this, context, uleVar);
        this.b = b35Var;
        int i = this.v0;
        b35Var.setPadding(i, 0, i, 0);
        tjf tjfVar = new tjf(this.b);
        ViewGroup viewGroup = this.b;
        kn0Var.h = tjfVar;
        kn0Var.i = viewGroup;
        y2g y2gVar = new y2g(this.c);
        ViewGroup viewGroup2 = this.b;
        j4gVar.H = y2gVar;
        j4gVar.I = viewGroup2;
        y2gVar.d.add(j4gVar);
        Drawable d = tw8.d(null, this.a, j, yle.I.o());
        this.x1 = d;
        b35Var.O(d);
        y4b y4bVar = new y4b(this.a, uleVar, context);
        this.k1 = y4bVar;
        y4bVar.a(tL_starGiftUnique, t9f.h(this.a).e(), null, fj6.M0(2131749593, null), false);
        y4bVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        y4bVar.setLayoutBackground(yle.f0(nm.M(18.0f), y4bVar, this.b, a35Var));
        b35Var.addView(y4bVar, euh.e(-2, -2, 48));
        ub2 ub2Var = new ub2(context);
        this.p1 = ub2Var;
        ub2Var.setClipChildren(false);
        ub2Var.setWindowInsetsProvider(j4gVar);
        ub2Var.setInputIslandBubbleDrawable(kn0Var.c(ub2Var, awg.b(uleVar), false));
        ub2Var.setUnderKeyboardBackgroundDrawable(kn0Var.c(ub2Var, awg.b(uleVar), false));
        FrameLayout inputIslandBubbleContainer = ub2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ub2Var.getInAppKeyboardBubbleContainer();
        c35 c35Var = new c35(this, nm.v0(), b35Var);
        this.r1 = c35Var;
        c35Var.setInAppInsetsController(j4gVar);
        c35Var.setOverrideHint(fj6.M0(2131749598, null));
        c35Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!nm.E && ((yv1Var = c35Var.H3) == null || !yv1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        c35Var.a3 = z;
        c35Var.M1(false, false, false);
        c35Var.X1(true, false);
        c35Var.r2.setPadding(0, nm.M(1.0f), nm.M(20.0f), 0);
        c35Var.getSendButton().setAlpha(0.0f);
        c35Var.getEditField().setMaxLines(3);
        c35Var.setCustomWindowView(this.c);
        c35Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(c35Var, euh.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ub2Var.getFadeView(), euh.c(-1.0f, -1));
        this.b.addView(ub2Var, euh.c(-1.0f, -1));
        c35Var.setDelegate(new d35(this, tL_starGiftUnique));
        vy1 vy1Var = c35Var.I0;
        cx1 cx1Var = new cx1((byte) 0);
        InputFilter[] filters = vy1Var.getFilters();
        if (filters == null) {
            vy1Var.setFilters(new InputFilter[]{cx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = cx1Var;
            vy1Var.setFilters(inputFilterArr);
        }
        vo voVar = new vo(context, false, false, false);
        this.v1 = voVar;
        voVar.setAllowCancel(true);
        voVar.setScaleProperty(0.6f);
        voVar.setVisibility(8);
        voVar.setTextSize(nm.M(15.0f));
        ane.U(voVar, yle.s6, uleVar);
        voVar.setTypeface(nm.o());
        voVar.setGravity(17);
        this.b.addView(voVar, euh.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? f02Var = new f02(2131232725, uleVar, context, false);
        this.B1 = f02Var;
        int M = nm.M(38.0f);
        int M2 = nm.M(38.0f);
        f02Var.O = M;
        f02Var.P = M2;
        f02Var.S = nm.M(6.0f);
        f02Var.T = nm.M(8.0f);
        f02Var.w0 = true;
        this.b.addView((View) f02Var, euh.e(110, 54, 85));
        f02Var.setScrimViewBackgroundColor(yle.u0(yle.X5, this.K0));
        f02Var.setOnClickListener(new View.OnClickListener(this) {
            public final g35 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g35 g35Var = this.b;
                switch (b) {
                    case 0:
                        if (g35Var.y1 - g35Var.z1 < 0) {
                            nm.E3(g35Var.v1);
                            return;
                        }
                        f35 f35Var = g35Var.E1;
                        if (f35Var != null) {
                            f35Var.b(g35Var.r1.getTextWithEntities(), g35Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = g35Var.A1;
                        g35Var.A1 = !z2;
                        g35Var.t1.a(z2, true);
                        return;
                    default:
                        g35Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = yle.Tc;
        sh4.w(textView, i2, uleVar, 1, 14.0f);
        textView.setText(fj6.M0(2131749594, null));
        textView.setGravity(17);
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView.setBackground(yle.f0(nm.M(23.0f) / 2, textView, this.b, a35Var));
        this.b.addView(textView, euh.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        ane.X(textView2, i2, uleVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setText(fj6.M0(2131749595, null));
        frameLayout.addView(textView2, euh.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        ki2 ki2Var = new ki2(18, uleVar, context);
        this.t1 = ki2Var;
        ki2Var.getCheckBoxBase().j(true);
        ki2Var.getCheckBoxBase().e = 0.9f;
        ki2Var.b(i2, i2, yle.e7);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(!this.A1, false);
        y4bVar.getLayout().V = new y25(this, (byte) 1);
        y4bVar.getLayout().U = new y25(this, (byte) 2);
        ki2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(ki2Var, euh.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(yle.f0(nm.M(16.0f), frameLayout, this.b, a35Var));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final g35 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g35 g35Var = this.b;
                switch (b) {
                    case 0:
                        if (g35Var.y1 - g35Var.z1 < 0) {
                            nm.E3(g35Var.v1);
                            return;
                        }
                        f35 f35Var = g35Var.E1;
                        if (f35Var != null) {
                            f35Var.b(g35Var.r1.getTextWithEntities(), g35Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = g35Var.A1;
                        g35Var.A1 = !z2;
                        g35Var.t1.a(z2, true);
                        return;
                    default:
                        g35Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, euh.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        j4a f0 = yle.f0(nm.M(16.0f), imageView, this.b, a35Var);
        int M3 = nm.M(32.0f);
        int M4 = nm.M(32.0f);
        Matrix matrix = vm0.a;
        imageView.setBackground(new um0(M3, M4, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final g35 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g35 g35Var = this.b;
                switch (b) {
                    case 0:
                        if (g35Var.y1 - g35Var.z1 < 0) {
                            nm.E3(g35Var.v1);
                            return;
                        }
                        f35 f35Var = g35Var.E1;
                        if (f35Var != null) {
                            f35Var.b(g35Var.r1.getTextWithEntities(), g35Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = g35Var.A1;
                        g35Var.A1 = !z2;
                        g35Var.t1.a(z2, true);
                        return;
                    default:
                        g35Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, euh.e(56, 56, 53));
        u0i.b(frameLayout, 0.05f, 1.2f);
        u0i.a(imageView);
        ViewGroup viewGroup3 = this.b;
        t15 t15Var = new t15(this, (byte) 1);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(viewGroup3, t15Var);
    }

    public final void A0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }

    @Override
    public final void C() {
        super.C();
        this.r1.m1();
    }

    @Override
    public final void j0() {
        o0(false);
        tz tzVar = new tz(this, (byte) 12);
        uy0 uy0Var = this.c;
        o41.a(uy0Var, tzVar);
        cn5 cn5Var = cn5.s;
        if (cn5Var.c()) {
            cn5Var.b();
            TLObject f2 = mk7.w1(this.a).f2(this.D1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.C1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new v41(uy0Var, this.K0).V(Arrays.asList(f2), fj6.M0(2131749597, null), nm.X2(fj6.a0(null, null, 2131749599, gj3.t(f2), zt6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            e35 e35Var = this.B1;
            if (e35Var != null) {
                e35Var.setScrimViewBackgroundColor(yle.u0(yle.X5, this.K0));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        c35 c35Var = this.r1;
        if (c35Var != null && c35Var.Z0()) {
            c35Var.Q0(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        j4g j4gVar = this.q1;
        int i = j4gVar.f(647).b;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + j4gVar.d() + nm.M(9.0f);
        int height = this.b.getHeight();
        y4b y4bVar = this.k1;
        float M = (((nm.M(36.0f) + i) - (nm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - y4bVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - nm.M(14.0f);
        FrameLayout frameLayout = this.s1;
        y4bVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - nm.M(10.0f)) - y4bVar.getHeight()));
        y4bVar.invalidate();
        float y = y4bVar.getY() - nm.M(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + nm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }
}
