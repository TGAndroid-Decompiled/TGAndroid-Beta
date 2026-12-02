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
public final class qz4 extends ky0 {
    public pz4 A1;
    public boolean B1;
    public final t0b h1;
    public final n1d i1;
    public final c35 j1;
    public final im0 k1;
    public final ob2 l1;
    public final o9d m1;
    public final mz4 n1;
    public final FrameLayout o1;
    public final di2 p1;
    public final TextView q1;
    public final un r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final oz4 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public qz4(Context context, stb stbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((stb) null, context, true, true);
        boolean z;
        bw1 bw1Var;
        this.i1 = new n1d();
        o9d o9dVar = new o9d(new jz4(this, (byte) 0));
        this.m1 = o9dVar;
        ol.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = zg7.s1(this.a).l4.N1.f();
        ?? obj = new Object();
        this.j1 = obj;
        im0 im0Var = new im0(obj, obj, obj);
        this.k1 = im0Var;
        lz4 lz4Var = new lz4(this, context);
        this.b = lz4Var;
        int i = this.s0;
        lz4Var.setPadding(i, 0, i, 0);
        zoc zocVar = new zoc(this.b);
        ViewGroup viewGroup = this.b;
        im0Var.h = zocVar;
        im0Var.i = viewGroup;
        c8d c8dVar = new c8d(this.c);
        ViewGroup viewGroup2 = this.b;
        o9dVar.E = c8dVar;
        o9dVar.F = viewGroup2;
        c8dVar.d.add(o9dVar);
        Drawable d = tr8.d(null, this.a, j, xtb.I.o());
        this.t1 = d;
        lz4Var.W(d);
        t0b t0bVar = new t0b(this.a, stbVar, context);
        this.h1 = t0bVar;
        t0bVar.a(tL_starGiftUnique, ygc.h(this.a).e(), null, pf6.M0(2131749682, null), false);
        t0bVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        t0bVar.setLayoutBackground(new uz9(t0bVar, this.b, ol.M(18.0f), z0("paintChatActionBackground")));
        lz4Var.addView(t0bVar, tye.e(-2, -2, 48));
        ob2 ob2Var = new ob2(context);
        this.l1 = ob2Var;
        ob2Var.setClipChildren(false);
        ob2Var.setWindowInsetsProvider(o9dVar);
        ob2Var.setInputIslandBubbleDrawable(im0Var.c(ob2Var, i0e.b(stbVar), false));
        ob2Var.setUnderKeyboardBackgroundDrawable(im0Var.c(ob2Var, i0e.b(stbVar), false));
        FrameLayout inputIslandBubbleContainer = ob2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ob2Var.getInAppKeyboardBubbleContainer();
        mz4 mz4Var = new mz4(this, ol.v0(), lz4Var);
        this.n1 = mz4Var;
        mz4Var.setInAppInsetsController(o9dVar);
        mz4Var.setOverrideHint(pf6.M0(2131749687, null));
        mz4Var.j6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        mz4Var.i6 = false;
        if (!ol.E && ((bw1Var = mz4Var.E3) == null || !bw1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        mz4Var.X2 = z;
        mz4Var.G1(false, false, false);
        mz4Var.R1(true, false);
        mz4Var.o2.setPadding(0, ol.M(1.0f), ol.M(20.0f), 0);
        mz4Var.getSendButton().setAlpha(0.0f);
        mz4Var.getEditField().setMaxLines(3);
        mz4Var.setCustomWindowView(this.c);
        mz4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(mz4Var, tye.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ob2Var.getFadeView(), tye.c(-1.0f, -1));
        this.b.addView(ob2Var, tye.c(-1.0f, -1));
        mz4Var.setDelegate(new nz4(this, tL_starGiftUnique));
        vy1 vy1Var = mz4Var.F0;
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
        vub.U(unVar, xtb.y6, stbVar);
        unVar.setTypeface(ol.o());
        unVar.setGravity(17);
        this.b.addView(unVar, tye.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? c02Var = new c02(2131232714, stbVar, context, false);
        this.x1 = c02Var;
        int M = ol.M(38.0f);
        int M2 = ol.M(38.0f);
        c02Var.L = M;
        c02Var.M = M2;
        c02Var.P = ol.M(6.0f);
        c02Var.Q = ol.M(8.0f);
        c02Var.t0 = true;
        this.b.addView((View) c02Var, tye.e(110, 50, 85));
        c02Var.setScrimViewBackgroundColor(xtb.v0(xtb.d6, this.H0));
        c02Var.setOnClickListener(new View.OnClickListener(this) {
            public final qz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qz4 qz4Var = this.b;
                switch (b) {
                    case 0:
                        if (qz4Var.u1 - qz4Var.v1 < 0) {
                            ol.A3(qz4Var.r1);
                            return;
                        }
                        pz4 pz4Var = qz4Var.A1;
                        if (pz4Var != null) {
                            pz4Var.b(qz4Var.n1.getTextWithEntities(), qz4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = qz4Var.w1;
                        qz4Var.w1 = !z2;
                        qz4Var.p1.a(z2, true);
                        return;
                    default:
                        qz4Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = xtb.Zc;
        jg4.w(textView, i2, stbVar, 1, 14.0f);
        textView.setText(pf6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        textView.setBackground(new uz9(textView, this.b, ol.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, tye.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        vub.X(textView2, i2, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(pf6.M0(2131749684, null));
        frameLayout.addView(textView2, tye.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        di2 di2Var = new di2(18, stbVar, context);
        this.p1 = di2Var;
        di2Var.getCheckBoxBase().j(true);
        di2Var.getCheckBoxBase().e = 0.9f;
        di2Var.b(i2, i2, xtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(!this.w1, false);
        t0bVar.getLayout().V = new jz4(this, (byte) 1);
        t0bVar.getLayout().U = new jz4(this, (byte) 2);
        di2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(di2Var, tye.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new uz9(frameLayout, this.b, ol.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final qz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qz4 qz4Var = this.b;
                switch (b) {
                    case 0:
                        if (qz4Var.u1 - qz4Var.v1 < 0) {
                            ol.A3(qz4Var.r1);
                            return;
                        }
                        pz4 pz4Var = qz4Var.A1;
                        if (pz4Var != null) {
                            pz4Var.b(qz4Var.n1.getTextWithEntities(), qz4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = qz4Var.w1;
                        qz4Var.w1 = !z2;
                        qz4Var.p1.a(z2, true);
                        return;
                    default:
                        qz4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, tye.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        uz9 uz9Var = new uz9(imageView, this.b, ol.M(16.0f), z0("paintChatActionBackground"));
        int M3 = ol.M(32.0f);
        int M4 = ol.M(32.0f);
        Matrix matrix = rl0.a;
        imageView.setBackground(new ql0(M3, M4, uz9Var));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final qz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qz4 qz4Var = this.b;
                switch (b) {
                    case 0:
                        if (qz4Var.u1 - qz4Var.v1 < 0) {
                            ol.A3(qz4Var.r1);
                            return;
                        }
                        pz4 pz4Var = qz4Var.A1;
                        if (pz4Var != null) {
                            pz4Var.b(qz4Var.n1.getTextWithEntities(), qz4Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = qz4Var.w1;
                        qz4Var.w1 = !z2;
                        qz4Var.p1.a(z2, true);
                        return;
                    default:
                        qz4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, tye.e(56, 56, 53));
        e5f.b(frameLayout, 0.05f, 1.2f);
        e5f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        iw3 iw3Var = new iw3(this, (byte) 27);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup3, iw3Var);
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
        hk5 hk5Var = hk5.s;
        if (hk5Var.c()) {
            hk5Var.b();
            TLObject b2 = zg7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new b41(by0Var, this.H0).V(Arrays.asList(b2), pf6.M0(2131749686, null), ol.T2(pf6.a0(null, null, 2131749688, uh3.t(b2), ny6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            oz4 oz4Var = this.x1;
            if (oz4Var != null) {
                oz4Var.setScrimViewBackgroundColor(xtb.v0(xtb.d6, this.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        mz4 mz4Var = this.n1;
        if (mz4Var != null && mz4Var.U0()) {
            mz4Var.N0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        o9d o9dVar = this.m1;
        int i = o9dVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + o9dVar.d() + ol.M(9.0f);
        int height = this.b.getHeight();
        t0b t0bVar = this.h1;
        float M = (((ol.M(36.0f) + i) - (ol.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - t0bVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - ol.M(14.0f);
        FrameLayout frameLayout = this.o1;
        t0bVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - ol.M(10.0f)) - t0bVar.getHeight()));
        t0bVar.invalidate();
        float y = t0bVar.getY() - ol.M(33.0f);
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
        stb stbVar = this.H0;
        if (stbVar != null) {
            paint = stbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return xtb.T0("paintChatActionBackground");
    }
}
