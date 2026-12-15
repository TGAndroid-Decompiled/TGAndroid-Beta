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
public class h35 extends FrameLayout implements oxb {
    public static final int[] x0 = {-2781403, -3635939};
    public final mf0 E;
    public FrameLayout.LayoutParams F;
    public final tt8 G;
    public final tt8 H;
    public final TextView I;
    public final TextView J;
    public final kd K;
    public final wb L;
    public final TextView M;
    public final TextView N;
    public w7b O;
    public boolean P;
    public float Q;
    public mub R;
    public mub S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final rxb b;
    public final gn b0;
    public final xla c;
    public f25 c0;
    public final FrameLayout d;
    public TL_stars.StarGift d0;
    public final e35 e;
    public boolean e0;
    public final i35 f;
    public boolean f0;
    public TL_stars.SavedStarGift g0;
    public final ad0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public f25 l0;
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

    public h35(int i, rxb rxbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.Q = -1.0f;
        this.T = new Rect();
        this.b0 = new gn(this, 0L, 320L, f73.h);
        this.p0 = -1;
        this.w0 = vxb.I.o();
        this.a = i;
        this.b = rxbVar;
        h9f.b(this, 0.04f, 1.5f);
        this.c = new xla(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        e35 e35Var = new e35(rxbVar, frameLayout, true);
        this.e = e35Var;
        frameLayout.setBackground(e35Var);
        addView(frameLayout, x2f.e(-1, -1, 119));
        i35 i35Var = new i35(context);
        this.f = i35Var;
        addView(i35Var, x2f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.E = mf0Var;
        mf0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = x2f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(mf0Var, d);
        tt8 tt8Var = new tt8(3, rxbVar, context);
        this.G = tt8Var;
        tt8Var.setImageReceiver(mf0Var.getImageReceiver());
        frameLayout.addView(tt8Var, x2f.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        tt8 tt8Var2 = new tt8(4, rxbVar, context);
        this.H = tt8Var2;
        tt8Var2.setImageReceiver(mf0Var.getImageReceiver());
        frameLayout.addView(tt8Var2, x2f.e(44, 44, 17));
        tt8Var2.setAlpha(0.0f);
        tt8Var2.setScaleX(0.3f);
        tt8Var2.setScaleY(0.3f);
        tt8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i4 = vxb.A6;
        xyb.X(textView, i4, rxbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        TextView l = zs8.l(frameLayout, textView, x2f.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        xyb.X(l, i4, rxbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, x2f.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 24, context, this);
        this.K = kdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(kdVar, x2f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.L = wbVar;
        wbVar.setBackgroundColor(-16776961);
        kdVar.addView(wbVar, x2f.c(0.0f, 0));
        kdVar.addView(textView2, x2f.e(-2, 26, 17));
        if (vxb.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        wbVar.setBackground(new m35(i2));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (vxb.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, x2f.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new ad0((rxb) null);
        mf0 mf0Var2 = new mf0(context);
        this.n = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(20.0f));
        mf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = x2f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(mf0Var2, d2);
        this.s = x2f.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = go4.k(context, 2131232211);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, x2f.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, x2f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231962);
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, x2f.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(bm.o());
        textView4.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, x2f.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        i35Var.setImportantForAccessibility(2);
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
        this.f.setColor(vxb.u0(i, this.b));
        this.p0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = vxb.I.o();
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
        this.L.setBackground(new m35(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(vxb.Y(bm.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.uj));
        hashSet.add(Integer.valueOf(vxb.vj));
        hashSet.add(Integer.valueOf(vxb.dk));
        hashSet.add(Integer.valueOf(vxb.fk));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    public void b(defpackage.m06 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h35.b(m06, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.o0 == null) {
            yi2 yi2Var = new yi2(21, null, getContext());
            this.o0 = yi2Var;
            yi2Var.b(-1, vxb.X5, vxb.e7);
            this.o0.setDrawUnchecked(false);
            this.d.addView(this.o0, x2f.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            scaleX.scaleY(f4).withEndAction(new f35(this, z, (byte) 1)).start();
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
        tt8 tt8Var = this.H;
        if (z2) {
            tt8Var.setVisibility(0);
            ViewPropertyAnimator animate = tt8Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new f35(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        tt8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        tt8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        tt8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        tt8Var.setScaleY(f4);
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

    public f25 getPremiumTier() {
        return this.c0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.g0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h35.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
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
        w7b w7bVar = this.O;
        if (w7bVar != null) {
            w7bVar.run();
            this.O = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        e35 e35Var = this.e;
        e35Var.e(stargiftattributebackdrop);
        e35Var.f((TL_stars.starGiftAttributePattern) a7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        e35Var.h(null);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        mf0 mf0Var = this.E;
        mf0Var.setTranslationY(0.0f);
        tt8 tt8Var = this.G;
        tt8Var.I = true;
        tt8Var.J = false;
        tt8Var.invalidate();
        if (stargiftattributebackdrop != null) {
            num = Integer.valueOf(vxb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num = null;
        }
        tt8Var.setBlendWithColor(num);
        tt8 tt8Var2 = this.H;
        tt8Var2.I = true;
        tt8Var2.J = false;
        tt8Var2.invalidate();
        if (stargiftattributebackdrop != null) {
            num2 = Integer.valueOf(vxb.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num2 = null;
        }
        tt8Var2.setBlendWithColor(num2);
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
            frameLayout.setBackground(vxb.H(bm.M(20.0f), vxb.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i2 = -16777216;
            int M = bm.M(20.0f);
            int i4 = vxb.xi;
            rxb rxbVar = this.b;
            xyb.B(frameLayout, vxb.H(M, vxb.u0(i4, rxbVar)), xyb.M(i4), rxbVar);
        }
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.gravity = 17;
        mf0Var.setLayoutParams(layoutParams);
        float f5 = 0.4f;
        if (this.n0 == savedStarGift) {
            tt8Var.setVisibility(0);
            ViewPropertyAnimator animate = tt8Var.animate();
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
            scaleX.scaleY(f5).setDuration(350L).setInterpolator(f73.h).withEndAction(new pi4(this, savedStarGift, (byte) 15)).start();
        } else {
            if (savedStarGift.unsaved) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            tt8Var.setAlpha(f);
            if (savedStarGift.unsaved) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            tt8Var.setScaleX(f2);
            if (savedStarGift.unsaved) {
                f5 = 1.0f;
            }
            tt8Var.setScaleY(f5);
            if (savedStarGift.unsaved) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            tt8Var.setVisibility(i3);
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
            lp2 a = a9b.a(44, "anonymous");
            int M2 = bm.M(16.0f);
            int M3 = bm.M(16.0f);
            a.e = M2;
            a.f = M3;
            mf0Var2.setImageDrawable(a);
        } else {
            long n = ri3.n(savedStarGift.from_id);
            int i6 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            ad0 ad0Var = this.h;
            if (i6 > 0) {
                TLRPC.User X1 = ij7.s1(i5).X1(Long.valueOf(n));
                if (X1 != null) {
                    mf0Var2.setVisibility(0);
                    ad0Var.q(X1);
                    mf0Var2.g(X1, ad0Var);
                } else {
                    mf0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = ij7.s1(i5).M0(Long.valueOf(-n));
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
            boolean p = s18.p(savedStarGift.gift);
            TL_stars.StarGift starGift = savedStarGift.gift;
            jk jkVar = jk.b;
            if (p) {
                if (starGift == null) {
                    j = 0;
                } else {
                    j = starGift.getResellAmount(jkVar).b;
                }
                textView.setText(g9b.u1(g9b.Y0(true, "XTR " + ((Object) g9b.I0(ik.j(j, jkVar).q(), 1.0f, ',')), 1.2f, ip2VarArr), true));
            } else if (starGift.resale_ton_only && ri3.n(starGift.owner_id) == wkc.h(i5).e()) {
                textView.setText(g9b.u1(g9b.Y0(true, "XTR " + ((Object) g9b.I0(savedStarGift.gift.getResellAmount(jkVar).q(), 1.0f, ',')), 1.2f, ip2VarArr), true));
            } else {
                textView.setText(g9b.V0("XTR ".concat(fi6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, ip2VarArr));
            }
            ip2 ip2Var = ip2VarArr[0];
            if (ip2Var != null) {
                ip2Var.r = 0.0f;
                ip2Var.s = bm.M(0.5f);
            }
            int s = vxb.s(stargiftattributebackdrop.center_color | i2, vxb.p1(0.55f, stargiftattributebackdrop.pattern_color | i2));
            this.u0 = (byte) 0;
            wbVar.setBackground(new m35(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(vxb.Y(bm.M(10.0f), s));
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
                textView.setText(g9b.c1(false, "XTR ".concat(fi6.E(Math.max(j2, j3), ',')), 0.66f, null));
            }
            if (z5) {
                this.u0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new m35(1090519039));
                imageView.setBackground(vxb.Y(bm.M(10.0f), 1090519039));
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
            TLRPC.PhotoSize x = uf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            mf0Var.k(qt5.b(document), "80_80_nolimit_pcache", qt5.c(x, document), "80_80_nolimit_pcache", is3.f(document, vxb.U6, 0.3f, null), tLObject);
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
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a7b.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                ab9 y = mf0Var.getImageReceiver().y();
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
                    concat = fi6.M0(2131742656, null);
                } else {
                    concat = "#".concat(fi6.E(uniqueStarGift.num, ','));
                }
                i35 i35Var = this.f;
                if (z2) {
                    i35Var.getClass();
                    i35Var.b = concat;
                    i35Var.a.i(10, concat);
                    return;
                }
                i35Var.b(concat, true);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.g0;
        i35 i35Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                i35Var.setVisibility(0);
                if (this.g0.gift.resell_amount != null) {
                    int i = vxb.X5;
                    rxb rxbVar = this.b;
                    int s = vxb.s(vxb.u0(i, rxbVar), vxb.p1(0.04f, vxb.u0(vxb.A6, rxbVar)));
                    setRibbonColorKey(vxb.dk);
                    i35Var.setStrokeColor(s);
                    this.q0 = true;
                    i35Var.setBackdrop(null);
                    i35Var.b(fi6.M0(2131750037, null), false);
                    return;
                }
                setRibbonColorKey(vxb.uj);
                i35Var.setStrokeColor(0);
                this.q0 = false;
                i35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) a7b.i(this.g0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                i35Var.b("#".concat(fi6.E(this.g0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                i35Var.setVisibility(0);
                setRibbonColorKey(vxb.uj);
                i35Var.setStrokeColor(0);
                this.q0 = false;
                i35Var.setBackdrop(null);
                i35Var.b(fi6.a0(null, null, 2131750084, bm.p0(this.g0.gift.availability_total, 0)), true);
                return;
            } else {
                i35Var.setBackdrop(null);
                i35Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift2 = this.d0;
        if (starGift2 != null) {
            if (!this.i0 && !this.k0) {
                if (this.h0 && starGift2.availability_resale > 0) {
                    i35Var.setVisibility(0);
                    setRibbonColorKey(vxb.dk);
                    i35Var.setStrokeColor(0);
                    this.q0 = false;
                    i35Var.setBackdrop(null);
                    i35Var.b(fi6.M0(2131749978, null), false);
                    return;
                } else if (this.f0) {
                    i35Var.setVisibility(0);
                    setRibbonColorKey(vxb.uj);
                    i35Var.setStrokeColor(0);
                    this.q0 = false;
                    i35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) a7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    i35Var.b(fi6.a0(null, null, 2131750084, bm.p0(this.d0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift2.limited;
                    if (z && starGift2.availability_remains <= 0) {
                        i35Var.setVisibility(0);
                        setRibbonColorKey(vxb.vj);
                        i35Var.setStrokeColor(0);
                        this.q0 = false;
                        i35Var.setBackdrop(null);
                        i35Var.b(fi6.M0(2131749913, null), true);
                        return;
                    } else if (starGift2.auction) {
                        i35Var.setVisibility(0);
                        i35Var.setBackdrop(null);
                        this.p0 = -1;
                        i35Var.a(-2650077, -4227818);
                        i35Var.setStrokeColor(0);
                        this.q0 = false;
                        if (this.d0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            i35Var.b(fi6.M0(2131750082, null), true);
                            return;
                        } else {
                            i35Var.b(fi6.M0(2131750083, null), true);
                            return;
                        }
                    } else if (starGift2.is_new) {
                        i35Var.setVisibility(0);
                        setRibbonColorKey(vxb.uj);
                        i35Var.setStrokeColor(0);
                        this.q0 = false;
                        i35Var.setBackdrop(null);
                        i35Var.b(fi6.M0(2131750043, null), true);
                        return;
                    } else if (starGift2.require_premium) {
                        i35Var.setVisibility(0);
                        i35Var.setBackdrop(null);
                        this.p0 = -1;
                        i35Var.a(-2650077, -4227818);
                        i35Var.setStrokeColor(0);
                        this.q0 = false;
                        i35Var.b(fi6.M0(2131750081, null), true);
                        return;
                    } else if (z) {
                        i35Var.setVisibility(0);
                        setRibbonColorKey(vxb.uj);
                        i35Var.setStrokeColor(0);
                        this.q0 = false;
                        i35Var.setBackdrop(null);
                        i35Var.b(fi6.M0(2131750080, null), true);
                        return;
                    } else {
                        i35Var.setBackdrop(null);
                        i35Var.setStrokeColor(0);
                        this.q0 = false;
                        i35Var.setVisibility(8);
                        return;
                    }
                }
            }
            i35Var.setVisibility(0);
            setRibbonColorKey(vxb.uj);
            i35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) a7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            i35Var.setStrokeColor(0);
            this.q0 = false;
            i35Var.b("#".concat(fi6.E(this.d0.num, ',')), true);
            return;
        }
        f25 f25Var = this.c0;
        if (f25Var != null) {
            if (f25Var.b() > 0) {
                i35Var.setVisibility(0);
                i35Var.setBackdrop(null);
                this.p0 = -1;
                i35Var.a(-2535425, -8229377);
                i35Var.setStrokeColor(0);
                this.q0 = false;
                String a0 = fi6.a0(null, null, 2131749420, Integer.valueOf(this.c0.b()));
                i35Var.b = a0;
                i35Var.a.h(12, a0, true);
                return;
            }
            i35Var.setVisibility(8);
            i35Var.setBackdrop(null);
            i35Var.setStrokeColor(0);
            this.q0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h35.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        i35 i35Var = this.f;
        i35Var.setColor(i);
        i35Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        i35 i35Var = this.f;
        i35Var.setVisibility(0);
        setRibbonColorKey(vxb.uj);
        i35Var.setStrokeColor(0);
        this.q0 = false;
        i35Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) a7b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        i35Var.b(fi6.a0(null, null, 2131750084, bm.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int u0;
        mf0 mf0Var;
        int u02;
        int i;
        try {
            boolean o = vxb.I.o();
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
            i35 i35Var = this.f;
            rxb rxbVar = this.b;
            if (i35Var != null) {
                int i2 = this.p0;
                if (i2 >= 0) {
                    k35 k35Var = i35Var.a;
                    ((Paint) k35Var.b).setColor(vxb.u0(i2, rxbVar));
                    k35Var.invalidateSelf();
                }
                if (this.q0) {
                    i35Var.setStrokeColor(vxb.s(vxb.u0(vxb.X5, rxbVar), vxb.p1(0.04f, vxb.u0(vxb.A6, rxbVar))));
                }
                i35Var.invalidate();
            }
            if (this.r0 && (mf0Var = this.n) != null && (u02 = vxb.u0(vxb.fk, rxbVar)) != this.s0) {
                this.s0 = u02;
                mf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            e35 e35Var = this.e;
            if (e35Var != null) {
                int[] iArr = this.t0;
                if (iArr != null && e35Var.m == iArr && (iArr[0] != (u0 = vxb.u0(vxb.vj, rxbVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    e35Var.n = null;
                }
                e35Var.invalidateSelf();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
