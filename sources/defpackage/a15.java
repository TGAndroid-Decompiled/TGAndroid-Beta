package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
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
public class a15 extends FrameLayout implements otb {
    public static final int[] w0 = {-2781403, -3635939};
    public final af0 E;
    public FrameLayout.LayoutParams F;
    public final hq8 G;
    public final hq8 H;
    public final TextView I;
    public final TextView J;
    public final gd K;
    public final tb L;
    public final TextView M;
    public final TextView N;
    public x3b O;
    public boolean P;
    public float Q;
    public mqb R;
    public mqb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public final tm a0;
    public final rtb b;
    public xz4 b0;
    public final fia c;
    public TL_stars.StarGift c0;
    public final FrameLayout d;
    public boolean d0;
    public final x05 e;
    public boolean e0;
    public final b15 f;
    public TL_stars.SavedStarGift f0;
    public boolean g0;
    public final oc0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public xz4 k0;
    public TLRPC.Document l0;
    public TL_stars.SavedStarGift m0;
    public final af0 n;
    public di2 n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public final FrameLayout.LayoutParams r;
    public int r0;
    public final FrameLayout.LayoutParams s;
    public int[] s0;
    public byte t0;
    public boolean u0;
    public boolean v0;
    public final FrameLayout w;
    public final ImageView x;
    public final TextView y;

    public a15(int i, rtb rtbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.Q = -1.0f;
        this.T = new Rect();
        this.a0 = new tm(this, 0L, 320L, j63.h);
        this.o0 = -1;
        this.v0 = wtb.I.o();
        this.a = i;
        this.b = rtbVar;
        d5f.b(this, 0.04f, 1.5f);
        this.c = new fia(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        x05 x05Var = new x05(frameLayout, rtbVar, true);
        this.e = x05Var;
        frameLayout.setBackground(x05Var);
        addView(frameLayout, sye.e(-1, -1, 119));
        b15 b15Var = new b15(context);
        this.f = b15Var;
        addView(b15Var, sye.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        af0 af0Var = new af0(context);
        this.E = af0Var;
        af0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = sye.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(af0Var, d);
        hq8 hq8Var = new hq8(3, rtbVar, context);
        this.G = hq8Var;
        hq8Var.setImageReceiver(af0Var.getImageReceiver());
        frameLayout.addView(hq8Var, sye.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        hq8 hq8Var2 = new hq8(4, rtbVar, context);
        this.H = hq8Var2;
        hq8Var2.setImageReceiver(af0Var.getImageReceiver());
        frameLayout.addView(hq8Var2, sye.e(44, 44, 17));
        hq8Var2.setAlpha(0.0f);
        hq8Var2.setScaleX(0.3f);
        hq8Var2.setScaleY(0.3f);
        hq8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i4 = wtb.G6;
        uub.X(textView, i4, rtbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        TextView l = np8.l(frameLayout, textView, sye.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        uub.X(l, i4, rtbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, sye.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        gd gdVar = new gd((byte) 23, context, this);
        this.K = gdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(ol.o());
        textView2.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(gdVar, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        tb tbVar = new tb(context, (byte) 13);
        this.L = tbVar;
        tbVar.setBackgroundColor(-16776961);
        gdVar.addView(tbVar, sye.c(0.0f, 0));
        gdVar.addView(textView2, sye.e(-2, 26, 17));
        if (wtb.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        tbVar.setBackground(new f15(i2));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (wtb.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, sye.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new oc0((rtb) null);
        af0 af0Var2 = new af0(context);
        this.n = af0Var2;
        af0Var2.setRoundRadius(ol.M(20.0f));
        af0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = sye.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(af0Var2, d2);
        this.s = sye.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = ig4.k(context, 2131232209);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, sye.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, sye.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231961);
        imageView.setPadding(0, ol.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, sye.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(ol.o());
        textView4.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, sye.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        b15Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        TL_stars.SavedStarGift savedStarGift = this.f0;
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
        this.f.setColor(wtb.v0(i, this.b));
        this.o0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = wtb.I.o();
        this.v0 = o;
        if (this.u0) {
            i = 1090519039;
        } else if (o) {
            i = 518759725;
        } else {
            i = 1088989954;
        }
        if (o) {
            i2 = -1333971;
        } else if (this.t0 == 2) {
            i2 = -4229632;
        } else {
            i2 = -2722014;
        }
        this.L.setBackground(new f15(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(wtb.b0(ol.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Cj));
        hashSet.add(Integer.valueOf(wtb.Dj));
        hashSet.add(Integer.valueOf(wtb.lk));
        hashSet.add(Integer.valueOf(wtb.nk));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public void b(xx5 xx5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        float f5;
        gd gdVar;
        float f6;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f7;
        Canvas canvas2 = canvas;
        af0 af0Var = this.n;
        af0 af0Var2 = this.E;
        x05 x05Var = this.e;
        b15 b15Var = this.f;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        gd gdVar2 = this.K;
        hq8 hq8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        if (uniqueStarGift != null) {
            f4 = ol.M(63.0f) * f3;
        } else {
            f4 = 0.0f;
        }
        x05Var.setBounds(0, 0, (int) f, (int) f2);
        x05Var.b(canvas2, f3);
        x05Var.getPadding(rect);
        float V1 = ol.V1(f3, ol.M(80.0f), ol.M(120.0f));
        float f8 = f2 - f4;
        af0Var2.getImageReceiver().i0((f - V1) / 2.0f, (f8 - V1) / 2.0f, V1, V1);
        af0Var2.getImageReceiver().h(canvas2, null);
        k79 y = af0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            xx5Var.invalidate();
        }
        if (hq8Var.getVisibility() == 0 && hq8Var.getAlpha() > 0.0f) {
            canvas2.save();
            canvas2.translate((f - hq8Var.getMeasuredWidth()) / 2.0f, ol.S1(hq8Var.getY(), (f8 - hq8Var.getMeasuredHeight()) / 2.0f, f3));
            f5 = 1.0f;
            gdVar = gdVar2;
            f6 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
            canvas2.saveLayerAlpha(0.0f, 0.0f, hq8Var.getWidth(), hq8Var.getHeight(), (int) (hq8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
            hq8Var.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        } else {
            f5 = 1.0f;
            gdVar = gdVar2;
            f6 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(ol.M(2.0f) + rect.left, ol.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (af0Var.getVisibility() == 0 && af0Var.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(ol.M(2.0f) + rect.left, ol.M(2.0f) + rect.top);
            af0Var.draw(canvas2);
            canvas2.restore();
        }
        if (b15Var.getVisibility() == 0 && b15Var.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(f - ol.M(f5), ol.M(2.0f));
            f7 = f5;
            float S1 = ol.S1(f7, 1.25f, f3);
            canvas2.scale(S1, S1);
            canvas2.translate(-b15Var.getWidth(), f6);
            b15Var.draw(canvas2);
            canvas2.restore();
        } else {
            f7 = f5;
        }
        if (tL_starGiftUnique != null) {
            if (this.R == null) {
                this.R = new mqb(tL_starGiftUnique.title, 20.0f, ol.o());
            }
            if (this.S == null) {
                this.S = new mqb(of6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
            }
            mqb mqbVar = this.R;
            mqbVar.p = f - ol.M(8.0f);
            float f9 = f7 - f3;
            mqbVar.c((f - this.R.j()) / 2.0f, ((f2 - ol.M(40.0f)) - (this.R.h() / 2.0f)) + (ol.M(50.0f) * f9), f3, -1, canvas);
            mqb mqbVar2 = this.S;
            mqbVar2.p = f - ol.M(8.0f);
            mqbVar2.c((f - this.S.j()) / 2.0f, (ol.M(50.0f) * f9) + ((f2 - ol.M(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
            canvas2 = canvas;
        }
        if (gdVar != null && gdVar.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(gdVar.getX(), gdVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, gdVar.getWidth(), gdVar.getHeight(), (int) (gdVar.getAlpha() * (f7 - f3) * 255.0f), 31);
            canvas2 = canvas;
            gdVar.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (imageView != null && imageView.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(imageView.getX(), imageView.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, imageView.getWidth(), imageView.getHeight(), (int) (imageView.getAlpha() * (f7 - f3) * 255.0f), 31);
            canvas2 = canvas;
            imageView.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void c(boolean z, boolean z2) {
        if (this.n0 == null) {
            di2 di2Var = new di2(21, null, getContext());
            this.n0 = di2Var;
            di2Var.b(-1, wtb.d6, wtb.k7);
            this.n0.setDrawUnchecked(false);
            this.d.addView(this.n0, sye.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.n0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        int i;
        float f;
        TL_stars.SavedStarGift savedStarGift;
        float f2;
        if (this.U == z) {
            return;
        }
        this.U = z;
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
            scaleX.scaleY(f4).withEndAction(new y05(this, z, (byte) 1)).start();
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
        if (this.U || !this.W || this.i0 || (savedStarGift = this.f0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            z3 = false;
        }
        g(z3, z2);
        l();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        float d = this.a0.d(this.W);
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
        if (this.W == z) {
            return;
        }
        this.W = z;
        if (!z2) {
            this.a0.a(z);
        }
        invalidate();
        if (!this.U && z && !this.i0 && (savedStarGift = this.f0) != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            z3 = true;
        } else {
            z3 = false;
        }
        g(z3, z2);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float f2;
        this.e.f(z, z2);
        float f3 = 0.0f;
        ImageView imageView = this.x;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (z) {
                f2 = ol.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = ol.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(j63.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = ol.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = ol.M(6.0f);
        }
        imageView.setTranslationY(f3);
    }

    public final void g(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.V == z) {
            return;
        }
        this.V = z;
        float f3 = 0.0f;
        int i = 0;
        float f4 = 0.3f;
        hq8 hq8Var = this.H;
        if (z2) {
            hq8Var.setVisibility(0);
            ViewPropertyAnimator animate = hq8Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new y05(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        hq8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        hq8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        hq8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        hq8Var.setScaleY(f4);
    }

    public TL_stars.StarGift getGift() {
        return this.c0;
    }

    public long getGiftId() {
        TL_stars.StarGift starGift = this.c0;
        if (starGift != null) {
            return starGift.id;
        }
        return 0L;
    }

    public xz4 getPremiumTier() {
        return this.b0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.f0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a15.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(org.telegram.tgnet.tl.TL_stars.SavedStarGift r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a15.i(org.telegram.tgnet.tl.TL_stars$SavedStarGift, boolean, boolean):boolean");
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        af0 af0Var = this.E;
        if (document == null) {
            af0Var.b();
            this.l0 = null;
        } else if (this.l0 == document) {
        } else {
            this.l0 = document;
            TLRPC.PhotoSize x = pe4.x(document.thumbs, ol.M(100.0f), false, null, false);
            af0Var.k(cr5.b(document), "80_80_nolimit_pcache", cr5.c(x, document), "80_80_nolimit_pcache", mr3.f(document, wtb.a7, 0.3f, null), tLObject);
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
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
            af0 af0Var = this.E;
            af0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = af0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.v0 = z3;
            if (i2 > 0) {
                af0Var.getImageReceiver().x0();
                k79 y = af0Var.getImageReceiver().y();
                if (y != null) {
                    y.J(0, false, false);
                }
            }
            af0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = of6.M0(2131742740, null);
                } else {
                    concat = "#".concat(of6.E(uniqueStarGift.num, ','));
                }
                b15 b15Var = this.f;
                if (z2) {
                    b15Var.getClass();
                    b15Var.b = concat;
                    b15Var.a.i(10, concat);
                    return;
                }
                b15Var.b(concat, true);
            }
        }
    }

    public final void l() {
        rtb rtbVar = this.b;
        b15 b15Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                b15Var.setVisibility(0);
                TL_stars.StarGift starGift2 = this.f0.gift;
                if (starGift2.resell_amount != null && (!fy7.n(starGift2) || yg7.s1(this.a).l4.w0.f)) {
                    int v = wtb.v(wtb.v0(wtb.d6, rtbVar), wtb.p1(0.04f, wtb.v0(wtb.G6, rtbVar)));
                    setRibbonColorKey(wtb.lk);
                    b15Var.setStrokeColor(v);
                    this.p0 = true;
                    b15Var.setBackdrop(null);
                    b15Var.b(of6.M0(2131750039, null), false);
                    return;
                }
                setRibbonColorKey(wtb.Cj);
                b15Var.setStrokeColor(0);
                this.p0 = false;
                b15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) b3b.i(this.f0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                b15Var.b("#".concat(of6.E(this.f0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                b15Var.setVisibility(0);
                setRibbonColorKey(wtb.Cj);
                b15Var.setStrokeColor(0);
                this.p0 = false;
                b15Var.setBackdrop(null);
                b15Var.b(of6.a0(null, null, 2131750086, ol.p0(this.f0.gift.availability_total, 0)), true);
                return;
            } else {
                b15Var.setBackdrop(null);
                b15Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift3 = this.c0;
        if (starGift3 != null) {
            if (!this.h0 && !this.j0) {
                if (this.g0 && starGift3.availability_resale > 0) {
                    b15Var.setVisibility(0);
                    setRibbonColorKey(wtb.lk);
                    b15Var.setStrokeColor(0);
                    this.p0 = false;
                    b15Var.setBackdrop(null);
                    b15Var.b(of6.M0(2131749980, null), false);
                    return;
                } else if (this.e0) {
                    b15Var.setVisibility(0);
                    setRibbonColorKey(wtb.Cj);
                    b15Var.setStrokeColor(0);
                    this.p0 = false;
                    b15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) b3b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    b15Var.b(of6.a0(null, null, 2131750086, ol.p0(this.c0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift3.limited;
                    if (z && starGift3.availability_remains <= 0) {
                        b15Var.setVisibility(0);
                        setRibbonColorKey(wtb.Dj);
                        b15Var.setStrokeColor(0);
                        this.p0 = false;
                        b15Var.setBackdrop(null);
                        b15Var.b(of6.M0(2131749914, null), true);
                        return;
                    } else if (starGift3.auction) {
                        b15Var.setVisibility(0);
                        b15Var.setBackdrop(null);
                        this.o0 = -1;
                        b15Var.a(-2650077, -4227818);
                        b15Var.setStrokeColor(0);
                        this.p0 = false;
                        if (this.c0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            b15Var.b(of6.M0(2131750084, null), true);
                            return;
                        } else {
                            b15Var.b(of6.M0(2131750085, null), true);
                            return;
                        }
                    } else if (starGift3.is_new) {
                        b15Var.setVisibility(0);
                        setRibbonColorKey(wtb.Cj);
                        b15Var.setStrokeColor(0);
                        this.p0 = false;
                        b15Var.setBackdrop(null);
                        b15Var.b(of6.M0(2131750045, null), true);
                        return;
                    } else if (starGift3.require_premium) {
                        b15Var.setVisibility(0);
                        b15Var.setBackdrop(null);
                        this.o0 = -1;
                        b15Var.a(-2650077, -4227818);
                        b15Var.setStrokeColor(0);
                        this.p0 = false;
                        b15Var.b(of6.M0(2131750083, null), true);
                        return;
                    } else if (z) {
                        b15Var.setVisibility(0);
                        setRibbonColorKey(wtb.Cj);
                        b15Var.setStrokeColor(0);
                        this.p0 = false;
                        b15Var.setBackdrop(null);
                        b15Var.b(of6.M0(2131750082, null), true);
                        return;
                    } else {
                        b15Var.setBackdrop(null);
                        b15Var.setStrokeColor(0);
                        this.p0 = false;
                        b15Var.setVisibility(8);
                        return;
                    }
                }
            }
            b15Var.setVisibility(0);
            setRibbonColorKey(wtb.Cj);
            b15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) b3b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            b15Var.setStrokeColor(0);
            this.p0 = false;
            b15Var.b("#".concat(of6.E(this.c0.num, ',')), true);
            return;
        }
        xz4 xz4Var = this.b0;
        if (xz4Var != null) {
            if (xz4Var.b() > 0) {
                b15Var.setVisibility(0);
                b15Var.setBackdrop(null);
                this.o0 = -1;
                b15Var.a(-2535425, -8229377);
                b15Var.setStrokeColor(0);
                this.p0 = false;
                String a0 = of6.a0(null, null, 2131749445, Integer.valueOf(this.b0.b()));
                b15Var.b = a0;
                b15Var.a.h(12, a0, true);
                return;
            }
            b15Var.setVisibility(8);
            b15Var.setBackdrop(null);
            b15Var.setStrokeColor(0);
            this.p0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a15.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    public void setImageLayer(int i) {
        this.E.setLayerNum(i);
    }

    public void setImageSize(int i) {
        FrameLayout.LayoutParams layoutParams = this.F;
        layoutParams.width = i;
        layoutParams.height = i;
    }

    public void setRibbonColor(int i) {
        this.o0 = -1;
        b15 b15Var = this.f;
        b15Var.setColor(i);
        b15Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        b15 b15Var = this.f;
        b15Var.setVisibility(0);
        setRibbonColorKey(wtb.Cj);
        b15Var.setStrokeColor(0);
        this.p0 = false;
        b15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) b3b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        b15Var.b(of6.a0(null, null, 2131750086, ol.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int v0;
        af0 af0Var;
        int v02;
        int i;
        try {
            boolean o = wtb.I.o();
            if (o != this.v0) {
                this.v0 = o;
                if (this.t0 != 0 && this.L != null && this.M != null && this.x != null) {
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
            b15 b15Var = this.f;
            rtb rtbVar = this.b;
            if (b15Var != null) {
                int i2 = this.o0;
                if (i2 >= 0) {
                    d15 d15Var = b15Var.a;
                    ((Paint) d15Var.b).setColor(wtb.v0(i2, rtbVar));
                    d15Var.invalidateSelf();
                }
                if (this.p0) {
                    b15Var.setStrokeColor(wtb.v(wtb.v0(wtb.d6, rtbVar), wtb.p1(0.04f, wtb.v0(wtb.G6, rtbVar))));
                }
                b15Var.invalidate();
            }
            if (this.q0 && (af0Var = this.n) != null && (v02 = wtb.v0(wtb.nk, rtbVar)) != this.r0) {
                this.r0 = v02;
                af0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            x05 x05Var = this.e;
            if (x05Var != null) {
                int[] iArr = this.s0;
                if (iArr != null && x05Var.m == iArr && (iArr[0] != (v0 = wtb.v0(wtb.Dj, rtbVar)) || iArr[1] != v0)) {
                    iArr[1] = v0;
                    iArr[0] = v0;
                    x05Var.n = null;
                }
                x05Var.invalidateSelf();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
