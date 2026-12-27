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
public class r85 extends FrameLayout implements hrd {
    public static final int[] A0 = {-2781403, -3635939};
    public final vg0 H;
    public FrameLayout.LayoutParams I;
    public final b29 J;
    public final b29 K;
    public final TextView L;
    public final TextView M;
    public final me N;
    public final wb O;
    public final TextView P;
    public final TextView Q;
    public ohb R;
    public boolean S;
    public float T;
    public eod U;
    public eod V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final krd b;
    public boolean b0;
    public final jva c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final o85 e;
    public final go e0;
    public final s85 f;
    public p75 f0;
    public TL_stars.StarGift g0;
    public final je0 h;
    public boolean h0;
    public boolean i0;
    public TL_stars.SavedStarGift j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final vg0 n;
    public boolean n0;
    public p75 o0;
    public TLRPC.Document p0;
    public TL_stars.SavedStarGift q0;
    public final FrameLayout.LayoutParams r;
    public wk2 r0;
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

    public r85(int i, krd krdVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new go(this, 0L, 320L, d93.h);
        this.s0 = -1;
        this.z0 = ord.I.o();
        this.a = i;
        this.b = krdVar;
        m6h.b(this, 0.04f, 1.5f);
        this.c = new jva(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        o85 o85Var = new o85(krdVar, frameLayout, true);
        this.e = o85Var;
        frameLayout.setBackground(o85Var);
        addView(frameLayout, tzg.e(-1, -1, 119));
        s85 s85Var = new s85(context);
        this.f = s85Var;
        addView(s85Var, tzg.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.H = vg0Var;
        vg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = tzg.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(vg0Var, d);
        b29 b29Var = new b29(3, krdVar, context);
        this.J = b29Var;
        b29Var.setImageReceiver(vg0Var.getImageReceiver());
        frameLayout.addView(b29Var, tzg.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        b29 b29Var2 = new b29(4, krdVar, context);
        this.K = b29Var2;
        b29Var2.setImageReceiver(vg0Var.getImageReceiver());
        frameLayout.addView(b29Var2, tzg.e(44, 44, 17));
        b29Var2.setAlpha(0.0f);
        b29Var2.setScaleX(0.3f);
        b29Var2.setScaleY(0.3f);
        b29Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i4 = ord.A6;
        qsd.X(textView, i4, krdVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        TextView m = g19.m(frameLayout, textView, tzg.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        qsd.X(m, i4, krdVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, tzg.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 24, context, this);
        this.N = meVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(an.o());
        textView2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(meVar, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        wb wbVar = new wb(context, (byte) 13);
        this.O = wbVar;
        wbVar.setBackgroundColor(-16776961);
        meVar.addView(wbVar, tzg.c(0.0f, 0));
        meVar.addView(textView2, tzg.e(-2, 26, 17));
        if (ord.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        wbVar.setBackground(new w85(i2));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (ord.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, tzg.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new je0((krd) null);
        vg0 vg0Var2 = new vg0(context);
        this.n = vg0Var2;
        vg0Var2.setRoundRadius(an.M(20.0f));
        vg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = tzg.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(vg0Var2, d2);
        this.s = tzg.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = kl4.l(context, 2131232216);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, tzg.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, tzg.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231967);
        imageView.setPadding(0, an.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, tzg.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(an.o());
        textView4.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, tzg.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        s85Var.setImportantForAccessibility(2);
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
        this.f.setColor(ord.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = ord.I.o();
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
        this.O.setBackground(new w85(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(ord.Z(an.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.uj));
        hashSet.add(Integer.valueOf(ord.vj));
        hashSet.add(Integer.valueOf(ord.dk));
        hashSet.add(Integer.valueOf(ord.fk));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    public void b(defpackage.u66 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r85.b(u66, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.r0 == null) {
            wk2 wk2Var = new wk2(21, null, getContext());
            this.r0 = wk2Var;
            wk2Var.b(-1, ord.X5, ord.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, tzg.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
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
            scaleX.scaleY(f4).withEndAction(new p85(this, z, (byte) 1)).start();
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
        float e = this.e0.e(this.d0);
        if (e > 0.0f) {
            this.c.a(canvas, e);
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
        this.e.f(z, z2);
        float f3 = 0.0f;
        ImageView imageView = this.x;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (z) {
                f2 = an.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = an.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(d93.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = an.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = an.M(6.0f);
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
        b29 b29Var = this.K;
        if (z2) {
            b29Var.setVisibility(0);
            ViewPropertyAnimator animate = b29Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new p85(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        b29Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        b29Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        b29Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        b29Var.setScaleY(f4);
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

    public p75 getPremiumTier() {
        return this.f0;
    }

    public TL_stars.SavedStarGift getSavedGift() {
        return this.j0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r85.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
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
        ohb ohbVar = this.R;
        if (ohbVar != null) {
            ohbVar.run();
            this.R = null;
        }
        j(savedStarGift.gift.getDocument(), savedStarGift);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        o85 o85Var = this.e;
        o85Var.d(stargiftattributebackdrop);
        o85Var.e((TL_stars.starGiftAttributePattern) sgb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class));
        o85Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        vg0 vg0Var = this.H;
        vg0Var.setTranslationY(0.0f);
        b29 b29Var = this.J;
        b29Var.L = true;
        b29Var.M = false;
        b29Var.invalidate();
        if (stargiftattributebackdrop != null) {
            num = Integer.valueOf(ord.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num = null;
        }
        b29Var.setBlendWithColor(num);
        b29 b29Var2 = this.K;
        b29Var2.L = true;
        b29Var2.M = false;
        b29Var2.invalidate();
        if (stargiftattributebackdrop != null) {
            num2 = Integer.valueOf(ord.q1(0.75f, stargiftattributebackdrop.center_color | (-16777216)));
        } else {
            num2 = null;
        }
        b29Var2.setBlendWithColor(num2);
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
            frameLayout.setBackground(ord.I(an.M(20.0f), ord.a(0.1f, -0.2f, stargiftattributebackdrop.center_color | (-16777216))));
        } else {
            i2 = -16777216;
            int M = an.M(20.0f);
            int i4 = ord.xi;
            krd krdVar = this.b;
            qsd.B(frameLayout, ord.I(M, ord.u0(i4, krdVar)), qsd.M(i4), krdVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        vg0Var.setLayoutParams(layoutParams);
        float f5 = 0.4f;
        if (this.q0 == savedStarGift) {
            b29Var.setVisibility(0);
            ViewPropertyAnimator animate = b29Var.animate();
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
            scaleX.scaleY(f5).setDuration(350L).setInterpolator(d93.h).withEndAction(new en4(this, savedStarGift, (byte) 24)).start();
        } else {
            if (savedStarGift.unsaved) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            b29Var.setAlpha(f);
            if (savedStarGift.unsaved) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            b29Var.setScaleX(f2);
            if (savedStarGift.unsaved) {
                f5 = 1.0f;
            }
            b29Var.setScaleY(f5);
            if (savedStarGift.unsaved) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            b29Var.setVisibility(i3);
        }
        boolean z5 = savedStarGift.gift instanceof TL_stars.TL_starGiftUnique;
        vg0 vg0Var2 = this.n;
        vg0Var2.setColorFilter(null);
        this.u0 = false;
        vg0Var2.setLayoutParams(this.r);
        int i5 = this.a;
        if (z5 && savedStarGift.name_hidden) {
            vg0Var2.setVisibility(8);
        } else if (savedStarGift.name_hidden) {
            vg0Var2.setVisibility(0);
            kr2 a = qib.a(44, "anonymous");
            int M2 = an.M(16.0f);
            int M3 = an.M(16.0f);
            a.e = M2;
            a.f = M3;
            vg0Var2.setImageDrawable(a);
        } else {
            long n = dm3.n(savedStarGift.from_id);
            int i6 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            je0 je0Var = this.h;
            if (i6 > 0) {
                TLRPC.User b22 = kq7.w1(i5).b2(Long.valueOf(n));
                if (b22 != null) {
                    vg0Var2.setVisibility(0);
                    je0Var.q(b22);
                    vg0Var2.g(b22, je0Var);
                } else {
                    vg0Var2.setVisibility(8);
                }
            } else {
                TLRPC.Chat O0 = kq7.w1(i5).O0(Long.valueOf(-n));
                if (O0 != null) {
                    vg0Var2.setVisibility(0);
                    je0Var.p(O0);
                    vg0Var2.g(O0, je0Var);
                } else {
                    vg0Var2.setVisibility(8);
                }
            }
        }
        wb wbVar = this.O;
        me meVar = this.N;
        TextView textView = this.P;
        if (stargiftattributebackdrop != null && savedStarGift.gift.resell_amount != null) {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams2 = this.I;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            textView.setPadding(an.M(8.0f), 0, an.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            hr2[] hr2VarArr = new hr2[1];
            boolean p = u98.p(savedStarGift.gift);
            TL_stars.StarGift starGift = savedStarGift.gift;
            il ilVar = il.b;
            if (p) {
                if (starGift == null) {
                    j = 0;
                } else {
                    j = starGift.getResellAmount(ilVar).b;
                }
                textView.setText(wib.B1(wib.f1(true, "XTR " + ((Object) wib.P0(hl.j(j, ilVar).q(), 1.0f, ',')), 1.2f, hr2VarArr), true));
            } else if (starGift.resale_ton_only && dm3.n(starGift.owner_id) == mfe.h(i5).e()) {
                textView.setText(wib.B1(wib.f1(true, "XTR " + ((Object) wib.P0(savedStarGift.gift.getResellAmount(ilVar).q(), 1.0f, ',')), 1.2f, hr2VarArr), true));
            } else {
                textView.setText(wib.c1("XTR ".concat(qo6.E(savedStarGift.gift.getResellStars(), ',')), 0.95f, hr2VarArr));
            }
            hr2 hr2Var = hr2VarArr[0];
            if (hr2Var != null) {
                hr2Var.r = 0.0f;
                hr2Var.s = an.M(0.5f);
            }
            int s = ord.s(stargiftattributebackdrop.center_color | i2, ord.q1(0.55f, stargiftattributebackdrop.pattern_color | i2));
            this.x0 = (byte) 0;
            wbVar.setBackground(new w85(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(ord.Z(an.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = an.M(79.0f);
        } else {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = an.M(12.0f);
                this.I.bottomMargin = an.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams3 = this.I;
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            }
            if (z5) {
                textView.setPadding(an.M(8.0f), b, an.M(8.0f), b);
                sw2.q(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(an.M(8.0f), b, an.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift2 = savedStarGift.gift;
                long j2 = starGift2.stars;
                long j3 = savedStarGift.convert_stars;
                if (j3 <= 0) {
                    j3 = starGift2.convert_stars;
                }
                b2 = 0;
                textView.setText(wib.j1(false, "XTR ".concat(qo6.E(Math.max(j2, j3), ',')), 0.66f, null));
            }
            if (z5) {
                this.x0 = b2;
                textView.setTextColor(-1);
                wbVar.setBackground(new w85(1090519039));
                imageView.setBackground(ord.Z(an.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = an.M(103.0f);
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
        vg0 vg0Var = this.H;
        if (document == null) {
            vg0Var.c();
            this.p0 = null;
        } else if (this.p0 == document) {
        } else {
            this.p0 = document;
            TLRPC.PhotoSize y = hk4.y(document.thumbs, an.M(100.0f), false, null, false);
            vg0Var.k(oz5.b(document), "80_80_nolimit_pcache", oz5.c(y, document), "80_80_nolimit_pcache", bw3.f(document, ord.U6, 0.3f, null), tLObject);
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
                stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(uniqueStarGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
            vg0 vg0Var = this.H;
            vg0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = vg0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.y0 = z3;
            if (i2 > 0) {
                vg0Var.getImageReceiver().w0();
                qj9 x = vg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            vg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = qo6.M0(2131742546, null);
                } else {
                    concat = "#".concat(qo6.E(uniqueStarGift.num, ','));
                }
                s85 s85Var = this.f;
                if (z2) {
                    s85Var.getClass();
                    s85Var.b = concat;
                    s85Var.a.i(10, concat);
                    return;
                }
                s85Var.b(concat, true);
            }
        }
    }

    public final void l() {
        TL_stars.SavedStarGift savedStarGift = this.j0;
        s85 s85Var = this.f;
        if (savedStarGift != null) {
            TL_stars.StarGift starGift = savedStarGift.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                s85Var.setVisibility(0);
                if (this.j0.gift.resell_amount != null) {
                    int i = ord.X5;
                    krd krdVar = this.b;
                    int s = ord.s(ord.u0(i, krdVar), ord.q1(0.04f, ord.u0(ord.A6, krdVar)));
                    setRibbonColorKey(ord.dk);
                    s85Var.setStrokeColor(s);
                    this.t0 = true;
                    s85Var.setBackdrop(null);
                    s85Var.b(qo6.M0(2131749966, null), false);
                    return;
                }
                setRibbonColorKey(ord.uj);
                s85Var.setStrokeColor(0);
                this.t0 = false;
                s85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) sgb.i(this.j0.gift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                s85Var.b("#".concat(qo6.E(this.j0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                s85Var.setVisibility(0);
                setRibbonColorKey(ord.uj);
                s85Var.setStrokeColor(0);
                this.t0 = false;
                s85Var.setBackdrop(null);
                s85Var.b(qo6.a0(null, null, 2131750013, an.p0(this.j0.gift.availability_total, 0)), true);
                return;
            } else {
                s85Var.setBackdrop(null);
                s85Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 != null) {
            if (!this.l0 && !this.n0) {
                if (this.k0 && starGift2.availability_resale > 0) {
                    s85Var.setVisibility(0);
                    setRibbonColorKey(ord.dk);
                    s85Var.setStrokeColor(0);
                    this.t0 = false;
                    s85Var.setBackdrop(null);
                    s85Var.b(qo6.M0(2131749907, null), false);
                    return;
                } else if (this.i0) {
                    s85Var.setVisibility(0);
                    setRibbonColorKey(ord.uj);
                    s85Var.setStrokeColor(0);
                    this.t0 = false;
                    s85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) sgb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
                    s85Var.b(qo6.a0(null, null, 2131750013, an.p0(this.g0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift2.limited;
                    if (z && starGift2.availability_remains <= 0) {
                        s85Var.setVisibility(0);
                        setRibbonColorKey(ord.vj);
                        s85Var.setStrokeColor(0);
                        this.t0 = false;
                        s85Var.setBackdrop(null);
                        s85Var.b(qo6.M0(2131749842, null), true);
                        return;
                    } else if (starGift2.auction) {
                        s85Var.setVisibility(0);
                        s85Var.setBackdrop(null);
                        this.s0 = -1;
                        s85Var.a(-2650077, -4227818);
                        s85Var.setStrokeColor(0);
                        this.t0 = false;
                        if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            s85Var.b(qo6.M0(2131750011, null), true);
                            return;
                        } else {
                            s85Var.b(qo6.M0(2131750012, null), true);
                            return;
                        }
                    } else if (starGift2.is_new) {
                        s85Var.setVisibility(0);
                        setRibbonColorKey(ord.uj);
                        s85Var.setStrokeColor(0);
                        this.t0 = false;
                        s85Var.setBackdrop(null);
                        s85Var.b(qo6.M0(2131749972, null), true);
                        return;
                    } else if (starGift2.require_premium) {
                        s85Var.setVisibility(0);
                        s85Var.setBackdrop(null);
                        this.s0 = -1;
                        s85Var.a(-2650077, -4227818);
                        s85Var.setStrokeColor(0);
                        this.t0 = false;
                        s85Var.b(qo6.M0(2131750010, null), true);
                        return;
                    } else if (z) {
                        s85Var.setVisibility(0);
                        setRibbonColorKey(ord.uj);
                        s85Var.setStrokeColor(0);
                        this.t0 = false;
                        s85Var.setBackdrop(null);
                        s85Var.b(qo6.M0(2131750009, null), true);
                        return;
                    } else {
                        s85Var.setBackdrop(null);
                        s85Var.setStrokeColor(0);
                        this.t0 = false;
                        s85Var.setVisibility(8);
                        return;
                    }
                }
            }
            s85Var.setVisibility(0);
            setRibbonColorKey(ord.uj);
            s85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) sgb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
            s85Var.setStrokeColor(0);
            this.t0 = false;
            s85Var.b("#".concat(qo6.E(this.g0.num, ',')), true);
            return;
        }
        p75 p75Var = this.f0;
        if (p75Var != null) {
            if (p75Var.b() > 0) {
                s85Var.setVisibility(0);
                s85Var.setBackdrop(null);
                this.s0 = -1;
                s85Var.a(-2535425, -8229377);
                s85Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = qo6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                s85Var.b = a0;
                s85Var.a.h(12, a0, true);
                return;
            }
            s85Var.setVisibility(8);
            s85Var.setBackdrop(null);
            s85Var.setStrokeColor(0);
            this.t0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r85.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        s85 s85Var = this.f;
        s85Var.setColor(i);
        s85Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        s85 s85Var = this.f;
        s85Var.setVisibility(0);
        setRibbonColorKey(ord.uj);
        s85Var.setStrokeColor(0);
        this.t0 = false;
        s85Var.setBackdrop((TL_stars.starGiftAttributeBackdrop) sgb.i(this.g0.attributes, TL_stars.starGiftAttributeBackdrop.class));
        s85Var.b(qo6.a0(null, null, 2131750013, an.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int u0;
        vg0 vg0Var;
        int u02;
        int i;
        try {
            boolean o = ord.I.o();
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
            s85 s85Var = this.f;
            krd krdVar = this.b;
            if (s85Var != null) {
                int i2 = this.s0;
                if (i2 >= 0) {
                    u85 u85Var = s85Var.a;
                    ((Paint) u85Var.b).setColor(ord.u0(i2, krdVar));
                    u85Var.invalidateSelf();
                }
                if (this.t0) {
                    s85Var.setStrokeColor(ord.s(ord.u0(ord.X5, krdVar), ord.q1(0.04f, ord.u0(ord.A6, krdVar))));
                }
                s85Var.invalidate();
            }
            if (this.u0 && (vg0Var = this.n) != null && (u02 = ord.u0(ord.fk, krdVar)) != this.v0) {
                this.v0 = u02;
                vg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            o85 o85Var = this.e;
            if (o85Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && o85Var.m == iArr && (iArr[0] != (u0 = ord.u0(ord.vj, krdVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    o85Var.n = null;
                }
                o85Var.invalidateSelf();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
