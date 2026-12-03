package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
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
public final class pz4 extends ky0 {
    public oz4 A1;
    public boolean B1;
    public final s0b h1;
    public final m1d i1;
    public final b35 j1;
    public final im0 k1;
    public final ob2 l1;
    public final n9d m1;
    public final lz4 n1;
    public final FrameLayout o1;
    public final di2 p1;
    public final TextView q1;
    public final un r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final nz4 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public pz4(Context context, rtb rtbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((rtb) null, context, true, true);
        boolean z;
        bw1 bw1Var;
        this.i1 = new m1d();
        n9d n9dVar = new n9d(new iz4(this, (byte) 0));
        this.m1 = n9dVar;
        ol.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = yg7.s1(this.a).l4.O1.f();
        ?? obj = new Object();
        this.j1 = obj;
        im0 im0Var = new im0(obj, obj, obj);
        this.k1 = im0Var;
        kz4 kz4Var = new kz4(this, context);
        this.b = kz4Var;
        int i = this.s0;
        kz4Var.setPadding(i, 0, i, 0);
        yoc yocVar = new yoc(this.b);
        ViewGroup viewGroup = this.b;
        im0Var.h = yocVar;
        im0Var.i = viewGroup;
        b8d b8dVar = new b8d(this.c);
        ViewGroup viewGroup2 = this.b;
        n9dVar.E = b8dVar;
        n9dVar.F = viewGroup2;
        b8dVar.d.add(n9dVar);
        Drawable d = sr8.d(null, this.a, j, wtb.I.o());
        this.t1 = d;
        kz4Var.W(d);
        s0b s0bVar = new s0b(this.a, rtbVar, context);
        this.h1 = s0bVar;
        s0bVar.a(tL_starGiftUnique, xgc.h(this.a).e(), null, of6.M0(2131749682, null), false);
        s0bVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        s0bVar.setLayoutBackground(new tz9(s0bVar, this.b, ol.M(18.0f), z0("paintChatActionBackground")));
        kz4Var.addView(s0bVar, sye.e(-2, -2, 48));
        ob2 ob2Var = new ob2(context);
        this.l1 = ob2Var;
        ob2Var.setClipChildren(false);
        ob2Var.setWindowInsetsProvider(n9dVar);
        ob2Var.setInputIslandBubbleDrawable(im0Var.c(ob2Var, h0e.b(rtbVar), false));
        ob2Var.setUnderKeyboardBackgroundDrawable(im0Var.c(ob2Var, h0e.b(rtbVar), false));
        FrameLayout inputIslandBubbleContainer = ob2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ob2Var.getInAppKeyboardBubbleContainer();
        lz4 lz4Var = new lz4(this, ol.v0(), kz4Var);
        this.n1 = lz4Var;
        lz4Var.setInAppInsetsController(n9dVar);
        lz4Var.setOverrideHint(of6.M0(2131749687, null));
        lz4Var.j6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        lz4Var.i6 = false;
        if (!ol.E && ((bw1Var = lz4Var.E3) == null || !bw1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        lz4Var.X2 = z;
        lz4Var.G1(false, false, false);
        lz4Var.R1(true, false);
        lz4Var.o2.setPadding(0, ol.M(1.0f), ol.M(20.0f), 0);
        lz4Var.getSendButton().setAlpha(0.0f);
        lz4Var.getEditField().setMaxLines(3);
        lz4Var.setCustomWindowView(this.c);
        lz4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(lz4Var, sye.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ob2Var.getFadeView(), sye.c(-1.0f, -1));
        this.b.addView(ob2Var, sye.c(-1.0f, -1));
        lz4Var.setDelegate(new mz4(this, tL_starGiftUnique));
        vy1 vy1Var = lz4Var.F0;
        bx1 bx1Var = new bx1((byte) 0);
        InputFilter[] filters = vy1Var.getFilters();
        if (filters == null) {
            vy1Var.setFilters(new InputFilter[]{bx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = bx1Var;
            vy1Var.setFilters(inputFilterArr);
        }
        un unVar = new un(context, false, false, false);
        this.r1 = unVar;
        unVar.setAllowCancel(true);
        unVar.setScaleProperty(0.6f);
        unVar.setVisibility(8);
        unVar.setTextSize(ol.M(15.0f));
        uub.U(unVar, wtb.y6, rtbVar);
        unVar.setTypeface(ol.o());
        unVar.setGravity(17);
        this.b.addView(unVar, sye.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? c02Var = new c02(2131232714, rtbVar, context, false);
        this.x1 = c02Var;
        int M = ol.M(38.0f);
        int M2 = ol.M(38.0f);
        c02Var.L = M;
        c02Var.M = M2;
        c02Var.P = ol.M(6.0f);
        c02Var.Q = ol.M(8.0f);
        c02Var.t0 = true;
        this.b.addView((View) c02Var, sye.e(110, 50, 85));
        c02Var.setScrimViewBackgroundColor(wtb.v0(wtb.d6, this.H0));
        c02Var.setOnClickListener(new View.OnClickListener(this) {
            public final pz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pz4 pz4Var = this.b;
                switch (b) {
                    case 0:
                        if (pz4Var.u1 - pz4Var.v1 < 0) {
                            ol.A3(pz4Var.r1);
                            return;
                        }
                        oz4 oz4Var = pz4Var.A1;
                        if (oz4Var != null) {
                            oz4Var.b(pz4Var.n1.getTextWithEntities(), pz4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = pz4Var.w1;
                        pz4Var.w1 = !z2;
                        pz4Var.p1.a(z2, true);
                        return;
                    default:
                        pz4Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = wtb.Zc;
        ig4.w(textView, i2, rtbVar, 1, 14.0f);
        textView.setText(of6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        textView.setBackground(new tz9(textView, this.b, ol.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, sye.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        uub.X(textView2, i2, rtbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(of6.M0(2131749684, null));
        frameLayout.addView(textView2, sye.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        di2 di2Var = new di2(18, rtbVar, context);
        this.p1 = di2Var;
        di2Var.getCheckBoxBase().j(true);
        di2Var.getCheckBoxBase().e = 0.9f;
        di2Var.b(i2, i2, wtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(!this.w1, false);
        s0bVar.getLayout().V = new iz4(this, (byte) 1);
        s0bVar.getLayout().U = new iz4(this, (byte) 2);
        di2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(di2Var, sye.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new tz9(frameLayout, this.b, ol.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final pz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pz4 pz4Var = this.b;
                switch (b) {
                    case 0:
                        if (pz4Var.u1 - pz4Var.v1 < 0) {
                            ol.A3(pz4Var.r1);
                            return;
                        }
                        oz4 oz4Var = pz4Var.A1;
                        if (oz4Var != null) {
                            oz4Var.b(pz4Var.n1.getTextWithEntities(), pz4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = pz4Var.w1;
                        pz4Var.w1 = !z2;
                        pz4Var.p1.a(z2, true);
                        return;
                    default:
                        pz4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, sye.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        tz9 tz9Var = new tz9(imageView, this.b, ol.M(16.0f), z0("paintChatActionBackground"));
        int M3 = ol.M(32.0f);
        int M4 = ol.M(32.0f);
        Matrix matrix = rl0.a;
        imageView.setBackground(new ql0(M3, M4, tz9Var));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final pz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pz4 pz4Var = this.b;
                switch (b) {
                    case 0:
                        if (pz4Var.u1 - pz4Var.v1 < 0) {
                            ol.A3(pz4Var.r1);
                            return;
                        }
                        oz4 oz4Var = pz4Var.A1;
                        if (oz4Var != null) {
                            oz4Var.b(pz4Var.n1.getTextWithEntities(), pz4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = pz4Var.w1;
                        pz4Var.w1 = !z2;
                        pz4Var.p1.a(z2, true);
                        return;
                    default:
                        pz4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, sye.e(56, 56, 53));
        d5f.b(frameLayout, 0.05f, 1.2f);
        d5f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        iw3 iw3Var = new iw3(this, (byte) 27);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(viewGroup3, iw3Var);
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override
    public final void E() {
        super.E();
        this.n1.g1();
    }

    @Override
    public final void i0() {
        n0(false);
        sy syVar = new sy(this, (byte) 10);
        by0 by0Var = this.c;
        t31.a(by0Var, syVar);
        gk5 gk5Var = gk5.s;
        if (gk5Var.c()) {
            gk5Var.b();
            TLObject b2 = yg7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new b41(by0Var, this.H0).V(Arrays.asList(b2), of6.M0(2131749686, null), ol.T2(of6.a0(null, null, 2131749688, uh3.t(b2), my6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            nz4 nz4Var = this.x1;
            if (nz4Var != null) {
                nz4Var.setScrimViewBackgroundColor(wtb.v0(wtb.d6, this.H0));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        lz4 lz4Var = this.n1;
        if (lz4Var != null && lz4Var.U0()) {
            lz4Var.N0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        n9d n9dVar = this.m1;
        int i = n9dVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + n9dVar.d() + ol.M(9.0f);
        int height = this.b.getHeight();
        s0b s0bVar = this.h1;
        float M = (((ol.M(36.0f) + i) - (ol.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - s0bVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - ol.M(14.0f);
        FrameLayout frameLayout = this.o1;
        s0bVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - ol.M(10.0f)) - s0bVar.getHeight()));
        s0bVar.invalidate();
        float y = s0bVar.getY() - ol.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + ol.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final Paint z0(String str) {
        Paint paint;
        rtb rtbVar = this.H0;
        if (rtbVar != null) {
            paint = rtbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return wtb.T0("paintChatActionBackground");
    }
}
