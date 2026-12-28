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
public final class uc8 extends e implements uv7 {
    public final z65 H;
    public final kn0 I;
    public final z65 J;
    public final kn0 K;
    public e L;
    public ms1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public ni4 Q;
    public hua R;
    public FrameLayout S;
    public FrameLayout T;
    public v61 U;
    public mc8 V;
    public boolean W;
    public pa9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final f5b b;
    public ti1 b0;
    public final f5b c;
    public float c0;
    public sx5 d;
    public ValueAnimator d0;
    public vb8 e;
    public boolean e0;
    public final int f;
    public dx5 f0;
    public final wg9 g0;
    public mc8 h;
    public final wg9 h0;
    public mc8 n;
    public boolean r;
    public wie s;
    public final SparseIntArray w;
    public final x97 x;
    public final x97 y;

    public uc8() {
        super(null);
        this.f = nm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = aje.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = dx5.e;
        wg9 wg9Var = new wg9(0, false);
        this.g0 = wg9Var;
        wg9 wg9Var2 = new wg9(0, false);
        this.h0 = wg9Var2;
        z65 z65Var = new z65();
        this.H = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.I = kn0Var;
        z65 z65Var2 = new z65();
        this.J = z65Var2;
        kn0 kn0Var2 = new kn0(z65Var2, z65Var2, z65Var2);
        this.K = kn0Var2;
        kn0Var.g = wg9Var;
        kn0Var.f = wg9Var2;
        kn0Var2.g = wg9Var;
        kn0Var2.f = wg9Var2;
        this.a = false;
        o5b.v(this.currentAccount, false).U();
        f5b f5bVar = new f5b(this.currentAccount, 0L, false);
        this.b = f5bVar;
        f5bVar.g(8, false);
        f5bVar.a();
        f5b f5bVar2 = new f5b(this.currentAccount, 0L, false);
        this.c = f5bVar2;
        f5bVar2.g(8, false);
        f5bVar2.f = true;
        f5bVar2.a();
        this.resourceProvider = new ve(this, (byte) 3);
        this.x = new x97(0, false, false, this.resourceProvider);
        this.y = new x97(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        boolean z;
        float f;
        if (nm.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return aje.a(0.5f, f, i);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc8.I0():void");
    }

    public final void J0() {
        vk vkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new lt8((e) this, 23, true));
            return;
        }
        mc8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        mc8 mc8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (N0 == mc8Var) {
                mc8Var = this.n;
            }
            mc8Var.c();
            this.r = true;
            this.U.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
            qb8 qb8Var = new qb8(this, (byte) 1);
            long e = b6f.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                vkVar = vk.b;
            } else {
                vkVar = vk.a;
            }
            o5b.u(this.currentAccount, vkVar).E(tL_starGiftUnique2, e, null, true, new sb8(this, vkVar, tL_starGiftUnique2, e, qb8Var));
            return;
        }
        if (N0 == mc8Var) {
            mc8Var = this.n;
        }
        if (mc8Var.M != null) {
            mc8Var.c();
        }
        I0();
        finishFragment();
        Q0();
    }

    public final void K0() {
        this.H.a(getThemedColor(aje.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((in0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((in0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int themedColor;
        if (nm.B(getThemedColor(aje.X5)) > 0.72d) {
            themedColor = ro2.f(0.085f, getThemedColor(aje.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(aje.U6);
        }
        this.d.setBackgroundColor(themedColor);
        z65 z65Var = this.J;
        if (z65Var.b != themedColor) {
            z65Var.a(themedColor);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((in0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final mc8 N0() {
        ms1 ms1Var = this.M;
        if (ms1Var != null && ms1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void O0(vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, qb8 qb8Var, afd afdVar) {
        if (afdVar == null) {
            return;
        }
        f2b f2bVar = new f2b(vkVar, afdVar);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        h2b h2bVar = new h2b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, f2bVar, this.currentAccount, j, ss6.m(tL_starGiftUnique.num, ',', sb), false, new tb8(this, zArr, tL_starGiftUnique, j, qb8Var, (byte) 0));
        h2bVar.h.setOnDismissListener(new yg(zArr, qb8Var, (byte) 13));
        h2bVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, qb8 qb8Var, f2b f2bVar, d21 d21Var) {
        zArr[0] = true;
        d21Var.d();
        o5b.u(this.currentAccount, f2bVar.a).f(f2bVar.b, tL_starGiftUnique, j, null, true, new yf7(d21Var, qb8Var, (byte) 9));
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc8.Q0():void");
    }

    public final void R0() {
        hua huaVar = this.R;
        if (huaVar != null) {
            huaVar.setTextColor(getThemedColor(aje.u8));
        }
        this.h.g();
        this.n.g();
        vb8 vb8Var = this.e;
        if (vb8Var != null) {
            vb8Var.a = aje.u0(aje.U6, vb8Var.b);
            vb8Var.a();
            vb8Var.invalidate();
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
                ms1 ms1Var = this.M;
                if (ms1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = ms1Var.getPositionAnimated();
                }
                float a = trh.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                ni4 ni4Var = this.Q;
                int f = ro2.f(a, tabsViewBackgroundColor, getThemedColor(aje.X5));
                int f2 = ro2.f(a, -1, getThemedColor(aje.U6));
                int f3 = ro2.f(a, -1, getThemedColor(aje.t6));
                int f4 = ro2.f(a, tabsViewBackgroundColor, getThemedColor(aje.A6));
                ni4Var.a.setColor(f);
                ni4Var.b.setColor(f2);
                ni4Var.d = f3;
                ni4Var.e = f4;
                ni4Var.invalidate();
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
        sx5 sx5Var = new sx5((byte) 9, context, this);
        this.d = sx5Var;
        this.fragmentView = sx5Var;
        this.h = new mc8(this, context, 1);
        this.n = new mc8(this, context, 0);
        vb8 vb8Var = new vb8(this, context, this.resourceProvider);
        this.e = vb8Var;
        vb8Var.I = true;
        this.n.j(false);
        this.n.addView(this.e, 2, nqh.e(-1, -2, 55));
        ms1 ms1Var = new ms1((byte) 6, context, this);
        this.M = ms1Var;
        ms1Var.setAdapter(new io2(this, (byte) 4));
        sx5Var.addView(this.M, nqh.e(-1, -1, 119));
        v61 v61Var = new v61(getResourceProvider(), context, true);
        this.U = v61Var;
        v61Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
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
                        uc8Var.J0();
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
                        uc8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        uc8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ti1 ti1Var = new ti1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.O.getMeasuredWidth() / 2.0f) + f, (uc8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.b0 = ti1Var;
                        ti1Var.setOnTouchListener(new q52((byte) 13));
                        uc8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ui1(uc8Var2, (byte) 1));
                        uc8Var2.d0.addListener(new gx7(uc8Var2, (byte) 8));
                        uc8Var2.d0.setDuration(400L);
                        uc8Var2.d0.setInterpolator(sw3.e);
                        uc8Var2.d0.start();
                        frameLayout2.addView(uc8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new su7(uc8Var2, (byte) 23));
                        return;
                }
            }
        });
        this.S.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.S.addView(this.U, nqh.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.S;
        in0 c = this.I.c(frameLayout2, null, false);
        c.q(ksg.j(this.resourceProvider));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        frameLayout2.setBackground(c);
        cxh.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T = frameLayout3;
        frameLayout3.addView(this.S, nqh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(this.K.c(this.T, null, false));
        rn0Var.b(nm.M(40.0f), true);
        rn0Var.K = 220;
        this.T.setBackground(rn0Var);
        mc8 N0 = N0();
        v61 v61Var2 = this.U;
        if (v61Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            jf4 jf4Var = N0.e;
            v61Var2.i((CharSequence) jf4Var.b, false, true);
            this.U.g((SpannableStringBuilder) jf4Var.c, false);
        }
        sx5Var.addView(this.T, nqh.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.P = frameLayout4;
        sx5Var.addView(frameLayout4, nqh.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            ni4 ni4Var = new ni4(context);
            this.Q = ni4Var;
            if (z) {
                i = 2131752361;
            } else {
                i = 2131743195;
            }
            String M0 = ki6.M0(i, null);
            if (z) {
                i2 = 2131752362;
            } else {
                i2 = 2131743196;
            }
            ni4Var.setTabs(M0, ki6.M0(i2, null));
            this.Q.r = new qb8(this, (byte) 0);
            S0();
            this.P.addView(this.Q, nqh.e(-1, 40, 17));
        } else {
            hua huaVar = new hua(context);
            this.R = huaVar;
            huaVar.l(ki6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            cke.W(this.R, aje.u8, getResourceProvider());
            this.R.setTypeface(nm.o());
            this.P.addView(this.R, nqh.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        vb8 vb8Var2 = this.e;
        if (vb8Var2 != null) {
            vb8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                nm.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i3 = aje.o8;
        cke.R(imageView2, aje.d0(getThemedColor(i3), 1, -1), null, cke.M(i3), getResourceProvider());
        this.N.setImageResource(2131231249);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) {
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
                        uc8Var.J0();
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
                        uc8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        uc8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ti1 ti1Var = new ti1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.O.getMeasuredWidth() / 2.0f) + f, (uc8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.b0 = ti1Var;
                        ti1Var.setOnTouchListener(new q52((byte) 13));
                        uc8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ui1(uc8Var2, (byte) 1));
                        uc8Var2.d0.addListener(new gx7(uc8Var2, (byte) 8));
                        uc8Var2.d0.setDuration(400L);
                        uc8Var2.d0.setInterpolator(sw3.e);
                        uc8Var2.d0.start();
                        frameLayout22.addView(uc8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new su7(uc8Var2, (byte) 23));
                        return;
                }
            }
        });
        cxh.a(this.N);
        this.P.addView(this.N, nqh.e(54, 54, 19));
        pa9 pa9Var = new pa9(2131624252, nm.M(28.0f), nm.M(28.0f), true, null);
        this.X = pa9Var;
        pa9Var.h = true;
        if (!this.W) {
            pa9Var.L(0);
            this.X.I(0);
        } else {
            pa9Var.I(35);
            this.X.L(36);
        }
        this.X.d0 = true;
        int v0 = aje.v0(null, aje.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        cke.R(this.O, aje.d0(getThemedColor(i3), 1, -1), null, cke.M(i3), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) {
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
                        uc8Var.J0();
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
                        uc8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        uc8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ti1 ti1Var = new ti1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.O.getMeasuredWidth() / 2.0f) + f, (uc8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.b0 = ti1Var;
                        ti1Var.setOnTouchListener(new q52((byte) 13));
                        uc8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ui1(uc8Var2, (byte) 1));
                        uc8Var2.d0.addListener(new gx7(uc8Var2, (byte) 8));
                        uc8Var2.d0.setDuration(400L);
                        uc8Var2.d0.setInterpolator(sw3.e);
                        uc8Var2.d0.start();
                        frameLayout22.addView(uc8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new su7(uc8Var2, (byte) 23));
                        return;
                }
            }
        });
        this.P.addView(this.O, nqh.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        vb8 vb8Var3 = this.e;
        vb8Var3.getClass();
        vb8Var3.a = aje.u0(aje.U6, vb8Var3.b);
        vb8Var3.a();
        vb8Var3.invalidate();
        K0();
        L0();
        View view = this.fragmentView;
        ub8 ub8Var = new ub8(this, (byte) 0);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(view, ub8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == yv7.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == yv7.M3) {
                this.h.d();
                this.n.d();
            } else if (i == yv7.L3) {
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
    public final yw3 getEdgeToEdgeSupportMode() {
        return yw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 12), aje.X5, aje.A6, aje.t6, aje.c6, aje.U6, aje.v6, aje.j7, aje.Z5, aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        vb8 vb8Var = this.e;
        if (vb8Var == null) {
            return super.isLightStatusBar();
        }
        if (ro2.h(vb8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131743194;
                }
                String M0 = ki6.M0(i, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (z2) {
                    i2 = 2131752358;
                } else {
                    i2 = 2131743193;
                }
                zeVar.X = ki6.M0(i2, null);
                alertDialog$Builder.g(ki6.M0(2131751292, null), new ub8(this, (byte) 1));
                alertDialog$Builder.j(ki6.M0(2131754169, null), new ub8(this, (byte) 2));
                showDialog(zeVar);
                cke.X((TextView) zeVar.d(-2), aje.k7, getResourceProvider());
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
        getNotificationCenter().n(this, yv7.o5);
        getNotificationCenter().n(this, yv7.M3);
        getNotificationCenter().n(this, yv7.L3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                R0();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(wie wieVar) {
        this.s = wieVar;
    }
}
