package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public class m35 extends FrameLayout implements zxb {
    public static final int[] x0 = {-2781403, -3635939};
    public final mf0 E;
    public FrameLayout.LayoutParams F;
    public final zt8 G;
    public final zt8 H;
    public final TextView I;
    public final TextView J;
    public final kd K;
    public final wb L;
    public final TextView M;
    public final TextView N;
    public c8b O;
    public boolean P;
    public float Q;
    public xub R;
    public xub S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final cyb b;
    public final gn b0;
    public final dma c;
    public k25 c0;
    public final FrameLayout d;
    public TL_stars.StarGift d0;
    public final j35 e;
    public boolean e0;
    public final n35 f;
    public boolean f0;
    public TL_stars.SavedStarGift g0;
    public final ad0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public k25 l0;
    public TLRPC.Document m0;
    public final mf0 n;
    public TL_stars.SavedStarGift n0;
    public yi2 o0;
    public int p0;
    public boolean q0;
    public final FrameLayout.LayoutParams r;
    public boolean r0;
    public final FrameLayout.LayoutParams s;
    public int s0;
    public int[] t0;
    public byte u0;
    public boolean v0;
    public final FrameLayout w;
    public boolean w0;
    public final ImageView x;
    public final TextView y;

    public m35(int i, cyb cybVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.Q = -1.0f;
        this.T = new Rect();
        this.b0 = new gn(this, 0L, 320L, f73.h);
        this.p0 = -1;
        this.w0 = gyb.I.o();
        this.a = i;
        this.b = cybVar;
        v9f.b(this, 0.04f, 1.5f);
        this.c = new dma(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        j35 j35Var = new j35(cybVar, frameLayout, true);
        this.e = j35Var;
        frameLayout.setBackground(j35Var);
        addView(frameLayout, l3f.e(-1, -1, 119));
        n35 n35Var = new n35(context);
        this.f = n35Var;
        addView(n35Var, l3f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.E = mf0Var;
        mf0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = l3f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(mf0Var, d);
        zt8 zt8Var = new zt8(3, cybVar, context);
        this.G = zt8Var;
        zt8Var.setImageReceiver(mf0Var.getImageReceiver());
        frameLayout.addView(zt8Var, l3f.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        zt8 zt8Var2 = new zt8(4, cybVar, context);
        this.H = zt8Var2;
        zt8Var2.setImageReceiver(mf0Var.getImageReceiver());
        frameLayout.addView(zt8Var2, l3f.e(44, 44, 17));
        zt8Var2.setAlpha(0.0f);
        zt8Var2.setScaleX(0.3f);
        zt8Var2.setScaleY(0.3f);
        zt8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i4 = gyb.A6;
        izb.X(textView, i4, cybVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        TextView l = ft8.l(frameLayout, textView, l3f.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        izb.X(l, i4, cybVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, l3f.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 24, context, this);
        this.K = kdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(kdVar, l3f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.L = wbVar;
        wbVar.setBackgroundColor(-16776961);
        kdVar.addView(wbVar, l3f.c(0.0f, 0));
        kdVar.addView(textView2, l3f.e(-2, 26, 17));
        if (gyb.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        wbVar.setBackground(new r35(i2));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (gyb.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, l3f.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new ad0((cyb) null);
        mf0 mf0Var2 = new mf0(context);
        this.n = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(20.0f));
        mf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = l3f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(mf0Var2, d2);
        this.s = l3f.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = jo4.k(context, 2131232211);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, l3f.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, l3f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231962);
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, l3f.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(bm.o());
        textView4.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, l3f.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        n35Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        TL_stars.SavedStarGift savedStarGift = this.g0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) starGift;
            }
            return null;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(gyb.u0(i, this.b));
        this.p0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = gyb.I.o();
        this.w0 = o;
        if (this.v0) {
            i = 1090519039;
        } else if (o) {
            i = 518759725;
        } else {
            i = 1088989954;
        }
        if (o) {
            i2 = -1333971;
        } else if (this.u0 == 2) {
            i2 = -4229632;
        } else {
            i2 = -2722014;
        }
        this.L.setBackground(new r35(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(gyb.Y(bm.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.uj));
        hashSet.add(Integer.valueOf(gyb.vj));
        hashSet.add(Integer.valueOf(gyb.dk));
        hashSet.add(Integer.valueOf(gyb.fk));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    public void b(defpackage.r06 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m35.b(r06, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.o0 == null) {
            yi2 yi2Var = new yi2(21, null, getContext());
            this.o0 = yi2Var;
            yi2Var.b(-1, gyb.X5, gyb.e7);
            this.o0.setDrawUnchecked(false);
            this.d.addView(this.o0, l3f.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.o0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        int i;
        float f;
        TL_stars.SavedStarGift savedStarGift;
        float f2;
        if (this.V == z) {
            return;
        }
        this.V = z;
        boolean z3 = true;
        float f3 = 0.0f;
        float f4 = 0.3f;
        FrameLayout frameLayout = this.w;
        if (z2) {
            frameLayout.setVisibility(0);
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.3f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            scaleX.scaleY(f4).withEndAction(new k35(this, z, (byte) 1)).start();
        } else {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
            if (z) {
                f3 = 1.0f;
            }
            frameLayout.setAlpha(f3);
            if (z) {
                f = 1.0f;
            } else {
                f = 0.3f;
            }
            frameLayout.setScaleX(f);
            if (z) {
                f4 = 1.0f;
            }
            frameLayout.setScaleY(f4);
        }
        if (this.V || !this.a0 || this.j0 || (savedStarGift = this.g0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            z3 = false;
        }
        g(z3, z2);
        l();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        float d = this.b0.d(this.a0);
        if (d > 0.0f) {
            this.c.a(canvas, d);
        }
        canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(boolean z, boolean z2) {
        boolean z3;
        TL_stars.SavedStarGift savedStarGift;
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        if (!z2) {
            this.b0.a(z);
        }
        invalidate();
        if (!this.V && z && !this.j0 && (savedStarGift = this.g0) != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            z3 = true;
        } else {
            z3 = false;
        }
        g(z3, z2);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float f2;
        this.e.g(z, z2);
        float f3 = 0.0f;
        ImageView imageView = this.x;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (z) {
                f2 = bm.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = bm.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(f73.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = bm.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = bm.M(6.0f);
        }
        imageView.setTranslationY(f3);
    }

    public final void g(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.W == z) {
            return;
        }
        this.W = z;
        float f3 = 0.0f;
        int i = 0;
        float f4 = 0.3f;
        zt8 zt8Var = this.H;
        if (z2) {
            zt8Var.setVisibility(0);
            ViewPropertyAnimator animate = zt8Var.animate();
            if (z) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.3f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            scaleX.scaleY(f4).withEndAction(new k35(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        zt8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        zt8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        zt8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        zt8Var.setScaleY(f4);
    }

    public TL_stars.StarGift getGift() {
        return this.d0;
    }

    public long getGiftId() {
        TL_stars.StarGift starGift = this.d0;
        if (starGift != null) {
            return starGift.id;
        }
        return 0L;
    }

    public k25 getPremiumTier() {
        return this.c0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.g0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m35.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        Integer num;
        Integer num2;
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        byte b;
        byte b2;
        boolean z3;
        boolean z4;
        long j;
        float f3;
        float f4;
        c8b c8bVar = this.O;
        if (c8bVar != null) {
            c8bVar.run();
            this.O = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) g7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        j35 j35Var = this.e;
        j35Var.e(stargiftattributebackdrop);
        j35Var.f((TL_stars.starGiftAttributePattern) g7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        j35Var.h(null);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        mf0 mf0Var = this.E;
        mf0Var.setTranslationY(0.0f);
        zt8 zt8Var = this.G;
        zt8Var.I = true;
        zt8Var.J = false;
        zt8Var.invalidate();
        if (stargiftattributebackdrop != null) {
            num = Integer.valueOf(gyb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num = null;
        }
        zt8Var.setBlendWithColor(num);
        zt8 zt8Var2 = this.H;
        zt8Var2.I = true;
        zt8Var2.J = false;
        zt8Var2.invalidate();
        if (stargiftattributebackdrop != null) {
            num2 = Integer.valueOf(gyb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num2 = null;
        }
        zt8Var2.setBlendWithColor(num2);
        if (savedStarGift.gift.resale_ton_only) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.x;
        imageView.setVisibility(i);
        FrameLayout frameLayout = this.w;
        if (stargiftattributebackdrop != null) {
            i2 = -16777216;
            frameLayout.setBackground(gyb.H(bm.M(20.0f), gyb.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i2 = -16777216;
            int M = bm.M(20.0f);
            int i4 = gyb.xi;
            cyb cybVar = this.b;
            izb.B(frameLayout, gyb.H(M, gyb.u0(i4, cybVar)), izb.M(i4), cybVar);
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 17;
        mf0Var.setLayoutParams(layoutParams);
        float f5 = 0.4f;
        if (this.n0 == savedStarGift) {
            zt8Var.setVisibility(0);
            ViewPropertyAnimator animate = zt8Var.animate();
            if (savedStarGift.unsaved) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (savedStarGift.unsaved) {
                f4 = 1.0f;
            } else {
                f4 = 0.4f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f4);
            if (savedStarGift.unsaved) {
                f5 = 1.0f;
            }
            scaleX.scaleY(f5).setDuration(350L).setInterpolator(f73.h).withEndAction(new si4(this, savedStarGift, (byte) 15)).start();
        } else {
            if (savedStarGift.unsaved) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            zt8Var.setAlpha(f);
            if (savedStarGift.unsaved) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            zt8Var.setScaleX(f2);
            if (savedStarGift.unsaved) {
                f5 = 1.0f;
            }
            zt8Var.setScaleY(f5);
            if (savedStarGift.unsaved) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            zt8Var.setVisibility(i3);
        }
        boolean z5 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        mf0 mf0Var2 = this.n;
        mf0Var2.setColorFilter(null);
        this.r0 = false;
        mf0Var2.setLayoutParams(this.r);
        int i5 = this.a;
        if (z5 && savedStarGift.name_hidden) {
            mf0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            mf0Var2.setVisibility(0);
            lp2 a = g9b.a(44, "anonymous");
            int M2 = bm.M(16.0f);
            int M3 = bm.M(16.0f);
            a.e = M2;
            a.f = M3;
            mf0Var2.setImageDrawable(a);
        } else {
            long n = si3.n(savedStarGift.from_id);
            int i6 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            ad0 ad0Var = this.h;
            if (i6 > 0) {
                TLRPC.User X1 = oj7.s1(i5).X1(Long.valueOf(n));
                if (X1 != null) {
                    mf0Var2.setVisibility(0);
                    ad0Var.q(X1);
                    mf0Var2.g(X1, ad0Var);
                } else {
                    mf0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = oj7.s1(i5).M0(Long.valueOf(-n));
                if (M0 != null) {
                    mf0Var2.setVisibility(0);
                    ad0Var.p(M0);
                    mf0Var2.g(M0, ad0Var);
                } else {
                    mf0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.L;
        kd kdVar = this.K;
        TextView textView = this.M;
        if (stargiftattributebackdrop != null && savedStarGift.gift.resell_amount != null) {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams2 = this.F;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            textView.setPadding(bm.M(8.0f), 0, bm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            ip2[] ip2VarArr = new ip2[1];
            boolean p = y18.p(savedStarGift.gift);
            TL_stars.StarGift starGift = savedStarGift.gift;
            jk jkVar = jk.b;
            if (p) {
                if (starGift == null) {
                    j = 0;
                } else {
                    j = starGift.getResellAmount(jkVar).b;
                }
                textView.setText(m9b.u1(m9b.Y0(true, "XTR " + ((Object) m9b.I0(ik.j(j, jkVar).q(), 1.0f, ',')), 1.2f, ip2VarArr), true));
            } else if (starGift.resale_ton_only && si3.n(starGift.owner_id) == ilc.h(i5).e()) {
                textView.setText(m9b.u1(m9b.Y0(true, "XTR " + ((Object) m9b.I0(savedStarGift.gift.getResellAmount(jkVar).q(), 1.0f, ',')), 1.2f, ip2VarArr), true));
            } else {
                textView.setText(m9b.V0("XTR ".concat(ki6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, ip2VarArr));
            }
            ip2 ip2Var = ip2VarArr[0];
            if (ip2Var != null) {
                ip2Var.r = 0.0f;
                ip2Var.s = bm.M(0.5f);
            }
            int s = gyb.s(stargiftattributebackdrop.center_color | i2, gyb.p1(0.55f, stargiftattributebackdrop.pattern_color | i2));
            this.u0 = (byte) 0;
            wbVar.setBackground(new r35(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(gyb.Y(bm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(79.0f);
        } else {
            if (z) {
                textView.setVisibility(8);
                this.F.topMargin = bm.M(12.0f);
                this.F.bottomMargin = bm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams3 = this.F;
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            }
            if (z5) {
                textView.setPadding(bm.M(8.0f), b, bm.M(8.0f), b);
                zu2.p(12.0f, 1, 2131750007, textView, null);
                b2 = b;
            } else {
                textView.setPadding(bm.M(8.0f), b, bm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift2 = savedStarGift.gift;
                long j2 = starGift2.stars;
                long j3 = savedStarGift.convert_stars;
                if (j3 <= 0) {
                    j3 = starGift2.convert_stars;
                }
                b2 = 0;
                textView.setText(m9b.c1(false, "XTR ".concat(ki6.E(Math.max(j2, j3), ',')), 0.66f, null));
            }
            if (z5) {
                this.u0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new r35(1090519039));
                imageView.setBackground(gyb.Y(bm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.u0 = (byte) 2;
                this.v0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(103.0f);
        }
        this.N.setVisibility(8);
        this.n0 = savedStarGift;
        this.l0 = null;
        TL_stars.SavedStarGift savedStarGift2 = this.g0;
        this.c0 = null;
        this.d0 = null;
        this.f0 = false;
        this.g0 = savedStarGift;
        this.h0 = false;
        this.i0 = false;
        this.j0 = z2;
        this.R = null;
        this.S = null;
        if (savedStarGift.pinned_to_top && (!z5 || savedStarGift.name_hidden)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (savedStarGift2 == savedStarGift) {
            z4 = true;
        } else {
            z4 = false;
        }
        d(z3, z4);
        l();
        if (savedStarGift2 == savedStarGift) {
            return true;
        }
        return false;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        mf0 mf0Var = this.E;
        if (document == null) {
            mf0Var.c();
            this.m0 = null;
        } else if (this.m0 == document) {
        } else {
            this.m0 = document;
            TLRPC.PhotoSize x = xf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            mf0Var.k(vt5.b(document), "80_80_nolimit_pcache", vt5.c(x, document), "80_80_nolimit_pcache", ls3.f(document, gyb.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        TL_stars.TL_starGiftUnique uniqueStarGift;
        String concat;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i;
        ColorMatrixColorFilter colorMatrixColorFilter;
        boolean z3;
        if (this.Q != f) {
            this.Q = f;
            TL_stars.TL_starGiftUnique uniqueStarGift2 = getUniqueStarGift();
            if (uniqueStarGift2 == null) {
                stargiftattributebackdrop = null;
            } else {
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) g7b.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
            }
            if (stargiftattributebackdrop == null) {
                i = -11184811;
            } else {
                i = stargiftattributebackdrop.pattern_color | (-16777216);
            }
            float f2 = 1.0f - f;
            if (f <= 0.0f) {
                colorMatrixColorFilter = null;
            } else {
                colorMatrixColorFilter = new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            }
            mf0 mf0Var = this.E;
            mf0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = mf0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.v0 = z3;
            if (i2 > 0) {
                mf0Var.getImageReceiver().x0();
                gb9 y = mf0Var.getImageReceiver().y();
                if (y != null) {
                    y.J(0, false, false);
                }
            }
            mf0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = ki6.M0(2131742656, null);
                } else {
                    concat = "#".concat(ki6.E(uniqueStarGift.num, ','));
                }
                n35 n35Var = this.f;
                if (z2) {
                    n35Var.getClass();
                    n35Var.b = concat;
                    n35Var.a.i(10, concat);
                    return;
                }
                n35Var.b(concat, true);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.g0;
        n35 n35Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                n35Var.setVisibility(0);
                if (this.g0.gift.resell_amount != null) {
                    int i = gyb.X5;
                    cyb cybVar = this.b;
                    int s = gyb.s(gyb.u0(i, cybVar), gyb.p1(0.04f, gyb.u0(gyb.A6, cybVar)));
                    setRibbonColorKey(gyb.dk);
                    n35Var.setStrokeColor(s);
                    this.q0 = true;
                    n35Var.setBackdrop(null);
                    n35Var.b(ki6.M0(2131750037, null), false);
                    return;
                }
                setRibbonColorKey(gyb.uj);
                n35Var.setStrokeColor(0);
                this.q0 = false;
                n35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) g7b.i(this.g0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                n35Var.b("#".concat(ki6.E(this.g0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                n35Var.setVisibility(0);
                setRibbonColorKey(gyb.uj);
                n35Var.setStrokeColor(0);
                this.q0 = false;
                n35Var.setBackdrop(null);
                n35Var.b(ki6.a0(null, null, 2131750084, bm.p0(this.g0.gift.availability_total, 0)), true);
                return;
            } else {
                n35Var.setBackdrop(null);
                n35Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift2 = this.d0;
        if (starGift2 != null) {
            if (!this.i0 && !this.k0) {
                if (this.h0 && starGift2.availability_resale > 0) {
                    n35Var.setVisibility(0);
                    setRibbonColorKey(gyb.dk);
                    n35Var.setStrokeColor(0);
                    this.q0 = false;
                    n35Var.setBackdrop(null);
                    n35Var.b(ki6.M0(2131749978, null), false);
                    return;
                } else if (this.f0) {
                    n35Var.setVisibility(0);
                    setRibbonColorKey(gyb.uj);
                    n35Var.setStrokeColor(0);
                    this.q0 = false;
                    n35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) g7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    n35Var.b(ki6.a0(null, null, 2131750084, bm.p0(this.d0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift2.limited;
                    if (z && starGift2.availability_remains <= 0) {
                        n35Var.setVisibility(0);
                        setRibbonColorKey(gyb.vj);
                        n35Var.setStrokeColor(0);
                        this.q0 = false;
                        n35Var.setBackdrop(null);
                        n35Var.b(ki6.M0(2131749913, null), true);
                        return;
                    } else if (starGift2.auction) {
                        n35Var.setVisibility(0);
                        n35Var.setBackdrop(null);
                        this.p0 = -1;
                        n35Var.a(-2650077, -4227818);
                        n35Var.setStrokeColor(0);
                        this.q0 = false;
                        if (this.d0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            n35Var.b(ki6.M0(2131750082, null), true);
                            return;
                        } else {
                            n35Var.b(ki6.M0(2131750083, null), true);
                            return;
                        }
                    } else if (starGift2.is_new) {
                        n35Var.setVisibility(0);
                        setRibbonColorKey(gyb.uj);
                        n35Var.setStrokeColor(0);
                        this.q0 = false;
                        n35Var.setBackdrop(null);
                        n35Var.b(ki6.M0(2131750043, null), true);
                        return;
                    } else if (starGift2.require_premium) {
                        n35Var.setVisibility(0);
                        n35Var.setBackdrop(null);
                        this.p0 = -1;
                        n35Var.a(-2650077, -4227818);
                        n35Var.setStrokeColor(0);
                        this.q0 = false;
                        n35Var.b(ki6.M0(2131750081, null), true);
                        return;
                    } else if (z) {
                        n35Var.setVisibility(0);
                        setRibbonColorKey(gyb.uj);
                        n35Var.setStrokeColor(0);
                        this.q0 = false;
                        n35Var.setBackdrop(null);
                        n35Var.b(ki6.M0(2131750080, null), true);
                        return;
                    } else {
                        n35Var.setBackdrop(null);
                        n35Var.setStrokeColor(0);
                        this.q0 = false;
                        n35Var.setVisibility(8);
                        return;
                    }
                }
            }
            n35Var.setVisibility(0);
            setRibbonColorKey(gyb.uj);
            n35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) g7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            n35Var.setStrokeColor(0);
            this.q0 = false;
            n35Var.b("#".concat(ki6.E(this.d0.num, ',')), true);
            return;
        }
        k25 k25Var = this.c0;
        if (k25Var != null) {
            if (k25Var.b() > 0) {
                n35Var.setVisibility(0);
                n35Var.setBackdrop(null);
                this.p0 = -1;
                n35Var.a(-2535425, -8229377);
                n35Var.setStrokeColor(0);
                this.q0 = false;
                String a0 = ki6.a0(null, null, 2131749420, Integer.valueOf(this.c0.b()));
                n35Var.b = a0;
                n35Var.a.h(12, a0, true);
                return;
            }
            n35Var.setVisibility(8);
            n35Var.setBackdrop(null);
            n35Var.setStrokeColor(0);
            this.q0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m35.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    public void setImageLayer(int i) {
        this.E.setLayerNum(i);
    }

    public void setImageSize(int i) {
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.width = i;
        layoutParams.height = i;
    }

    public void setLiftedOnGlass(boolean z) {
        this.U = z;
    }

    public void setRibbonColor(int i) {
        this.p0 = -1;
        n35 n35Var = this.f;
        n35Var.setColor(i);
        n35Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        n35 n35Var = this.f;
        n35Var.setVisibility(0);
        setRibbonColorKey(gyb.uj);
        n35Var.setStrokeColor(0);
        this.q0 = false;
        n35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) g7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        n35Var.b(ki6.a0(null, null, 2131750084, bm.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int u0;
        mf0 mf0Var;
        int u02;
        int i;
        try {
            boolean o = gyb.I.o();
            if (o != this.w0) {
                this.w0 = o;
                if (this.u0 != 0 && this.L != null && this.M != null && this.x != null) {
                    a();
                }
                TextView textView = this.N;
                if (textView != null) {
                    if (o) {
                        i = -1333971;
                    } else {
                        i = -2722014;
                    }
                    textView.setTextColor(i);
                }
            }
            n35 n35Var = this.f;
            cyb cybVar = this.b;
            if (n35Var != null) {
                int i2 = this.p0;
                if (i2 >= 0) {
                    p35 p35Var = n35Var.a;
                    ((Paint) p35Var.b).setColor(gyb.u0(i2, cybVar));
                    p35Var.invalidateSelf();
                }
                if (this.q0) {
                    n35Var.setStrokeColor(gyb.s(gyb.u0(gyb.X5, cybVar), gyb.p1(0.04f, gyb.u0(gyb.A6, cybVar))));
                }
                n35Var.invalidate();
            }
            if (this.r0 && (mf0Var = this.n) != null && (u02 = gyb.u0(gyb.fk, cybVar)) != this.s0) {
                this.s0 = u02;
                mf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            j35 j35Var = this.e;
            if (j35Var != null) {
                int[] iArr = this.t0;
                if (iArr != null && j35Var.m == iArr && (iArr[0] != (u0 = gyb.u0(gyb.vj, cybVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    j35Var.n = null;
                }
                j35Var.invalidateSelf();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
