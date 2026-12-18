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
public final class qj8 extends e implements r18 {
    public final y95 H;
    public final jn0 I;
    public final y95 J;
    public final jn0 K;
    public e L;
    public jt1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public jl4 Q;
    public t3b R;
    public FrameLayout S;
    public FrameLayout T;
    public f71 U;
    public jj8 V;
    public boolean W;
    public bi9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final reb b;
    public mj1 b0;
    public final reb c;
    public float c0;
    public la6 d;
    public ValueAnimator d0;
    public ti8 e;
    public boolean e0;
    public final int f;
    public u16 f0;
    public final oo9 g0;
    public jj8 h;
    public final oo9 h0;
    public jj8 n;
    public boolean r;
    public f6c s;
    public final SparseIntArray w;
    public final sf7 x;
    public final sf7 y;

    public qj8() {
        super(null);
        this.f = cm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = j6c.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = u16.e;
        oo9 oo9Var = new oo9(0, false);
        this.g0 = oo9Var;
        oo9 oo9Var2 = new oo9(0, false);
        this.h0 = oo9Var2;
        y95 y95Var = new y95();
        this.H = y95Var;
        jn0 jn0Var = new jn0(y95Var, y95Var, y95Var);
        this.I = jn0Var;
        y95 y95Var2 = new y95();
        this.J = y95Var2;
        jn0 jn0Var2 = new jn0(y95Var2, y95Var2, y95Var2);
        this.K = jn0Var2;
        jn0Var.g = oo9Var;
        jn0Var.f = oo9Var2;
        jn0Var2.g = oo9Var;
        jn0Var2.f = oo9Var2;
        this.a = false;
        afb.v(this.currentAccount, false).U();
        reb rebVar = new reb(this.currentAccount, 0L, false);
        this.b = rebVar;
        rebVar.g(8, false);
        rebVar.a();
        reb rebVar2 = new reb(this.currentAccount, 0L, false);
        this.c = rebVar2;
        rebVar2.g(8, false);
        rebVar2.f = true;
        rebVar2.a();
        this.resourceProvider = new ae(this, (byte) 3);
        this.x = new sf7(0, false, false, this.resourceProvider);
        this.y = new sf7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        boolean z;
        float f;
        if (cm.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return j6c.a(0.5f, f, i);
    }

    public static boolean M0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj8.I0():void");
    }

    public final void J0() {
        kk kkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new m09((e) this, 23, true));
            return;
        }
        jj8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        jj8 jj8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (N0 == jj8Var) {
                jj8Var = this.n;
            }
            jj8Var.c();
            this.r = true;
            this.U.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
            oi8 oi8Var = new oi8(this, (byte) 1);
            long e = ztc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                kkVar = kk.b;
            } else {
                kkVar = kk.a;
            }
            afb.u(this.currentAccount, kkVar).E(tL_starGiftUnique2, e, null, true, new qi8(this, kkVar, tL_starGiftUnique2, e, oi8Var));
            return;
        }
        if (N0 == jj8Var) {
            jj8Var = this.n;
        }
        if (jj8Var.M != null) {
            jj8Var.c();
        }
        I0();
        finishFragment();
        Q0();
    }

    public final void K0() {
        this.H.a(getThemedColor(j6c.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((hn0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((hn0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int themedColor;
        if (cm.B(getThemedColor(j6c.X5)) > 0.72d) {
            themedColor = lq2.f(0.085f, getThemedColor(j6c.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(j6c.U6);
        }
        this.d.setBackgroundColor(themedColor);
        y95 y95Var = this.J;
        if (y95Var.b != themedColor) {
            y95Var.a(themedColor);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((hn0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final jj8 N0() {
        jt1 jt1Var = this.M;
        if (jt1Var != null && jt1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void O0(kk kkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, oi8 oi8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        sbb sbbVar = new sbb(kkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        ubb ubbVar = new ubb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, sbbVar, this.currentAccount, j, ny6.k(tL_starGiftUnique.num, ',', sb), false, new ri8(this, zArr, tL_starGiftUnique, j, oi8Var, (byte) 0));
        ubbVar.h.setOnDismissListener(new cg(zArr, oi8Var, (byte) 13));
        ubbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, oi8 oi8Var, sbb sbbVar, k21 k21Var) {
        zArr[0] = true;
        k21Var.d();
        afb.u(this.currentAccount, sbbVar.a).f(sbbVar.b, tL_starGiftUnique, j, null, true, new tm7(k21Var, oi8Var, (byte) 7));
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj8.Q0():void");
    }

    public final void R0() {
        t3b t3bVar = this.R;
        if (t3bVar != null) {
            t3bVar.setTextColor(getThemedColor(j6c.u8));
        }
        this.h.g();
        this.n.g();
        ti8 ti8Var = this.e;
        if (ti8Var != null) {
            ti8Var.a = j6c.u0(j6c.U6, ti8Var.b);
            ti8Var.a();
            ti8Var.invalidate();
        }
        S0();
        K0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void S0() {
        float positionAnimated;
        if (this.e != null) {
            L0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.Q != null) {
                jt1 jt1Var = this.M;
                if (jt1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = jt1Var.getPositionAnimated();
                }
                float a = dff.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                jl4 jl4Var = this.Q;
                int f = lq2.f(a, tabsViewBackgroundColor, getThemedColor(j6c.X5));
                int f2 = lq2.f(a, -1, getThemedColor(j6c.U6));
                int f3 = lq2.f(a, -1, getThemedColor(j6c.t6));
                int f4 = lq2.f(a, tabsViewBackgroundColor, getThemedColor(j6c.A6));
                jl4Var.a.setColor(f);
                jl4Var.b.setColor(f2);
                jl4Var.d = f3;
                jl4Var.e = f4;
                jl4Var.invalidate();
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
        la6 la6Var = new la6((byte) 7, context, this);
        this.d = la6Var;
        this.fragmentView = la6Var;
        this.h = new jj8(this, context, 1);
        this.n = new jj8(this, context, 0);
        ti8 ti8Var = new ti8(this, context, this.resourceProvider);
        this.e = ti8Var;
        ti8Var.I = true;
        this.n.j(false);
        this.n.addView(this.e, 2, zdf.e(-1, -2, 55));
        jt1 jt1Var = new jt1((byte) 5, context, this);
        this.M = jt1Var;
        jt1Var.setAdapter(new cq2(this, (byte) 4));
        la6Var.addView(this.M, zdf.e(-1, -1, 119));
        f71 f71Var = new f71(getResourceProvider(), context, true);
        this.U = f71Var;
        f71Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final qj8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qj8 qj8Var = this.b;
                switch (b) {
                    case 0:
                        qj8Var.J0();
                        return;
                    case 1:
                        if (qj8Var.onBackPressed(true)) {
                            qj8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        qj8 qj8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) qj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        qj8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        qj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        qj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        mj1 mj1Var = new mj1(qj8Var2, qj8Var2.getParentActivity(), canvas, (qj8Var2.O.getMeasuredWidth() / 2.0f) + f, (qj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        qj8Var2.b0 = mj1Var;
                        mj1Var.setOnTouchListener(new a72((byte) 13));
                        qj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new nj1(qj8Var2, (byte) 1));
                        qj8Var2.d0.addListener(new ra8(qj8Var2, (byte) 5));
                        qj8Var2.d0.setDuration(400L);
                        qj8Var2.d0.setInterpolator(ry3.e);
                        qj8Var2.d0.start();
                        frameLayout2.addView(qj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cm.f3(new p88(qj8Var2, (byte) 15));
                        return;
                }
            }
        });
        this.S.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        this.S.addView(this.U, zdf.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.S;
        hn0 c = this.I.c(frameLayout2, null, false);
        c.q(pfe.j(this.resourceProvider));
        c.s(cm.M(28.0f));
        c.r(cm.M(5.0f));
        frameLayout2.setBackground(c);
        nkf.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T = frameLayout3;
        frameLayout3.addView(this.S, zdf.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(this.K.c(this.T, null, false));
        rn0Var.b(cm.M(40.0f), true);
        rn0Var.K = 220;
        this.T.setBackground(rn0Var);
        jj8 N0 = N0();
        f71 f71Var2 = this.U;
        if (f71Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            bb4 bb4Var = N0.e;
            f71Var2.i((CharSequence) bb4Var.b, false, true);
            this.U.g((SpannableStringBuilder) bb4Var.c, false);
        }
        la6Var.addView(this.T, zdf.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.P = frameLayout4;
        la6Var.addView(frameLayout4, zdf.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            jl4 jl4Var = new jl4(context);
            this.Q = jl4Var;
            if (z) {
                i = 2131752396;
            } else {
                i = 2131743268;
            }
            String M0 = on6.M0(i, null);
            if (z) {
                i2 = 2131752397;
            } else {
                i2 = 2131743269;
            }
            jl4Var.setTabs(M0, on6.M0(i2, null));
            this.Q.r = new oi8(this, (byte) 0);
            S0();
            this.P.addView(this.Q, zdf.e(-1, 40, 17));
        } else {
            t3b t3bVar = new t3b(context);
            this.R = t3bVar;
            t3bVar.l(on6.M0(2131752395, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            m7c.W(this.R, j6c.u8, getResourceProvider());
            this.R.setTypeface(cm.o());
            this.P.addView(this.R, zdf.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        ti8 ti8Var2 = this.e;
        if (ti8Var2 != null) {
            ti8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                cm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i3 = j6c.o8;
        m7c.R(imageView2, j6c.c0(getThemedColor(i3), 1, -1), null, m7c.M(i3), getResourceProvider());
        this.N.setImageResource(2131231248);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final qj8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qj8 qj8Var = this.b;
                switch (b) {
                    case 0:
                        qj8Var.J0();
                        return;
                    case 1:
                        if (qj8Var.onBackPressed(true)) {
                            qj8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        qj8 qj8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) qj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        qj8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        qj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        qj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        mj1 mj1Var = new mj1(qj8Var2, qj8Var2.getParentActivity(), canvas, (qj8Var2.O.getMeasuredWidth() / 2.0f) + f, (qj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        qj8Var2.b0 = mj1Var;
                        mj1Var.setOnTouchListener(new a72((byte) 13));
                        qj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new nj1(qj8Var2, (byte) 1));
                        qj8Var2.d0.addListener(new ra8(qj8Var2, (byte) 5));
                        qj8Var2.d0.setDuration(400L);
                        qj8Var2.d0.setInterpolator(ry3.e);
                        qj8Var2.d0.start();
                        frameLayout22.addView(qj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cm.f3(new p88(qj8Var2, (byte) 15));
                        return;
                }
            }
        });
        nkf.a(this.N);
        this.P.addView(this.N, zdf.e(54, 54, 19));
        bi9 bi9Var = new bi9(2131624251, cm.M(28.0f), cm.M(28.0f), true, null);
        this.X = bi9Var;
        bi9Var.h = true;
        if (!this.W) {
            bi9Var.L(0);
            this.X.I(0);
        } else {
            bi9Var.I(35);
            this.X.L(36);
        }
        this.X.d0 = true;
        int v0 = j6c.v0(null, j6c.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        m7c.R(this.O, j6c.c0(getThemedColor(i3), 1, -1), null, m7c.M(i3), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final qj8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qj8 qj8Var = this.b;
                switch (b) {
                    case 0:
                        qj8Var.J0();
                        return;
                    case 1:
                        if (qj8Var.onBackPressed(true)) {
                            qj8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        qj8 qj8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) qj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        qj8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        qj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        qj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        mj1 mj1Var = new mj1(qj8Var2, qj8Var2.getParentActivity(), canvas, (qj8Var2.O.getMeasuredWidth() / 2.0f) + f, (qj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        qj8Var2.b0 = mj1Var;
                        mj1Var.setOnTouchListener(new a72((byte) 13));
                        qj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new nj1(qj8Var2, (byte) 1));
                        qj8Var2.d0.addListener(new ra8(qj8Var2, (byte) 5));
                        qj8Var2.d0.setDuration(400L);
                        qj8Var2.d0.setInterpolator(ry3.e);
                        qj8Var2.d0.start();
                        frameLayout22.addView(qj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cm.f3(new p88(qj8Var2, (byte) 15));
                        return;
                }
            }
        });
        this.P.addView(this.O, zdf.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        ti8 ti8Var3 = this.e;
        ti8Var3.getClass();
        ti8Var3.a = j6c.u0(j6c.U6, ti8Var3.b);
        ti8Var3.a();
        ti8Var3.invalidate();
        K0();
        L0();
        View view = this.fragmentView;
        si8 si8Var = new si8(this, (byte) 0);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(view, si8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == v18.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == v18.J3) {
                this.h.d();
                this.n.d();
            } else if (i == v18.I3) {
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
    public final xy3 getEdgeToEdgeSupportMode() {
        return xy3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return dlf.a(new l20(this, (byte) 12), j6c.X5, j6c.A6, j6c.t6, j6c.c6, j6c.U6, j6c.v6, j6c.j7, j6c.Z5, j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        ti8 ti8Var = this.e;
        if (ti8Var == null) {
            return super.isLightStatusBar();
        }
        if (lq2.h(ti8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131752394;
                } else {
                    i = 2131743267;
                }
                String M0 = on6.M0(i, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                if (z2) {
                    i2 = 2131752393;
                } else {
                    i2 = 2131743266;
                }
                eeVar.X = on6.M0(i2, null);
                alertDialog$Builder.g(on6.M0(2131751328, null), new si8(this, (byte) 1));
                alertDialog$Builder.j(on6.M0(2131754201, null), new si8(this, (byte) 2));
                showDialog(eeVar);
                m7c.X((TextView) eeVar.d(-2), j6c.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.k5);
        getNotificationCenter().n(this, v18.J3);
        getNotificationCenter().n(this, v18.I3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                R0();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(f6c f6cVar) {
        this.s = f6cVar;
    }
}
