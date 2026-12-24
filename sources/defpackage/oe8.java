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
public final class oe8 extends e implements tw7 {
    public final u55 E;
    public final sm0 F;
    public final u55 G;
    public final sm0 H;
    public e I;
    public ks1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public rh4 N;
    public xxa O;
    public FrameLayout P;
    public FrameLayout Q;
    public l61 R;
    public he8 S;
    public boolean T;
    public cd9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public pi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final r8b b;
    public boolean b0;
    public final r8b c;
    public hx5 c0;
    public bm6 d;
    public final oj9 d0;
    public rd8 e;
    public final oj9 e0;
    public final int f;
    public he8 h;
    public he8 n;
    public boolean r;
    public k0c s;
    public final SparseIntArray w;
    public final eb7 x;
    public final eb7 y;

    public oe8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = p0c.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = hx5.e;
        oj9 oj9Var = new oj9(0, false);
        this.d0 = oj9Var;
        oj9 oj9Var2 = new oj9(0, false);
        this.e0 = oj9Var2;
        u55 u55Var = new u55();
        this.E = u55Var;
        sm0 sm0Var = new sm0(u55Var, u55Var, u55Var);
        this.F = sm0Var;
        u55 u55Var2 = new u55();
        this.G = u55Var2;
        sm0 sm0Var2 = new sm0(u55Var2, u55Var2, u55Var2);
        this.H = sm0Var2;
        sm0Var.g = oj9Var;
        sm0Var.f = oj9Var2;
        sm0Var2.g = oj9Var;
        sm0Var2.f = oj9Var2;
        this.a = false;
        a9b.v(this.currentAccount, false).U();
        r8b r8bVar = new r8b(this.currentAccount, 0L, false);
        this.b = r8bVar;
        r8bVar.g(8, false);
        r8bVar.a();
        r8b r8bVar2 = new r8b(this.currentAccount, 0L, false);
        this.c = r8bVar2;
        r8bVar2.g(8, false);
        r8bVar2.f = true;
        r8bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new eb7(0, false, false, this.resourceProvider);
        this.y = new eb7(0, false, true, this.resourceProvider);
    }

    public static int A0(int i) {
        boolean z;
        float f;
        if (bm.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return p0c.a(0.5f, f, i);
    }

    public static boolean F0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe8.B0():void");
    }

    public final void C0() {
        jk jkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new lv8((e) this, 23, true));
            return;
        }
        he8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        he8 he8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (G0 == he8Var) {
                he8Var = this.n;
            }
            he8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
            md8 md8Var = new md8(this, (byte) 1);
            long e = znc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                jkVar = jk.b;
            } else {
                jkVar = jk.a;
            }
            a9b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new od8(this, jkVar, tL_starGiftUnique2, e, md8Var));
            return;
        }
        if (G0 == he8Var) {
            he8Var = this.n;
        }
        if (he8Var.J != null) {
            he8Var.c();
        }
        B0();
        finishFragment();
        J0();
    }

    public final void D0() {
        this.E.a(getThemedColor(p0c.X5));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((qm0) this.P.getBackground()).updateColors();
        E0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((qm0) it.next()).updateColors();
        }
    }

    public final void E0() {
        int themedColor;
        if (bm.B(getThemedColor(p0c.X5)) > 0.72d) {
            themedColor = fp2.f(0.085f, getThemedColor(p0c.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(p0c.U6);
        }
        this.d.setBackgroundColor(themedColor);
        u55 u55Var = this.G;
        if (u55Var.b != themedColor) {
            u55Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((qm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final he8 G0() {
        ks1 ks1Var = this.J;
        if (ks1Var != null && ks1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void H0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, md8 md8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        r5b r5bVar = new r5b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        t5b t5bVar = new t5b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, r5bVar, this.currentAccount, j, j47.m(tL_starGiftUnique.num, ',', sb), false, new pd8(this, zArr, tL_starGiftUnique, j, md8Var, (byte) 0));
        t5bVar.h.setOnDismissListener(new bg(zArr, md8Var, (byte) 13));
        t5bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, md8 md8Var, r5b r5bVar, r11 r11Var) {
        zArr[0] = true;
        r11Var.d();
        a9b.u(this.currentAccount, r5bVar.a).f(r5bVar.b, tL_starGiftUnique, j, null, true, new ji7(r11Var, md8Var, (byte) 7));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe8.J0():void");
    }

    public final void K0() {
        xxa xxaVar = this.O;
        if (xxaVar != null) {
            xxaVar.setTextColor(getThemedColor(p0c.u8));
        }
        this.h.g();
        this.n.g();
        rd8 rd8Var = this.e;
        if (rd8Var != null) {
            rd8Var.a = p0c.u0(p0c.U6, rd8Var.b);
            rd8Var.a();
            rd8Var.invalidate();
        }
        L0();
        D0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void L0() {
        float positionAnimated;
        if (this.e != null) {
            E0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                ks1 ks1Var = this.J;
                if (ks1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = ks1Var.getPositionAnimated();
                }
                float a = t7f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                rh4 rh4Var = this.N;
                int f = fp2.f(a, tabsViewBackgroundColor, getThemedColor(p0c.X5));
                int f2 = fp2.f(a, -1, getThemedColor(p0c.U6));
                int f3 = fp2.f(a, -1, getThemedColor(p0c.t6));
                int f4 = fp2.f(a, tabsViewBackgroundColor, getThemedColor(p0c.A6));
                rh4Var.a.setColor(f);
                rh4Var.b.setColor(f2);
                rh4Var.d = f3;
                rh4Var.e = f4;
                rh4Var.invalidate();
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
        bm6 bm6Var = new bm6((byte) 5, context, this);
        this.d = bm6Var;
        this.fragmentView = bm6Var;
        this.h = new he8(this, context, 1);
        this.n = new he8(this, context, 0);
        rd8 rd8Var = new rd8(this, context, this.resourceProvider);
        this.e = rd8Var;
        rd8Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, n6f.e(-1, -2, 55));
        ks1 ks1Var = new ks1((byte) 5, context, this);
        this.J = ks1Var;
        ks1Var.setAdapter(new wo2(this, (byte) 4));
        bm6Var.addView(this.J, n6f.e(-1, -1, 119));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        this.R = l61Var;
        l61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final oe8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oe8 oe8Var = this.b;
                switch (b) {
                    case 0:
                        oe8Var.C0();
                        return;
                    case 1:
                        if (oe8Var.onBackPressed(true)) {
                            oe8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        oe8 oe8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) oe8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        oe8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        oe8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        oe8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(oe8Var2, oe8Var2.getParentActivity(), canvas, (oe8Var2.L.getMeasuredWidth() / 2.0f) + f, (oe8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        oe8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new s52((byte) 13));
                        oe8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        oe8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(oe8Var2, (byte) 1));
                        oe8Var2.a0.addListener(new t58(oe8Var2, (byte) 5));
                        oe8Var2.a0.setDuration(400L);
                        oe8Var2.a0.setInterpolator(fw3.e);
                        oe8Var2.a0.start();
                        frameLayout2.addView(oe8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.g3(new a58(oe8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, n6f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        qm0 c = this.F.c(frameLayout2, null, false);
        c.q(v7e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        bdf.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, n6f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ym0 ym0Var = new ym0(this.H.c(this.Q, null, false));
        ym0Var.b(bm.M(40.0f), true);
        ym0Var.H = 220;
        this.Q.setBackground(ym0Var);
        he8 G0 = G0();
        l61 l61Var2 = this.R;
        if (l61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            fn4 fn4Var = G0.e;
            l61Var2.i((CharSequence) fn4Var.b, false, true);
            this.R.g((SpannableStringBuilder) fn4Var.c, false);
        }
        bm6Var.addView(this.Q, n6f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        bm6Var.addView(frameLayout4, n6f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            rh4 rh4Var = new rh4(context);
            this.N = rh4Var;
            if (z) {
                i = 2131752393;
            } else {
                i = 2131743223;
            }
            String M0 = wi6.M0(i, null);
            if (z) {
                i2 = 2131752394;
            } else {
                i2 = 2131743224;
            }
            rh4Var.setTabs(M0, wi6.M0(i2, null));
            this.N.r = new md8(this, (byte) 0);
            L0();
            this.M.addView(this.N, n6f.e(-1, 40, 17));
        } else {
            xxa xxaVar = new xxa(context);
            this.O = xxaVar;
            xxaVar.l(wi6.M0(2131752392, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            r1c.W(this.O, p0c.u8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, n6f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        rd8 rd8Var2 = this.e;
        if (rd8Var2 != null) {
            rd8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.o3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = p0c.o8;
        r1c.R(imageView2, p0c.d0(getThemedColor(i3), 1, -1), null, r1c.M(i3), getResourceProvider());
        this.K.setImageResource(2131231248);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final oe8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oe8 oe8Var = this.b;
                switch (b) {
                    case 0:
                        oe8Var.C0();
                        return;
                    case 1:
                        if (oe8Var.onBackPressed(true)) {
                            oe8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        oe8 oe8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) oe8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        oe8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        oe8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        oe8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(oe8Var2, oe8Var2.getParentActivity(), canvas, (oe8Var2.L.getMeasuredWidth() / 2.0f) + f, (oe8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        oe8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new s52((byte) 13));
                        oe8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        oe8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(oe8Var2, (byte) 1));
                        oe8Var2.a0.addListener(new t58(oe8Var2, (byte) 5));
                        oe8Var2.a0.setDuration(400L);
                        oe8Var2.a0.setInterpolator(fw3.e);
                        oe8Var2.a0.start();
                        frameLayout22.addView(oe8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.g3(new a58(oe8Var2, (byte) 13));
                        return;
                }
            }
        });
        bdf.a(this.K);
        this.M.addView(this.K, n6f.e(54, 54, 19));
        cd9 cd9Var = new cd9(2131624239, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = cd9Var;
        cd9Var.h = true;
        if (!this.T) {
            cd9Var.L(0);
            this.U.I(0);
        } else {
            cd9Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int v0 = p0c.v0(null, p0c.D9, false);
        this.U.M(v0, "Sunny");
        this.U.M(v0, "Path 6");
        this.U.M(v0, "Path");
        this.U.M(v0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        r1c.R(this.L, p0c.d0(getThemedColor(i3), 1, -1), null, r1c.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final oe8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oe8 oe8Var = this.b;
                switch (b) {
                    case 0:
                        oe8Var.C0();
                        return;
                    case 1:
                        if (oe8Var.onBackPressed(true)) {
                            oe8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        oe8 oe8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) oe8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        oe8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        oe8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        oe8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(oe8Var2, oe8Var2.getParentActivity(), canvas, (oe8Var2.L.getMeasuredWidth() / 2.0f) + f, (oe8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        oe8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new s52((byte) 13));
                        oe8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        oe8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(oe8Var2, (byte) 1));
                        oe8Var2.a0.addListener(new t58(oe8Var2, (byte) 5));
                        oe8Var2.a0.setDuration(400L);
                        oe8Var2.a0.setInterpolator(fw3.e);
                        oe8Var2.a0.start();
                        frameLayout22.addView(oe8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.g3(new a58(oe8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.M.addView(this.L, n6f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        rd8 rd8Var3 = this.e;
        rd8Var3.getClass();
        rd8Var3.a = p0c.u0(p0c.U6, rd8Var3.b);
        rd8Var3.a();
        rd8Var3.invalidate();
        D0();
        E0();
        View view = this.fragmentView;
        qd8 qd8Var = new qd8(this, (byte) 0);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(view, qd8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == xw7.n5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == xw7.M3) {
                this.h.d();
                this.n.d();
            } else if (i == xw7.L3) {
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
    public final lw3 getEdgeToEdgeSupportMode() {
        return lw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return rdf.a(new b20(this, (byte) 12), p0c.X5, p0c.A6, p0c.t6, p0c.c6, p0c.U6, p0c.v6, p0c.j7, p0c.Z5, p0c.a6, p0c.I6, p0c.J6, p0c.K6, p0c.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        rd8 rd8Var = this.e;
        if (rd8Var == null) {
            return super.isLightStatusBar();
        }
        if (fp2.h(rd8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131752391;
                } else {
                    i = 2131743222;
                }
                String M0 = wi6.M0(i, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (z2) {
                    i2 = 2131752390;
                } else {
                    i2 = 2131743221;
                }
                deVar.U = wi6.M0(i2, null);
                alertDialog$Builder.g(wi6.M0(2131751325, null), new qd8(this, (byte) 1));
                alertDialog$Builder.j(wi6.M0(2131754201, null), new qd8(this, (byte) 2));
                showDialog(deVar);
                r1c.X((TextView) deVar.d(-2), p0c.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.n5);
        getNotificationCenter().n(this, xw7.M3);
        getNotificationCenter().n(this, xw7.L3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                K0();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(k0c k0cVar) {
        this.s = k0cVar;
    }
}
