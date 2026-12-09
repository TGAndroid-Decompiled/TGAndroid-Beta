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
public final class j15 extends vy0 {
    public i15 A1;
    public boolean B1;
    public final k3b h1;
    public final f4d i1;
    public final w45 j1;
    public final sm0 k1;
    public final yb2 l1;
    public final bcd m1;
    public final f15 n1;
    public final FrameLayout o1;
    public final mi2 p1;
    public final TextView q1;
    public final io r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final h15 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public j15(Context context, iwb iwbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((iwb) null, context, true, true);
        boolean z;
        kw1 kw1Var;
        this.i1 = new f4d();
        bcd bcdVar = new bcd(new c15(this, (byte) 0));
        this.m1 = bcdVar;
        bm.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = xi7.s1(this.a).n4.P1.f();
        ?? obj = new Object();
        this.j1 = obj;
        sm0 sm0Var = new sm0(obj, obj, obj);
        this.k1 = sm0Var;
        e15 e15Var = new e15(this, context);
        this.b = e15Var;
        int i = this.s0;
        e15Var.setPadding(i, 0, i, 0);
        prc prcVar = new prc(this.b);
        ViewGroup viewGroup = this.b;
        sm0Var.h = prcVar;
        sm0Var.i = viewGroup;
        qad qadVar = new qad(this.c);
        ViewGroup viewGroup2 = this.b;
        bcdVar.E = qadVar;
        bcdVar.F = viewGroup2;
        qadVar.d.add(bcdVar);
        Drawable d = pu8.d(null, this.a, j, nwb.I.o());
        this.t1 = d;
        e15Var.P(d);
        k3b k3bVar = new k3b(this.a, iwbVar, context);
        this.h1 = k3bVar;
        k3bVar.a(tL_starGiftUnique, njc.h(this.a).e(), null, kh6.M0(2131749674, null), false);
        k3bVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        k3bVar.setLayoutBackground(new h2a(k3bVar, this.b, bm.M(18.0f), z0("paintChatActionBackground")));
        e15Var.addView(k3bVar, k1f.e(-2, -2, 48));
        yb2 yb2Var = new yb2(context);
        this.l1 = yb2Var;
        yb2Var.setClipChildren(false);
        yb2Var.setWindowInsetsProvider(bcdVar);
        yb2Var.setInputIslandBubbleDrawable(sm0Var.c(yb2Var, v2e.b(iwbVar), false));
        yb2Var.setUnderKeyboardBackgroundDrawable(sm0Var.c(yb2Var, v2e.b(iwbVar), false));
        FrameLayout inputIslandBubbleContainer = yb2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = yb2Var.getInAppKeyboardBubbleContainer();
        f15 f15Var = new f15(this, bm.v0(), e15Var);
        this.n1 = f15Var;
        f15Var.setInAppInsetsController(bcdVar);
        f15Var.setOverrideHint(kh6.M0(2131749679, null));
        f15Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!bm.E && ((kw1Var = f15Var.E3) == null || !kw1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        f15Var.X2 = z;
        f15Var.F1(false, false, false);
        f15Var.Q1(true, false);
        f15Var.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
        f15Var.getSendButton().setAlpha(0.0f);
        f15Var.getEditField().setMaxLines(3);
        f15Var.setCustomWindowView(this.c);
        f15Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(f15Var, k1f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(yb2Var.getFadeView(), k1f.c(-1.0f, -1));
        this.b.addView(yb2Var, k1f.c(-1.0f, -1));
        f15Var.setDelegate(new g15(this, tL_starGiftUnique));
        ez1 ez1Var = f15Var.F0;
        kx1 kx1Var = new kx1((byte) 0);
        InputFilter[] filters = ez1Var.getFilters();
        if (filters == null) {
            ez1Var.setFilters(new InputFilter[]{kx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = kx1Var;
            ez1Var.setFilters(inputFilterArr);
        }
        io ioVar = new io(context, false, false, false);
        this.r1 = ioVar;
        ioVar.setAllowCancel(true);
        ioVar.setScaleProperty(0.6f);
        ioVar.setVisibility(8);
        ioVar.setTextSize(bm.M(15.0f));
        lxb.U(ioVar, nwb.y6, iwbVar);
        ioVar.setTypeface(bm.o());
        ioVar.setGravity(17);
        this.b.addView(ioVar, k1f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? l02Var = new l02(2131232720, iwbVar, context, false);
        this.x1 = l02Var;
        int M = bm.M(38.0f);
        int M2 = bm.M(38.0f);
        l02Var.L = M;
        l02Var.M = M2;
        l02Var.P = bm.M(6.0f);
        l02Var.Q = bm.M(8.0f);
        l02Var.t0 = true;
        this.b.addView((View) l02Var, k1f.e(110, 50, 85));
        l02Var.setScrimViewBackgroundColor(nwb.w0(nwb.d6, this.H0));
        l02Var.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        if (j15Var.u1 - j15Var.v1 < 0) {
                            bm.C3(j15Var.r1);
                            return;
                        }
                        i15 i15Var = j15Var.A1;
                        if (i15Var != null) {
                            i15Var.b(j15Var.n1.getTextWithEntities(), j15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j15Var.w1;
                        j15Var.w1 = !z2;
                        j15Var.p1.a(z2, true);
                        return;
                    default:
                        j15Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = nwb.Zc;
        bh4.w(textView, i2, iwbVar, 1, 14.0f);
        textView.setText(kh6.M0(2131749675, null));
        textView.setGravity(17);
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setBackground(new h2a(textView, this.b, bm.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, k1f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        lxb.X(textView2, i2, iwbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(kh6.M0(2131749676, null));
        frameLayout.addView(textView2, k1f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        mi2 mi2Var = new mi2(18, iwbVar, context);
        this.p1 = mi2Var;
        mi2Var.getCheckBoxBase().j(true);
        mi2Var.getCheckBoxBase().e = 0.9f;
        mi2Var.b(i2, i2, nwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(!this.w1, false);
        k3bVar.getLayout().V = new c15(this, (byte) 1);
        k3bVar.getLayout().U = new c15(this, (byte) 2);
        mi2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(mi2Var, k1f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new h2a(frameLayout, this.b, bm.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        if (j15Var.u1 - j15Var.v1 < 0) {
                            bm.C3(j15Var.r1);
                            return;
                        }
                        i15 i15Var = j15Var.A1;
                        if (i15Var != null) {
                            i15Var.b(j15Var.n1.getTextWithEntities(), j15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j15Var.w1;
                        j15Var.w1 = !z2;
                        j15Var.p1.a(z2, true);
                        return;
                    default:
                        j15Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, k1f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        h2a h2aVar = new h2a(imageView, this.b, bm.M(16.0f), z0("paintChatActionBackground"));
        int M3 = bm.M(32.0f);
        int M4 = bm.M(32.0f);
        Matrix matrix = dm0.a;
        imageView.setBackground(new cm0(M3, M4, h2aVar));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        if (j15Var.u1 - j15Var.v1 < 0) {
                            bm.C3(j15Var.r1);
                            return;
                        }
                        i15 i15Var = j15Var.A1;
                        if (i15Var != null) {
                            i15Var.b(j15Var.n1.getTextWithEntities(), j15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j15Var.w1;
                        j15Var.w1 = !z2;
                        j15Var.p1.a(z2, true);
                        return;
                    default:
                        j15Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, k1f.e(56, 56, 53));
        w7f.b(frameLayout, 0.05f, 1.2f);
        w7f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        nw3 nw3Var = new nw3(this, (byte) 28);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(viewGroup3, nw3Var);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override
    public final void F() {
        super.F();
        this.n1.f1();
    }

    @Override
    public final void i0() {
        n0(false);
        ez ezVar = new ez(this, (byte) 10);
        my0 my0Var = this.c;
        e41.a(my0Var, ezVar);
        am5 am5Var = am5.s;
        if (am5Var.c()) {
            am5Var.b();
            TLObject b2 = xi7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new m41(my0Var, this.H0).V(Arrays.asList(b2), kh6.M0(2131749678, null), bm.V2(kh6.a0(null, null, 2131749680, gi3.t(b2), j07.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            h15 h15Var = this.x1;
            if (h15Var != null) {
                h15Var.setScrimViewBackgroundColor(nwb.w0(nwb.d6, this.H0));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        f15 f15Var = this.n1;
        if (f15Var != null && f15Var.T0()) {
            f15Var.M0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        bcd bcdVar = this.m1;
        int i = bcdVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + bcdVar.d() + bm.M(9.0f);
        int height = this.b.getHeight();
        k3b k3bVar = this.h1;
        float M = (((bm.M(36.0f) + i) - (bm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - k3bVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - bm.M(14.0f);
        FrameLayout frameLayout = this.o1;
        k3bVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - bm.M(10.0f)) - k3bVar.getHeight()));
        k3bVar.invalidate();
        float y = k3bVar.getY() - bm.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + bm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final Paint z0(String str) {
        Paint paint;
        iwb iwbVar = this.H0;
        if (iwbVar != null) {
            paint = iwbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return nwb.U0("paintChatActionBackground");
    }
}
