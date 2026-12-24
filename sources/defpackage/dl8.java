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
public final class dl8 extends e implements f38 {
    public final hb5 H;
    public final ko0 I;
    public final hb5 J;
    public final ko0 K;
    public e L;
    public gu1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public nm4 Q;
    public p5b R;
    public FrameLayout S;
    public FrameLayout T;
    public f81 U;
    public wk8 V;
    public boolean W;
    public vj9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final pgb b;
    public kk1 b0;
    public final pgb c;
    public float c0;
    public if6 d;
    public ValueAnimator d0;
    public gk8 e;
    public boolean e0;
    public final int f;
    public b36 f0;
    public final hq9 g0;
    public wk8 h;
    public final hq9 h0;
    public wk8 n;
    public boolean r;
    public h8c s;
    public final SparseIntArray w;
    public final fh7 x;
    public final fh7 y;

    public dl8() {
        super(null);
        this.f = cn.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = l8c.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = b36.e;
        hq9 hq9Var = new hq9(0, false);
        this.g0 = hq9Var;
        hq9 hq9Var2 = new hq9(0, false);
        this.h0 = hq9Var2;
        hb5 hb5Var = new hb5();
        this.H = hb5Var;
        ko0 ko0Var = new ko0(hb5Var, hb5Var, hb5Var);
        this.I = ko0Var;
        hb5 hb5Var2 = new hb5();
        this.J = hb5Var2;
        ko0 ko0Var2 = new ko0(hb5Var2, hb5Var2, hb5Var2);
        this.K = ko0Var2;
        ko0Var.g = hq9Var;
        ko0Var.f = hq9Var2;
        ko0Var2.g = hq9Var;
        ko0Var2.f = hq9Var2;
        this.a = false;
        ygb.v(this.currentAccount, false).U();
        pgb pgbVar = new pgb(this.currentAccount, 0L, false);
        this.b = pgbVar;
        pgbVar.g(8, false);
        pgbVar.a();
        pgb pgbVar2 = new pgb(this.currentAccount, 0L, false);
        this.c = pgbVar2;
        pgbVar2.g(8, false);
        pgbVar2.f = true;
        pgbVar2.a();
        this.resourceProvider = new af(this, (byte) 3);
        this.x = new fh7(0, false, false, this.resourceProvider);
        this.y = new fh7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        boolean z;
        float f;
        if (cn.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return l8c.a(0.5f, f, i);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl8.I0():void");
    }

    public final void J0() {
        kl klVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new z19((e) this, 23, true));
            return;
        }
        wk8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        wk8 wk8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (N0 == wk8Var) {
                wk8Var = this.n;
            }
            wk8Var.c();
            this.r = true;
            this.U.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
            bk8 bk8Var = new bk8(this, (byte) 1);
            long e = hwc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                klVar = kl.b;
            } else {
                klVar = kl.a;
            }
            ygb.u(this.currentAccount, klVar).E(tL_starGiftUnique2, e, null, true, new dk8(this, klVar, tL_starGiftUnique2, e, bk8Var));
            return;
        }
        if (N0 == wk8Var) {
            wk8Var = this.n;
        }
        if (wk8Var.M != null) {
            wk8Var.c();
        }
        I0();
        finishFragment();
        Q0();
    }

    public final void K0() {
        this.H.a(getThemedColor(l8c.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((io0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((io0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int themedColor;
        if (cn.B(getThemedColor(l8c.X5)) > 0.72d) {
            themedColor = or2.f(0.085f, getThemedColor(l8c.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(l8c.U6);
        }
        this.d.setBackgroundColor(themedColor);
        hb5 hb5Var = this.J;
        if (hb5Var.b != themedColor) {
            hb5Var.a(themedColor);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((io0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final wk8 N0() {
        gu1 gu1Var = this.M;
        if (gu1Var != null && gu1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void O0(kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, bk8 bk8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        pdb pdbVar = new pdb(klVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        rdb rdbVar = new rdb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, pdbVar, this.currentAccount, j, yz6.k(tL_starGiftUnique.num, ',', sb), false, new ek8(this, zArr, tL_starGiftUnique, j, bk8Var, (byte) 0));
        rdbVar.h.setOnDismissListener(new ch(zArr, bk8Var, (byte) 13));
        rdbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, bk8 bk8Var, pdb pdbVar, l31 l31Var) {
        zArr[0] = true;
        l31Var.d();
        ygb.u(this.currentAccount, pdbVar.a).f(pdbVar.b, tL_starGiftUnique, j, null, true, new nn7(l31Var, bk8Var, (byte) 9));
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl8.Q0():void");
    }

    public final void R0() {
        p5b p5bVar = this.R;
        if (p5bVar != null) {
            p5bVar.setTextColor(getThemedColor(l8c.u8));
        }
        this.h.g();
        this.n.g();
        gk8 gk8Var = this.e;
        if (gk8Var != null) {
            gk8Var.a = l8c.u0(l8c.U6, gk8Var.b);
            gk8Var.a();
            gk8Var.invalidate();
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
                gu1 gu1Var = this.M;
                if (gu1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = gu1Var.getPositionAnimated();
                }
                float a = qhf.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                nm4 nm4Var = this.Q;
                int f = or2.f(a, tabsViewBackgroundColor, getThemedColor(l8c.X5));
                int f2 = or2.f(a, -1, getThemedColor(l8c.U6));
                int f3 = or2.f(a, -1, getThemedColor(l8c.t6));
                int f4 = or2.f(a, tabsViewBackgroundColor, getThemedColor(l8c.A6));
                nm4Var.a.setColor(f);
                nm4Var.b.setColor(f2);
                nm4Var.d = f3;
                nm4Var.e = f4;
                nm4Var.invalidate();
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
        if6 if6Var = new if6((byte) 6, context, this);
        this.d = if6Var;
        this.fragmentView = if6Var;
        this.h = new wk8(this, context, 1);
        this.n = new wk8(this, context, 0);
        gk8 gk8Var = new gk8(this, context, this.resourceProvider);
        this.e = gk8Var;
        gk8Var.I = true;
        this.n.j(false);
        this.n.addView(this.e, 2, mgf.e(-1, -2, 55));
        gu1 gu1Var = new gu1((byte) 5, context, this);
        this.M = gu1Var;
        gu1Var.setAdapter(new fr2(this, (byte) 4));
        if6Var.addView(this.M, mgf.e(-1, -1, 119));
        f81 f81Var = new f81(getResourceProvider(), context, true);
        this.U = f81Var;
        f81Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final dl8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dl8 dl8Var = this.b;
                switch (b) {
                    case 0:
                        dl8Var.J0();
                        return;
                    case 1:
                        if (dl8Var.onBackPressed(true)) {
                            dl8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        dl8 dl8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) dl8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        dl8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        dl8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        dl8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        kk1 kk1Var = new kk1(dl8Var2, dl8Var2.getParentActivity(), canvas, (dl8Var2.O.getMeasuredWidth() / 2.0f) + f, (dl8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        dl8Var2.b0 = kk1Var;
                        kk1Var.setOnTouchListener(new x72((byte) 13));
                        dl8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        dl8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new lk1(dl8Var2, (byte) 1));
                        dl8Var2.d0.addListener(new o58(dl8Var2, (byte) 7));
                        dl8Var2.d0.setDuration(400L);
                        dl8Var2.d0.setInterpolator(zz3.e);
                        dl8Var2.d0.start();
                        frameLayout2.addView(dl8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new x28(dl8Var2, (byte) 21));
                        return;
                }
            }
        });
        this.S.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.S.addView(this.U, mgf.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.S;
        io0 c = this.I.c(frameLayout2, null, false);
        c.q(fie.j(this.resourceProvider));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        frameLayout2.setBackground(c);
        anf.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T = frameLayout3;
        frameLayout3.addView(this.S, mgf.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ro0 ro0Var = new ro0(this.K.c(this.T, null, false));
        ro0Var.b(cn.M(40.0f), true);
        ro0Var.K = 220;
        this.T.setBackground(ro0Var);
        wk8 N0 = N0();
        f81 f81Var2 = this.U;
        if (f81Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            aj4 aj4Var = N0.e;
            f81Var2.i((CharSequence) aj4Var.b, false, true);
            this.U.g((SpannableStringBuilder) aj4Var.c, false);
        }
        if6Var.addView(this.T, mgf.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.P = frameLayout4;
        if6Var.addView(frameLayout4, mgf.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            nm4 nm4Var = new nm4(context);
            this.Q = nm4Var;
            if (z) {
                i = 2131752361;
            } else {
                i = 2131743192;
            }
            String M0 = xo6.M0(i, null);
            if (z) {
                i2 = 2131752362;
            } else {
                i2 = 2131743193;
            }
            nm4Var.setTabs(M0, xo6.M0(i2, null));
            this.Q.r = new bk8(this, (byte) 0);
            S0();
            this.P.addView(this.Q, mgf.e(-1, 40, 17));
        } else {
            p5b p5bVar = new p5b(context);
            this.R = p5bVar;
            p5bVar.l(xo6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            n9c.W(this.R, l8c.u8, getResourceProvider());
            this.R.setTypeface(cn.o());
            this.P.addView(this.R, mgf.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        gk8 gk8Var2 = this.e;
        if (gk8Var2 != null) {
            gk8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                cn.o3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i3 = l8c.o8;
        n9c.R(imageView2, l8c.d0(getThemedColor(i3), 1, -1), null, n9c.M(i3), getResourceProvider());
        this.N.setImageResource(2131231249);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final dl8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dl8 dl8Var = this.b;
                switch (b) {
                    case 0:
                        dl8Var.J0();
                        return;
                    case 1:
                        if (dl8Var.onBackPressed(true)) {
                            dl8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        dl8 dl8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) dl8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        dl8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        dl8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        dl8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        kk1 kk1Var = new kk1(dl8Var2, dl8Var2.getParentActivity(), canvas, (dl8Var2.O.getMeasuredWidth() / 2.0f) + f, (dl8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        dl8Var2.b0 = kk1Var;
                        kk1Var.setOnTouchListener(new x72((byte) 13));
                        dl8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        dl8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new lk1(dl8Var2, (byte) 1));
                        dl8Var2.d0.addListener(new o58(dl8Var2, (byte) 7));
                        dl8Var2.d0.setDuration(400L);
                        dl8Var2.d0.setInterpolator(zz3.e);
                        dl8Var2.d0.start();
                        frameLayout22.addView(dl8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new x28(dl8Var2, (byte) 21));
                        return;
                }
            }
        });
        anf.a(this.N);
        this.P.addView(this.N, mgf.e(54, 54, 19));
        vj9 vj9Var = new vj9(2131624252, cn.M(28.0f), cn.M(28.0f), true, null);
        this.X = vj9Var;
        vj9Var.h = true;
        if (!this.W) {
            vj9Var.L(0);
            this.X.I(0);
        } else {
            vj9Var.I(35);
            this.X.L(36);
        }
        this.X.d0 = true;
        int v0 = l8c.v0(null, l8c.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        n9c.R(this.O, l8c.d0(getThemedColor(i3), 1, -1), null, n9c.M(i3), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final dl8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dl8 dl8Var = this.b;
                switch (b) {
                    case 0:
                        dl8Var.J0();
                        return;
                    case 1:
                        if (dl8Var.onBackPressed(true)) {
                            dl8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        dl8 dl8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) dl8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        dl8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        dl8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        dl8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        kk1 kk1Var = new kk1(dl8Var2, dl8Var2.getParentActivity(), canvas, (dl8Var2.O.getMeasuredWidth() / 2.0f) + f, (dl8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        dl8Var2.b0 = kk1Var;
                        kk1Var.setOnTouchListener(new x72((byte) 13));
                        dl8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        dl8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new lk1(dl8Var2, (byte) 1));
                        dl8Var2.d0.addListener(new o58(dl8Var2, (byte) 7));
                        dl8Var2.d0.setDuration(400L);
                        dl8Var2.d0.setInterpolator(zz3.e);
                        dl8Var2.d0.start();
                        frameLayout22.addView(dl8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new x28(dl8Var2, (byte) 21));
                        return;
                }
            }
        });
        this.P.addView(this.O, mgf.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        gk8 gk8Var3 = this.e;
        gk8Var3.getClass();
        gk8Var3.a = l8c.u0(l8c.U6, gk8Var3.b);
        gk8Var3.a();
        gk8Var3.invalidate();
        K0();
        L0();
        View view = this.fragmentView;
        fk8 fk8Var = new fk8(this, (byte) 0);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(view, fk8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == j38.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == j38.M3) {
                this.h.d();
                this.n.d();
            } else if (i == j38.L3) {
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
    public final f04 getEdgeToEdgeSupportMode() {
        return f04.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return qnf.a(new m30(this, (byte) 12), l8c.X5, l8c.A6, l8c.t6, l8c.c6, l8c.U6, l8c.v6, l8c.j7, l8c.Z5, l8c.a6, l8c.I6, l8c.J6, l8c.K6, l8c.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        gk8 gk8Var = this.e;
        if (gk8Var == null) {
            return super.isLightStatusBar();
        }
        if (or2.h(gk8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131752359;
                } else {
                    i = 2131743191;
                }
                String M0 = xo6.M0(i, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                if (z2) {
                    i2 = 2131752358;
                } else {
                    i2 = 2131743190;
                }
                efVar.X = xo6.M0(i2, null);
                alertDialog$Builder.g(xo6.M0(2131751292, null), new fk8(this, (byte) 1));
                alertDialog$Builder.j(xo6.M0(2131754169, null), new fk8(this, (byte) 2));
                showDialog(efVar);
                n9c.X((TextView) efVar.d(-2), l8c.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.o5);
        getNotificationCenter().n(this, j38.M3);
        getNotificationCenter().n(this, j38.L3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                R0();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(h8c h8cVar) {
        this.s = h8cVar;
    }
}
