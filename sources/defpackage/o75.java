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
public class o75 extends FrameLayout implements c6c {
    public static final int[] A0 = {-2781403, -3635939};
    public final xf0 H;
    public FrameLayout.LayoutParams I;
    public final r09 J;
    public final r09 K;
    public final TextView L;
    public final TextView M;
    public final ld N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public wfb R;
    public boolean S;
    public float T;
    public y2c U;
    public y2c V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final f6c b;
    public boolean b0;
    public final bua c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final l75 e;
    public final hn e0;
    public final p75 f;
    public m65 f0;
    public TL_stars.StarGift g0;
    public final ld0 h;
    public boolean h0;
    public boolean i0;
    public TL_stars.SavedStarGift j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final xf0 n;
    public boolean n0;
    public m65 o0;
    public TLRPC.Document p0;
    public TL_stars.SavedStarGift q0;
    public final FrameLayout.LayoutParams r;
    public ck2 r0;
    public final FrameLayout.LayoutParams s;
    public int s0;
    public boolean t0;
    public boolean u0;
    public int v0;
    public final FrameLayout w;
    public int[] w0;
    public final ImageView x;
    public byte x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;

    public o75(int i, f6c f6cVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new hn(this, 0L, 320L, i83.h);
        this.s0 = -1;
        this.z0 = j6c.I.o();
        this.a = i;
        this.b = f6cVar;
        nkf.b(this, 0.04f, 1.5f);
        this.c = new bua(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        l75 l75Var = new l75(f6cVar, frameLayout, true);
        this.e = l75Var;
        frameLayout.setBackground(l75Var);
        addView(frameLayout, zdf.e(-1, -1, 119));
        p75 p75Var = new p75(context);
        this.f = p75Var;
        addView(p75Var, zdf.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.H = xf0Var;
        xf0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = zdf.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(xf0Var, d);
        r09 r09Var = new r09(3, f6cVar, context);
        this.J = r09Var;
        r09Var.setImageReceiver(xf0Var.getImageReceiver());
        frameLayout.addView(r09Var, zdf.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        r09 r09Var2 = new r09(4, f6cVar, context);
        this.K = r09Var2;
        r09Var2.setImageReceiver(xf0Var.getImageReceiver());
        frameLayout.addView(r09Var2, zdf.e(44, 44, 17));
        r09Var2.setAlpha(0.0f);
        r09Var2.setScaleX(0.3f);
        r09Var2.setScaleY(0.3f);
        r09Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i4 = j6c.A6;
        m7c.X(textView, i4, f6cVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        TextView l = wz8.l(frameLayout, textView, zdf.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = l;
        m7c.X(l, i4, f6cVar);
        l.setGravity(17);
        l.setTextSize(1, 12.0f);
        frameLayout.addView(l, zdf.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ld ldVar = new ld((byte) 24, context, this);
        this.N = ldVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(cm.o());
        textView2.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(ldVar, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        ldVar.addView(wbVar, zdf.c(0.0f, 0));
        ldVar.addView(textView2, zdf.e(-2, 26, 17));
        if (j6c.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        wbVar.setBackground(new t75(i2));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (j6c.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, zdf.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new ld0((f6c) null);
        xf0 xf0Var2 = new xf0(context);
        this.n = xf0Var2;
        xf0Var2.setRoundRadius(cm.M(20.0f));
        xf0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = zdf.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(xf0Var2, d2);
        this.s = zdf.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l2 = nk4.l(context, 2131232215);
        l2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l2, zdf.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, zdf.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231966);
        imageView.setPadding(0, cm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, zdf.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(cm.o());
        textView4.setPadding(cm.M(5.0f), 0, cm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, zdf.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        p75Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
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
        this.f.setColor(j6c.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = j6c.I.o();
        this.z0 = o;
        if (this.y0) {
            i = 1090519039;
        } else if (o) {
            i = 518759725;
        } else {
            i = 1088989954;
        }
        if (o) {
            i2 = -1333971;
        } else if (this.x0 == 2) {
            i2 = -4229632;
        } else {
            i2 = -2722014;
        }
        this.O.setBackground(new t75(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(j6c.Y(cm.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.uj));
        hashSet.add(Integer.valueOf(j6c.vj));
        hashSet.add(Integer.valueOf(j6c.dk));
        hashSet.add(Integer.valueOf(j6c.fk));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    public void b(defpackage.u56 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o75.b(u56, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.r0 == null) {
            ck2 ck2Var = new ck2(21, null, getContext());
            this.r0 = ck2Var;
            ck2Var.b(-1, j6c.X5, j6c.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, zdf.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        int i;
        float f;
        TL_stars.SavedStarGift savedStarGift;
        float f2;
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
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
            scaleX.scaleY(f4).withEndAction(new m75(this, z, (byte) 1)).start();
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
        if (this.b0 || !this.d0 || this.m0 || (savedStarGift = this.j0) == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            z3 = false;
        }
        g(z3, z2);
        l();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        float d = this.e0.d(this.d0);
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
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        if (!this.b0 && z && !this.m0 && (savedStarGift = this.j0) != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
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
                f2 = cm.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = cm.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(i83.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = cm.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = cm.M(6.0f);
        }
        imageView.setTranslationY(f3);
    }

    public final void g(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        float f3 = 0.0f;
        int i = 0;
        float f4 = 0.3f;
        r09 r09Var = this.K;
        if (z2) {
            r09Var.setVisibility(0);
            ViewPropertyAnimator animate = r09Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new m75(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        r09Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        r09Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        r09Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        r09Var.setScaleY(f4);
    }

    public TL_stars.StarGift getGift() {
        return this.g0;
    }

    public long getGiftId() {
        TL_stars.StarGift starGift = this.g0;
        if (starGift != null) {
            return starGift.id;
        }
        return 0L;
    }

    public m65 getPremiumTier() {
        return this.f0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.j0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o75.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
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
        wfb wfbVar = this.R;
        if (wfbVar != null) {
            wfbVar.run();
            this.R = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        l75 l75Var = this.e;
        l75Var.e(stargiftattributebackdrop);
        l75Var.f((TL_stars.starGiftAttributePattern) afb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        l75Var.h(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        xf0 xf0Var = this.H;
        xf0Var.setTranslationY(0.0f);
        r09 r09Var = this.J;
        r09Var.L = true;
        r09Var.M = false;
        r09Var.invalidate();
        if (stargiftattributebackdrop != null) {
            num = Integer.valueOf(j6c.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num = null;
        }
        r09Var.setBlendWithColor(num);
        r09 r09Var2 = this.K;
        r09Var2.L = true;
        r09Var2.M = false;
        r09Var2.invalidate();
        if (stargiftattributebackdrop != null) {
            num2 = Integer.valueOf(j6c.p1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num2 = null;
        }
        r09Var2.setBlendWithColor(num2);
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
            frameLayout.setBackground(j6c.H(cm.M(20.0f), j6c.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i2 = -16777216;
            int M = cm.M(20.0f);
            int i4 = j6c.xi;
            f6c f6cVar = this.b;
            m7c.B(frameLayout, j6c.H(M, j6c.u0(i4, f6cVar)), m7c.M(i4), f6cVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        xf0Var.setLayoutParams(layoutParams);
        float f5 = 0.4f;
        if (this.q0 == savedStarGift) {
            r09Var.setVisibility(0);
            ViewPropertyAnimator animate = r09Var.animate();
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
            scaleX.scaleY(f5).setDuration(350L).setInterpolator(i83.h).withEndAction(new hm4(this, savedStarGift, (byte) 22)).start();
        } else {
            if (savedStarGift.unsaved) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            r09Var.setAlpha(f);
            if (savedStarGift.unsaved) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            r09Var.setScaleX(f2);
            if (savedStarGift.unsaved) {
                f5 = 1.0f;
            }
            r09Var.setScaleY(f5);
            if (savedStarGift.unsaved) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            r09Var.setVisibility(i3);
        }
        boolean z5 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        xf0 xf0Var2 = this.n;
        xf0Var2.setColorFilter(null);
        this.u0 = false;
        xf0Var2.setLayoutParams(this.r);
        int i5 = this.a;
        if (z5 && savedStarGift.name_hidden) {
            xf0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            xf0Var2.setVisibility(0);
            pq2 a = zgb.a(44, "anonymous");
            int M2 = cm.M(16.0f);
            int M3 = cm.M(16.0f);
            a.e = M2;
            a.f = M3;
            xf0Var2.setImageDrawable(a);
        } else {
            long n = gl3.n(savedStarGift.from_id);
            int i6 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            ld0 ld0Var = this.h;
            if (i6 > 0) {
                TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(n));
                if (X1 != null) {
                    xf0Var2.setVisibility(0);
                    ld0Var.q(X1);
                    xf0Var2.g(X1, ld0Var);
                } else {
                    xf0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat M0 = ep7.s1(i5).M0(Long.valueOf(-n));
                if (M0 != null) {
                    xf0Var2.setVisibility(0);
                    ld0Var.p(M0);
                    xf0Var2.g(M0, ld0Var);
                } else {
                    xf0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        ld ldVar = this.N;
        TextView textView = this.P;
        if (stargiftattributebackdrop != null && savedStarGift.gift.resell_amount != null) {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams2 = this.I;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            textView.setPadding(cm.M(8.0f), 0, cm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            mq2[] mq2VarArr = new mq2[1];
            boolean p = j88.p(savedStarGift.gift);
            TL_stars.StarGift starGift = savedStarGift.gift;
            kk kkVar = kk.b;
            if (p) {
                if (starGift == null) {
                    j = 0;
                } else {
                    j = starGift.getResellAmount(kkVar).b;
                }
                textView.setText(fhb.B1(fhb.f1(true, "XTR " + ((Object) fhb.P0(jk.j(j, kkVar).q(), 1.0f, ',')), 1.2f, mq2VarArr), true));
            } else if (starGift.resale_ton_only && gl3.n(starGift.owner_id) == ztc.h(i5).e()) {
                textView.setText(fhb.B1(fhb.f1(true, "XTR " + ((Object) fhb.P0(savedStarGift.gift.getResellAmount(kkVar).q(), 1.0f, ',')), 1.2f, mq2VarArr), true));
            } else {
                textView.setText(fhb.c1("XTR ".concat(on6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, mq2VarArr));
            }
            mq2 mq2Var = mq2VarArr[0];
            if (mq2Var != null) {
                mq2Var.r = 0.0f;
                mq2Var.s = cm.M(0.5f);
            }
            int s = j6c.s(stargiftattributebackdrop.center_color | i2, j6c.p1(0.55f, stargiftattributebackdrop.pattern_color | i2));
            this.x0 = (byte) 0;
            wbVar.setBackground(new t75(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(j6c.Y(cm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) ldVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ldVar.getLayoutParams()).topMargin = cm.M(79.0f);
        } else {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = cm.M(12.0f);
                this.I.bottomMargin = cm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams3 = this.I;
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            }
            if (z5) {
                textView.setPadding(cm.M(8.0f), b, cm.M(8.0f), b);
                xv2.q(12.0f, 1, 2131749983, textView, null);
                b2 = b;
            } else {
                textView.setPadding(cm.M(8.0f), b, cm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift2 = savedStarGift.gift;
                long j2 = starGift2.stars;
                long j3 = savedStarGift.convert_stars;
                if (j3 <= 0) {
                    j3 = starGift2.convert_stars;
                }
                b2 = 0;
                textView.setText(fhb.j1(false, "XTR ".concat(on6.E(Math.max(j2, j3), ',')), 0.66f, null));
            }
            if (z5) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new t75(1090519039));
                imageView.setBackground(j6c.Y(cm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) ldVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ldVar.getLayoutParams()).topMargin = cm.M(103.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = savedStarGift;
        this.o0 = null;
        TL_stars.SavedStarGift savedStarGift2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = savedStarGift;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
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
        xf0 xf0Var = this.H;
        if (document == null) {
            xf0Var.c();
            this.p0 = null;
        } else if (this.p0 == document) {
        } else {
            this.p0 = document;
            TLRPC.PhotoSize x = kj4.x(document.thumbs, cm.M(100.0f), false, null, false);
            xf0Var.k(qy5.b(document), "80_80_nolimit_pcache", qy5.c(x, document), "80_80_nolimit_pcache", av3.f(document, j6c.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        TL_stars.TL_starGiftUnique uniqueStarGift;
        String concat;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i;
        ColorMatrixColorFilter colorMatrixColorFilter;
        boolean z3;
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift2 = getUniqueStarGift();
            if (uniqueStarGift2 == null) {
                stargiftattributebackdrop = null;
            } else {
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
            xf0 xf0Var = this.H;
            xf0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = xf0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.y0 = z3;
            if (i2 > 0) {
                xf0Var.getImageReceiver().w0();
                bi9 x = xf0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            xf0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = on6.M0(2131742619, null);
                } else {
                    concat = "#".concat(on6.E(uniqueStarGift.num, ','));
                }
                p75 p75Var = this.f;
                if (z2) {
                    p75Var.getClass();
                    p75Var.b = concat;
                    p75Var.a.i(10, concat);
                    return;
                }
                p75Var.b(concat, true);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        p75 p75Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                p75Var.setVisibility(0);
                if (this.j0.gift.resell_amount != null) {
                    int i = j6c.X5;
                    f6c f6cVar = this.b;
                    int s = j6c.s(j6c.u0(i, f6cVar), j6c.p1(0.04f, j6c.u0(j6c.A6, f6cVar)));
                    setRibbonColorKey(j6c.dk);
                    p75Var.setStrokeColor(s);
                    this.t0 = true;
                    p75Var.setBackdrop(null);
                    p75Var.b(on6.M0(2131750013, null), false);
                    return;
                }
                setRibbonColorKey(j6c.uj);
                p75Var.setStrokeColor(0);
                this.t0 = false;
                p75Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) afb.i(this.j0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                p75Var.b("#".concat(on6.E(this.j0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                p75Var.setVisibility(0);
                setRibbonColorKey(j6c.uj);
                p75Var.setStrokeColor(0);
                this.t0 = false;
                p75Var.setBackdrop(null);
                p75Var.b(on6.a0(null, null, 2131750060, cm.p0(this.j0.gift.availability_total, 0)), true);
                return;
            } else {
                p75Var.setBackdrop(null);
                p75Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 != null) {
            if (!this.l0 && !this.n0) {
                if (this.k0 && starGift2.availability_resale > 0) {
                    p75Var.setVisibility(0);
                    setRibbonColorKey(j6c.dk);
                    p75Var.setStrokeColor(0);
                    this.t0 = false;
                    p75Var.setBackdrop(null);
                    p75Var.b(on6.M0(2131749954, null), false);
                    return;
                } else if (this.i0) {
                    p75Var.setVisibility(0);
                    setRibbonColorKey(j6c.uj);
                    p75Var.setStrokeColor(0);
                    this.t0 = false;
                    p75Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) afb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    p75Var.b(on6.a0(null, null, 2131750060, cm.p0(this.g0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift2.limited;
                    if (z && starGift2.availability_remains <= 0) {
                        p75Var.setVisibility(0);
                        setRibbonColorKey(j6c.vj);
                        p75Var.setStrokeColor(0);
                        this.t0 = false;
                        p75Var.setBackdrop(null);
                        p75Var.b(on6.M0(2131749889, null), true);
                        return;
                    } else if (starGift2.auction) {
                        p75Var.setVisibility(0);
                        p75Var.setBackdrop(null);
                        this.s0 = -1;
                        p75Var.a(-2650077, -4227818);
                        p75Var.setStrokeColor(0);
                        this.t0 = false;
                        if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            p75Var.b(on6.M0(2131750058, null), true);
                            return;
                        } else {
                            p75Var.b(on6.M0(2131750059, null), true);
                            return;
                        }
                    } else if (starGift2.is_new) {
                        p75Var.setVisibility(0);
                        setRibbonColorKey(j6c.uj);
                        p75Var.setStrokeColor(0);
                        this.t0 = false;
                        p75Var.setBackdrop(null);
                        p75Var.b(on6.M0(2131750019, null), true);
                        return;
                    } else if (starGift2.require_premium) {
                        p75Var.setVisibility(0);
                        p75Var.setBackdrop(null);
                        this.s0 = -1;
                        p75Var.a(-2650077, -4227818);
                        p75Var.setStrokeColor(0);
                        this.t0 = false;
                        p75Var.b(on6.M0(2131750057, null), true);
                        return;
                    } else if (z) {
                        p75Var.setVisibility(0);
                        setRibbonColorKey(j6c.uj);
                        p75Var.setStrokeColor(0);
                        this.t0 = false;
                        p75Var.setBackdrop(null);
                        p75Var.b(on6.M0(2131750056, null), true);
                        return;
                    } else {
                        p75Var.setBackdrop(null);
                        p75Var.setStrokeColor(0);
                        this.t0 = false;
                        p75Var.setVisibility(8);
                        return;
                    }
                }
            }
            p75Var.setVisibility(0);
            setRibbonColorKey(j6c.uj);
            p75Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) afb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            p75Var.setStrokeColor(0);
            this.t0 = false;
            p75Var.b("#".concat(on6.E(this.g0.num, ',')), true);
            return;
        }
        m65 m65Var = this.f0;
        if (m65Var != null) {
            if (m65Var.b() > 0) {
                p75Var.setVisibility(0);
                p75Var.setBackdrop(null);
                this.s0 = -1;
                p75Var.a(-2535425, -8229377);
                p75Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = on6.a0(null, null, 2131749396, Integer.valueOf(this.f0.b()));
                p75Var.b = a0;
                p75Var.a.h(12, a0, true);
                return;
            }
            p75Var.setVisibility(8);
            p75Var.setBackdrop(null);
            p75Var.setStrokeColor(0);
            this.t0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o75.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    public void setImageLayer(int i) {
        this.H.setLayerNum(i);
    }

    public void setImageSize(int i) {
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.width = i;
        layoutParams.height = i;
    }

    public void setLiftedOnGlass(boolean z) {
        this.a0 = z;
    }

    public void setRibbonColor(int i) {
        this.s0 = -1;
        p75 p75Var = this.f;
        p75Var.setColor(i);
        p75Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        p75 p75Var = this.f;
        p75Var.setVisibility(0);
        setRibbonColorKey(j6c.uj);
        p75Var.setStrokeColor(0);
        this.t0 = false;
        p75Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) afb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        p75Var.b(on6.a0(null, null, 2131750060, cm.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int u0;
        xf0 xf0Var;
        int u02;
        int i;
        try {
            boolean o = j6c.I.o();
            if (o != this.z0) {
                this.z0 = o;
                if (this.x0 != 0 && this.O != null && this.P != null && this.x != null) {
                    a();
                }
                TextView textView = this.Q;
                if (textView != null) {
                    if (o) {
                        i = -1333971;
                    } else {
                        i = -2722014;
                    }
                    textView.setTextColor(i);
                }
            }
            p75 p75Var = this.f;
            f6c f6cVar = this.b;
            if (p75Var != null) {
                int i2 = this.s0;
                if (i2 >= 0) {
                    r75 r75Var = p75Var.a;
                    ((Paint) r75Var.b).setColor(j6c.u0(i2, f6cVar));
                    r75Var.invalidateSelf();
                }
                if (this.t0) {
                    p75Var.setStrokeColor(j6c.s(j6c.u0(j6c.X5, f6cVar), j6c.p1(0.04f, j6c.u0(j6c.A6, f6cVar))));
                }
                p75Var.invalidate();
            }
            if (this.u0 && (xf0Var = this.n) != null && (u02 = j6c.u0(j6c.fk, f6cVar)) != this.v0) {
                this.v0 = u02;
                xf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            l75 l75Var = this.e;
            if (l75Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && l75Var.m == iArr && (iArr[0] != (u0 = j6c.u0(j6c.vj, f6cVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    l75Var.n = null;
                }
                l75Var.invalidateSelf();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
