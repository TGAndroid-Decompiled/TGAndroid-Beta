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
public final class a25 extends vy0 {
    public z15 A1;
    public boolean B1;
    public final v4b h1;
    public final y5d i1;
    public final n55 j1;
    public final tm0 k1;
    public final ac2 l1;
    public final vdd m1;
    public final w15 n1;
    public final FrameLayout o1;
    public final yi2 p1;
    public final TextView q1;
    public final jo r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final y15 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public a25(Context context, yxb yxbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((yxb) null, context, true, true);
        boolean z;
        gw1 gw1Var;
        this.i1 = new y5d();
        vdd vddVar = new vdd(new t15(this, (byte) 0));
        this.m1 = vddVar;
        bm.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = lj7.s1(this.a).n4.N1.f();
        ?? obj = new Object();
        this.j1 = obj;
        tm0 tm0Var = new tm0(obj, obj, obj);
        this.k1 = tm0Var;
        v15 v15Var = new v15(this, context);
        this.b = v15Var;
        int i = this.s0;
        v15Var.setPadding(i, 0, i, 0);
        gtc gtcVar = new gtc(this.b);
        ViewGroup viewGroup = this.b;
        tm0Var.h = gtcVar;
        tm0Var.i = viewGroup;
        lcd lcdVar = new lcd(this.c);
        ViewGroup viewGroup2 = this.b;
        vddVar.E = lcdVar;
        vddVar.F = viewGroup2;
        lcdVar.d.add(vddVar);
        Drawable d = jv8.d(null, this.a, j, cyb.I.o());
        this.t1 = d;
        v15Var.P(d);
        v4b v4bVar = new v4b(this.a, yxbVar, context);
        this.h1 = v4bVar;
        v4bVar.a(tL_starGiftUnique, dlc.h(this.a).e(), null, hi6.M0(2131749660, null), false);
        v4bVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        v4bVar.setLayoutBackground(cyb.e0(bm.M(18.0f), v4bVar, this.b, yxbVar));
        v15Var.addView(v4bVar, h3f.e(-2, -2, 48));
        ac2 ac2Var = new ac2(context);
        this.l1 = ac2Var;
        ac2Var.setClipChildren(false);
        ac2Var.setWindowInsetsProvider(vddVar);
        ac2Var.setInputIslandBubbleDrawable(tm0Var.c(ac2Var, q4e.b(yxbVar), false));
        ac2Var.setUnderKeyboardBackgroundDrawable(tm0Var.c(ac2Var, q4e.b(yxbVar), false));
        FrameLayout inputIslandBubbleContainer = ac2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ac2Var.getInAppKeyboardBubbleContainer();
        w15 w15Var = new w15(this, bm.v0(), v15Var);
        this.n1 = w15Var;
        w15Var.setInAppInsetsController(vddVar);
        w15Var.setOverrideHint(hi6.M0(2131749665, null));
        w15Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!bm.E && ((gw1Var = w15Var.E3) == null || !gw1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        w15Var.X2 = z;
        w15Var.F1(false, false, false);
        w15Var.Q1(true, false);
        w15Var.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
        w15Var.getSendButton().setAlpha(0.0f);
        w15Var.getEditField().setMaxLines(3);
        w15Var.setCustomWindowView(this.c);
        w15Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(w15Var, h3f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ac2Var.getFadeView(), h3f.c(-1.0f, -1));
        this.b.addView(ac2Var, h3f.c(-1.0f, -1));
        w15Var.setDelegate(new x15(this, tL_starGiftUnique));
        az1 az1Var = w15Var.F0;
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
        ezb.U(joVar, cyb.s6, yxbVar);
        joVar.setTypeface(bm.o());
        joVar.setGravity(17);
        this.b.addView(joVar, h3f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? i02Var = new i02(2131232720, yxbVar, context, false);
        this.x1 = i02Var;
        int M = bm.M(38.0f);
        int M2 = bm.M(38.0f);
        i02Var.L = M;
        i02Var.M = M2;
        i02Var.P = bm.M(6.0f);
        i02Var.Q = bm.M(8.0f);
        i02Var.t0 = true;
        this.b.addView((View) i02Var, h3f.e(110, 50, 85));
        i02Var.setScrimViewBackgroundColor(cyb.u0(cyb.X5, this.H0));
        i02Var.setOnClickListener(new View.OnClickListener(this) {
            public final a25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a25 a25Var = this.b;
                switch (b) {
                    case 0:
                        if (a25Var.u1 - a25Var.v1 < 0) {
                            bm.C3(a25Var.r1);
                            return;
                        }
                        z15 z15Var = a25Var.A1;
                        if (z15Var != null) {
                            z15Var.b(a25Var.n1.getTextWithEntities(), a25Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = a25Var.w1;
                        a25Var.w1 = !z2;
                        a25Var.p1.a(z2, true);
                        return;
                    default:
                        a25Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = cyb.Tc;
        zu2.s(textView, i2, yxbVar, 1, 14.0f);
        textView.setText(hi6.M0(2131749661, null));
        textView.setGravity(17);
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setBackground(cyb.e0(bm.M(23.0f) / 2, textView, this.b, yxbVar));
        this.b.addView(textView, h3f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        ezb.X(textView2, i2, yxbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(hi6.M0(2131749662, null));
        frameLayout.addView(textView2, h3f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        yi2 yi2Var = new yi2(18, yxbVar, context);
        this.p1 = yi2Var;
        yi2Var.getCheckBoxBase().j(true);
        yi2Var.getCheckBoxBase().e = 0.9f;
        yi2Var.b(i2, i2, cyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(!this.w1, false);
        v4bVar.getLayout().V = new t15(this, (byte) 1);
        v4bVar.getLayout().U = new t15(this, (byte) 2);
        yi2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(yi2Var, h3f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(cyb.e0(bm.M(16.0f), frameLayout, this.b, yxbVar));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final a25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a25 a25Var = this.b;
                switch (b) {
                    case 0:
                        if (a25Var.u1 - a25Var.v1 < 0) {
                            bm.C3(a25Var.r1);
                            return;
                        }
                        z15 z15Var = a25Var.A1;
                        if (z15Var != null) {
                            z15Var.b(a25Var.n1.getTextWithEntities(), a25Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = a25Var.w1;
                        a25Var.w1 = !z2;
                        a25Var.p1.a(z2, true);
                        return;
                    default:
                        a25Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, h3f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        h3a e0 = cyb.e0(bm.M(16.0f), imageView, this.b, yxbVar);
        int M3 = bm.M(32.0f);
        int M4 = bm.M(32.0f);
        Matrix matrix = em0.a;
        imageView.setBackground(new dm0(M3, M4, e0));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final a25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a25 a25Var = this.b;
                switch (b) {
                    case 0:
                        if (a25Var.u1 - a25Var.v1 < 0) {
                            bm.C3(a25Var.r1);
                            return;
                        }
                        z15 z15Var = a25Var.A1;
                        if (z15Var != null) {
                            z15Var.b(a25Var.n1.getTextWithEntities(), a25Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = a25Var.w1;
                        a25Var.w1 = !z2;
                        a25Var.p1.a(z2, true);
                        return;
                    default:
                        a25Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, h3f.e(56, 56, 53));
        r9f.b(frameLayout, 0.05f, 1.2f);
        r9f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        gx3 gx3Var = new gx3(this, (byte) 27);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(viewGroup3, gx3Var);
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
        wm5 wm5Var = wm5.s;
        if (wm5Var.c()) {
            wm5Var.b();
            TLObject b2 = lj7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new m41(my0Var, this.H0).V(Arrays.asList(b2), hi6.M0(2131749664, null), bm.V2(hi6.a0(null, null, 2131749666, si3.t(b2), d37.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            y15 y15Var = this.x1;
            if (y15Var != null) {
                y15Var.setScrimViewBackgroundColor(cyb.u0(cyb.X5, this.H0));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        w15 w15Var = this.n1;
        if (w15Var != null && w15Var.T0()) {
            w15Var.M0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        vdd vddVar = this.m1;
        int i = vddVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + vddVar.d() + bm.M(9.0f);
        int height = this.b.getHeight();
        v4b v4bVar = this.h1;
        float M = (((bm.M(36.0f) + i) - (bm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - v4bVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - bm.M(14.0f);
        FrameLayout frameLayout = this.o1;
        v4bVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - bm.M(10.0f)) - v4bVar.getHeight()));
        v4bVar.invalidate();
        float y = v4bVar.getY() - bm.M(33.0f);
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
