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
public final class uc8 extends e implements kv7 {
    public final g55 E;
    public final tm0 F;
    public final g55 G;
    public final tm0 H;
    public e I;
    public rs1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public rh4 N;
    public sva O;
    public FrameLayout P;
    public FrameLayout Q;
    public o61 R;
    public nc8 S;
    public boolean T;
    public ab9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public si1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final r6b b;
    public boolean b0;
    public final r6b c;
    public sw5 c0;
    public q86 d;
    public final nh9 d0;
    public wb8 e;
    public final nh9 e0;
    public final int f;
    public nc8 h;
    public nc8 n;
    public boolean r;
    public rxb s;
    public final SparseIntArray w;
    public final w97 x;
    public final w97 y;

    public uc8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = vxb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = sw5.e;
        nh9 nh9Var = new nh9(0, false);
        this.d0 = nh9Var;
        nh9 nh9Var2 = new nh9(0, false);
        this.e0 = nh9Var2;
        g55 g55Var = new g55();
        this.E = g55Var;
        tm0 tm0Var = new tm0(g55Var, g55Var, g55Var);
        this.F = tm0Var;
        g55 g55Var2 = new g55();
        this.G = g55Var2;
        tm0 tm0Var2 = new tm0(g55Var2, g55Var2, g55Var2);
        this.H = tm0Var2;
        tm0Var.g = nh9Var;
        tm0Var.f = nh9Var2;
        tm0Var2.g = nh9Var;
        tm0Var2.f = nh9Var2;
        this.a = false;
        a7b.v(this.currentAccount, false).U();
        r6b r6bVar = new r6b(this.currentAccount, 0L, false);
        this.b = r6bVar;
        r6bVar.g(8, false);
        r6bVar.a();
        r6b r6bVar2 = new r6b(this.currentAccount, 0L, false);
        this.c = r6bVar2;
        r6bVar2.g(8, false);
        r6bVar2.f = true;
        r6bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new w97(0, false, false, this.resourceProvider);
        this.y = new w97(0, false, true, this.resourceProvider);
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
        return vxb.a(0.5f, f, i);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc8.B0():void");
    }

    public final void C0() {
        jk jkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new ot8((e) this, 23, true));
            return;
        }
        nc8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        nc8 nc8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (G0 == nc8Var) {
                nc8Var = this.n;
            }
            nc8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
            rb8 rb8Var = new rb8(this, (byte) 1);
            long e = wkc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                jkVar = jk.b;
            } else {
                jkVar = jk.a;
            }
            a7b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new tb8(this, jkVar, tL_starGiftUnique2, e, rb8Var));
            return;
        }
        if (G0 == nc8Var) {
            nc8Var = this.n;
        }
        if (nc8Var.J != null) {
            nc8Var.c();
        }
        B0();
        finishFragment();
        J0();
    }

    public final void D0() {
        this.E.a(getThemedColor(vxb.X5));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((rm0) this.P.getBackground()).updateColors();
        E0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((rm0) it.next()).updateColors();
        }
    }

    public final void E0() {
        int themedColor;
        if (bm.B(getThemedColor(vxb.X5)) > 0.72d) {
            themedColor = hp2.f(0.085f, getThemedColor(vxb.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(vxb.U6);
        }
        this.d.setBackgroundColor(themedColor);
        g55 g55Var = this.G;
        if (g55Var.b != themedColor) {
            g55Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((rm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final nc8 G0() {
        rs1 rs1Var = this.J;
        if (rs1Var != null && rs1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void H0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, rb8 rb8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        r3b r3bVar = new r3b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        t3b t3bVar = new t3b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, r3bVar, this.currentAccount, j, a37.m(tL_starGiftUnique.num, ',', sb), false, new ub8(this, zArr, tL_starGiftUnique, j, rb8Var, (byte) 0));
        t3bVar.h.setOnDismissListener(new bg(zArr, rb8Var, (byte) 13));
        t3bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, rb8 rb8Var, r3b r3bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        a7b.u(this.currentAccount, r3bVar.a).f(r3bVar.b, tL_starGiftUnique, j, null, true, new yg7(u11Var, rb8Var, (byte) 7));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc8.J0():void");
    }

    public final void K0() {
        sva svaVar = this.O;
        if (svaVar != null) {
            svaVar.setTextColor(getThemedColor(vxb.u8));
        }
        this.h.g();
        this.n.g();
        wb8 wb8Var = this.e;
        if (wb8Var != null) {
            wb8Var.a = vxb.u0(vxb.U6, wb8Var.b);
            wb8Var.a();
            wb8Var.invalidate();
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
                rs1 rs1Var = this.J;
                if (rs1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = rs1Var.getPositionAnimated();
                }
                float a = c4f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                rh4 rh4Var = this.N;
                int f = hp2.f(a, tabsViewBackgroundColor, getThemedColor(vxb.X5));
                int f2 = hp2.f(a, -1, getThemedColor(vxb.U6));
                int f3 = hp2.f(a, -1, getThemedColor(vxb.t6));
                int f4 = hp2.f(a, tabsViewBackgroundColor, getThemedColor(vxb.A6));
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
        q86 q86Var = new q86((byte) 6, context, this);
        this.d = q86Var;
        this.fragmentView = q86Var;
        this.h = new nc8(this, context, 1);
        this.n = new nc8(this, context, 0);
        wb8 wb8Var = new wb8(this, context, this.resourceProvider);
        this.e = wb8Var;
        wb8Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, x2f.e(-1, -2, 55));
        rs1 rs1Var = new rs1((byte) 5, context, this);
        this.J = rs1Var;
        rs1Var.setAdapter(new yo2(this, (byte) 4));
        q86Var.addView(this.J, x2f.e(-1, -1, 119));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        this.R = o61Var;
        o61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final uc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uc8 uc8Var = this.b;
                switch (b) {
                    case 0:
                        uc8Var.C0();
                        return;
                    case 1:
                        if (uc8Var.onBackPressed(true)) {
                            uc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        uc8 uc8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) uc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        uc8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        uc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.L.getMeasuredWidth() / 2.0f) + f, (uc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        uc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(uc8Var2, (byte) 1));
                        uc8Var2.a0.addListener(new x38(uc8Var2, (byte) 5));
                        uc8Var2.a0.setDuration(400L);
                        uc8Var2.a0.setInterpolator(bw3.e);
                        uc8Var2.a0.start();
                        frameLayout2.addView(uc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new e38(uc8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, x2f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        rm0 c = this.F.c(frameLayout2, null, false);
        c.q(g4e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        h9f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, x2f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(this.H.c(this.Q, null, false));
        an0Var.b(bm.M(40.0f), true);
        an0Var.H = 220;
        this.Q.setBackground(an0Var);
        nc8 G0 = G0();
        o61 o61Var2 = this.R;
        if (o61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            oq4 oq4Var = G0.e;
            o61Var2.i((CharSequence) oq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) oq4Var.c, false);
        }
        q86Var.addView(this.Q, x2f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        q86Var.addView(frameLayout4, x2f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            rh4 rh4Var = new rh4(context);
            this.N = rh4Var;
            if (z) {
                i = 2131752396;
            } else {
                i = 2131743304;
            }
            String M0 = fi6.M0(i, null);
            if (z) {
                i2 = 2131752397;
            } else {
                i2 = 2131743305;
            }
            rh4Var.setTabs(M0, fi6.M0(i2, null));
            this.N.r = new rb8(this, (byte) 0);
            L0();
            this.M.addView(this.N, x2f.e(-1, 40, 17));
        } else {
            sva svaVar = new sva(context);
            this.O = svaVar;
            svaVar.l(fi6.M0(2131752395, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            xyb.W(this.O, vxb.u8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, x2f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        wb8 wb8Var2 = this.e;
        if (wb8Var2 != null) {
            wb8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = vxb.o8;
        xyb.R(imageView2, vxb.c0(getThemedColor(i3), 1, -1), null, xyb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final uc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uc8 uc8Var = this.b;
                switch (b) {
                    case 0:
                        uc8Var.C0();
                        return;
                    case 1:
                        if (uc8Var.onBackPressed(true)) {
                            uc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        uc8 uc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) uc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        uc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        uc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.L.getMeasuredWidth() / 2.0f) + f, (uc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        uc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(uc8Var2, (byte) 1));
                        uc8Var2.a0.addListener(new x38(uc8Var2, (byte) 5));
                        uc8Var2.a0.setDuration(400L);
                        uc8Var2.a0.setInterpolator(bw3.e);
                        uc8Var2.a0.start();
                        frameLayout22.addView(uc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new e38(uc8Var2, (byte) 13));
                        return;
                }
            }
        });
        h9f.a(this.K);
        this.M.addView(this.K, x2f.e(54, 54, 19));
        ab9 ab9Var = new ab9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = ab9Var;
        ab9Var.h = true;
        if (!this.T) {
            ab9Var.L(0);
            this.U.I(0);
        } else {
            ab9Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int v0 = vxb.v0(null, vxb.D9, false);
        this.U.M(v0, "Sunny");
        this.U.M(v0, "Path 6");
        this.U.M(v0, "Path");
        this.U.M(v0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        xyb.R(this.L, vxb.c0(getThemedColor(i3), 1, -1), null, xyb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final uc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uc8 uc8Var = this.b;
                switch (b) {
                    case 0:
                        uc8Var.C0();
                        return;
                    case 1:
                        if (uc8Var.onBackPressed(true)) {
                            uc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        uc8 uc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) uc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        uc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        uc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.L.getMeasuredWidth() / 2.0f) + f, (uc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        uc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(uc8Var2, (byte) 1));
                        uc8Var2.a0.addListener(new x38(uc8Var2, (byte) 5));
                        uc8Var2.a0.setDuration(400L);
                        uc8Var2.a0.setInterpolator(bw3.e);
                        uc8Var2.a0.start();
                        frameLayout22.addView(uc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new e38(uc8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.M.addView(this.L, x2f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        wb8 wb8Var3 = this.e;
        wb8Var3.getClass();
        wb8Var3.a = vxb.u0(vxb.U6, wb8Var3.b);
        wb8Var3.a();
        wb8Var3.invalidate();
        D0();
        E0();
        View view = this.fragmentView;
        vb8 vb8Var = new vb8(this, (byte) 0);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(view, vb8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ov7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ov7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == ov7.I3) {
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
    public final hw3 getEdgeToEdgeSupportMode() {
        return hw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return z9f.a(new b20(this, (byte) 12), vxb.X5, vxb.A6, vxb.t6, vxb.c6, vxb.U6, vxb.v6, vxb.j7, vxb.Z5, vxb.a6, vxb.I6, vxb.J6, vxb.K6, vxb.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        wb8 wb8Var = this.e;
        if (wb8Var == null) {
            return super.isLightStatusBar();
        }
        if (hp2.h(wb8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131743303;
                }
                String M0 = fi6.M0(i, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (z2) {
                    i2 = 2131752393;
                } else {
                    i2 = 2131743302;
                }
                deVar.U = fi6.M0(i2, null);
                alertDialog$Builder.g(fi6.M0(2131751328, null), new vb8(this, (byte) 1));
                alertDialog$Builder.j(fi6.M0(2131754201, null), new vb8(this, (byte) 2));
                showDialog(deVar);
                xyb.X((TextView) deVar.d(-2), vxb.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ov7.k5);
        getNotificationCenter().n(this, ov7.J3);
        getNotificationCenter().n(this, ov7.I3);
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
    public final void setResourceProvider(rxb rxbVar) {
        this.s = rxbVar;
    }
}
