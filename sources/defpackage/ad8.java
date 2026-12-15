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
public final class ad8 extends e implements qv7 {
    public final l55 E;
    public final tm0 F;
    public final l55 G;
    public final tm0 H;
    public e I;
    public rs1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public uh4 N;
    public yva O;
    public FrameLayout P;
    public FrameLayout Q;
    public o61 R;
    public tc8 S;
    public boolean T;
    public gb9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public si1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final x6b b;
    public boolean b0;
    public final x6b c;
    public xw5 c0;
    public v86 d;
    public final th9 d0;
    public cc8 e;
    public final th9 e0;
    public final int f;
    public tc8 h;
    public tc8 n;
    public boolean r;
    public cyb s;
    public final SparseIntArray w;
    public final ca7 x;
    public final ca7 y;

    public ad8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = gyb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = xw5.e;
        th9 th9Var = new th9(0, false);
        this.d0 = th9Var;
        th9 th9Var2 = new th9(0, false);
        this.e0 = th9Var2;
        l55 l55Var = new l55();
        this.E = l55Var;
        tm0 tm0Var = new tm0(l55Var, l55Var, l55Var);
        this.F = tm0Var;
        l55 l55Var2 = new l55();
        this.G = l55Var2;
        tm0 tm0Var2 = new tm0(l55Var2, l55Var2, l55Var2);
        this.H = tm0Var2;
        tm0Var.g = th9Var;
        tm0Var.f = th9Var2;
        tm0Var2.g = th9Var;
        tm0Var2.f = th9Var2;
        this.a = false;
        g7b.v(this.currentAccount, false).U();
        x6b x6bVar = new x6b(this.currentAccount, 0L, false);
        this.b = x6bVar;
        x6bVar.g(8, false);
        x6bVar.a();
        x6b x6bVar2 = new x6b(this.currentAccount, 0L, false);
        this.c = x6bVar2;
        x6bVar2.g(8, false);
        x6bVar2.f = true;
        x6bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new ca7(0, false, false, this.resourceProvider);
        this.y = new ca7(0, false, true, this.resourceProvider);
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
        return gyb.a(0.5f, f, i);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad8.B0():void");
    }

    public final void C0() {
        jk jkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new ut8((e) this, 23, true));
            return;
        }
        tc8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        tc8 tc8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (G0 == tc8Var) {
                tc8Var = this.n;
            }
            tc8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
            xb8 xb8Var = new xb8(this, (byte) 1);
            long e = ilc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                jkVar = jk.b;
            } else {
                jkVar = jk.a;
            }
            g7b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new zb8(this, jkVar, tL_starGiftUnique2, e, xb8Var));
            return;
        }
        if (G0 == tc8Var) {
            tc8Var = this.n;
        }
        if (tc8Var.J != null) {
            tc8Var.c();
        }
        B0();
        finishFragment();
        J0();
    }

    public final void D0() {
        this.E.a(getThemedColor(gyb.X5));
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
        if (bm.B(getThemedColor(gyb.X5)) > 0.72d) {
            themedColor = hp2.f(0.085f, getThemedColor(gyb.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(gyb.U6);
        }
        this.d.setBackgroundColor(themedColor);
        l55 l55Var = this.G;
        if (l55Var.b != themedColor) {
            l55Var.a(themedColor);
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

    public final tc8 G0() {
        rs1 rs1Var = this.J;
        if (rs1Var != null && rs1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void H0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, xb8 xb8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        x3b x3bVar = new x3b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        z3b z3bVar = new z3b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, x3bVar, this.currentAccount, j, g37.m(tL_starGiftUnique.num, ',', sb), false, new ac8(this, zArr, tL_starGiftUnique, j, xb8Var, (byte) 0));
        z3bVar.h.setOnDismissListener(new bg(zArr, xb8Var, (byte) 13));
        z3bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, xb8 xb8Var, x3b x3bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        g7b.u(this.currentAccount, x3bVar.a).f(x3bVar.b, tL_starGiftUnique, j, null, true, new eh7(u11Var, xb8Var, (byte) 7));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad8.J0():void");
    }

    public final void K0() {
        yva yvaVar = this.O;
        if (yvaVar != null) {
            yvaVar.setTextColor(getThemedColor(gyb.u8));
        }
        this.h.g();
        this.n.g();
        cc8 cc8Var = this.e;
        if (cc8Var != null) {
            cc8Var.a = gyb.u0(gyb.U6, cc8Var.b);
            cc8Var.a();
            cc8Var.invalidate();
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
                float a = q4f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                uh4 uh4Var = this.N;
                int f = hp2.f(a, tabsViewBackgroundColor, getThemedColor(gyb.X5));
                int f2 = hp2.f(a, -1, getThemedColor(gyb.U6));
                int f3 = hp2.f(a, -1, getThemedColor(gyb.t6));
                int f4 = hp2.f(a, tabsViewBackgroundColor, getThemedColor(gyb.A6));
                uh4Var.a.setColor(f);
                uh4Var.b.setColor(f2);
                uh4Var.d = f3;
                uh4Var.e = f4;
                uh4Var.invalidate();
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
        v86 v86Var = new v86((byte) 6, context, this);
        this.d = v86Var;
        this.fragmentView = v86Var;
        this.h = new tc8(this, context, 1);
        this.n = new tc8(this, context, 0);
        cc8 cc8Var = new cc8(this, context, this.resourceProvider);
        this.e = cc8Var;
        cc8Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, l3f.e(-1, -2, 55));
        rs1 rs1Var = new rs1((byte) 5, context, this);
        this.J = rs1Var;
        rs1Var.setAdapter(new yo2(this, (byte) 4));
        v86Var.addView(this.J, l3f.e(-1, -1, 119));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        this.R = o61Var;
        o61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ad8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ad8 ad8Var = this.b;
                switch (b) {
                    case 0:
                        ad8Var.C0();
                        return;
                    case 1:
                        if (ad8Var.onBackPressed(true)) {
                            ad8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ad8 ad8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) ad8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ad8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        ad8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ad8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(ad8Var2, ad8Var2.getParentActivity(), canvas, (ad8Var2.L.getMeasuredWidth() / 2.0f) + f, (ad8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ad8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        ad8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ad8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(ad8Var2, (byte) 1));
                        ad8Var2.a0.addListener(new e48(ad8Var2, (byte) 5));
                        ad8Var2.a0.setDuration(400L);
                        ad8Var2.a0.setInterpolator(ew3.e);
                        ad8Var2.a0.start();
                        frameLayout2.addView(ad8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j28(ad8Var2, (byte) 14));
                        return;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, l3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        rm0 c = this.F.c(frameLayout2, null, false);
        c.q(u4e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        v9f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, l3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(this.H.c(this.Q, null, false));
        an0Var.b(bm.M(40.0f), true);
        an0Var.H = 220;
        this.Q.setBackground(an0Var);
        tc8 G0 = G0();
        o61 o61Var2 = this.R;
        if (o61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            rq4 rq4Var = G0.e;
            o61Var2.i((CharSequence) rq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) rq4Var.c, false);
        }
        v86Var.addView(this.Q, l3f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        v86Var.addView(frameLayout4, l3f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            uh4 uh4Var = new uh4(context);
            this.N = uh4Var;
            if (z) {
                i = 2131752396;
            } else {
                i = 2131743304;
            }
            String M0 = ki6.M0(i, null);
            if (z) {
                i2 = 2131752397;
            } else {
                i2 = 2131743305;
            }
            uh4Var.setTabs(M0, ki6.M0(i2, null));
            this.N.r = new xb8(this, (byte) 0);
            L0();
            this.M.addView(this.N, l3f.e(-1, 40, 17));
        } else {
            yva yvaVar = new yva(context);
            this.O = yvaVar;
            yvaVar.l(ki6.M0(2131752395, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            izb.W(this.O, gyb.u8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, l3f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        cc8 cc8Var2 = this.e;
        if (cc8Var2 != null) {
            cc8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = gyb.o8;
        izb.R(imageView2, gyb.c0(getThemedColor(i3), 1, -1), null, izb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final ad8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ad8 ad8Var = this.b;
                switch (b) {
                    case 0:
                        ad8Var.C0();
                        return;
                    case 1:
                        if (ad8Var.onBackPressed(true)) {
                            ad8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ad8 ad8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ad8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ad8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ad8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ad8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(ad8Var2, ad8Var2.getParentActivity(), canvas, (ad8Var2.L.getMeasuredWidth() / 2.0f) + f, (ad8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ad8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        ad8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ad8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(ad8Var2, (byte) 1));
                        ad8Var2.a0.addListener(new e48(ad8Var2, (byte) 5));
                        ad8Var2.a0.setDuration(400L);
                        ad8Var2.a0.setInterpolator(ew3.e);
                        ad8Var2.a0.start();
                        frameLayout22.addView(ad8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j28(ad8Var2, (byte) 14));
                        return;
                }
            }
        });
        v9f.a(this.K);
        this.M.addView(this.K, l3f.e(54, 54, 19));
        gb9 gb9Var = new gb9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = gb9Var;
        gb9Var.h = true;
        if (!this.T) {
            gb9Var.L(0);
            this.U.I(0);
        } else {
            gb9Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int v0 = gyb.v0(null, gyb.D9, false);
        this.U.M(v0, "Sunny");
        this.U.M(v0, "Path 6");
        this.U.M(v0, "Path");
        this.U.M(v0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        izb.R(this.L, gyb.c0(getThemedColor(i3), 1, -1), null, izb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final ad8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ad8 ad8Var = this.b;
                switch (b) {
                    case 0:
                        ad8Var.C0();
                        return;
                    case 1:
                        if (ad8Var.onBackPressed(true)) {
                            ad8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ad8 ad8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ad8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ad8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ad8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ad8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(ad8Var2, ad8Var2.getParentActivity(), canvas, (ad8Var2.L.getMeasuredWidth() / 2.0f) + f, (ad8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ad8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        ad8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ad8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(ad8Var2, (byte) 1));
                        ad8Var2.a0.addListener(new e48(ad8Var2, (byte) 5));
                        ad8Var2.a0.setDuration(400L);
                        ad8Var2.a0.setInterpolator(ew3.e);
                        ad8Var2.a0.start();
                        frameLayout22.addView(ad8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j28(ad8Var2, (byte) 14));
                        return;
                }
            }
        });
        this.M.addView(this.L, l3f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        cc8 cc8Var3 = this.e;
        cc8Var3.getClass();
        cc8Var3.a = gyb.u0(gyb.U6, cc8Var3.b);
        cc8Var3.a();
        cc8Var3.invalidate();
        D0();
        E0();
        View view = this.fragmentView;
        bc8 bc8Var = new bc8(this, (byte) 0);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(view, bc8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == uv7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == uv7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == uv7.I3) {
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
    public final kw3 getEdgeToEdgeSupportMode() {
        return kw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return naf.a(new b20(this, (byte) 12), gyb.X5, gyb.A6, gyb.t6, gyb.c6, gyb.U6, gyb.v6, gyb.j7, gyb.Z5, gyb.a6, gyb.I6, gyb.J6, gyb.K6, gyb.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        cc8 cc8Var = this.e;
        if (cc8Var == null) {
            return super.isLightStatusBar();
        }
        if (hp2.h(cc8Var.getColor()) > 0.699999988079071d) {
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
                String M0 = ki6.M0(i, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (z2) {
                    i2 = 2131752393;
                } else {
                    i2 = 2131743302;
                }
                deVar.U = ki6.M0(i2, null);
                alertDialog$Builder.g(ki6.M0(2131751328, null), new bc8(this, (byte) 1));
                alertDialog$Builder.j(ki6.M0(2131754201, null), new bc8(this, (byte) 2));
                showDialog(deVar);
                izb.X((TextView) deVar.d(-2), gyb.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, uv7.k5);
        getNotificationCenter().n(this, uv7.J3);
        getNotificationCenter().n(this, uv7.I3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                K0();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(cyb cybVar) {
        this.s = cybVar;
    }
}
