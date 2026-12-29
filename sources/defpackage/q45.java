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
public class q45 extends FrameLayout implements rle {
    public static final int[] A0 = {-2781403, -3635939};
    public final cg0 H;
    public FrameLayout.LayoutParams I;
    public final iv8 J;
    public final iv8 K;
    public final TextView L;
    public final TextView M;
    public final ie N;
    public final ub O;
    public final TextView P;
    public final TextView Q;
    public d8b R;
    public boolean S;
    public float T;
    public mie U;
    public mie V;
    public final Rect W;
    public final int a;
    public boolean a0;
    public final ule b;
    public boolean b0;
    public final uma c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final n45 e;
    public final sn e0;
    public final r45 f;
    public p35 f0;
    public TL_stars.StarGift g0;
    public final sd0 h;
    public boolean h0;
    public boolean i0;
    public voc j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final cg0 n;
    public boolean n0;
    public p35 o0;
    public TLRPC.Document p0;
    public voc q0;
    public final FrameLayout.LayoutParams r;
    public ki2 r0;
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

    public q45(int i, ule uleVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.T = -1.0f;
        this.W = new Rect();
        this.e0 = new sn(this, 0L, 320L, i63.h);
        this.s0 = -1;
        this.z0 = yle.I.o();
        this.a = i;
        this.b = uleVar;
        u0i.b(this, 0.04f, 1.5f);
        this.c = new uma(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        n45 n45Var = new n45(uleVar, frameLayout, true);
        this.e = n45Var;
        frameLayout.setBackground(n45Var);
        addView(frameLayout, euh.e(-1, -1, 119));
        r45 r45Var = new r45(context);
        this.f = r45Var;
        addView(r45Var, euh.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.H = cg0Var;
        cg0Var.getImageReceiver().L(0);
        FrameLayout.LayoutParams d = euh.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f);
        this.I = d;
        frameLayout.addView(cg0Var, d);
        iv8 iv8Var = new iv8(3, uleVar, context);
        this.J = iv8Var;
        iv8Var.setImageReceiver(cg0Var.getImageReceiver());
        frameLayout.addView(iv8Var, euh.d(30, 30.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        iv8 iv8Var2 = new iv8(4, uleVar, context);
        this.K = iv8Var2;
        iv8Var2.setImageReceiver(cg0Var.getImageReceiver());
        frameLayout.addView(iv8Var2, euh.e(44, 44, 17));
        iv8Var2.setAlpha(0.0f);
        iv8Var2.setScaleX(0.3f);
        iv8Var2.setScaleY(0.3f);
        iv8Var2.setVisibility(8);
        TextView textView = new TextView(context);
        this.L = textView;
        int i4 = yle.A6;
        ane.X(textView, i4, uleVar);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        TextView m = nu8.m(frameLayout, textView, euh.d(-1, -2.0f, 48, 0.0f, 89.0f, 0.0f, 0.0f), context);
        this.M = m;
        ane.X(m, i4, uleVar);
        m.setGravity(17);
        m.setTextSize(1, 12.0f);
        frameLayout.addView(m, euh.d(-1, -2.0f, 48, 0.0f, 107.0f, 0.0f, 0.0f));
        ie ieVar = new ie((byte) 25, context, this);
        this.N = ieVar;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTypeface(nm.o());
        textView2.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(-13397548);
        frameLayout.addView(ieVar, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 11.0f));
        ub ubVar = new ub(context, (byte) 13);
        this.O = ubVar;
        ubVar.setBackgroundColor(-16776961);
        ieVar.addView(ubVar, euh.c(0.0f, 0));
        ieVar.addView(textView2, euh.e(-2, 26, 17));
        if (yle.I.o()) {
            i2 = 518759725;
        } else {
            i2 = 1088989954;
        }
        ubVar.setBackground(new w45(i2));
        TextView textView3 = new TextView(context);
        this.Q = textView3;
        textView3.setTextSize(1, 10.66f);
        textView3.setGravity(17);
        if (yle.I.o()) {
            i3 = -1333971;
        } else {
            i3 = -2722014;
        }
        textView3.setTextColor(i3);
        textView3.setVisibility(8);
        frameLayout.addView(textView3, euh.d(-2, -2.0f, 49, 0.0f, 161.0f, 0.0f, 8.0f));
        this.h = new sd0((ule) null);
        cg0 cg0Var2 = new cg0(context);
        this.n = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(20.0f));
        cg0Var2.setVisibility(8);
        FrameLayout.LayoutParams d2 = euh.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f);
        this.r = d2;
        frameLayout.addView(cg0Var2, d2);
        this.s = euh.d(20, 20.0f, 51, 5.0f, 5.0f, 2.0f, 2.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w = frameLayout2;
        frameLayout2.setAlpha(0.0f);
        frameLayout2.setScaleX(0.3f);
        frameLayout2.setScaleY(0.3f);
        frameLayout2.setVisibility(8);
        ImageView l = sh4.l(context, 2131232216);
        l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(l, euh.a(12.66f, 12.66f, 17));
        frameLayout.addView(frameLayout2, euh.d(20, 20.0f, 51, 2.0f, 2.0f, 2.0f, 2.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(2131231967);
        imageView.setPadding(0, nm.M(2.0f), 0, 0);
        imageView.setVisibility(8);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, euh.d(20, 20.0f, 51, 3.0f, 3.0f, 3.0f, 3.0f));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 10.0f);
        textView4.setTypeface(nm.o());
        textView4.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        frameLayout.addView(textView4, euh.d(-2, 17.0f, 51, 4.0f, 4.0f, 0.0f, 0.0f));
        textView4.setVisibility(8);
        setImportantForAccessibility(1);
        frameLayout.setImportantForAccessibility(4);
        r45Var.setImportantForAccessibility(2);
    }

    private TL_stars.TL_starGiftUnique getUniqueStarGift() {
        voc vocVar = this.j0;
        if (vocVar != null) {
            TL_stars.StarGift starGift = vocVar.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) starGift;
            }
            return null;
        }
        return null;
    }

    private void setRibbonColorKey(int i) {
        this.f.setColor(yle.u0(i, this.b));
        this.s0 = i;
    }

    public final void a() {
        int i;
        int i2;
        boolean o = yle.I.o();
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
        this.O.setBackground(new w45(i));
        this.P.setTextColor(i2);
        ImageView imageView = this.x;
        imageView.setColorFilter(i2);
        imageView.setBackground(yle.Z(nm.M(10.0f), i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.uj));
        hashSet.add(Integer.valueOf(yle.vj));
        hashSet.add(Integer.valueOf(yle.dk));
        hashSet.add(Integer.valueOf(yle.fk));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    public void b(defpackage.d16 r24, android.graphics.Canvas r25, float r26, float r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q45.b(d16, android.graphics.Canvas, float, float, float):void");
    }

    public final void c(boolean z, boolean z2) {
        if (this.r0 == null) {
            ki2 ki2Var = new ki2(21, null, getContext());
            this.r0 = ki2Var;
            ki2Var.b(-1, yle.X5, yle.e7);
            this.r0.setDrawUnchecked(false);
            this.d.addView(this.r0, euh.d(24, 24.0f, 51, 4.0f, 4.0f, 4.0f, 4.0f));
        }
        this.n.setVisibility(8);
        this.r0.a(z, z2);
    }

    public final void d(boolean z, boolean z2) {
        int i;
        float f;
        voc vocVar;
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
            scaleX.scaleY(f4).withEndAction(new o45(this, z, (byte) 1)).start();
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
        if (this.b0 || !this.d0 || this.m0 || (vocVar = this.j0) == null || !(vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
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
        voc vocVar;
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (!z2) {
            this.e0.a(z);
        }
        invalidate();
        if (!this.b0 && z && !this.m0 && (vocVar = this.j0) != null && (vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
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
                f2 = nm.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator translationX = animate.translationX(f2);
            if (z) {
                f3 = nm.M(6.0f);
            }
            translationX.translationY(f3).setDuration(320L).setInterpolator(i63.h).start();
            return;
        }
        imageView.animate().cancel();
        if (z) {
            f = nm.M(6.0f);
        } else {
            f = 0.0f;
        }
        imageView.setTranslationX(f);
        if (z) {
            f3 = nm.M(6.0f);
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
        iv8 iv8Var = this.K;
        if (z2) {
            iv8Var.setVisibility(0);
            ViewPropertyAnimator animate = iv8Var.animate();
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
            scaleX.scaleY(f4).withEndAction(new o45(this, z, (byte) 0)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        iv8Var.setVisibility(i);
        if (z) {
            f3 = 1.0f;
        }
        iv8Var.setAlpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        iv8Var.setScaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        iv8Var.setScaleY(f4);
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

    public p35 getPremiumTier() {
        return this.f0;
    }

    public voc getSavedGift() {
        return this.j0;
    }

    public final void h(org.telegram.tgnet.tl.TL_stars.StarGift r31, boolean r32, boolean r33, boolean r34, boolean r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q45.h(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean, boolean, boolean):void");
    }

    public final boolean i(voc vocVar, boolean z, boolean z2) {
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
        d8b d8bVar = this.R;
        if (d8bVar != null) {
            d8bVar.run();
            this.R = null;
        }
        j(vocVar.gift.getDocument(), vocVar);
        jsc jscVar = (jsc) h7b.i(vocVar.gift.attributes, jsc.class);
        n45 n45Var = this.e;
        n45Var.d(jscVar);
        n45Var.e((psc) h7b.i(vocVar.gift.attributes, psc.class));
        n45Var.g(null);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        cg0 cg0Var = this.H;
        cg0Var.setTranslationY(0.0f);
        iv8 iv8Var = this.J;
        iv8Var.L = true;
        iv8Var.M = false;
        iv8Var.invalidate();
        if (jscVar != null) {
            num = Integer.valueOf(yle.q1(0.75f, jscVar.center_color | (-16777216)));
        } else {
            num = null;
        }
        iv8Var.setBlendWithColor(num);
        iv8 iv8Var2 = this.K;
        iv8Var2.L = true;
        iv8Var2.M = false;
        iv8Var2.invalidate();
        if (jscVar != null) {
            num2 = Integer.valueOf(yle.q1(0.75f, jscVar.center_color | (-16777216)));
        } else {
            num2 = null;
        }
        iv8Var2.setBlendWithColor(num2);
        if (vocVar.gift.resale_ton_only) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.x;
        imageView.setVisibility(i);
        FrameLayout frameLayout = this.w;
        if (jscVar != null) {
            i2 = -16777216;
            frameLayout.setBackground(yle.I(nm.M(20.0f), yle.a(0.1f, -0.2f, jscVar.center_color | (-16777216))));
        } else {
            i2 = -16777216;
            int M = nm.M(20.0f);
            int i4 = yle.xi;
            ule uleVar = this.b;
            ane.B(frameLayout, yle.I(M, yle.u0(i4, uleVar)), ane.M(i4), uleVar);
        }
        FrameLayout.LayoutParams layoutParams = this.I;
        layoutParams.gravity = 17;
        cg0Var.setLayoutParams(layoutParams);
        float f5 = 0.4f;
        if (this.q0 == vocVar) {
            iv8Var.setVisibility(0);
            ViewPropertyAnimator animate = iv8Var.animate();
            if (vocVar.unsaved) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (vocVar.unsaved) {
                f4 = 1.0f;
            } else {
                f4 = 0.4f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f4);
            if (vocVar.unsaved) {
                f5 = 1.0f;
            }
            scaleX.scaleY(f5).setDuration(350L).setInterpolator(i63.h).withEndAction(new nj4(this, vocVar, (byte) 24)).start();
        } else {
            if (vocVar.unsaved) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            iv8Var.setAlpha(f);
            if (vocVar.unsaved) {
                f2 = 1.0f;
            } else {
                f2 = 0.4f;
            }
            iv8Var.setScaleX(f2);
            if (vocVar.unsaved) {
                f5 = 1.0f;
            }
            iv8Var.setScaleY(f5);
            if (vocVar.unsaved) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            iv8Var.setVisibility(i3);
        }
        boolean z5 = vocVar.gift instanceof TL_stars.TL_starGiftUnique;
        cg0 cg0Var2 = this.n;
        cg0Var2.setColorFilter(null);
        this.u0 = false;
        cg0Var2.setLayoutParams(this.r);
        int i5 = this.a;
        if (z5 && vocVar.name_hidden) {
            cg0Var2.setVisibility(8);
        } else if (vocVar.name_hidden) {
            cg0Var2.setVisibility(0);
            wo2 a = f9b.a(44, "anonymous");
            int M2 = nm.M(16.0f);
            int M3 = nm.M(16.0f);
            a.e = M2;
            a.f = M3;
            cg0Var2.setImageDrawable(a);
        } else {
            long n = gj3.n(vocVar.from_id);
            int i6 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            sd0 sd0Var = this.h;
            if (i6 > 0) {
                k2d b22 = mk7.w1(i5).b2(Long.valueOf(n));
                if (b22 != null) {
                    cg0Var2.setVisibility(0);
                    sd0Var.p(b22);
                    cg0Var2.g(b22, sd0Var);
                } else {
                    cg0Var2.setVisibility(8);
                }
            } else {
                bxb O0 = mk7.w1(i5).O0(Long.valueOf(-n));
                if (O0 != null) {
                    cg0Var2.setVisibility(0);
                    sd0Var.o(O0);
                    cg0Var2.g(O0, sd0Var);
                } else {
                    cg0Var2.setVisibility(8);
                }
            }
        }
        ub ubVar = this.O;
        ie ieVar = this.N;
        TextView textView = this.P;
        if (jscVar != null && vocVar.gift.resell_amount != null) {
            textView.setVisibility(0);
            FrameLayout.LayoutParams layoutParams2 = this.I;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            textView.setPadding(nm.M(8.0f), 0, nm.M(10.0f), 0);
            textView.setTextSize(1, 12.0f);
            to2[] to2VarArr = new to2[1];
            boolean p = v38.p(vocVar.gift);
            TL_stars.StarGift starGift = vocVar.gift;
            vk vkVar = vk.b;
            if (p) {
                if (starGift == null) {
                    j = 0;
                } else {
                    j = starGift.getResellAmount(vkVar).b;
                }
                textView.setText(l9b.B1(l9b.f1(true, "XTR " + ((Object) l9b.P0(uk.j(j, vkVar).q(), 1.0f, ',')), 1.2f, to2VarArr), true));
            } else if (starGift.resale_ton_only && gj3.n(starGift.owner_id) == t9f.h(i5).e()) {
                textView.setText(l9b.B1(l9b.f1(true, "XTR " + ((Object) l9b.P0(vocVar.gift.getResellAmount(vkVar).q(), 1.0f, ',')), 1.2f, to2VarArr), true));
            } else {
                textView.setText(l9b.c1("XTR ".concat(fj6.E(vocVar.gift.getResellStars(), ',')), 0.95f, to2VarArr));
            }
            to2 to2Var = to2VarArr[0];
            if (to2Var != null) {
                to2Var.r = 0.0f;
                to2Var.s = nm.M(0.5f);
            }
            int s = yle.s(jscVar.center_color | i2, yle.q1(0.55f, jscVar.pattern_color | i2));
            this.x0 = (byte) 0;
            ubVar.setBackground(new w45(1895825407, s, true));
            textView.setTextColor(-1);
            imageView.setBackground(yle.Z(nm.M(10.0f), s));
            imageView.setColorFilter(-1);
            ((FrameLayout.LayoutParams) ieVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ieVar.getLayoutParams()).topMargin = nm.M(79.0f);
        } else {
            if (z) {
                textView.setVisibility(8);
                this.I.topMargin = nm.M(12.0f);
                this.I.bottomMargin = nm.M(12.0f);
                b = 0;
            } else {
                b = 0;
                textView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams3 = this.I;
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            }
            if (z5) {
                textView.setPadding(nm.M(8.0f), b, nm.M(8.0f), b);
                eu2.q(12.0f, 1, 2131749936, textView, null);
                b2 = b;
            } else {
                textView.setPadding(nm.M(8.0f), b, nm.M(10.0f), b);
                textView.setTextSize(1, 12.0f);
                TL_stars.StarGift starGift2 = vocVar.gift;
                long j2 = starGift2.stars;
                long j3 = vocVar.convert_stars;
                if (j3 <= 0) {
                    j3 = starGift2.convert_stars;
                }
                b2 = 0;
                textView.setText(l9b.j1(false, "XTR ".concat(fj6.E(Math.max(j2, j3), ',')), 0.66f, null));
            }
            if (z5) {
                this.x0 = b2;
                textView.setTextColor(-1);
                ubVar.setBackground(new w45(1090519039));
                imageView.setBackground(yle.Z(nm.M(10.0f), 1090519039));
                imageView.setColorFilter(-1);
            } else {
                this.x0 = (byte) 2;
                this.y0 = false;
                a();
            }
            ((FrameLayout.LayoutParams) ieVar.getLayoutParams()).gravity = 49;
            ((ViewGroup.MarginLayoutParams) ieVar.getLayoutParams()).topMargin = nm.M(103.0f);
        }
        this.Q.setVisibility(8);
        this.q0 = vocVar;
        this.o0 = null;
        voc vocVar2 = this.j0;
        this.f0 = null;
        this.g0 = null;
        this.i0 = false;
        this.j0 = vocVar;
        this.k0 = false;
        this.l0 = false;
        this.m0 = z2;
        this.U = null;
        this.V = null;
        if (vocVar.pinned_to_top && (!z5 || vocVar.name_hidden)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (vocVar2 == vocVar) {
            z4 = true;
        } else {
            z4 = false;
        }
        d(z3, z4);
        l();
        if (vocVar2 == vocVar) {
            return true;
        }
        return false;
    }

    public final void j(TLRPC.Document document, TLObject tLObject) {
        cg0 cg0Var = this.H;
        if (document == null) {
            cg0Var.c();
            this.p0 = null;
        } else if (this.p0 == document) {
        } else {
            this.p0 = document;
            TLRPC.PhotoSize y = pg4.y(document.thumbs, nm.M(100.0f), false, null, false);
            cg0Var.k(au5.b(document), "80_80_nolimit_pcache", au5.c(y, document), "80_80_nolimit_pcache", bt3.f(document, yle.U6, 0.3f, null), tLObject);
        }
    }

    public final void k(boolean z, boolean z2, float f) {
        TL_stars.TL_starGiftUnique uniqueStarGift;
        String concat;
        jsc jscVar;
        int i;
        ColorMatrixColorFilter colorMatrixColorFilter;
        boolean z3;
        if (this.T != f) {
            this.T = f;
            TL_stars.TL_starGiftUnique uniqueStarGift2 = getUniqueStarGift();
            if (uniqueStarGift2 == null) {
                jscVar = null;
            } else {
                jscVar = (jsc) h7b.i(uniqueStarGift2.attributes, jsc.class);
            }
            if (jscVar == null) {
                i = -11184811;
            } else {
                i = jscVar.pattern_color | (-16777216);
            }
            float f2 = 1.0f - f;
            if (f <= 0.0f) {
                colorMatrixColorFilter = null;
            } else {
                colorMatrixColorFilter = new ColorMatrixColorFilter(new float[]{f2, 0.0f, 0.0f, 0.0f, Color.red(i) * f, 0.0f, f2, 0.0f, 0.0f, Color.green(i) * f, 0.0f, 0.0f, f2, 0.0f, Color.blue(i) * f, 0.0f, 0.0f, 0.0f, 1.0f - (0.5686275f * f), 0.0f});
            }
            cg0 cg0Var = this.H;
            cg0Var.setColorFilter(colorMatrixColorFilter);
            ImageReceiver imageReceiver = cg0Var.getImageReceiver();
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            imageReceiver.y0 = z3;
            if (i2 > 0) {
                cg0Var.getImageReceiver().v0();
                ic9 x = cg0Var.getImageReceiver().x();
                if (x != null) {
                    x.J(0, false, false);
                }
            }
            cg0Var.invalidate();
        }
        if (this.S != z) {
            this.S = z;
            if (getUniqueStarGift() != null) {
                if (z) {
                    concat = fj6.M0(2131742511, null);
                } else {
                    concat = "#".concat(fj6.E(uniqueStarGift.num, ','));
                }
                r45 r45Var = this.f;
                if (z2) {
                    r45Var.getClass();
                    r45Var.b = concat;
                    r45Var.a.i(10, concat);
                    return;
                }
                r45Var.b(concat, true);
            }
        }
    }

    public final void l() {
        voc vocVar = this.j0;
        r45 r45Var = this.f;
        if (vocVar != null) {
            TL_stars.StarGift starGift = vocVar.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                r45Var.setVisibility(0);
                if (this.j0.gift.resell_amount != null) {
                    int i = yle.X5;
                    ule uleVar = this.b;
                    int s = yle.s(yle.u0(i, uleVar), yle.q1(0.04f, yle.u0(yle.A6, uleVar)));
                    setRibbonColorKey(yle.dk);
                    r45Var.setStrokeColor(s);
                    this.t0 = true;
                    r45Var.setBackdrop(null);
                    r45Var.b(fj6.M0(2131749966, null), false);
                    return;
                }
                setRibbonColorKey(yle.uj);
                r45Var.setStrokeColor(0);
                this.t0 = false;
                r45Var.setBackdrop((jsc) h7b.i(this.j0.gift.attributes, jsc.class));
                r45Var.b("#".concat(fj6.E(this.j0.gift.num, ',')), true);
                return;
            } else if (starGift.limited) {
                r45Var.setVisibility(0);
                setRibbonColorKey(yle.uj);
                r45Var.setStrokeColor(0);
                this.t0 = false;
                r45Var.setBackdrop(null);
                r45Var.b(fj6.a0(null, null, 2131750013, nm.p0(this.j0.gift.availability_total, 0)), true);
                return;
            } else {
                r45Var.setBackdrop(null);
                r45Var.setVisibility(8);
                return;
            }
        }
        TL_stars.StarGift starGift2 = this.g0;
        if (starGift2 != null) {
            if (!this.l0 && !this.n0) {
                if (this.k0 && starGift2.availability_resale > 0) {
                    r45Var.setVisibility(0);
                    setRibbonColorKey(yle.dk);
                    r45Var.setStrokeColor(0);
                    this.t0 = false;
                    r45Var.setBackdrop(null);
                    r45Var.b(fj6.M0(2131749907, null), false);
                    return;
                } else if (this.i0) {
                    r45Var.setVisibility(0);
                    setRibbonColorKey(yle.uj);
                    r45Var.setStrokeColor(0);
                    this.t0 = false;
                    r45Var.setBackdrop((jsc) h7b.i(this.g0.attributes, jsc.class));
                    r45Var.b(fj6.a0(null, null, 2131750013, nm.p0(this.g0.availability_issued, 0)), true);
                    return;
                } else {
                    boolean z = starGift2.limited;
                    if (z && starGift2.availability_remains <= 0) {
                        r45Var.setVisibility(0);
                        setRibbonColorKey(yle.vj);
                        r45Var.setStrokeColor(0);
                        this.t0 = false;
                        r45Var.setBackdrop(null);
                        r45Var.b(fj6.M0(2131749842, null), true);
                        return;
                    } else if (starGift2.auction) {
                        r45Var.setVisibility(0);
                        r45Var.setBackdrop(null);
                        this.s0 = -1;
                        r45Var.a(-2650077, -4227818);
                        r45Var.setStrokeColor(0);
                        this.t0 = false;
                        if (this.g0.auction_start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                            r45Var.b(fj6.M0(2131750011, null), true);
                            return;
                        } else {
                            r45Var.b(fj6.M0(2131750012, null), true);
                            return;
                        }
                    } else if (starGift2.is_new) {
                        r45Var.setVisibility(0);
                        setRibbonColorKey(yle.uj);
                        r45Var.setStrokeColor(0);
                        this.t0 = false;
                        r45Var.setBackdrop(null);
                        r45Var.b(fj6.M0(2131749972, null), true);
                        return;
                    } else if (starGift2.require_premium) {
                        r45Var.setVisibility(0);
                        r45Var.setBackdrop(null);
                        this.s0 = -1;
                        r45Var.a(-2650077, -4227818);
                        r45Var.setStrokeColor(0);
                        this.t0 = false;
                        r45Var.b(fj6.M0(2131750010, null), true);
                        return;
                    } else if (z) {
                        r45Var.setVisibility(0);
                        setRibbonColorKey(yle.uj);
                        r45Var.setStrokeColor(0);
                        this.t0 = false;
                        r45Var.setBackdrop(null);
                        r45Var.b(fj6.M0(2131750009, null), true);
                        return;
                    } else {
                        r45Var.setBackdrop(null);
                        r45Var.setStrokeColor(0);
                        this.t0 = false;
                        r45Var.setVisibility(8);
                        return;
                    }
                }
            }
            r45Var.setVisibility(0);
            setRibbonColorKey(yle.uj);
            r45Var.setBackdrop((jsc) h7b.i(this.g0.attributes, jsc.class));
            r45Var.setStrokeColor(0);
            this.t0 = false;
            r45Var.b("#".concat(fj6.E(this.g0.num, ',')), true);
            return;
        }
        p35 p35Var = this.f0;
        if (p35Var != null) {
            if (p35Var.b() > 0) {
                r45Var.setVisibility(0);
                r45Var.setBackdrop(null);
                this.s0 = -1;
                r45Var.a(-2535425, -8229377);
                r45Var.setStrokeColor(0);
                this.t0 = false;
                String a0 = fj6.a0(null, null, 2131749353, Integer.valueOf(this.f0.b()));
                r45Var.b = a0;
                r45Var.a.h(12, a0, true);
                return;
            }
            r45Var.setVisibility(8);
            r45Var.setBackdrop(null);
            r45Var.setStrokeColor(0);
            this.t0 = false;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q45.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        r45 r45Var = this.f;
        r45Var.setColor(i);
        r45Var.invalidate();
    }

    public void setRibbonText(String str) {
        this.f.b(str, true);
    }

    public void setRibbonTextOneOf(int i) {
        r45 r45Var = this.f;
        r45Var.setVisibility(0);
        setRibbonColorKey(yle.uj);
        r45Var.setStrokeColor(0);
        this.t0 = false;
        r45Var.setBackdrop((jsc) h7b.i(this.g0.attributes, jsc.class));
        r45Var.b(fj6.a0(null, null, 2131750013, nm.p0(i, 0)), true);
    }

    @Override
    public final void updateColors() {
        int u0;
        cg0 cg0Var;
        int u02;
        int i;
        try {
            boolean o = yle.I.o();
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
            r45 r45Var = this.f;
            ule uleVar = this.b;
            if (r45Var != null) {
                int i2 = this.s0;
                if (i2 >= 0) {
                    u45 u45Var = r45Var.a;
                    ((Paint) u45Var.b).setColor(yle.u0(i2, uleVar));
                    u45Var.invalidateSelf();
                }
                if (this.t0) {
                    r45Var.setStrokeColor(yle.s(yle.u0(yle.X5, uleVar), yle.q1(0.04f, yle.u0(yle.A6, uleVar))));
                }
                r45Var.invalidate();
            }
            if (this.u0 && (cg0Var = this.n) != null && (u02 = yle.u0(yle.fk, uleVar)) != this.v0) {
                this.v0 = u02;
                cg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            n45 n45Var = this.e;
            if (n45Var != null) {
                int[] iArr = this.w0;
                if (iArr != null && n45Var.m == iArr && (iArr[0] != (u0 = yle.u0(yle.vj, uleVar)) || iArr[1] != u0)) {
                    iArr[1] = u0;
                    iArr[0] = u0;
                    n45Var.n = null;
                }
                n45Var.invalidateSelf();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
