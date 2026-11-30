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
public final class g68 extends e implements ap7 {
    public final l05 E;
    public final ll0 F;
    public final l05 G;
    public final ll0 H;
    public e I;
    public kr1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public qe4 N;
    public qoa O;
    public FrameLayout P;
    public FrameLayout Q;
    public d51 R;
    public z58 S;
    public boolean T;
    public j49 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ih1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final nza b;
    public boolean b0;
    public final nza c;
    public lr5 c0;
    public f36 d;
    public final za9 d0;
    public i58 e;
    public final za9 e0;
    public final int f;
    public z58 h;
    public z58 n;
    public boolean r;
    public kqb s;
    public final SparseIntArray w;
    public final y47 x;
    public final y47 y;

    public g68() {
        super(null);
        this.f = gl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = pqb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = lr5.e;
        za9 za9Var = new za9(0, false);
        this.d0 = za9Var;
        za9 za9Var2 = new za9(0, false);
        this.e0 = za9Var2;
        l05 l05Var = new l05();
        this.E = l05Var;
        ll0 ll0Var = new ll0(l05Var, l05Var, l05Var);
        this.F = ll0Var;
        l05 l05Var2 = new l05();
        this.G = l05Var2;
        ll0 ll0Var2 = new ll0(l05Var2, l05Var2, l05Var2);
        this.H = ll0Var2;
        ll0Var.g = za9Var;
        ll0Var.f = za9Var2;
        ll0Var2.g = za9Var;
        ll0Var2.f = za9Var2;
        this.a = false;
        wza.v(this.currentAccount, false).U();
        nza nzaVar = new nza(this.currentAccount, 0L, false);
        this.b = nzaVar;
        nzaVar.g(8, false);
        nzaVar.a();
        nza nzaVar2 = new nza(this.currentAccount, 0L, false);
        this.c = nzaVar2;
        nzaVar2.g(8, false);
        nzaVar2.f = true;
        nzaVar2.a();
        this.resourceProvider = new fd(this, (byte) 3);
        this.x = new y47(0, false, false, this.resourceProvider);
        this.y = new y47(0, false, true, this.resourceProvider);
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
        if (gl.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return pqb.a(0.5f, f, i);
    }

    public final void A0() {
        oj ojVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new an8((e) this, 23, true));
            return;
        }
        z58 E0 = E0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = E0.J;
        z58 z58Var = this.h;
        if (tL_starGiftUnique != null) {
            if (E0 == z58Var) {
                z58Var = this.n;
            }
            z58Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = E0.J;
            c58 c58Var = new c58(this, (byte) 1);
            long e = pdc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                ojVar = oj.b;
            } else {
                ojVar = oj.a;
            }
            wza.u(this.currentAccount, ojVar).E(tL_starGiftUnique2, e, null, true, new e58(this, ojVar, tL_starGiftUnique2, e, c58Var));
            return;
        }
        if (E0 == z58Var) {
            z58Var = this.n;
        }
        if (z58Var.J != null) {
            z58Var.c();
        }
        z0();
        finishFragment();
        H0();
    }

    public final void B0() {
        this.E.a(getThemedColor(pqb.d6));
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
        if (gl.B(getThemedColor(pqb.d6)) > 0.72d) {
            themedColor = en2.f(0.085f, getThemedColor(pqb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(pqb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        l05 l05Var = this.G;
        if (l05Var.b != themedColor) {
            l05Var.a(themedColor);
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

    public final z58 E0() {
        kr1 kr1Var = this.J;
        if (kr1Var != null && kr1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void F0(oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, c58 c58Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        nwa nwaVar = new nwa(ojVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        pwa pwaVar = new pwa(getParentActivity(), this.resourceProvider, tL_starGiftUnique, nwaVar, this.currentAccount, j, uv6.m(tL_starGiftUnique.num, ',', sb), false, new f58(this, zArr, tL_starGiftUnique, j, c58Var, (byte) 0));
        pwaVar.h.setOnDismissListener(new ff(zArr, c58Var, (byte) 13));
        pwaVar.b();
    }

    public final void G0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, c58 c58Var, nwa nwaVar, m01 m01Var) {
        zArr[0] = true;
        m01Var.d();
        wza.u(this.currentAccount, nwaVar.a).f(nwaVar.b, tL_starGiftUnique, j, null, true, new qb7(m01Var, c58Var, (byte) 6));
    }

    public final void H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g68.H0():void");
    }

    public final void I0() {
        qoa qoaVar = this.O;
        if (qoaVar != null) {
            qoaVar.setTextColor(getThemedColor(pqb.A8));
        }
        this.h.g();
        this.n.g();
        i58 i58Var = this.e;
        if (i58Var != null) {
            i58Var.a = pqb.v0(pqb.a7, i58Var.b);
            i58Var.a();
            i58Var.invalidate();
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
                float a = bwe.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                qe4 qe4Var = this.N;
                int f = en2.f(a, tabsViewBackgroundColor, getThemedColor(pqb.d6));
                int f2 = en2.f(a, -1, getThemedColor(pqb.a7));
                int f3 = en2.f(a, -1, getThemedColor(pqb.z6));
                int f4 = en2.f(a, tabsViewBackgroundColor, getThemedColor(pqb.G6));
                qe4Var.a.setColor(f);
                qe4Var.b.setColor(f2);
                qe4Var.d = f3;
                qe4Var.e = f4;
                qe4Var.invalidate();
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
        f36 f36Var = new f36((byte) 6, context, this);
        this.d = f36Var;
        this.fragmentView = f36Var;
        this.h = new z58(this, context, 1);
        this.n = new z58(this, context, 0);
        i58 i58Var = new i58(this, context, this.resourceProvider);
        this.e = i58Var;
        i58Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, que.e(-1, -2, 55));
        kr1 kr1Var = new kr1((byte) 5, context, this);
        this.J = kr1Var;
        kr1Var.setAdapter(new vm2(this, (byte) 4));
        f36Var.addView(this.J, que.e(-1, -1, 119));
        d51 d51Var = new d51(getResourceProvider(), context, true);
        this.R = d51Var;
        d51Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final g68 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g68 g68Var = this.b;
                switch (b) {
                    case 0:
                        g68Var.A0();
                        return;
                    case 1:
                        if (g68Var.onBackPressed(true)) {
                            g68Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        g68 g68Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) g68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g68Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        g68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(g68Var2, g68Var2.getParentActivity(), canvas, (g68Var2.L.getMeasuredWidth() / 2.0f) + f, (g68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g68Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        g68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(g68Var2, (byte) 1));
                        g68Var2.a0.addListener(new yd5(g68Var2, (byte) 26));
                        g68Var2.a0.setDuration(400L);
                        g68Var2.a0.setInterpolator(nt3.e);
                        g68Var2.a0.start();
                        frameLayout2.addView(g68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new h58(g68Var2, (byte) 0));
                        return;
                }
            }
        });
        this.P.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.P.addView(this.R, que.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        jl0 c = this.F.c(frameLayout2, null, false);
        c.q(awd.j(this.resourceProvider));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        frameLayout2.setBackground(c);
        g1f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, que.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rl0 rl0Var = new rl0(this.H.c(this.Q, null, false));
        rl0Var.b(gl.M(40.0f), true);
        rl0Var.H = 220;
        this.Q.setBackground(rl0Var);
        z58 E0 = E0();
        d51 d51Var2 = this.R;
        if (d51Var2 != null && E0 != null && E0 != this.S) {
            this.S = E0;
            vn4 vn4Var = E0.e;
            d51Var2.i((CharSequence) vn4Var.b, false, true);
            this.R.g((SpannableStringBuilder) vn4Var.c, false);
        }
        f36Var.addView(this.Q, que.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        f36Var.addView(frameLayout4, que.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            qe4 qe4Var = new qe4(context);
            this.N = qe4Var;
            if (z) {
                i = 2131752394;
            } else {
                i = 2131743393;
            }
            String M0 = sc6.M0(i, null);
            if (z) {
                i2 = 2131752395;
            } else {
                i2 = 2131743394;
            }
            qe4Var.setTabs(M0, sc6.M0(i2, null));
            this.N.r = new c58(this, (byte) 0);
            J0();
            this.M.addView(this.N, que.e(-1, 40, 17));
        } else {
            qoa qoaVar = new qoa(context);
            this.O = qoaVar;
            qoaVar.l(sc6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            nrb.W(this.O, pqb.A8, getResourceProvider());
            this.O.setTypeface(gl.o());
            this.M.addView(this.O, que.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        i58 i58Var2 = this.e;
        if (i58Var2 != null) {
            i58Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                gl.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = pqb.u8;
        nrb.R(imageView2, pqb.f0(getThemedColor(i3), 1, -1), null, nrb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final g68 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g68 g68Var = this.b;
                switch (b) {
                    case 0:
                        g68Var.A0();
                        return;
                    case 1:
                        if (g68Var.onBackPressed(true)) {
                            g68Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        g68 g68Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) g68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g68Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        g68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(g68Var2, g68Var2.getParentActivity(), canvas, (g68Var2.L.getMeasuredWidth() / 2.0f) + f, (g68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g68Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        g68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(g68Var2, (byte) 1));
                        g68Var2.a0.addListener(new yd5(g68Var2, (byte) 26));
                        g68Var2.a0.setDuration(400L);
                        g68Var2.a0.setInterpolator(nt3.e);
                        g68Var2.a0.start();
                        frameLayout22.addView(g68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new h58(g68Var2, (byte) 0));
                        return;
                }
            }
        });
        g1f.a(this.K);
        this.M.addView(this.K, que.e(54, 54, 19));
        j49 j49Var = new j49(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
        this.U = j49Var;
        j49Var.h = true;
        if (!this.T) {
            j49Var.K(0);
            this.U.H(0);
        } else {
            j49Var.H(35);
            this.U.K(36);
        }
        this.U.a0 = true;
        int w0 = pqb.w0(null, pqb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        nrb.R(this.L, pqb.f0(getThemedColor(i3), 1, -1), null, nrb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final g68 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g68 g68Var = this.b;
                switch (b) {
                    case 0:
                        g68Var.A0();
                        return;
                    case 1:
                        if (g68Var.onBackPressed(true)) {
                            g68Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        g68 g68Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) g68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g68Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        g68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ih1 ih1Var = new ih1(g68Var2, g68Var2.getParentActivity(), canvas, (g68Var2.L.getMeasuredWidth() / 2.0f) + f, (g68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g68Var2.Y = ih1Var;
                        ih1Var.setOnTouchListener(new e02((byte) 17));
                        g68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new jh1(g68Var2, (byte) 1));
                        g68Var2.a0.addListener(new yd5(g68Var2, (byte) 26));
                        g68Var2.a0.setDuration(400L);
                        g68Var2.a0.setInterpolator(nt3.e);
                        g68Var2.a0.start();
                        frameLayout22.addView(g68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new h58(g68Var2, (byte) 0));
                        return;
                }
            }
        });
        this.M.addView(this.L, que.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        i58 i58Var3 = this.e;
        i58Var3.getClass();
        i58Var3.a = pqb.v0(pqb.a7, i58Var3.b);
        i58Var3.a();
        i58Var3.invalidate();
        B0();
        C0();
        View view = this.fragmentView;
        g58 g58Var = new g58(this, (byte) 0);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(view, g58Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ep7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ep7.I3) {
                this.h.d();
                this.n.d();
            } else if (i == ep7.H3) {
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
    public final tt3 getEdgeToEdgeSupportMode() {
        return tt3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 12), pqb.d6, pqb.G6, pqb.z6, pqb.i6, pqb.a7, pqb.B6, pqb.p7, pqb.f6, pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        i58 i58Var = this.e;
        if (i58Var == null) {
            return super.isLightStatusBar();
        }
        if (en2.h(i58Var.getColor()) > 0.699999988079071d) {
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
                String M0 = sc6.M0(i, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                if (z2) {
                    i2 = 2131752391;
                } else {
                    i2 = 2131743391;
                }
                hdVar.U = sc6.M0(i2, null);
                alertDialog$Builder.g(sc6.M0(2131751326, null), new g58(this, (byte) 1));
                alertDialog$Builder.j(sc6.M0(2131754201, null), new g58(this, (byte) 2));
                showDialog(hdVar);
                nrb.X((TextView) hdVar.c(-2), pqb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g68.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.i5);
        getNotificationCenter().n(this, ep7.I3);
        getNotificationCenter().n(this, ep7.H3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                I0();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(kqb kqbVar) {
        this.s = kqbVar;
    }

    public final void z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g68.z0():void");
    }
}
