package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class n78 extends e implements hq7 {
    public final g15 E;
    public final ll0 F;
    public final g15 G;
    public final ll0 H;
    public e I;
    public kr1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public we4 N;
    public xpa O;
    public FrameLayout P;
    public FrameLayout Q;
    public d51 R;
    public g78 S;
    public boolean T;
    public p59 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ih1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final v0b b;
    public boolean b0;
    public final v0b c;
    public os5 c0;
    public i46 d;
    public final gc9 d0;
    public p68 e;
    public final gc9 e0;
    public final int f;
    public g78 h;
    public g78 n;
    public boolean r;
    public trb s;
    public final SparseIntArray w;
    public final a67 x;
    public final a67 y;

    public n78() {
        super(null);
        this.f = hl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = xrb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = os5.e;
        gc9 gc9Var = new gc9(0, false);
        this.d0 = gc9Var;
        gc9 gc9Var2 = new gc9(0, false);
        this.e0 = gc9Var2;
        g15 g15Var = new g15();
        this.E = g15Var;
        ll0 ll0Var = new ll0(g15Var, g15Var, g15Var);
        this.F = ll0Var;
        g15 g15Var2 = new g15();
        this.G = g15Var2;
        ll0 ll0Var2 = new ll0(g15Var2, g15Var2, g15Var2);
        this.H = ll0Var2;
        ll0Var.g = gc9Var;
        ll0Var.f = gc9Var2;
        ll0Var2.g = gc9Var;
        ll0Var2.f = gc9Var2;
        this.a = false;
        e1b.v(this.currentAccount, false).U();
        v0b v0bVar = new v0b(this.currentAccount, 0L, false);
        this.b = v0bVar;
        v0bVar.g(8, false);
        v0bVar.a();
        v0b v0bVar2 = new v0b(this.currentAccount, 0L, false);
        this.c = v0bVar2;
        v0bVar2.g(8, false);
        v0bVar2.f = true;
        v0bVar2.a();
        this.resourceProvider = new gd(this, (byte) 3);
        this.x = new a67(0, false, false, this.resourceProvider);
        this.y = new a67(0, false, true, this.resourceProvider);
    }

    public static boolean D0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        boolean z;
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        if (tL_emojiStatusCollectible != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        if (z == z2 && tL_emojiStatusCollectible != null && z2 && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id) {
            return true;
        }
        return false;
    }

    public static int y0(int i) {
        boolean z;
        float f;
        if (hl.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return xrb.a(0.5f, f, i);
    }

    public final void A0() {
        pj pjVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new io8((e) this, 23, true));
            return;
        }
        g78 E0 = E0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = E0.J;
        g78 g78Var = this.h;
        if (tL_starGiftUnique != null) {
            if (E0 == g78Var) {
                g78Var = this.n;
            }
            g78Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = E0.J;
            k68 k68Var = new k68(this, (byte) 1);
            long e = wec.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                pjVar = pj.b;
            } else {
                pjVar = pj.a;
            }
            e1b.u(this.currentAccount, pjVar).E(tL_starGiftUnique2, e, null, true, new m68(this, pjVar, tL_starGiftUnique2, e, k68Var));
            return;
        }
        if (E0 == g78Var) {
            g78Var = this.n;
        }
        if (g78Var.J != null) {
            g78Var.c();
        }
        z0();
        finishFragment();
        H0();
    }

    public final void B0() {
        this.E.a(getThemedColor(xrb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((jl0) this.P.getBackground()).updateColors();
        C0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((jl0) it.next()).updateColors();
        }
    }

    public final void C0() {
        int themedColor;
        if (hl.B(getThemedColor(xrb.d6)) > 0.72d) {
            themedColor = fn2.f(0.085f, getThemedColor(xrb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(xrb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        g15 g15Var = this.G;
        if (g15Var.b != themedColor) {
            g15Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((jl0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final g78 E0() {
        kr1 kr1Var = this.J;
        if (kr1Var != null && kr1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void F0(pj pjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, k68 k68Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        vxa vxaVar = new vxa(pjVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        xxa xxaVar = new xxa(getParentActivity(), this.resourceProvider, tL_starGiftUnique, vxaVar, this.currentAccount, j, uv6.m(tL_starGiftUnique.num, ',', sb), false, new n68(this, zArr, tL_starGiftUnique, j, k68Var, (byte) 0));
        xxaVar.h.setOnDismissListener(new gf(zArr, k68Var, (byte) 13));
        xxaVar.b();
    }

    public final void G0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, k68 k68Var, vxa vxaVar, m01 m01Var) {
        zArr[0] = true;
        m01Var.d();
        e1b.u(this.currentAccount, vxaVar.a).f(vxaVar.b, tL_starGiftUnique, j, null, true, new sc7(m01Var, k68Var, (byte) 7));
    }

    public final void H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n78.H0():void");
    }

    public final void I0() {
        xpa xpaVar = this.O;
        if (xpaVar != null) {
            xpaVar.setTextColor(getThemedColor(xrb.A8));
        }
        this.h.g();
        this.n.g();
        p68 p68Var = this.e;
        if (p68Var != null) {
            p68Var.a = xrb.v0(xrb.a7, p68Var.b);
            p68Var.a();
            p68Var.invalidate();
        }
        J0();
        B0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void J0() {
        float positionAnimated;
        if (this.e != null) {
            C0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                kr1 kr1Var = this.J;
                if (kr1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = kr1Var.getPositionAnimated();
                }
                float a = xxe.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                we4 we4Var = this.N;
                int f = fn2.f(a, tabsViewBackgroundColor, getThemedColor(xrb.d6));
                int f2 = fn2.f(a, -1, getThemedColor(xrb.a7));
                int f3 = fn2.f(a, -1, getThemedColor(xrb.z6));
                int f4 = fn2.f(a, tabsViewBackgroundColor, getThemedColor(xrb.G6));
                we4Var.a.setColor(f);
                we4Var.b.setColor(f2);
                we4Var.d = f3;
                we4Var.e = f4;
                we4Var.invalidate();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.actionBar.setCastShadows(false);
        this.actionBar.setVisibility(8);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        i46 i46Var = new i46((byte) 6, context, this);
        this.d = i46Var;
        this.fragmentView = i46Var;
        this.h = new g78(this, context, 1);
        this.n = new g78(this, context, 0);
        p68 p68Var = new p68(this, context, this.resourceProvider);
        this.e = p68Var;
        p68Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, rwe.e(-1, -2, 55));
        kr1 kr1Var = new kr1((byte) 5, context, this);
        this.J = kr1Var;
        kr1Var.setAdapter(new wm2(this, (byte) 4));
        i46Var.addView(this.J, rwe.e(-1, -1, 119));
        d51 d51Var = new d51(getResourceProvider(), context, true);
        this.R = d51Var;
        d51Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final n78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n78 n78Var = this.b;
                switch (b) {
                    case 0:
                        n78Var.A0();
                        return;
                    case 1:
                        if (n78Var.onBackPressed(true)) {
                            n78Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        n78 n78Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) n78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        n78Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        n78Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        n78Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(n78Var2, n78Var2.getParentActivity(), canvas, (n78Var2.L.getMeasuredWidth() / 2.0f) + f, (n78Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        n78Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        n78Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        n78Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(n78Var2, (byte) 1));
                        n78Var2.a0.addListener(new cf5(n78Var2, (byte) 26));
                        n78Var2.a0.setDuration(400L);
                        n78Var2.a0.setInterpolator(rt3.e);
                        n78Var2.a0.start();
                        frameLayout2.addView(n78Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hl.d3(new a68(n78Var2, (byte) 1));
                        return;
                }
            }
        });
        this.P.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        this.P.addView(this.R, rwe.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        jl0 c = this.F.c(frameLayout2, null, false);
        c.q(cyd.j(this.resourceProvider));
        c.s(hl.M(28.0f));
        c.r(hl.M(5.0f));
        frameLayout2.setBackground(c);
        c3f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, rwe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rl0 rl0Var = new rl0(this.H.c(this.Q, null, false));
        rl0Var.b(hl.M(40.0f), true);
        rl0Var.H = 220;
        this.Q.setBackground(rl0Var);
        g78 E0 = E0();
        d51 d51Var2 = this.R;
        if (d51Var2 != null && E0 != null && E0 != this.S) {
            this.S = E0;
            ao4 ao4Var = E0.e;
            d51Var2.i((CharSequence) ao4Var.b, false, true);
            this.R.g((SpannableStringBuilder) ao4Var.c, false);
        }
        i46Var.addView(this.Q, rwe.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        i46Var.addView(frameLayout4, rwe.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            we4 we4Var = new we4(context);
            this.N = we4Var;
            if (z) {
                i = 2131752394;
            } else {
                i = 2131743393;
            }
            String M0 = xd6.M0(i, null);
            if (z) {
                i2 = 2131752395;
            } else {
                i2 = 2131743394;
            }
            we4Var.setTabs(M0, xd6.M0(i2, null));
            this.N.r = new k68(this, (byte) 0);
            J0();
            this.M.addView(this.N, rwe.e(-1, 40, 17));
        } else {
            xpa xpaVar = new xpa(context);
            this.O = xpaVar;
            xpaVar.l(xd6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            vsb.W(this.O, xrb.A8, getResourceProvider());
            this.O.setTypeface(hl.o());
            this.M.addView(this.O, rwe.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        p68 p68Var2 = this.e;
        if (p68Var2 != null) {
            p68Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                hl.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = xrb.u8;
        vsb.R(imageView2, xrb.f0(getThemedColor(i3), 1, -1), null, vsb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final n78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n78 n78Var = this.b;
                switch (b) {
                    case 0:
                        n78Var.A0();
                        return;
                    case 1:
                        if (n78Var.onBackPressed(true)) {
                            n78Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        n78 n78Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) n78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        n78Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        n78Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        n78Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(n78Var2, n78Var2.getParentActivity(), canvas, (n78Var2.L.getMeasuredWidth() / 2.0f) + f, (n78Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        n78Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        n78Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        n78Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(n78Var2, (byte) 1));
                        n78Var2.a0.addListener(new cf5(n78Var2, (byte) 26));
                        n78Var2.a0.setDuration(400L);
                        n78Var2.a0.setInterpolator(rt3.e);
                        n78Var2.a0.start();
                        frameLayout22.addView(n78Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hl.d3(new a68(n78Var2, (byte) 1));
                        return;
                }
            }
        });
        c3f.a(this.K);
        this.M.addView(this.K, rwe.e(54, 54, 19));
        p59 p59Var = new p59(2131624237, hl.M(28.0f), hl.M(28.0f), true, null);
        this.U = p59Var;
        p59Var.h = true;
        if (!this.T) {
            p59Var.K(0);
            this.U.H(0);
        } else {
            p59Var.H(35);
            this.U.K(36);
        }
        this.U.a0 = true;
        int w0 = xrb.w0(null, xrb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        vsb.R(this.L, xrb.f0(getThemedColor(i3), 1, -1), null, vsb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final n78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n78 n78Var = this.b;
                switch (b) {
                    case 0:
                        n78Var.A0();
                        return;
                    case 1:
                        if (n78Var.onBackPressed(true)) {
                            n78Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        n78 n78Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) n78Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        n78Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        n78Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        n78Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(n78Var2, n78Var2.getParentActivity(), canvas, (n78Var2.L.getMeasuredWidth() / 2.0f) + f, (n78Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        n78Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        n78Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        n78Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(n78Var2, (byte) 1));
                        n78Var2.a0.addListener(new cf5(n78Var2, (byte) 26));
                        n78Var2.a0.setDuration(400L);
                        n78Var2.a0.setInterpolator(rt3.e);
                        n78Var2.a0.start();
                        frameLayout22.addView(n78Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hl.d3(new a68(n78Var2, (byte) 1));
                        return;
                }
            }
        });
        this.M.addView(this.L, rwe.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        p68 p68Var3 = this.e;
        p68Var3.getClass();
        p68Var3.a = xrb.v0(xrb.a7, p68Var3.b);
        p68Var3.a();
        p68Var3.invalidate();
        B0();
        C0();
        View view = this.fragmentView;
        o68 o68Var = new o68(this, (byte) 0);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(view, o68Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == lq7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == lq7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == lq7.G3) {
                this.h.d();
                this.n.d();
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final xt3 getEdgeToEdgeSupportMode() {
        return xt3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 12), xrb.d6, xrb.G6, xrb.z6, xrb.i6, xrb.a7, xrb.B6, xrb.p7, xrb.f6, xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        p68 p68Var = this.e;
        if (p68Var == null) {
            return super.isLightStatusBar();
        }
        if (fn2.h(p68Var.getColor()) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.a && ((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        int i;
        int i2;
        boolean z2 = this.a;
        if (!z2 && ((this.h.a() || this.n.a()) && getUserConfig().p())) {
            if (z && getVisibleDialog() == null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                if (z2) {
                    i = 2131752392;
                } else {
                    i = 2131743392;
                }
                String M0 = xd6.M0(i, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                if (z2) {
                    i2 = 2131752391;
                } else {
                    i2 = 2131743391;
                }
                idVar.U = xd6.M0(i2, null);
                alertDialog$Builder.g(xd6.M0(2131751326, null), new o68(this, (byte) 1));
                alertDialog$Builder.j(xd6.M0(2131754201, null), new o68(this, (byte) 2));
                showDialog(idVar);
                vsb.X((TextView) idVar.c(-2), xrb.q7, getResourceProvider());
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        setBulletinDelegate(null);
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n78.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.i5);
        getNotificationCenter().n(this, lq7.H3);
        getNotificationCenter().n(this, lq7.G3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                I0();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(trb trbVar) {
        this.s = trbVar;
    }

    public final void z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n78.z0():void");
    }
}
