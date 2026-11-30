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
public class kz4 extends FrameLayout implements qrb {
    public static final int[] w0 = {-2781403, -3635939};
    public final de0 E;
    public FrameLayout.LayoutParams F;
    public final no8 G;
    public final no8 H;
    public final TextView I;
    public final TextView J;
    public final zc K;
    public final tb L;
    public final TextView M;
    public final TextView N;
    public a2b O;
    public boolean P;
    public float Q;
    public mob R;
    public mob S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public final mm a0;
    public final trb b;
    public hy4 b0;
    public final lga c;
    public TL_stars.StarGift c0;
    public final FrameLayout d;
    public boolean d0;
    public final hz4 e;
    public boolean e0;
    public final lz4 f;
    public TL_stars.SavedStarGift f0;
    public boolean g0;
    public final rb0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public hy4 k0;
    public TLRPC.Document l0;
    public TL_stars.SavedStarGift m0;
    public final de0 n;
    public yg2 n0;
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

    public kz4(int i, trb trbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.Q = -1.0f;
        this.T = new Rect();
        this.a0 = new mm(this, 0L, 320L, v43.h);
        this.o0 = -1;
        this.v0 = xrb.I.o();
        this.a = i;
        this.b = trbVar;
        c3f.b(this, 0.04f, 1.5f);
        this.c = new lga(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        hz4 hz4Var = new hz4(frameLayout, trbVar, true);
        this.e = hz4Var;
        frameLayout.setBackground(hz4Var);
        addView(frameLayout, rwe.e(-1, -1, 119));
        lz4 lz4Var = new lz4(context);
        this.f = lz4Var;
        addView(lz4Var, rwe.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.E = de0Var;
        de0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = rwe.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(de0Var, d);
        no8 no8Var = new no8(3, trbVar, context);
        this.G = no8Var;
        no8Var.setImageReceiver(de0Var.getImageReceiver());
        frameLayout.addView(no8Var, rwe.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        no8 no8Var2 = new no8(4, trbVar, context);
        this.H = no8Var2;
        no8Var2.setImageReceiver(de0Var.getImageReceiver());
        frameLayout.addView(no8Var2, rwe.e(44, 44, 17));
        no8Var2.setAlpha(0.0f);
        no8Var2.setScaleX(0.3f);
        no8Var2.setScaleY(0.3f);
        no8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i4 = xrb.G6;
        vsb.X(textView, i4, trbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        TextView l = tn8.l(frameLayout, textView, rwe.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        vsb.X(l, i4, trbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, rwe.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        zc zcVar = new zc((byte) 23, context, this);
        this.K = zcVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(hl.o());
        textView2.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(zcVar, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        tb tbVar = new tb(context, (byte) 13);
        this.L = tbVar;
        tbVar.setBackgroundColor(-16776961);
        zcVar.addView(tbVar, rwe.c(0.0f, 0));
        zcVar.addView(textView2, rwe.e(-2, 26, 17));
        if (xrb.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        tbVar.setBackground(new pz4(i2));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (xrb.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, rwe.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new rb0((trb) null);
        de0 de0Var2 = new de0(context);
        this.n = de0Var2;
        de0Var2.setRoundRadius(hl.M(20.0f));
        de0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = rwe.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(de0Var2, d2);
        this.s = rwe.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = se4.k(context, 2131232209);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, rwe.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, rwe.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231961);
        imageView.setPadding(0, hl.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, rwe.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(hl.o());
        textView4.setPadding(hl.M(5.0f), 0, hl.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, rwe.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        lz4Var.setImportantForAccessibility(2);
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
        this.f.setColor(xrb.v0(i, this.b));
        this.o0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = xrb.I.o();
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
        this.L.setBackground(new pz4(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(xrb.b0(hl.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Cj));
        hashSet.add(Integer.valueOf(xrb.Dj));
        hashSet.add(Integer.valueOf(xrb.lk));
        hashSet.add(Integer.valueOf(xrb.nk));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public void b(fw5 fw5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        float f5;
        zc zcVar;
        float f6;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f7;
        Canvas canvas2 = canvas;
        de0 de0Var = this.n;
        de0 de0Var2 = this.E;
        hz4 hz4Var = this.e;
        lz4 lz4Var = this.f;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        zc zcVar2 = this.K;
        no8 no8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        if (uniqueStarGift != null) {
            f4 = hl.M(63.0f) * f3;
        } else {
            f4 = 0.0f;
        }
        hz4Var.setBounds(0, 0, (int) f, (int) f2);
        hz4Var.b(canvas2, f3);
        hz4Var.getPadding(rect);
        float V1 = hl.V1(f3, hl.M(80.0f), hl.M(120.0f));
        float f8 = f2 - f4;
        de0Var2.getImageReceiver().i0((f - V1) / 2.0f, (f8 - V1) / 2.0f, V1, V1);
        de0Var2.getImageReceiver().h(canvas2, null);
        p59 y = de0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            fw5Var.invalidate();
        }
        if (no8Var.getVisibility() == 0 && no8Var.getAlpha() > 0.0f) {
            canvas2.save();
            canvas2.translate((f - no8Var.getMeasuredWidth()) / 2.0f, hl.S1(no8Var.getY(), (f8 - no8Var.getMeasuredHeight()) / 2.0f, f3));
            f5 = 1.0f;
            zcVar = zcVar2;
            f6 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
            canvas2.saveLayerAlpha(0.0f, 0.0f, no8Var.getWidth(), no8Var.getHeight(), (int) (no8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
            no8Var.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        } else {
            f5 = 1.0f;
            zcVar = zcVar2;
            f6 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(hl.M(2.0f) + rect.left, hl.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (de0Var.getVisibility() == 0 && de0Var.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(hl.M(2.0f) + rect.left, hl.M(2.0f) + rect.top);
            de0Var.draw(canvas2);
            canvas2.restore();
        }
        if (lz4Var.getVisibility() == 0 && lz4Var.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(f - hl.M(f5), hl.M(2.0f));
            f7 = f5;
            float S1 = hl.S1(f7, 1.25f, f3);
            canvas2.scale(S1, S1);
            canvas2.translate(-lz4Var.getWidth(), f6);
            lz4Var.draw(canvas2);
            canvas2.restore();
        } else {
            f7 = f5;
        }
        if (tL_starGiftUnique != null) {
            if (this.R == null) {
                this.R = new mob(tL_starGiftUnique.title, 20.0f, hl.o());
            }
            if (this.S == null) {
                this.S = new mob(xd6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
            }
            mob mobVar = this.R;
            mobVar.p = f - hl.M(8.0f);
            float f9 = f7 - f3;
            mobVar.c((f - this.R.j()) / 2.0f, ((f2 - hl.M(40.0f)) - (this.R.h() / 2.0f)) + (hl.M(50.0f) * f9), f3, -1, canvas);
            mob mobVar2 = this.S;
            mobVar2.p = f - hl.M(8.0f);
            mobVar2.c((f - this.S.j()) / 2.0f, (hl.M(50.0f) * f9) + ((f2 - hl.M(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
            canvas2 = canvas;
        }
        if (zcVar != null && zcVar.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(zcVar.getX(), zcVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, zcVar.getWidth(), zcVar.getHeight(), (int) (zcVar.getAlpha() * (f7 - f3) * 255.0f), 31);
            canvas2 = canvas;
            zcVar.draw(canvas2);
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
            yg2 yg2Var = new yg2(21, null, getContext());
            this.n0 = yg2Var;
            yg2Var.b(-1, xrb.d6, xrb.k7);
            this.n0.setDrawUnchecked(false);
            this.d.addView(this.n0, rwe.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            scaleX.scaleY(f4).withEndAction(new iz4(this, z, (byte) 1)).start();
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
                f2 = hl.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = hl.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(v43.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = hl.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = hl.M(6.0f);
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
        no8 no8Var = this.H;
        if (z2) {
            no8Var.setVisibility(0);
            ViewPropertyAnimator animate = no8Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new iz4(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        no8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        no8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        no8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        no8Var.setScaleY(f4);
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

    public hy4 getPremiumTier() {
        return this.b0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.f0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz4.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(org.telegram.tgnet.tl.TL_stars.SavedStarGift r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz4.i(org.telegram.tgnet.tl.TL_stars$SavedStarGift, boolean, boolean):boolean");
    }

    public final void j(TLObject tLObject, TLRPC.Document document) {
        de0 de0Var = this.E;
        if (document == null) {
            de0Var.b();
            this.l0 = null;
        } else if (this.l0 == document) {
        } else {
            this.l0 = document;
            TLRPC.PhotoSize x = zc4.x(document.thumbs, hl.M(100.0f), false, null, false);
            de0Var.k(mp5.b(document), "80_80_nolimit_pcache", mp5.c(x, document), "80_80_nolimit_pcache", yp3.f(document, xrb.a7, 0.3f, null), tLObject);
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
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e1b.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
            de0 de0Var = this.E;
            de0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = de0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.v0 = z3;
            if (i2 > 0) {
                de0Var.getImageReceiver().x0();
                p59 y = de0Var.getImageReceiver().y();
                if (y != null) {
                    y.I(0, false, false);
                }
            }
            de0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = xd6.M0(2131742746, null);
                } else {
                    concat = "#".concat(xd6.E(uniqueStarGift.num, ','));
                }
                lz4 lz4Var = this.f;
                if (z2) {
                    lz4Var.getClass();
                    lz4Var.b = concat;
                    lz4Var.a.i(10, concat);
                    return;
                }
                lz4Var.b(concat, true);
            }
        }
    }

    public final void l() {
        trb trbVar = this.b;
        lz4 lz4Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                lz4Var.setVisibility(0);
                TL_stars.StarGift starGift2 = this.f0.gift;
                if (starGift2.resell_amount != null && (!lw7.n(starGift2) || ef7.s1(this.a).l4.v0.f)) {
                    int v = xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.04f, xrb.v0(xrb.G6, trbVar)));
                    setRibbonColorKey(xrb.lk);
                    lz4Var.setStrokeColor(v);
                    this.p0 = true;
                    lz4Var.setBackdrop(null);
                    lz4Var.b(xd6.M0(2131750039, null), false);
                    return;
                }
                setRibbonColorKey(xrb.Cj);
                lz4Var.setStrokeColor(0);
                this.p0 = false;
                lz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e1b.i(this.f0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                lz4Var.b("#".concat(xd6.E(this.f0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                lz4Var.setVisibility(0);
                setRibbonColorKey(xrb.Cj);
                lz4Var.setStrokeColor(0);
                this.p0 = false;
                lz4Var.setBackdrop(null);
                lz4Var.b(xd6.a0(null, null, 2131750086, hl.p0(this.f0.gift.availability_total, 0)), true);
                return;
            } else {
                lz4Var.setBackdrop(null);
                lz4Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift3 = this.c0;
        if (starGift3 != null) {
            if (!this.h0 && !this.j0) {
                if (this.g0 && starGift3.availability_resale > 0) {
                    lz4Var.setVisibility(0);
                    setRibbonColorKey(xrb.lk);
                    lz4Var.setStrokeColor(0);
                    this.p0 = false;
                    lz4Var.setBackdrop(null);
                    lz4Var.b(xd6.M0(2131749980, null), false);
                    return;
                } else if (this.e0) {
                    lz4Var.setVisibility(0);
                    setRibbonColorKey(xrb.Cj);
                    lz4Var.setStrokeColor(0);
                    this.p0 = false;
                    lz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e1b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    lz4Var.b(xd6.a0(null, null, 2131750086, hl.p0(this.c0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift3.limited;
                    if (z && starGift3.availability_remains <= 0) {
                        lz4Var.setVisibility(0);
                        setRibbonColorKey(xrb.Dj);
                        lz4Var.setStrokeColor(0);
                        this.p0 = false;
                        lz4Var.setBackdrop(null);
                        lz4Var.b(xd6.M0(2131749914, null), true);
                        return;
                    } else if (starGift3.auction) {
                        lz4Var.setVisibility(0);
                        lz4Var.setBackdrop(null);
                        this.o0 = -1;
                        lz4Var.a(-2650077, -4227818);
                        lz4Var.setStrokeColor(0);
                        this.p0 = false;
                        if (this.c0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            lz4Var.b(xd6.M0(2131750084, null), true);
                            return;
                        } else {
                            lz4Var.b(xd6.M0(2131750085, null), true);
                            return;
                        }
                    } else if (starGift3.is_new) {
                        lz4Var.setVisibility(0);
                        setRibbonColorKey(xrb.Cj);
                        lz4Var.setStrokeColor(0);
                        this.p0 = false;
                        lz4Var.setBackdrop(null);
                        lz4Var.b(xd6.M0(2131750045, null), true);
                        return;
                    } else if (starGift3.require_premium) {
                        lz4Var.setVisibility(0);
                        lz4Var.setBackdrop(null);
                        this.o0 = -1;
                        lz4Var.a(-2650077, -4227818);
                        lz4Var.setStrokeColor(0);
                        this.p0 = false;
                        lz4Var.b(xd6.M0(2131750083, null), true);
                        return;
                    } else if (z) {
                        lz4Var.setVisibility(0);
                        setRibbonColorKey(xrb.Cj);
                        lz4Var.setStrokeColor(0);
                        this.p0 = false;
                        lz4Var.setBackdrop(null);
                        lz4Var.b(xd6.M0(2131750082, null), true);
                        return;
                    } else {
                        lz4Var.setBackdrop(null);
                        lz4Var.setStrokeColor(0);
                        this.p0 = false;
                        lz4Var.setVisibility(8);
                        return;
                    }
                }
            }
            lz4Var.setVisibility(0);
            setRibbonColorKey(xrb.Cj);
            lz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e1b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            lz4Var.setStrokeColor(0);
            this.p0 = false;
            lz4Var.b("#".concat(xd6.E(this.c0.num, ',')), true);
            return;
        }
        hy4 hy4Var = this.b0;
        if (hy4Var != null) {
            if (hy4Var.b() > 0) {
                lz4Var.setVisibility(0);
                lz4Var.setBackdrop(null);
                this.o0 = -1;
                lz4Var.a(-2535425, -8229377);
                lz4Var.setStrokeColor(0);
                this.p0 = false;
                String a0 = xd6.a0(null, null, 2131749445, Integer.valueOf(this.b0.b()));
                lz4Var.b = a0;
                lz4Var.a.h(12, a0, true);
                return;
            }
            lz4Var.setVisibility(8);
            lz4Var.setBackdrop(null);
            lz4Var.setStrokeColor(0);
            this.p0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz4.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        lz4 lz4Var = this.f;
        lz4Var.setColor(i);
        lz4Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        lz4 lz4Var = this.f;
        lz4Var.setVisibility(0);
        setRibbonColorKey(xrb.Cj);
        lz4Var.setStrokeColor(0);
        this.p0 = false;
        lz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e1b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        lz4Var.b(xd6.a0(null, null, 2131750086, hl.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int v0;
        de0 de0Var;
        int v02;
        int i;
        try {
            boolean o = xrb.I.o();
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
            lz4 lz4Var = this.f;
            trb trbVar = this.b;
            if (lz4Var != null) {
                int i2 = this.o0;
                if (i2 >= 0) {
                    nz4 nz4Var = lz4Var.a;
                    ((Paint) nz4Var.b).setColor(xrb.v0(i2, trbVar));
                    nz4Var.invalidateSelf();
                }
                if (this.p0) {
                    lz4Var.setStrokeColor(xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.04f, xrb.v0(xrb.G6, trbVar))));
                }
                lz4Var.invalidate();
            }
            if (this.q0 && (de0Var = this.n) != null && (v02 = xrb.v0(xrb.nk, trbVar)) != this.r0) {
                this.r0 = v02;
                de0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            hz4 hz4Var = this.e;
            if (hz4Var != null) {
                int[] iArr = this.s0;
                if (iArr != null && hz4Var.m == iArr && (iArr[0] != (v0 = xrb.v0(xrb.Dj, trbVar)) || iArr[1] != v0)) {
                    iArr[1] = v0;
                    iArr[0] = v0;
                    hz4Var.n = null;
                }
                hz4Var.invalidateSelf();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
