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
public class lz4 extends FrameLayout implements tqb {
    public static final int[] w0 = {-2781403, -3635939};
    public final df0 E;
    public FrameLayout.LayoutParams F;
    public final on8 G;
    public final on8 H;
    public final TextView I;
    public final TextView J;
    public final zd K;
    public final tb L;
    public final TextView M;
    public final TextView N;
    public a1b O;
    public boolean P;
    public float Q;
    public qnb R;
    public qnb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public final mn a0;
    public final wqb b;
    public iy4 b0;
    public final lfa c;
    public TL_stars.StarGift c0;
    public final FrameLayout d;
    public boolean d0;
    public final iz4 e;
    public boolean e0;
    public final mz4 f;
    public TL_stars.SavedStarGift f0;
    public boolean g0;
    public final rc0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public iy4 k0;
    public TLRPC.Document l0;
    public TL_stars.SavedStarGift m0;
    public final df0 n;
    public vh2 n0;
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

    public lz4(int i, wqb wqbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.Q = -1.0f;
        this.T = new Rect();
        this.a0 = new mn(this, 0L, 320L, r53.h);
        this.o0 = -1;
        this.v0 = brb.I.o();
        this.a = i;
        this.b = wqbVar;
        s1f.b(this, 0.04f, 1.5f);
        this.c = new lfa(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        iz4 iz4Var = new iz4(frameLayout, wqbVar, true);
        this.e = iz4Var;
        frameLayout.setBackground(iz4Var);
        addView(frameLayout, dve.e(-1, -1, 119));
        mz4 mz4Var = new mz4(context);
        this.f = mz4Var;
        addView(mz4Var, dve.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        df0 df0Var = new df0(context);
        this.E = df0Var;
        df0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = dve.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(df0Var, d);
        on8 on8Var = new on8(3, wqbVar, context);
        this.G = on8Var;
        on8Var.setImageReceiver(df0Var.getImageReceiver());
        frameLayout.addView(on8Var, dve.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        on8 on8Var2 = new on8(4, wqbVar, context);
        this.H = on8Var2;
        on8Var2.setImageReceiver(df0Var.getImageReceiver());
        frameLayout.addView(on8Var2, dve.e(44, 44, 17));
        on8Var2.setAlpha(0.0f);
        on8Var2.setScaleX(0.3f);
        on8Var2.setScaleY(0.3f);
        on8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i4 = brb.G6;
        asb.X(textView, i4, wqbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        TextView l = um8.l(frameLayout, textView, dve.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        asb.X(l, i4, wqbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, dve.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        zd zdVar = new zd((byte) 23, context, this);
        this.K = zdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(hm.o());
        textView2.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(zdVar, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        tb tbVar = new tb(context, (byte) 13);
        this.L = tbVar;
        tbVar.setBackgroundColor(-16776961);
        zdVar.addView(tbVar, dve.c(0.0f, 0));
        zdVar.addView(textView2, dve.e(-2, 26, 17));
        if (brb.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        tbVar.setBackground(new qz4(i2));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (brb.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, dve.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new rc0((wqb) null);
        df0 df0Var2 = new df0(context);
        this.n = df0Var2;
        df0Var2.setRoundRadius(hm.L(20.0f));
        df0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = dve.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(df0Var2, d2);
        this.s = dve.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = te4.k(context, 2131232207);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, dve.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, dve.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231959);
        imageView.setPadding(0, hm.L(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, dve.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(hm.o());
        textView4.setPadding(hm.L(5.0f), 0, hm.L(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, dve.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        mz4Var.setImportantForAccessibility(2);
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
        this.f.setColor(brb.v0(i, this.b));
        this.o0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = brb.I.o();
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
        this.L.setBackground(new qz4(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(brb.b0(hm.L(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Cj));
        hashSet.add(Integer.valueOf(brb.Dj));
        hashSet.add(Integer.valueOf(brb.lk));
        hashSet.add(Integer.valueOf(brb.nk));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public void b(xv5 xv5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        float f5;
        zd zdVar;
        float f6;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f7;
        Canvas canvas2 = canvas;
        df0 df0Var = this.n;
        df0 df0Var2 = this.E;
        iz4 iz4Var = this.e;
        mz4 mz4Var = this.f;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        zd zdVar2 = this.K;
        on8 on8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        if (uniqueStarGift != null) {
            f4 = hm.L(63.0f) * f3;
        } else {
            f4 = 0.0f;
        }
        iz4Var.setBounds(0, 0, (int) f, (int) f2);
        iz4Var.b(canvas2, f3);
        iz4Var.getPadding(rect);
        float U1 = hm.U1(f3, hm.L(80.0f), hm.L(120.0f));
        float f8 = f2 - f4;
        df0Var2.getImageReceiver().i0((f - U1) / 2.0f, (f8 - U1) / 2.0f, U1, U1);
        df0Var2.getImageReceiver().h(canvas2, null);
        q49 y = df0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            xv5Var.invalidate();
        }
        if (on8Var.getVisibility() == 0 && on8Var.getAlpha() > 0.0f) {
            canvas2.save();
            canvas2.translate((f - on8Var.getMeasuredWidth()) / 2.0f, hm.R1(on8Var.getY(), (f8 - on8Var.getMeasuredHeight()) / 2.0f, f3));
            f5 = 1.0f;
            zdVar = zdVar2;
            f6 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
            canvas2.saveLayerAlpha(0.0f, 0.0f, on8Var.getWidth(), on8Var.getHeight(), (int) (on8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
            on8Var.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        } else {
            f5 = 1.0f;
            zdVar = zdVar2;
            f6 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(hm.L(2.0f) + rect.left, hm.L(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (df0Var.getVisibility() == 0 && df0Var.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(hm.L(2.0f) + rect.left, hm.L(2.0f) + rect.top);
            df0Var.draw(canvas2);
            canvas2.restore();
        }
        if (mz4Var.getVisibility() == 0 && mz4Var.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(f - hm.L(f5), hm.L(2.0f));
            f7 = f5;
            float R1 = hm.R1(f7, 1.25f, f3);
            canvas2.scale(R1, R1);
            canvas2.translate(-mz4Var.getWidth(), f6);
            mz4Var.draw(canvas2);
            canvas2.restore();
        } else {
            f7 = f5;
        }
        if (tL_starGiftUnique != null) {
            if (this.R == null) {
                this.R = new qnb(tL_starGiftUnique.title, 20.0f, hm.o());
            }
            if (this.S == null) {
                this.S = new qnb(nd6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
            }
            qnb qnbVar = this.R;
            qnbVar.p = f - hm.L(8.0f);
            float f9 = f7 - f3;
            qnbVar.c((f - this.R.j()) / 2.0f, ((f2 - hm.L(40.0f)) - (this.R.h() / 2.0f)) + (hm.L(50.0f) * f9), f3, -1, canvas);
            qnb qnbVar2 = this.S;
            qnbVar2.p = f - hm.L(8.0f);
            qnbVar2.c((f - this.S.j()) / 2.0f, (hm.L(50.0f) * f9) + ((f2 - hm.L(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
            canvas2 = canvas;
        }
        if (zdVar != null && zdVar.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(zdVar.getX(), zdVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, zdVar.getWidth(), zdVar.getHeight(), (int) (zdVar.getAlpha() * (f7 - f3) * 255.0f), 31);
            canvas2 = canvas;
            zdVar.draw(canvas2);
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
            vh2 vh2Var = new vh2(21, null, getContext());
            this.n0 = vh2Var;
            vh2Var.b(-1, brb.d6, brb.k7);
            this.n0.setDrawUnchecked(false);
            this.d.addView(this.n0, dve.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            scaleX.scaleY(f4).withEndAction(new jz4(this, z, (byte) 1)).start();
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
                f2 = hm.L(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = hm.L(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(r53.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = hm.L(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = hm.L(6.0f);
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
        on8 on8Var = this.H;
        if (z2) {
            on8Var.setVisibility(0);
            ViewPropertyAnimator animate = on8Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new jz4(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        on8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        on8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        on8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        on8Var.setScaleY(f4);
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

    public iy4 getPremiumTier() {
        return this.b0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.f0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz4.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(org.telegram.tgnet.tl.TL_stars.SavedStarGift r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz4.i(org.telegram.tgnet.tl.TL_stars$SavedStarGift, boolean, boolean):boolean");
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        df0 df0Var = this.E;
        if (document == null) {
            df0Var.b();
            this.l0 = null;
        } else if (this.l0 == document) {
        } else {
            this.l0 = document;
            TLRPC.PhotoSize w = ad4.w(document.thumbs, hm.L(100.0f), false, null, false);
            df0Var.k(ep5.b(document), "80_80_nolimit_pcache", ep5.c(w, document), "80_80_nolimit_pcache", sq3.f(document, brb.a7, 0.3f, null), tLObject);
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
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e0b.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
            df0 df0Var = this.E;
            df0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = df0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.v0 = z3;
            if (i2 > 0) {
                df0Var.getImageReceiver().x0();
                q49 y = df0Var.getImageReceiver().y();
                if (y != null) {
                    y.I(0, false, false);
                }
            }
            df0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = nd6.M0(2131742722, null);
                } else {
                    concat = "#".concat(nd6.E(uniqueStarGift.num, ','));
                }
                mz4 mz4Var = this.f;
                if (z2) {
                    mz4Var.getClass();
                    mz4Var.b = concat;
                    mz4Var.a.i(10, concat);
                    return;
                }
                mz4Var.b(concat, true);
            }
        }
    }

    public final void l() {
        wqb wqbVar = this.b;
        mz4 mz4Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                mz4Var.setVisibility(0);
                TL_stars.StarGift starGift2 = this.f0.gift;
                if (starGift2.resell_amount != null && (!nv7.n(starGift2) || ye7.t1(this.a).m4.v0.f)) {
                    int v = brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.04f, brb.v0(brb.G6, wqbVar)));
                    setRibbonColorKey(brb.lk);
                    mz4Var.setStrokeColor(v);
                    this.p0 = true;
                    mz4Var.setBackdrop(null);
                    mz4Var.b(nd6.M0(2131750015, null), false);
                    return;
                }
                setRibbonColorKey(brb.Cj);
                mz4Var.setStrokeColor(0);
                this.p0 = false;
                mz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e0b.i(this.f0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                mz4Var.b("#".concat(nd6.E(this.f0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                mz4Var.setVisibility(0);
                setRibbonColorKey(brb.Cj);
                mz4Var.setStrokeColor(0);
                this.p0 = false;
                mz4Var.setBackdrop(null);
                mz4Var.b(nd6.a0(null, null, 2131750062, hm.o0(this.f0.gift.availability_total, 0)), true);
                return;
            } else {
                mz4Var.setBackdrop(null);
                mz4Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift3 = this.c0;
        if (starGift3 != null) {
            if (!this.h0 && !this.j0) {
                if (this.g0 && starGift3.availability_resale > 0) {
                    mz4Var.setVisibility(0);
                    setRibbonColorKey(brb.lk);
                    mz4Var.setStrokeColor(0);
                    this.p0 = false;
                    mz4Var.setBackdrop(null);
                    mz4Var.b(nd6.M0(2131749956, null), false);
                    return;
                } else if (this.e0) {
                    mz4Var.setVisibility(0);
                    setRibbonColorKey(brb.Cj);
                    mz4Var.setStrokeColor(0);
                    this.p0 = false;
                    mz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e0b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    mz4Var.b(nd6.a0(null, null, 2131750062, hm.o0(this.c0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift3.limited;
                    if (z && starGift3.availability_remains <= 0) {
                        mz4Var.setVisibility(0);
                        setRibbonColorKey(brb.Dj);
                        mz4Var.setStrokeColor(0);
                        this.p0 = false;
                        mz4Var.setBackdrop(null);
                        mz4Var.b(nd6.M0(2131749890, null), true);
                        return;
                    } else if (starGift3.auction) {
                        mz4Var.setVisibility(0);
                        mz4Var.setBackdrop(null);
                        this.o0 = -1;
                        mz4Var.a(-2650077, -4227818);
                        mz4Var.setStrokeColor(0);
                        this.p0 = false;
                        if (this.c0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            mz4Var.b(nd6.M0(2131750060, null), true);
                            return;
                        } else {
                            mz4Var.b(nd6.M0(2131750061, null), true);
                            return;
                        }
                    } else if (starGift3.is_new) {
                        mz4Var.setVisibility(0);
                        setRibbonColorKey(brb.Cj);
                        mz4Var.setStrokeColor(0);
                        this.p0 = false;
                        mz4Var.setBackdrop(null);
                        mz4Var.b(nd6.M0(2131750021, null), true);
                        return;
                    } else if (starGift3.require_premium) {
                        mz4Var.setVisibility(0);
                        mz4Var.setBackdrop(null);
                        this.o0 = -1;
                        mz4Var.a(-2650077, -4227818);
                        mz4Var.setStrokeColor(0);
                        this.p0 = false;
                        mz4Var.b(nd6.M0(2131750059, null), true);
                        return;
                    } else if (z) {
                        mz4Var.setVisibility(0);
                        setRibbonColorKey(brb.Cj);
                        mz4Var.setStrokeColor(0);
                        this.p0 = false;
                        mz4Var.setBackdrop(null);
                        mz4Var.b(nd6.M0(2131750058, null), true);
                        return;
                    } else {
                        mz4Var.setBackdrop(null);
                        mz4Var.setStrokeColor(0);
                        this.p0 = false;
                        mz4Var.setVisibility(8);
                        return;
                    }
                }
            }
            mz4Var.setVisibility(0);
            setRibbonColorKey(brb.Cj);
            mz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e0b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            mz4Var.setStrokeColor(0);
            this.p0 = false;
            mz4Var.b("#".concat(nd6.E(this.c0.num, ',')), true);
            return;
        }
        iy4 iy4Var = this.b0;
        if (iy4Var != null) {
            if (iy4Var.b() > 0) {
                mz4Var.setVisibility(0);
                mz4Var.setBackdrop(null);
                this.o0 = -1;
                mz4Var.a(-2535425, -8229377);
                mz4Var.setStrokeColor(0);
                this.p0 = false;
                String a0 = nd6.a0(null, null, 2131749421, Integer.valueOf(this.b0.b()));
                mz4Var.b = a0;
                mz4Var.a.h(12, a0, true);
                return;
            }
            mz4Var.setVisibility(8);
            mz4Var.setBackdrop(null);
            mz4Var.setStrokeColor(0);
            this.p0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz4.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        mz4 mz4Var = this.f;
        mz4Var.setColor(i);
        mz4Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        mz4 mz4Var = this.f;
        mz4Var.setVisibility(0);
        setRibbonColorKey(brb.Cj);
        mz4Var.setStrokeColor(0);
        this.p0 = false;
        mz4Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) e0b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        mz4Var.b(nd6.a0(null, null, 2131750062, hm.o0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int v0;
        df0 df0Var;
        int v02;
        int i;
        try {
            boolean o = brb.I.o();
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
            mz4 mz4Var = this.f;
            wqb wqbVar = this.b;
            if (mz4Var != null) {
                int i2 = this.o0;
                if (i2 >= 0) {
                    oz4 oz4Var = mz4Var.a;
                    ((Paint) oz4Var.b).setColor(brb.v0(i2, wqbVar));
                    oz4Var.invalidateSelf();
                }
                if (this.p0) {
                    mz4Var.setStrokeColor(brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.04f, brb.v0(brb.G6, wqbVar))));
                }
                mz4Var.invalidate();
            }
            if (this.q0 && (df0Var = this.n) != null && (v02 = brb.v0(brb.nk, wqbVar)) != this.r0) {
                this.r0 = v02;
                df0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            iz4 iz4Var = this.e;
            if (iz4Var != null) {
                int[] iArr = this.s0;
                if (iArr != null && iz4Var.m == iArr && (iArr[0] != (v0 = brb.v0(brb.Dj, wqbVar)) || iArr[1] != v0)) {
                    iArr[1] = v0;
                    iArr[0] = v0;
                    iz4Var.n = null;
                }
                iz4Var.invalidateSelf();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
