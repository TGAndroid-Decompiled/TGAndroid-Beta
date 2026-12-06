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
public class q15 extends FrameLayout implements kvb {
    public static final int[] x0 = {-2781403, -3635939};
    public final gf0 E;
    public FrameLayout.LayoutParams F;
    public final yr8 G;
    public final yr8 H;
    public final TextView I;
    public final TextView J;
    public final ld K;
    public final vb L;
    public final TextView M;
    public final TextView N;
    public t5b O;
    public boolean P;
    public float Q;
    public hsb R;
    public hsb S;
    public final Rect T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final nvb b;
    public final zm b0;
    public final yja c;
    public n05 c0;
    public final FrameLayout d;
    public TL_stars.StarGift d0;
    public final n15 e;
    public boolean e0;
    public final r15 f;
    public boolean f0;
    public TL_stars.SavedStarGift g0;
    public final uc0 h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public n05 l0;
    public TLRPC.Document m0;
    public final gf0 n;
    public TL_stars.SavedStarGift n0;
    public ii2 o0;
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

    public q15(int i, nvb nvbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.Q = -1.0f;
        this.T = new Rect();
        this.b0 = new zm(this, 0L, 320L, n63.h);
        this.p0 = -1;
        this.w0 = svb.I.o();
        this.a = i;
        this.b = nvbVar;
        b7f.b(this, 0.04f, 1.5f);
        this.c = new yja(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        n15 n15Var = new n15(frameLayout, nvbVar, true);
        this.e = n15Var;
        frameLayout.setBackground(n15Var);
        addView(frameLayout, n0f.e(-1, -1, 119));
        r15 r15Var = new r15(context);
        this.f = r15Var;
        addView(r15Var, n0f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        this.E = gf0Var;
        gf0Var.getImageReceiver().M(0);
        FrameLayout.LayoutParams d = n0f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.F = d;
        frameLayout.addView(gf0Var, d);
        yr8 yr8Var = new yr8(3, nvbVar, context);
        this.G = yr8Var;
        yr8Var.setImageReceiver(gf0Var.getImageReceiver());
        frameLayout.addView(yr8Var, n0f.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        yr8 yr8Var2 = new yr8(4, nvbVar, context);
        this.H = yr8Var2;
        yr8Var2.setImageReceiver(gf0Var.getImageReceiver());
        frameLayout.addView(yr8Var2, n0f.e(44, 44, 17));
        yr8Var2.setAlpha(0.0f);
        yr8Var2.setScaleX(0.3f);
        yr8Var2.setScaleY(0.3f);
        yr8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.I = textView;
        int i4 = svb.G6;
        qwb.X(textView, i4, nvbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        TextView l = er8.l(frameLayout, textView, n0f.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.J = l;
        qwb.X(l, i4, nvbVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, n0f.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ld ldVar = new ld((byte) 23, context, this);
        this.K = ldVar;
        TextView textView2 = new TextView(context);
        this.M = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(ul.o());
        textView2.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(ldVar, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        vb vbVar = new vb(context, (byte) 13);
        this.L = vbVar;
        vbVar.setBackgroundColor(-16776961);
        ldVar.addView(vbVar, n0f.c(0.0f, 0));
        ldVar.addView(textView2, n0f.e(-2, 26, 17));
        if (svb.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        vbVar.setBackground(new v15(i2));
        TextView textView3 = new TextView(context);
        this.N = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (svb.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, n0f.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new uc0((nvb) null);
        gf0 gf0Var2 = new gf0(context);
        this.n = gf0Var2;
        gf0Var2.setRoundRadius(ul.M(20.0f));
        gf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = n0f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(gf0Var2, d2);
        this.s = n0f.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView k = xg4.k(context, 2131232209);
        k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        k.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(k, n0f.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, n0f.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231961);
        imageView.setPadding(0, ul.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, n0f.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(ul.o());
        textView4.setPadding(ul.M(5.0f), 0, ul.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, n0f.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        r15Var.setImportantForAccessibility(2);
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
        this.f.setColor(svb.w0(i, this.b));
        this.p0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = svb.I.o();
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
        this.L.setBackground(new v15(i));
        this.M.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(svb.b0(ul.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Aj));
        hashSet.add(Integer.valueOf(svb.Bj));
        hashSet.add(Integer.valueOf(svb.jk));
        hashSet.add(Integer.valueOf(svb.lk));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public void b(defpackage.oy5 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q15.b(oy5, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.o0 == null) {
            ii2 ii2Var = new ii2(21, null, getContext());
            this.o0 = ii2Var;
            ii2Var.b(-1, svb.d6, svb.k7);
            this.o0.setDrawUnchecked(false);
            this.d.addView(this.o0, n0f.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            scaleX.scaleY(f4).withEndAction(new o15(this, z, (byte) 1)).start();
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
                f2 = ul.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = ul.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(n63.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = ul.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = ul.M(6.0f);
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
        yr8 yr8Var = this.H;
        if (z2) {
            yr8Var.setVisibility(0);
            ViewPropertyAnimator animate = yr8Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new o15(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        yr8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        yr8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        yr8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        yr8Var.setScaleY(f4);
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

    public n05 getPremiumTier() {
        return this.c0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.g0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q15.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(org.telegram.tgnet.tl.TL_stars.SavedStarGift r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q15.i(org.telegram.tgnet.tl.TL_stars$SavedStarGift, boolean, boolean):boolean");
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        gf0 gf0Var = this.E;
        if (document == null) {
            gf0Var.c();
            this.m0 = null;
        } else if (this.m0 == document) {
        } else {
            this.m0 = document;
            TLRPC.PhotoSize x = df4.x(document.thumbs, ul.M(100.0f), false, null, false);
            gf0Var.k(sr5.b(document), "80_80_nolimit_pcache", sr5.c(x, document), "80_80_nolimit_pcache", sr3.f(document, svb.a7, 0.3f, null), tLObject);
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
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) x4b.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
            gf0 gf0Var = this.E;
            gf0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = gf0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.v0 = z3;
            if (i2 > 0) {
                gf0Var.getImageReceiver().x0();
                d99 y = gf0Var.getImageReceiver().y();
                if (y != null) {
                    y.J(0, false, false);
                }
            }
            gf0Var.invalidate();
        }
        if (this.P != z) {
            this.P = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = fg6.M0(2131742696, null);
                } else {
                    concat = "#".concat(fg6.E(uniqueStarGift.num, ','));
                }
                r15 r15Var = this.f;
                if (z2) {
                    r15Var.getClass();
                    r15Var.b = concat;
                    r15Var.a.i(10, concat);
                    return;
                }
                r15Var.b(concat, true);
            }
        }
    }

    public final void l() {
        nvb nvbVar = this.b;
        r15 r15Var = this.f;
        TL_stars.SavedStarGift savedStarGift = this.g0;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                r15Var.setVisibility(0);
                TL_stars.StarGift starGift2 = this.g0.gift;
                if (starGift2.resell_amount != null && (!wz7.o(starGift2) || qh7.s1(this.a).n4.x0.f)) {
                    int v = svb.v(svb.w0(svb.d6, nvbVar), svb.r1(0.04f, svb.w0(svb.G6, nvbVar)));
                    setRibbonColorKey(svb.jk);
                    r15Var.setStrokeColor(v);
                    this.q0 = true;
                    r15Var.setBackdrop(null);
                    r15Var.b(fg6.M0(2131750040, null), false);
                    return;
                }
                setRibbonColorKey(svb.Aj);
                r15Var.setStrokeColor(0);
                this.q0 = false;
                r15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) x4b.i(this.g0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                r15Var.b("#".concat(fg6.E(this.g0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                r15Var.setVisibility(0);
                setRibbonColorKey(svb.Aj);
                r15Var.setStrokeColor(0);
                this.q0 = false;
                r15Var.setBackdrop(null);
                r15Var.b(fg6.a0(null, null, 2131750087, ul.p0(this.g0.gift.availability_total, 0)), true);
                return;
            } else {
                r15Var.setBackdrop(null);
                r15Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift3 = this.d0;
        if (starGift3 != null) {
            if (!this.i0 && !this.k0) {
                if (this.h0 && starGift3.availability_resale > 0) {
                    r15Var.setVisibility(0);
                    setRibbonColorKey(svb.jk);
                    r15Var.setStrokeColor(0);
                    this.q0 = false;
                    r15Var.setBackdrop(null);
                    r15Var.b(fg6.M0(2131749981, null), false);
                    return;
                } else if (this.f0) {
                    r15Var.setVisibility(0);
                    setRibbonColorKey(svb.Aj);
                    r15Var.setStrokeColor(0);
                    this.q0 = false;
                    r15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) x4b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    r15Var.b(fg6.a0(null, null, 2131750087, ul.p0(this.d0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift3.limited;
                    if (z && starGift3.availability_remains <= 0) {
                        r15Var.setVisibility(0);
                        setRibbonColorKey(svb.Bj);
                        r15Var.setStrokeColor(0);
                        this.q0 = false;
                        r15Var.setBackdrop(null);
                        r15Var.b(fg6.M0(2131749915, null), true);
                        return;
                    } else if (starGift3.auction) {
                        r15Var.setVisibility(0);
                        r15Var.setBackdrop(null);
                        this.p0 = -1;
                        r15Var.a(-2650077, -4227818);
                        r15Var.setStrokeColor(0);
                        this.q0 = false;
                        if (this.d0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            r15Var.b(fg6.M0(2131750085, null), true);
                            return;
                        } else {
                            r15Var.b(fg6.M0(2131750086, null), true);
                            return;
                        }
                    } else if (starGift3.is_new) {
                        r15Var.setVisibility(0);
                        setRibbonColorKey(svb.Aj);
                        r15Var.setStrokeColor(0);
                        this.q0 = false;
                        r15Var.setBackdrop(null);
                        r15Var.b(fg6.M0(2131750046, null), true);
                        return;
                    } else if (starGift3.require_premium) {
                        r15Var.setVisibility(0);
                        r15Var.setBackdrop(null);
                        this.p0 = -1;
                        r15Var.a(-2650077, -4227818);
                        r15Var.setStrokeColor(0);
                        this.q0 = false;
                        r15Var.b(fg6.M0(2131750084, null), true);
                        return;
                    } else if (z) {
                        r15Var.setVisibility(0);
                        setRibbonColorKey(svb.Aj);
                        r15Var.setStrokeColor(0);
                        this.q0 = false;
                        r15Var.setBackdrop(null);
                        r15Var.b(fg6.M0(2131750083, null), true);
                        return;
                    } else {
                        r15Var.setBackdrop(null);
                        r15Var.setStrokeColor(0);
                        this.q0 = false;
                        r15Var.setVisibility(8);
                        return;
                    }
                }
            }
            r15Var.setVisibility(0);
            setRibbonColorKey(svb.Aj);
            r15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) x4b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            r15Var.setStrokeColor(0);
            this.q0 = false;
            r15Var.b("#".concat(fg6.E(this.d0.num, ',')), true);
            return;
        }
        n05 n05Var = this.c0;
        if (n05Var != null) {
            if (n05Var.b() > 0) {
                r15Var.setVisibility(0);
                r15Var.setBackdrop(null);
                this.p0 = -1;
                r15Var.a(-2535425, -8229377);
                r15Var.setStrokeColor(0);
                this.q0 = false;
                String a0 = fg6.a0(null, null, 2131749446, Integer.valueOf(this.c0.b()));
                r15Var.b = a0;
                r15Var.a.h(12, a0, true);
                return;
            }
            r15Var.setVisibility(8);
            r15Var.setBackdrop(null);
            r15Var.setStrokeColor(0);
            this.q0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q15.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        r15 r15Var = this.f;
        r15Var.setColor(i);
        r15Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        r15 r15Var = this.f;
        r15Var.setVisibility(0);
        setRibbonColorKey(svb.Aj);
        r15Var.setStrokeColor(0);
        this.q0 = false;
        r15Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) x4b.i(this.d0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        r15Var.b(fg6.a0(null, null, 2131750087, ul.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int w0;
        gf0 gf0Var;
        int w02;
        int i;
        try {
            boolean o = svb.I.o();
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
            r15 r15Var = this.f;
            nvb nvbVar = this.b;
            if (r15Var != null) {
                int i2 = this.p0;
                if (i2 >= 0) {
                    t15 t15Var = r15Var.a;
                    ((Paint) t15Var.b).setColor(svb.w0(i2, nvbVar));
                    t15Var.invalidateSelf();
                }
                if (this.q0) {
                    r15Var.setStrokeColor(svb.v(svb.w0(svb.d6, nvbVar), svb.r1(0.04f, svb.w0(svb.G6, nvbVar))));
                }
                r15Var.invalidate();
            }
            if (this.r0 && (gf0Var = this.n) != null && (w02 = svb.w0(svb.lk, nvbVar)) != this.s0) {
                this.s0 = w02;
                gf0Var.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
            }
            n15 n15Var = this.e;
            if (n15Var != null) {
                int[] iArr = this.t0;
                if (iArr != null && n15Var.m == iArr && (iArr[0] != (w0 = svb.w0(svb.Bj, nvbVar)) || iArr[1] != w0)) {
                    iArr[1] = w0;
                    iArr[0] = w0;
                    n15Var.n = null;
                }
                n15Var.invalidateSelf();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
