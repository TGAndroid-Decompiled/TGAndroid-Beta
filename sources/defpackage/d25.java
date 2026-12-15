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
public final class d25 extends vy0 {
    public c25 A1;
    public boolean B1;
    public final y4b h1;
    public final c6d i1;
    public final q55 j1;
    public final tm0 k1;
    public final ac2 l1;
    public final zdd m1;
    public final z15 n1;
    public final FrameLayout o1;
    public final yi2 p1;
    public final TextView q1;
    public final jo r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final b25 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public d25(Context context, cyb cybVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((cyb) null, context, true, true);
        boolean z;
        gw1 gw1Var;
        this.i1 = new c6d();
        zdd zddVar = new zdd(new w15(this, (byte) 0));
        this.m1 = zddVar;
        bm.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = oj7.s1(this.a).n4.N1.f();
        ?? obj = new Object();
        this.j1 = obj;
        tm0 tm0Var = new tm0(obj, obj, obj);
        this.k1 = tm0Var;
        y15 y15Var = new y15(this, context);
        this.b = y15Var;
        int i = this.s0;
        y15Var.setPadding(i, 0, i, 0);
        ktc ktcVar = new ktc(this.b);
        ViewGroup viewGroup = this.b;
        tm0Var.h = ktcVar;
        tm0Var.i = viewGroup;
        pcd pcdVar = new pcd(this.c);
        ViewGroup viewGroup2 = this.b;
        zddVar.E = pcdVar;
        zddVar.F = viewGroup2;
        pcdVar.d.add(zddVar);
        Drawable d = mv8.d(null, this.a, j, gyb.I.o());
        this.t1 = d;
        y15Var.P(d);
        y4b y4bVar = new y4b(this.a, cybVar, context);
        this.h1 = y4bVar;
        y4bVar.a(tL_starGiftUnique, ilc.h(this.a).e(), null, ki6.M0(2131749660, null), false);
        y4bVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        y4bVar.setLayoutBackground(gyb.e0(bm.M(18.0f), y4bVar, this.b, cybVar));
        y15Var.addView(y4bVar, l3f.e(-2, -2, 48));
        ac2 ac2Var = new ac2(context);
        this.l1 = ac2Var;
        ac2Var.setClipChildren(false);
        ac2Var.setWindowInsetsProvider(zddVar);
        ac2Var.setInputIslandBubbleDrawable(tm0Var.c(ac2Var, u4e.b(cybVar), false));
        ac2Var.setUnderKeyboardBackgroundDrawable(tm0Var.c(ac2Var, u4e.b(cybVar), false));
        FrameLayout inputIslandBubbleContainer = ac2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ac2Var.getInAppKeyboardBubbleContainer();
        z15 z15Var = new z15(this, bm.v0(), y15Var);
        this.n1 = z15Var;
        z15Var.setInAppInsetsController(zddVar);
        z15Var.setOverrideHint(ki6.M0(2131749665, null));
        z15Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!bm.E && ((gw1Var = z15Var.E3) == null || !gw1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        z15Var.X2 = z;
        z15Var.F1(false, false, false);
        z15Var.Q1(true, false);
        z15Var.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
        z15Var.getSendButton().setAlpha(0.0f);
        z15Var.getEditField().setMaxLines(3);
        z15Var.setCustomWindowView(this.c);
        z15Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(z15Var, l3f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ac2Var.getFadeView(), l3f.c(-1.0f, -1));
        this.b.addView(ac2Var, l3f.c(-1.0f, -1));
        z15Var.setDelegate(new a25(this, tL_starGiftUnique));
        az1 az1Var = z15Var.F0;
        hx1 hx1Var = new hx1((byte) 0);
        InputFilter[] filters = az1Var.getFilters();
        if (filters == null) {
            az1Var.setFilters(new InputFilter[]{hx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = hx1Var;
            az1Var.setFilters(inputFilterArr);
        }
        jo joVar = new jo(context, false, false, false);
        this.r1 = joVar;
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        joVar.setVisibility(8);
        joVar.setTextSize(bm.M(15.0f));
        izb.U(joVar, gyb.s6, cybVar);
        joVar.setTypeface(bm.o());
        joVar.setGravity(17);
        this.b.addView(joVar, l3f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? i02Var = new i02(2131232720, cybVar, context, false);
        this.x1 = i02Var;
        int M = bm.M(38.0f);
        int M2 = bm.M(38.0f);
        i02Var.L = M;
        i02Var.M = M2;
        i02Var.P = bm.M(6.0f);
        i02Var.Q = bm.M(8.0f);
        i02Var.t0 = true;
        this.b.addView((View) i02Var, l3f.e(110, 50, 85));
        i02Var.setScrimViewBackgroundColor(gyb.u0(gyb.X5, this.H0));
        i02Var.setOnClickListener(new View.OnClickListener(this) {
            public final d25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                d25 d25Var = this.b;
                switch (b) {
                    case 0:
                        if (d25Var.u1 - d25Var.v1 < 0) {
                            bm.C3(d25Var.r1);
                            return;
                        }
                        c25 c25Var = d25Var.A1;
                        if (c25Var != null) {
                            c25Var.b(d25Var.n1.getTextWithEntities(), d25Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = d25Var.w1;
                        d25Var.w1 = !z2;
                        d25Var.p1.a(z2, true);
                        return;
                    default:
                        d25Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = gyb.Tc;
        zu2.s(textView, i2, cybVar, 1, 14.0f);
        textView.setText(ki6.M0(2131749661, null));
        textView.setGravity(17);
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setBackground(gyb.e0(bm.M(23.0f) / 2, textView, this.b, cybVar));
        this.b.addView(textView, l3f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        izb.X(textView2, i2, cybVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(ki6.M0(2131749662, null));
        frameLayout.addView(textView2, l3f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        yi2 yi2Var = new yi2(18, cybVar, context);
        this.p1 = yi2Var;
        yi2Var.getCheckBoxBase().j(true);
        yi2Var.getCheckBoxBase().e = 0.9f;
        yi2Var.b(i2, i2, gyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(!this.w1, false);
        y4bVar.getLayout().V = new w15(this, (byte) 1);
        y4bVar.getLayout().U = new w15(this, (byte) 2);
        yi2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(yi2Var, l3f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(gyb.e0(bm.M(16.0f), frameLayout, this.b, cybVar));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final d25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                d25 d25Var = this.b;
                switch (b) {
                    case 0:
                        if (d25Var.u1 - d25Var.v1 < 0) {
                            bm.C3(d25Var.r1);
                            return;
                        }
                        c25 c25Var = d25Var.A1;
                        if (c25Var != null) {
                            c25Var.b(d25Var.n1.getTextWithEntities(), d25Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = d25Var.w1;
                        d25Var.w1 = !z2;
                        d25Var.p1.a(z2, true);
                        return;
                    default:
                        d25Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, l3f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        k3a e0 = gyb.e0(bm.M(16.0f), imageView, this.b, cybVar);
        int M3 = bm.M(32.0f);
        int M4 = bm.M(32.0f);
        Matrix matrix = em0.a;
        imageView.setBackground(new dm0(M3, M4, e0));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final d25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                d25 d25Var = this.b;
                switch (b) {
                    case 0:
                        if (d25Var.u1 - d25Var.v1 < 0) {
                            bm.C3(d25Var.r1);
                            return;
                        }
                        c25 c25Var = d25Var.A1;
                        if (c25Var != null) {
                            c25Var.b(d25Var.n1.getTextWithEntities(), d25Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = d25Var.w1;
                        d25Var.w1 = !z2;
                        d25Var.p1.a(z2, true);
                        return;
                    default:
                        d25Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, l3f.e(56, 56, 53));
        v9f.b(frameLayout, 0.05f, 1.2f);
        v9f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        hx3 hx3Var = new hx3(this, (byte) 27);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(viewGroup3, hx3Var);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void F() {
        super.F();
        this.n1.f1();
    }

    @Override
    public final void i0() {
        n0(false);
        dz dzVar = new dz(this, (byte) 11);
        my0 my0Var = this.c;
        e41.a(my0Var, dzVar);
        zm5 zm5Var = zm5.s;
        if (zm5Var.c()) {
            zm5Var.b();
            TLObject b2 = oj7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new m41(my0Var, this.H0).V(Arrays.asList(b2), ki6.M0(2131749664, null), bm.V2(ki6.a0(null, null, 2131749666, si3.t(b2), g37.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            b25 b25Var = this.x1;
            if (b25Var != null) {
                b25Var.setScrimViewBackgroundColor(gyb.u0(gyb.X5, this.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        z15 z15Var = this.n1;
        if (z15Var != null && z15Var.T0()) {
            z15Var.M0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        zdd zddVar = this.m1;
        int i = zddVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + zddVar.d() + bm.M(9.0f);
        int height = this.b.getHeight();
        y4b y4bVar = this.h1;
        float M = (((bm.M(36.0f) + i) - (bm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - y4bVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - bm.M(14.0f);
        FrameLayout frameLayout = this.o1;
        y4bVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - bm.M(10.0f)) - y4bVar.getHeight()));
        y4bVar.invalidate();
        float y = y4bVar.getY() - bm.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + bm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final void z0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }
}
