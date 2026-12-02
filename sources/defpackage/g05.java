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
public class g05 extends FrameLayout implements xsb {
    public static final int[] w0 = {-2781403, -3635939};
    public final ne0 E;
    public FrameLayout.LayoutParams F;
    public final tp8 G;
    public final tp8 H;
    public final TextView I;
    public final TextView J;
    public final yc K;
    public final sb L;
    public final TextView M;
    public final TextView N;
    public f3b O;
    public boolean P;
    public float Q;
    public upb R;
    public upb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public final lm a0;
    public final atb b;
    public dz4 b0;
    public final qha c;
    public TL_stars.StarGift c0;
    public final FrameLayout d;
    public boolean d0;
    public final d05 e;
    public boolean e0;
    public final h05 f;
    public TL_stars.SavedStarGift f0;
    public boolean g0;
    public final bc0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public dz4 k0;
    public TLRPC.Document l0;
    public TL_stars.SavedStarGift m0;
    public final ne0 n;
    public qh2 n0;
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

    public g05(int i, atb atbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.Q = -1.0f;
        this.T = new Rect();
        this.a0 = new lm(this, 0L, 320L, q53.h);
        this.o0 = -1;
        this.v0 = etb.I.o();
        this.a = i;
        this.b = atbVar;
        g4f.b(this, 0.04f, 1.5f);
        this.c = new qha(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        d05 d05Var = new d05(frameLayout, atbVar, true);
        this.e = d05Var;
        frameLayout.setBackground(d05Var);
        addView(frameLayout, vxe.e(-1, -1, 119));
        h05 h05Var = new h05(context);
        this.f = h05Var;
        addView(h05Var, vxe.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        this.E = ne0Var;
        ne0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = vxe.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(ne0Var, d);
        tp8 tp8Var = new tp8(3, atbVar, context);
        this.G = tp8Var;
        tp8Var.setImageReceiver(ne0Var.getImageReceiver());
        frameLayout.addView(tp8Var, vxe.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        tp8 tp8Var2 = new tp8(4, atbVar, context);
        this.H = tp8Var2;
        tp8Var2.setImageReceiver(ne0Var.getImageReceiver());
        frameLayout.addView(tp8Var2, vxe.e(44, 44, 17));
        tp8Var2.setAlpha(0.0f);
        tp8Var2.setScaleX(0.3f);
        tp8Var2.setScaleY(0.3f);
        tp8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i4 = etb.G6;
        cub.X(textView, i4, atbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        TextView l = zo8.l(frameLayout, textView, vxe.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        cub.X(l, i4, atbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, vxe.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        yc ycVar = new yc((byte) 23, context, this);
        this.K = ycVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(gl.o());
        textView2.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(ycVar, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        sb sbVar = new sb(context, (byte) 13);
        this.L = sbVar;
        sbVar.setBackgroundColor(-16776961);
        ycVar.addView(sbVar, vxe.c(0.0f, 0));
        ycVar.addView(textView2, vxe.e(-2, 26, 17));
        if (etb.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        sbVar.setBackground(new l05(i2));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (etb.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, vxe.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new bc0((atb) null);
        ne0 ne0Var2 = new ne0(context);
        this.n = ne0Var2;
        ne0Var2.setRoundRadius(gl.M(20.0f));
        ne0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = vxe.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(ne0Var2, d2);
        this.s = vxe.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = nf4.k(context, 2131232209);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, vxe.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, vxe.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231961);
        imageView.setPadding(0, gl.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, vxe.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(gl.o());
        textView4.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, vxe.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        h05Var.setImportantForAccessibility(2);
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
        this.f.setColor(etb.v0(i, this.b));
        this.o0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = etb.I.o();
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
        this.L.setBackground(new l05(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(etb.b0(gl.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Cj));
        hashSet.add(Integer.valueOf(etb.Dj));
        hashSet.add(Integer.valueOf(etb.lk));
        hashSet.add(Integer.valueOf(etb.nk));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    public void b(dx5 dx5Var, Canvas canvas, float f, float f2, float f3) {
        float f4;
        float f5;
        yc ycVar;
        float f6;
        ImageView imageView;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        float f7;
        Canvas canvas2 = canvas;
        ne0 ne0Var = this.n;
        ne0 ne0Var2 = this.E;
        d05 d05Var = this.e;
        h05 h05Var = this.f;
        Rect rect = this.T;
        FrameLayout frameLayout = this.w;
        ImageView imageView2 = this.x;
        yc ycVar2 = this.K;
        tp8 tp8Var = this.G;
        canvas2.save();
        canvas2.scale(getScaleX(), getScaleY(), f / 2.0f, f2 / 2.0f);
        TL_stars.TL_starGiftUnique uniqueStarGift = getUniqueStarGift();
        if (uniqueStarGift != null) {
            f4 = gl.M(63.0f) * f3;
        } else {
            f4 = 0.0f;
        }
        d05Var.setBounds(0, 0, (int) f, (int) f2);
        d05Var.b(canvas2, f3);
        d05Var.getPadding(rect);
        float V1 = gl.V1(f3, gl.M(80.0f), gl.M(120.0f));
        float f8 = f2 - f4;
        ne0Var2.getImageReceiver().i0((f - V1) / 2.0f, (f8 - V1) / 2.0f, V1, V1);
        ne0Var2.getImageReceiver().h(canvas2, null);
        t69 y = ne0Var2.getImageReceiver().y();
        if (y != null && y.l0) {
            dx5Var.invalidate();
        }
        if (tp8Var.getVisibility() == 0 && tp8Var.getAlpha() > 0.0f) {
            canvas2.save();
            canvas2.translate((f - tp8Var.getMeasuredWidth()) / 2.0f, gl.S1(tp8Var.getY(), (f8 - tp8Var.getMeasuredHeight()) / 2.0f, f3));
            f5 = 1.0f;
            ycVar = ycVar2;
            f6 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
            canvas2.saveLayerAlpha(0.0f, 0.0f, tp8Var.getWidth(), tp8Var.getHeight(), (int) (tp8Var.getAlpha() * (1.0f - f3) * 255.0f), 31);
            tp8Var.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        } else {
            f5 = 1.0f;
            ycVar = ycVar2;
            f6 = 0.0f;
            imageView = imageView2;
            tL_starGiftUnique = uniqueStarGift;
        }
        if (frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(gl.M(2.0f) + rect.left, gl.M(2.0f) + rect.top);
            canvas2.saveLayerAlpha(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight(), (int) (frameLayout.getAlpha() * 255.0f), 31);
            frameLayout.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
        if (ne0Var.getVisibility() == 0 && ne0Var.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(gl.M(2.0f) + rect.left, gl.M(2.0f) + rect.top);
            ne0Var.draw(canvas2);
            canvas2.restore();
        }
        if (h05Var.getVisibility() == 0 && h05Var.getAlpha() > f6) {
            canvas2.save();
            canvas2.translate(f - gl.M(f5), gl.M(2.0f));
            f7 = f5;
            float S1 = gl.S1(f7, 1.25f, f3);
            canvas2.scale(S1, S1);
            canvas2.translate(-h05Var.getWidth(), f6);
            h05Var.draw(canvas2);
            canvas2.restore();
        } else {
            f7 = f5;
        }
        if (tL_starGiftUnique != null) {
            if (this.R == null) {
                this.R = new upb(tL_starGiftUnique.title, 20.0f, gl.o());
            }
            if (this.S == null) {
                this.S = new upb(ue6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 13.0f, null);
            }
            upb upbVar = this.R;
            upbVar.p = f - gl.M(8.0f);
            float f9 = f7 - f3;
            upbVar.c((f - this.R.j()) / 2.0f, ((f2 - gl.M(40.0f)) - (this.R.h() / 2.0f)) + (gl.M(50.0f) * f9), f3, -1, canvas);
            upb upbVar2 = this.S;
            upbVar2.p = f - gl.M(8.0f);
            upbVar2.c((f - this.S.j()) / 2.0f, (gl.M(50.0f) * f9) + ((f2 - gl.M(19.0f)) - (this.S.h() / 2.0f)), 0.6f * f3, -1, canvas);
            canvas2 = canvas;
        }
        if (ycVar != null && ycVar.getVisibility() == 0) {
            canvas2.save();
            canvas2.translate(ycVar.getX(), ycVar.getY());
            canvas.saveLayerAlpha(0.0f, 0.0f, ycVar.getWidth(), ycVar.getHeight(), (int) (ycVar.getAlpha() * (f7 - f3) * 255.0f), 31);
            canvas2 = canvas;
            ycVar.draw(canvas2);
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
            qh2 qh2Var = new qh2(21, null, getContext());
            this.n0 = qh2Var;
            qh2Var.b(-1, etb.d6, etb.k7);
            this.n0.setDrawUnchecked(false);
            this.d.addView(this.n0, vxe.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            scaleX.scaleY(f4).withEndAction(new e05(this, z, (byte) 1)).start();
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
                f2 = gl.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = gl.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(q53.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = gl.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = gl.M(6.0f);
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
        tp8 tp8Var = this.H;
        if (z2) {
            tp8Var.setVisibility(0);
            ViewPropertyAnimator animate = tp8Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new e05(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        tp8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        tp8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        tp8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        tp8Var.setScaleY(f4);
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

    public dz4 getPremiumTier() {
        return this.b0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.f0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g05.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(org.telegram.tgnet.tl.TL_stars.SavedStarGift r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g05.i(org.telegram.tgnet.tl.TL_stars$SavedStarGift, boolean, boolean):boolean");
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        ne0 ne0Var = this.E;
        if (document == null) {
            ne0Var.b();
            this.l0 = null;
        } else if (this.l0 == document) {
        } else {
            this.l0 = document;
            TLRPC.PhotoSize x = ud4.x(document.thumbs, gl.M(100.0f), false, null, false);
            ne0Var.k(iq5.b(document), "80_80_nolimit_pcache", iq5.c(x, document), "80_80_nolimit_pcache", rq3.f(document, etb.a7, 0.3f, null), tLObject);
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
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) j2b.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
            ne0 ne0Var = this.E;
            ne0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = ne0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.v0 = z3;
            if (i2 > 0) {
                ne0Var.getImageReceiver().x0();
                t69 y = ne0Var.getImageReceiver().y();
                if (y != null) {
                    y.I(0, false, false);
                }
            }
            ne0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = ue6.M0(2131742741, null);
                } else {
                    concat = "#".concat(ue6.E(uniqueStarGift.num, ','));
                }
                h05 h05Var = this.f;
                if (z2) {
                    h05Var.getClass();
                    h05Var.b = concat;
                    h05Var.a.i(10, concat);
                    return;
                }
                h05Var.b(concat, true);
            }
        }
    }

    public final void l() {
        atb atbVar = this.b;
        h05 h05Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.f0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                h05Var.setVisibility(0);
                TL_stars.StarGift starGift2 = this.f0.gift;
                if (starGift2.resell_amount != null && (!qx7.n(starGift2) || fg7.s1(this.a).l4.v0.f)) {
                    int v = etb.v(etb.v0(etb.d6, atbVar), etb.p1(0.04f, etb.v0(etb.G6, atbVar)));
                    setRibbonColorKey(etb.lk);
                    h05Var.setStrokeColor(v);
                    this.p0 = true;
                    h05Var.setBackdrop(null);
                    h05Var.b(ue6.M0(2131750039, null), false);
                    return;
                }
                setRibbonColorKey(etb.Cj);
                h05Var.setStrokeColor(0);
                this.p0 = false;
                h05Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) j2b.i(this.f0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                h05Var.b("#".concat(ue6.E(this.f0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                h05Var.setVisibility(0);
                setRibbonColorKey(etb.Cj);
                h05Var.setStrokeColor(0);
                this.p0 = false;
                h05Var.setBackdrop(null);
                h05Var.b(ue6.a0(null, null, 2131750086, gl.p0(this.f0.gift.availability_total, 0)), true);
                return;
            } else {
                h05Var.setBackdrop(null);
                h05Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift3 = this.c0;
        if (starGift3 != null) {
            if (!this.h0 && !this.j0) {
                if (this.g0 && starGift3.availability_resale > 0) {
                    h05Var.setVisibility(0);
                    setRibbonColorKey(etb.lk);
                    h05Var.setStrokeColor(0);
                    this.p0 = false;
                    h05Var.setBackdrop(null);
                    h05Var.b(ue6.M0(2131749980, null), false);
                    return;
                } else if (this.e0) {
                    h05Var.setVisibility(0);
                    setRibbonColorKey(etb.Cj);
                    h05Var.setStrokeColor(0);
                    this.p0 = false;
                    h05Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) j2b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    h05Var.b(ue6.a0(null, null, 2131750086, gl.p0(this.c0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift3.limited;
                    if (z && starGift3.availability_remains <= 0) {
                        h05Var.setVisibility(0);
                        setRibbonColorKey(etb.Dj);
                        h05Var.setStrokeColor(0);
                        this.p0 = false;
                        h05Var.setBackdrop(null);
                        h05Var.b(ue6.M0(2131749914, null), true);
                        return;
                    } else if (starGift3.auction) {
                        h05Var.setVisibility(0);
                        h05Var.setBackdrop(null);
                        this.o0 = -1;
                        h05Var.a(-2650077, -4227818);
                        h05Var.setStrokeColor(0);
                        this.p0 = false;
                        if (this.c0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            h05Var.b(ue6.M0(2131750084, null), true);
                            return;
                        } else {
                            h05Var.b(ue6.M0(2131750085, null), true);
                            return;
                        }
                    } else if (starGift3.is_new) {
                        h05Var.setVisibility(0);
                        setRibbonColorKey(etb.Cj);
                        h05Var.setStrokeColor(0);
                        this.p0 = false;
                        h05Var.setBackdrop(null);
                        h05Var.b(ue6.M0(2131750045, null), true);
                        return;
                    } else if (starGift3.require_premium) {
                        h05Var.setVisibility(0);
                        h05Var.setBackdrop(null);
                        this.o0 = -1;
                        h05Var.a(-2650077, -4227818);
                        h05Var.setStrokeColor(0);
                        this.p0 = false;
                        h05Var.b(ue6.M0(2131750083, null), true);
                        return;
                    } else if (z) {
                        h05Var.setVisibility(0);
                        setRibbonColorKey(etb.Cj);
                        h05Var.setStrokeColor(0);
                        this.p0 = false;
                        h05Var.setBackdrop(null);
                        h05Var.b(ue6.M0(2131750082, null), true);
                        return;
                    } else {
                        h05Var.setBackdrop(null);
                        h05Var.setStrokeColor(0);
                        this.p0 = false;
                        h05Var.setVisibility(8);
                        return;
                    }
                }
            }
            h05Var.setVisibility(0);
            setRibbonColorKey(etb.Cj);
            h05Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) j2b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            h05Var.setStrokeColor(0);
            this.p0 = false;
            h05Var.b("#".concat(ue6.E(this.c0.num, ',')), true);
            return;
        }
        dz4 dz4Var = this.b0;
        if (dz4Var != null) {
            if (dz4Var.b() > 0) {
                h05Var.setVisibility(0);
                h05Var.setBackdrop(null);
                this.o0 = -1;
                h05Var.a(-2535425, -8229377);
                h05Var.setStrokeColor(0);
                this.p0 = false;
                String a0 = ue6.a0(null, null, 2131749445, Integer.valueOf(this.b0.b()));
                h05Var.b = a0;
                h05Var.a.h(12, a0, true);
                return;
            }
            h05Var.setVisibility(8);
            h05Var.setBackdrop(null);
            h05Var.setStrokeColor(0);
            this.p0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g05.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        h05 h05Var = this.f;
        h05Var.setColor(i);
        h05Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        h05 h05Var = this.f;
        h05Var.setVisibility(0);
        setRibbonColorKey(etb.Cj);
        h05Var.setStrokeColor(0);
        this.p0 = false;
        h05Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) j2b.i(this.c0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        h05Var.b(ue6.a0(null, null, 2131750086, gl.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int v0;
        ne0 ne0Var;
        int v02;
        int i;
        try {
            boolean o = etb.I.o();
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
            h05 h05Var = this.f;
            atb atbVar = this.b;
            if (h05Var != null) {
                int i2 = this.o0;
                if (i2 >= 0) {
                    j05 j05Var = h05Var.a;
                    ((Paint) j05Var.b).setColor(etb.v0(i2, atbVar));
                    j05Var.invalidateSelf();
                }
                if (this.p0) {
                    h05Var.setStrokeColor(etb.v(etb.v0(etb.d6, atbVar), etb.p1(0.04f, etb.v0(etb.G6, atbVar))));
                }
                h05Var.invalidate();
            }
            if (this.q0 && (ne0Var = this.n) != null && (v02 = etb.v0(etb.nk, atbVar)) != this.r0) {
                this.r0 = v02;
                ne0Var.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            d05 d05Var = this.e;
            if (d05Var != null) {
                int[] iArr = this.s0;
                if (iArr != null && d05Var.m == iArr && (iArr[0] != (v0 = etb.v0(etb.Dj, atbVar)) || iArr[1] != v0)) {
                    iArr[1] = v0;
                    iArr[0] = v0;
                    d05Var.n = null;
                }
                d05Var.invalidateSelf();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
