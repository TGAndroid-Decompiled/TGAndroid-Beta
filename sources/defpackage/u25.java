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
public class u25 extends FrameLayout implements fwb {
    public static final int[] x0 = {-2781403, -3635939};
    public final lf0 E;
    public FrameLayout.LayoutParams F;
    public final dt8 G;
    public final dt8 H;
    public final TextView I;
    public final TextView J;
    public final kd K;
    public final wb L;
    public final TextView M;
    public final TextView N;
    public o6b O;
    public boolean P;
    public float Q;
    public dtb R;
    public dtb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final iwb b;
    public final gn b0;
    public final tka c;
    public r15 c0;
    public final FrameLayout d;
    public TL_stars.StarGift d0;
    public final r25 e;
    public boolean e0;
    public final v25 f;
    public boolean f0;
    public TL_stars.SavedStarGift g0;
    public final zc0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public r15 l0;
    public TLRPC.Document m0;
    public final lf0 n;
    public TL_stars.SavedStarGift n0;
    public mi2 o0;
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

    public u25(int i, iwb iwbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.Q = -1.0f;
        this.T = new Rect();
        this.b0 = new gn(this, 0L, 320L, t63.h);
        this.p0 = -1;
        this.w0 = nwb.I.o();
        this.a = i;
        this.b = iwbVar;
        w7f.b(this, 0.04f, 1.5f);
        this.c = new tka(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        r25 r25Var = new r25(frameLayout, iwbVar, true);
        this.e = r25Var;
        frameLayout.setBackground(r25Var);
        addView(frameLayout, k1f.e(-1, -1, 119));
        v25 v25Var = new v25(context);
        this.f = v25Var;
        addView(v25Var, k1f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.E = lf0Var;
        lf0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = k1f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(lf0Var, d);
        dt8 dt8Var = new dt8(3, iwbVar, context);
        this.G = dt8Var;
        dt8Var.setImageReceiver(lf0Var.getImageReceiver());
        frameLayout.addView(dt8Var, k1f.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        dt8 dt8Var2 = new dt8(4, iwbVar, context);
        this.H = dt8Var2;
        dt8Var2.setImageReceiver(lf0Var.getImageReceiver());
        frameLayout.addView(dt8Var2, k1f.e(44, 44, 17));
        dt8Var2.setAlpha(0.0f);
        dt8Var2.setScaleX(0.3f);
        dt8Var2.setScaleY(0.3f);
        dt8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i4 = nwb.G6;
        lxb.X(textView, i4, iwbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        TextView l = js8.l(frameLayout, textView, k1f.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        lxb.X(l, i4, iwbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, k1f.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 24, context, this);
        this.K = kdVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(kdVar, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.L = wbVar;
        wbVar.setBackgroundColor(-16776961);
        kdVar.addView(wbVar, k1f.c(0.0f, 0));
        kdVar.addView(textView2, k1f.e(-2, 26, 17));
        if (nwb.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        wbVar.setBackground(new z25(i2));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (nwb.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, k1f.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new zc0((iwb) null);
        lf0 lf0Var2 = new lf0(context);
        this.n = lf0Var2;
        lf0Var2.setRoundRadius(bm.M(20.0f));
        lf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = k1f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(lf0Var2, d2);
        this.s = k1f.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = bh4.k(context, 2131232211);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, k1f.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, k1f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231962);
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, k1f.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(bm.o());
        textView4.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, k1f.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        v25Var.setImportantForAccessibility(2);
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
        this.f.setColor(nwb.w0(i, this.b));
        this.p0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = nwb.I.o();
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
        this.L.setBackground(new z25(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(nwb.b0(bm.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Aj));
        hashSet.add(Integer.valueOf(nwb.Bj));
        hashSet.add(Integer.valueOf(nwb.jk));
        hashSet.add(Integer.valueOf(nwb.lk));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    public void b(defpackage.sz5 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u25.b(sz5, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.o0 == null) {
            mi2 mi2Var = new mi2(21, null, getContext());
            this.o0 = mi2Var;
            mi2Var.b(-1, nwb.d6, nwb.k7);
            this.o0.setDrawUnchecked(false);
            this.d.addView(this.o0, k1f.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            scaleX.scaleY(f4).withEndAction(new s25(this, z, (byte) 1)).start();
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
            translationX.translationY(f3).setDuration(320L).setInterpolator(t63.h).start();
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
        dt8 dt8Var = this.H;
        if (z2) {
            dt8Var.setVisibility(0);
            ViewPropertyAnimator animate = dt8Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new s25(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        dt8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        dt8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        dt8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        dt8Var.setScaleY(f4);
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

    public r15 getPremiumTier() {
        return this.c0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.g0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u25.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(org.telegram.tgnet.tl.TL_stars.SavedStarGift r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u25.i(org.telegram.tgnet.tl.TL_stars$SavedStarGift, boolean, boolean):boolean");
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        lf0 lf0Var = this.E;
        if (document == null) {
            lf0Var.c();
            this.m0 = null;
        } else if (this.m0 == document) {
        } else {
            this.m0 = document;
            TLRPC.PhotoSize x = hf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            lf0Var.k(ws5.b(document), "80_80_nolimit_pcache", ws5.c(x, document), "80_80_nolimit_pcache", vr3.f(document, nwb.a7, 0.3f, null), tLObject);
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
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) s5b.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
            lf0 lf0Var = this.E;
            lf0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = lf0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.v0 = z3;
            if (i2 > 0) {
                lf0Var.getImageReceiver().x0();
                ia9 y = lf0Var.getImageReceiver().y();
                if (y != null) {
                    y.J(0, false, false);
                }
            }
            lf0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = kh6.M0(2131742687, null);
                } else {
                    concat = "#".concat(kh6.E(uniqueStarGift.num, ','));
                }
                v25 v25Var = this.f;
                if (z2) {
                    v25Var.getClass();
                    v25Var.b = concat;
                    v25Var.a.i(10, concat);
                    return;
                }
                v25Var.b(concat, true);
            }
        }
    }

    public final void l() {
        iwb iwbVar = this.b;
        v25 v25Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.g0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                v25Var.setVisibility(0);
                TL_stars.StarGift starGift2 = this.g0.gift;
                if (starGift2.resell_amount != null && (!b18.o(starGift2) || xi7.s1(this.a).n4.x0.f)) {
                    int v = nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.04f, nwb.w0(nwb.G6, iwbVar)));
                    setRibbonColorKey(nwb.jk);
                    v25Var.setStrokeColor(v);
                    this.q0 = true;
                    v25Var.setBackdrop(null);
                    v25Var.b(kh6.M0(2131750040, null), false);
                    return;
                }
                setRibbonColorKey(nwb.Aj);
                v25Var.setStrokeColor(0);
                this.q0 = false;
                v25Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) s5b.i(this.g0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                v25Var.b("#".concat(kh6.E(this.g0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                v25Var.setVisibility(0);
                setRibbonColorKey(nwb.Aj);
                v25Var.setStrokeColor(0);
                this.q0 = false;
                v25Var.setBackdrop(null);
                v25Var.b(kh6.a0(null, null, 2131750087, bm.p0(this.g0.gift.availability_total, 0)), true);
                return;
            } else {
                v25Var.setBackdrop(null);
                v25Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift3 = this.d0;
        if (starGift3 != null) {
            if (!this.i0 && !this.k0) {
                if (this.h0 && starGift3.availability_resale > 0) {
                    v25Var.setVisibility(0);
                    setRibbonColorKey(nwb.jk);
                    v25Var.setStrokeColor(0);
                    this.q0 = false;
                    v25Var.setBackdrop(null);
                    v25Var.b(kh6.M0(2131749981, null), false);
                    return;
                } else if (this.f0) {
                    v25Var.setVisibility(0);
                    setRibbonColorKey(nwb.Aj);
                    v25Var.setStrokeColor(0);
                    this.q0 = false;
                    v25Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) s5b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    v25Var.b(kh6.a0(null, null, 2131750087, bm.p0(this.d0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift3.limited;
                    if (z && starGift3.availability_remains <= 0) {
                        v25Var.setVisibility(0);
                        setRibbonColorKey(nwb.Bj);
                        v25Var.setStrokeColor(0);
                        this.q0 = false;
                        v25Var.setBackdrop(null);
                        v25Var.b(kh6.M0(2131749916, null), true);
                        return;
                    } else if (starGift3.auction) {
                        v25Var.setVisibility(0);
                        v25Var.setBackdrop(null);
                        this.p0 = -1;
                        v25Var.a(-2650077, -4227818);
                        v25Var.setStrokeColor(0);
                        this.q0 = false;
                        if (this.d0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            v25Var.b(kh6.M0(2131750085, null), true);
                            return;
                        } else {
                            v25Var.b(kh6.M0(2131750086, null), true);
                            return;
                        }
                    } else if (starGift3.is_new) {
                        v25Var.setVisibility(0);
                        setRibbonColorKey(nwb.Aj);
                        v25Var.setStrokeColor(0);
                        this.q0 = false;
                        v25Var.setBackdrop(null);
                        v25Var.b(kh6.M0(2131750046, null), true);
                        return;
                    } else if (starGift3.require_premium) {
                        v25Var.setVisibility(0);
                        v25Var.setBackdrop(null);
                        this.p0 = -1;
                        v25Var.a(-2650077, -4227818);
                        v25Var.setStrokeColor(0);
                        this.q0 = false;
                        v25Var.b(kh6.M0(2131750084, null), true);
                        return;
                    } else if (z) {
                        v25Var.setVisibility(0);
                        setRibbonColorKey(nwb.Aj);
                        v25Var.setStrokeColor(0);
                        this.q0 = false;
                        v25Var.setBackdrop(null);
                        v25Var.b(kh6.M0(2131750083, null), true);
                        return;
                    } else {
                        v25Var.setBackdrop(null);
                        v25Var.setStrokeColor(0);
                        this.q0 = false;
                        v25Var.setVisibility(8);
                        return;
                    }
                }
            }
            v25Var.setVisibility(0);
            setRibbonColorKey(nwb.Aj);
            v25Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) s5b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            v25Var.setStrokeColor(0);
            this.q0 = false;
            v25Var.b("#".concat(kh6.E(this.d0.num, ',')), true);
            return;
        }
        r15 r15Var = this.c0;
        if (r15Var != null) {
            if (r15Var.b() > 0) {
                v25Var.setVisibility(0);
                v25Var.setBackdrop(null);
                this.p0 = -1;
                v25Var.a(-2535425, -8229377);
                v25Var.setStrokeColor(0);
                this.q0 = false;
                String a0 = kh6.a0(null, null, 2131749437, Integer.valueOf(this.c0.b()));
                v25Var.b = a0;
                v25Var.a.h(12, a0, true);
                return;
            }
            v25Var.setVisibility(8);
            v25Var.setBackdrop(null);
            v25Var.setStrokeColor(0);
            this.q0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u25.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        v25 v25Var = this.f;
        v25Var.setColor(i);
        v25Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        v25 v25Var = this.f;
        v25Var.setVisibility(0);
        setRibbonColorKey(nwb.Aj);
        v25Var.setStrokeColor(0);
        this.q0 = false;
        v25Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) s5b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        v25Var.b(kh6.a0(null, null, 2131750087, bm.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int w0;
        lf0 lf0Var;
        int w02;
        int i;
        try {
            boolean o = nwb.I.o();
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
            v25 v25Var = this.f;
            iwb iwbVar = this.b;
            if (v25Var != null) {
                int i2 = this.p0;
                if (i2 >= 0) {
                    x25 x25Var = v25Var.a;
                    ((Paint) x25Var.b).setColor(nwb.w0(i2, iwbVar));
                    x25Var.invalidateSelf();
                }
                if (this.q0) {
                    v25Var.setStrokeColor(nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.04f, nwb.w0(nwb.G6, iwbVar))));
                }
                v25Var.invalidate();
            }
            if (this.r0 && (lf0Var = this.n) != null && (w02 = nwb.w0(nwb.lk, iwbVar)) != this.s0) {
                this.s0 = w02;
                lf0Var.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
            }
            r25 r25Var = this.e;
            if (r25Var != null) {
                int[] iArr = this.t0;
                if (iArr != null && r25Var.m == iArr && (iArr[0] != (w0 = nwb.w0(nwb.Bj, iwbVar)) || iArr[1] != w0)) {
                    iArr[1] = w0;
                    iArr[0] = w0;
                    r25Var.n = null;
                }
                r25Var.invalidateSelf();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
