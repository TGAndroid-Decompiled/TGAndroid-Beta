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
public final class ne8 extends e implements ax7 {
    public final a75 H;
    public final kn0 I;
    public final a75 J;
    public final kn0 K;
    public e L;
    public os1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public oi4 Q;
    public bwa R;
    public FrameLayout S;
    public FrameLayout T;
    public w61 U;
    public fe8 V;
    public boolean W;
    public ic9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final y6b b;
    public ui1 b0;
    public final y6b c;
    public float c0;
    public tx5 d;
    public ValueAnimator d0;
    public pd8 e;
    public boolean e0;
    public final int f;
    public ex5 f0;
    public final oi9 g0;
    public fe8 h;
    public final oi9 h0;
    public fe8 n;
    public boolean r;
    public ule s;
    public final SparseIntArray w;
    public final db7 x;
    public final db7 y;

    public ne8() {
        super(null);
        this.f = nm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = yle.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = ex5.e;
        oi9 oi9Var = new oi9(0, false);
        this.g0 = oi9Var;
        oi9 oi9Var2 = new oi9(0, false);
        this.h0 = oi9Var2;
        a75 a75Var = new a75();
        this.H = a75Var;
        kn0 kn0Var = new kn0(a75Var, a75Var, a75Var);
        this.I = kn0Var;
        a75 a75Var2 = new a75();
        this.J = a75Var2;
        kn0 kn0Var2 = new kn0(a75Var2, a75Var2, a75Var2);
        this.K = kn0Var2;
        kn0Var.g = oi9Var;
        kn0Var.f = oi9Var2;
        kn0Var2.g = oi9Var;
        kn0Var2.f = oi9Var2;
        this.a = false;
        h7b.v(this.currentAccount, false).U();
        y6b y6bVar = new y6b(this.currentAccount, 0L, false);
        this.b = y6bVar;
        y6bVar.g(8, false);
        y6bVar.a();
        y6b y6bVar2 = new y6b(this.currentAccount, 0L, false);
        this.c = y6bVar2;
        y6bVar2.g(8, false);
        y6bVar2.f = true;
        y6bVar2.a();
        this.resourceProvider = new ve(this, (byte) 3);
        this.x = new db7(0, false, false, this.resourceProvider);
        this.y = new db7(0, false, true, this.resourceProvider);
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
        return yle.a(0.5f, f, i);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne8.I0():void");
    }

    public final void J0() {
        vk vkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new dv8((e) this, 23, true));
            return;
        }
        fe8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        fe8 fe8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (N0 == fe8Var) {
                fe8Var = this.n;
            }
            fe8Var.c();
            this.r = true;
            this.U.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
            kd8 kd8Var = new kd8(this, (byte) 1);
            long e = t9f.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                vkVar = vk.b;
            } else {
                vkVar = vk.a;
            }
            h7b.u(this.currentAccount, vkVar).E(tL_starGiftUnique2, e, null, true, new md8(this, vkVar, tL_starGiftUnique2, e, kd8Var));
            return;
        }
        if (N0 == fe8Var) {
            fe8Var = this.n;
        }
        if (fe8Var.M != null) {
            fe8Var.c();
        }
        I0();
        finishFragment();
        Q0();
    }

    public final void K0() {
        this.H.a(getThemedColor(yle.X5));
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
        if (nm.B(getThemedColor(yle.X5)) > 0.72d) {
            themedColor = so2.f(0.085f, getThemedColor(yle.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(yle.U6);
        }
        this.d.setBackgroundColor(themedColor);
        a75 a75Var = this.J;
        if (a75Var.b != themedColor) {
            a75Var.a(themedColor);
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

    public final fe8 N0() {
        os1 os1Var = this.M;
        if (os1Var != null && os1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void O0(vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, kd8 kd8Var, uhd uhdVar) {
        if (uhdVar == null) {
            return;
        }
        y3b y3bVar = new y3b(vkVar, uhdVar);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        a4b a4bVar = new a4b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, y3bVar, this.currentAccount, j, zt6.m(tL_starGiftUnique.num, ',', sb), false, new nd8(this, zArr, tL_starGiftUnique, j, kd8Var, (byte) 0));
        a4bVar.h.setOnDismissListener(new yg(zArr, kd8Var, (byte) 13));
        a4bVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, kd8 kd8Var, y3b y3bVar, e21 e21Var) {
        zArr[0] = true;
        e21Var.d();
        h7b.u(this.currentAccount, y3bVar.a).f(y3bVar.b, tL_starGiftUnique, j, null, true, new fh7(e21Var, kd8Var, (byte) 9));
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne8.Q0():void");
    }

    public final void R0() {
        bwa bwaVar = this.R;
        if (bwaVar != null) {
            bwaVar.setTextColor(getThemedColor(yle.u8));
        }
        this.h.g();
        this.n.g();
        pd8 pd8Var = this.e;
        if (pd8Var != null) {
            pd8Var.a = yle.u0(yle.U6, pd8Var.b);
            pd8Var.a();
            pd8Var.invalidate();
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
                os1 os1Var = this.M;
                if (os1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = os1Var.getPositionAnimated();
                }
                float a = mvh.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                oi4 oi4Var = this.Q;
                int f = so2.f(a, tabsViewBackgroundColor, getThemedColor(yle.X5));
                int f2 = so2.f(a, -1, getThemedColor(yle.U6));
                int f3 = so2.f(a, -1, getThemedColor(yle.t6));
                int f4 = so2.f(a, tabsViewBackgroundColor, getThemedColor(yle.A6));
                oi4Var.a.setColor(f);
                oi4Var.b.setColor(f2);
                oi4Var.d = f3;
                oi4Var.e = f4;
                oi4Var.invalidate();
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
        tx5 tx5Var = new tx5((byte) 9, context, this);
        this.d = tx5Var;
        this.fragmentView = tx5Var;
        this.h = new fe8(this, context, 1);
        this.n = new fe8(this, context, 0);
        pd8 pd8Var = new pd8(this, context, this.resourceProvider);
        this.e = pd8Var;
        pd8Var.I = true;
        this.n.j(false);
        this.n.addView(this.e, 2, euh.e(-1, -2, 55));
        os1 os1Var = new os1((byte) 6, context, this);
        this.M = os1Var;
        os1Var.setAdapter(new jo2(this, (byte) 4));
        tx5Var.addView(this.M, euh.e(-1, -1, 119));
        w61 w61Var = new w61(getResourceProvider(), context, true);
        this.U = w61Var;
        w61Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ne8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ne8 ne8Var = this.b;
                switch (b) {
                    case 0:
                        ne8Var.J0();
                        return;
                    case 1:
                        if (ne8Var.onBackPressed(true)) {
                            ne8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ne8 ne8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) ne8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ne8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        ne8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ne8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ui1 ui1Var = new ui1(ne8Var2, ne8Var2.getParentActivity(), canvas, (ne8Var2.O.getMeasuredWidth() / 2.0f) + f, (ne8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ne8Var2.b0 = ui1Var;
                        ui1Var.setOnTouchListener(new r52((byte) 13));
                        ne8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ne8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(ne8Var2, (byte) 1));
                        ne8Var2.d0.addListener(new my7(ne8Var2, (byte) 8));
                        ne8Var2.d0.setDuration(400L);
                        ne8Var2.d0.setInterpolator(tw3.e);
                        ne8Var2.d0.start();
                        frameLayout2.addView(ne8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new kv7(ne8Var2, (byte) 25));
                        return;
                }
            }
        });
        this.S.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.S.addView(this.U, euh.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.S;
        in0 c = this.I.c(frameLayout2, null, false);
        c.q(awg.j(this.resourceProvider));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        frameLayout2.setBackground(c);
        u0i.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T = frameLayout3;
        frameLayout3.addView(this.S, euh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(this.K.c(this.T, null, false));
        rn0Var.b(nm.M(40.0f), true);
        rn0Var.K = 220;
        this.T.setBackground(rn0Var);
        fe8 N0 = N0();
        w61 w61Var2 = this.U;
        if (w61Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            kf4 kf4Var = N0.e;
            w61Var2.i((CharSequence) kf4Var.b, false, true);
            this.U.g((SpannableStringBuilder) kf4Var.c, false);
        }
        tx5Var.addView(this.T, euh.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.P = frameLayout4;
        tx5Var.addView(frameLayout4, euh.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            oi4 oi4Var = new oi4(context);
            this.Q = oi4Var;
            if (z) {
                i = 2131752361;
            } else {
                i = 2131743161;
            }
            String M0 = fj6.M0(i, null);
            if (z) {
                i2 = 2131752362;
            } else {
                i2 = 2131743162;
            }
            oi4Var.setTabs(M0, fj6.M0(i2, null));
            this.Q.r = new kd8(this, (byte) 0);
            S0();
            this.P.addView(this.Q, euh.e(-1, 40, 17));
        } else {
            bwa bwaVar = new bwa(context);
            this.R = bwaVar;
            bwaVar.l(fj6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            ane.W(this.R, yle.u8, getResourceProvider());
            this.R.setTypeface(nm.o());
            this.P.addView(this.R, euh.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        pd8 pd8Var2 = this.e;
        if (pd8Var2 != null) {
            pd8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                nm.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i3 = yle.o8;
        ane.R(imageView2, yle.d0(getThemedColor(i3), 1, -1), null, ane.M(i3), getResourceProvider());
        this.N.setImageResource(2131231249);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final ne8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ne8 ne8Var = this.b;
                switch (b) {
                    case 0:
                        ne8Var.J0();
                        return;
                    case 1:
                        if (ne8Var.onBackPressed(true)) {
                            ne8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ne8 ne8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ne8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ne8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ne8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ne8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ui1 ui1Var = new ui1(ne8Var2, ne8Var2.getParentActivity(), canvas, (ne8Var2.O.getMeasuredWidth() / 2.0f) + f, (ne8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ne8Var2.b0 = ui1Var;
                        ui1Var.setOnTouchListener(new r52((byte) 13));
                        ne8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ne8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(ne8Var2, (byte) 1));
                        ne8Var2.d0.addListener(new my7(ne8Var2, (byte) 8));
                        ne8Var2.d0.setDuration(400L);
                        ne8Var2.d0.setInterpolator(tw3.e);
                        ne8Var2.d0.start();
                        frameLayout22.addView(ne8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new kv7(ne8Var2, (byte) 25));
                        return;
                }
            }
        });
        u0i.a(this.N);
        this.P.addView(this.N, euh.e(54, 54, 19));
        ic9 ic9Var = new ic9(2131624252, nm.M(28.0f), nm.M(28.0f), true, null);
        this.X = ic9Var;
        ic9Var.h = true;
        if (!this.W) {
            ic9Var.L(0);
            this.X.I(0);
        } else {
            ic9Var.I(35);
            this.X.L(36);
        }
        this.X.d0 = true;
        int v0 = yle.v0(null, yle.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        ane.R(this.O, yle.d0(getThemedColor(i3), 1, -1), null, ane.M(i3), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final ne8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ne8 ne8Var = this.b;
                switch (b) {
                    case 0:
                        ne8Var.J0();
                        return;
                    case 1:
                        if (ne8Var.onBackPressed(true)) {
                            ne8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ne8 ne8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ne8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ne8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ne8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ne8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ui1 ui1Var = new ui1(ne8Var2, ne8Var2.getParentActivity(), canvas, (ne8Var2.O.getMeasuredWidth() / 2.0f) + f, (ne8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ne8Var2.b0 = ui1Var;
                        ui1Var.setOnTouchListener(new r52((byte) 13));
                        ne8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ne8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(ne8Var2, (byte) 1));
                        ne8Var2.d0.addListener(new my7(ne8Var2, (byte) 8));
                        ne8Var2.d0.setDuration(400L);
                        ne8Var2.d0.setInterpolator(tw3.e);
                        ne8Var2.d0.start();
                        frameLayout22.addView(ne8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new kv7(ne8Var2, (byte) 25));
                        return;
                }
            }
        });
        this.P.addView(this.O, euh.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        pd8 pd8Var3 = this.e;
        pd8Var3.getClass();
        pd8Var3.a = yle.u0(yle.U6, pd8Var3.b);
        pd8Var3.a();
        pd8Var3.invalidate();
        K0();
        L0();
        View view = this.fragmentView;
        od8 od8Var = new od8(this, (byte) 0);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(view, od8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ex7.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ex7.M3) {
                this.h.d();
                this.n.d();
            } else if (i == ex7.L3) {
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
    public final zw3 getEdgeToEdgeSupportMode() {
        return zw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 12), yle.X5, yle.A6, yle.t6, yle.c6, yle.U6, yle.v6, yle.j7, yle.Z5, yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        pd8 pd8Var = this.e;
        if (pd8Var == null) {
            return super.isLightStatusBar();
        }
        if (so2.h(pd8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131743160;
                }
                String M0 = fj6.M0(i, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (z2) {
                    i2 = 2131752358;
                } else {
                    i2 = 2131743159;
                }
                zeVar.X = fj6.M0(i2, null);
                alertDialog$Builder.g(fj6.M0(2131751292, null), new od8(this, (byte) 1));
                alertDialog$Builder.j(fj6.M0(2131754169, null), new od8(this, (byte) 2));
                showDialog(zeVar);
                ane.X((TextView) zeVar.d(-2), yle.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.o5);
        getNotificationCenter().n(this, ex7.M3);
        getNotificationCenter().n(this, ex7.L3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                R0();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(ule uleVar) {
        this.s = uleVar;
    }
}
