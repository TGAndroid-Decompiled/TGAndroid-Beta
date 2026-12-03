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
public final class g98 extends e implements zr7 {
    public final x25 E;
    public final im0 F;
    public final x25 G;
    public final im0 H;
    public e I;
    public is1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public mg4 N;
    public tra O;
    public FrameLayout P;
    public FrameLayout Q;
    public a61 R;
    public z88 S;
    public boolean T;
    public k79 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public hi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final s2b b;
    public boolean b0;
    public final s2b c;
    public eu5 c0;
    public z56 d;
    public final ae9 d0;
    public i88 e;
    public final ae9 e0;
    public final int f;
    public z88 h;
    public z88 n;
    public boolean r;
    public rtb s;
    public final SparseIntArray w;
    public final r77 x;
    public final r77 y;

    public g98() {
        super(null);
        this.f = ol.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = wtb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = eu5.e;
        ae9 ae9Var = new ae9(0, false);
        this.d0 = ae9Var;
        ae9 ae9Var2 = new ae9(0, false);
        this.e0 = ae9Var2;
        x25 x25Var = new x25();
        this.E = x25Var;
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        this.F = im0Var;
        x25 x25Var2 = new x25();
        this.G = x25Var2;
        im0 im0Var2 = new im0(x25Var2, x25Var2, x25Var2);
        this.H = im0Var2;
        im0Var.g = ae9Var;
        im0Var.f = ae9Var2;
        im0Var2.g = ae9Var;
        im0Var2.f = ae9Var2;
        this.a = false;
        b3b.v(this.currentAccount, false).U();
        s2b s2bVar = new s2b(this.currentAccount, 0L, false);
        this.b = s2bVar;
        s2bVar.g(8, false);
        s2bVar.a();
        s2b s2bVar2 = new s2b(this.currentAccount, 0L, false);
        this.c = s2bVar2;
        s2bVar2.g(8, false);
        s2bVar2.f = true;
        s2bVar2.a();
        this.resourceProvider = new nd(this, (byte) 3);
        this.x = new r77(0, false, false, this.resourceProvider);
        this.y = new r77(0, false, true, this.resourceProvider);
    }

    public static boolean E0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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

    public static int z0(int i) {
        boolean z;
        float f;
        if (ol.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return wtb.a(0.5f, f, i);
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g98.A0():void");
    }

    public final void B0() {
        wj wjVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new cq8((e) this, 23, true));
            return;
        }
        z88 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        z88 z88Var = this.h;
        if (tL_starGiftUnique != null) {
            if (F0 == z88Var) {
                z88Var = this.n;
            }
            z88Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
            d88 d88Var = new d88(this, (byte) 1);
            long e = xgc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                wjVar = wj.b;
            } else {
                wjVar = wj.a;
            }
            b3b.u(this.currentAccount, wjVar).E(tL_starGiftUnique2, e, null, true, new f88(this, wjVar, tL_starGiftUnique2, e, d88Var));
            return;
        }
        if (F0 == z88Var) {
            z88Var = this.n;
        }
        if (z88Var.J != null) {
            z88Var.c();
        }
        A0();
        finishFragment();
        I0();
    }

    public final void C0() {
        this.E.a(getThemedColor(wtb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((gm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((gm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int themedColor;
        if (ol.B(getThemedColor(wtb.d6)) > 0.72d) {
            themedColor = lo2.f(0.085f, getThemedColor(wtb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(wtb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        x25 x25Var = this.G;
        if (x25Var.b != themedColor) {
            x25Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((gm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final z88 F0() {
        is1 is1Var = this.J;
        if (is1Var != null && is1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void G0(wj wjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, d88 d88Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        sza szaVar = new sza(wjVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        uza uzaVar = new uza(getParentActivity(), this.resourceProvider, tL_starGiftUnique, szaVar, this.currentAccount, j, my6.m(tL_starGiftUnique.num, ',', sb), false, new g88(this, zArr, tL_starGiftUnique, j, d88Var, (byte) 0));
        uzaVar.h.setOnDismissListener(new of(zArr, d88Var, (byte) 13));
        uzaVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, d88 d88Var, sza szaVar, j11 j11Var) {
        zArr[0] = true;
        j11Var.d();
        b3b.u(this.currentAccount, szaVar.a).f(szaVar.b, tL_starGiftUnique, j, null, true, new le7(j11Var, d88Var, (byte) 7));
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g98.I0():void");
    }

    public final void J0() {
        tra traVar = this.O;
        if (traVar != null) {
            traVar.setTextColor(getThemedColor(wtb.A8));
        }
        this.h.g();
        this.n.g();
        i88 i88Var = this.e;
        if (i88Var != null) {
            i88Var.a = wtb.v0(wtb.a7, i88Var.b);
            i88Var.a();
            i88Var.invalidate();
        }
        K0();
        C0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void K0() {
        float positionAnimated;
        if (this.e != null) {
            D0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                is1 is1Var = this.J;
                if (is1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = is1Var.getPositionAnimated();
                }
                float a = yze.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                mg4 mg4Var = this.N;
                int f = lo2.f(a, tabsViewBackgroundColor, getThemedColor(wtb.d6));
                int f2 = lo2.f(a, -1, getThemedColor(wtb.a7));
                int f3 = lo2.f(a, -1, getThemedColor(wtb.z6));
                int f4 = lo2.f(a, tabsViewBackgroundColor, getThemedColor(wtb.G6));
                mg4Var.a.setColor(f);
                mg4Var.b.setColor(f2);
                mg4Var.d = f3;
                mg4Var.e = f4;
                mg4Var.invalidate();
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
        z56 z56Var = new z56((byte) 6, context, this);
        this.d = z56Var;
        this.fragmentView = z56Var;
        this.h = new z88(this, context, 1);
        this.n = new z88(this, context, 0);
        i88 i88Var = new i88(this, context, this.resourceProvider);
        this.e = i88Var;
        i88Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, sye.e(-1, -2, 55));
        is1 is1Var = new is1((byte) 5, context, this);
        this.J = is1Var;
        is1Var.setAdapter(new do2(this, (byte) 4));
        z56Var.addView(this.J, sye.e(-1, -1, 119));
        a61 a61Var = new a61(getResourceProvider(), context, true);
        this.R = a61Var;
        a61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final g98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g98 g98Var = this.b;
                switch (b) {
                    case 0:
                        g98Var.B0();
                        return;
                    case 1:
                        if (g98Var.onBackPressed(true)) {
                            g98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        g98 g98Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) g98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g98Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        g98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(g98Var2, g98Var2.getParentActivity(), canvas, (g98Var2.L.getMeasuredWidth() / 2.0f) + f, (g98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        g98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(g98Var2, (byte) 1));
                        g98Var2.a0.addListener(new zd5(g98Var2, (byte) 28));
                        g98Var2.a0.setDuration(400L);
                        g98Var2.a0.setInterpolator(fv3.e);
                        g98Var2.a0.start();
                        frameLayout2.addView(g98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new u58(g98Var2, (byte) 4));
                        return;
                }
            }
        });
        this.P.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.P.addView(this.R, sye.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        gm0 c = this.F.c(frameLayout2, null, false);
        c.q(h0e.j(this.resourceProvider));
        c.s(ol.M(28.0f));
        c.r(ol.M(5.0f));
        frameLayout2.setBackground(c);
        d5f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, sye.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        om0 om0Var = new om0(this.H.c(this.Q, null, false));
        om0Var.b(ol.M(40.0f), true);
        om0Var.H = 220;
        this.Q.setBackground(om0Var);
        z88 F0 = F0();
        a61 a61Var2 = this.R;
        if (a61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            dm4 dm4Var = F0.e;
            a61Var2.i((CharSequence) dm4Var.b, false, true);
            this.R.g((SpannableStringBuilder) dm4Var.c, false);
        }
        z56Var.addView(this.Q, sye.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        z56Var.addView(frameLayout4, sye.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            mg4 mg4Var = new mg4(context);
            this.N = mg4Var;
            if (z) {
                i = 2131752394;
            } else {
                i = 2131743387;
            }
            String M0 = of6.M0(i, null);
            if (z) {
                i2 = 2131752395;
            } else {
                i2 = 2131743388;
            }
            mg4Var.setTabs(M0, of6.M0(i2, null));
            this.N.r = new d88(this, (byte) 0);
            K0();
            this.M.addView(this.N, sye.e(-1, 40, 17));
        } else {
            tra traVar = new tra(context);
            this.O = traVar;
            traVar.l(of6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            uub.W(this.O, wtb.A8, getResourceProvider());
            this.O.setTypeface(ol.o());
            this.M.addView(this.O, sye.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        i88 i88Var2 = this.e;
        if (i88Var2 != null) {
            i88Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                ol.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = wtb.u8;
        uub.R(imageView2, wtb.f0(getThemedColor(i3), 1, -1), null, uub.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final g98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g98 g98Var = this.b;
                switch (b) {
                    case 0:
                        g98Var.B0();
                        return;
                    case 1:
                        if (g98Var.onBackPressed(true)) {
                            g98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        g98 g98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) g98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g98Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        g98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(g98Var2, g98Var2.getParentActivity(), canvas, (g98Var2.L.getMeasuredWidth() / 2.0f) + f, (g98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        g98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(g98Var2, (byte) 1));
                        g98Var2.a0.addListener(new zd5(g98Var2, (byte) 28));
                        g98Var2.a0.setDuration(400L);
                        g98Var2.a0.setInterpolator(fv3.e);
                        g98Var2.a0.start();
                        frameLayout22.addView(g98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new u58(g98Var2, (byte) 4));
                        return;
                }
            }
        });
        d5f.a(this.K);
        this.M.addView(this.K, sye.e(54, 54, 19));
        k79 k79Var = new k79(2131624237, ol.M(28.0f), ol.M(28.0f), true, null);
        this.U = k79Var;
        k79Var.h = true;
        if (!this.T) {
            k79Var.L(0);
            this.U.I(0);
        } else {
            k79Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int w0 = wtb.w0(null, wtb.J9, false);
        this.U.M(w0, "Sunny");
        this.U.M(w0, "Path 6");
        this.U.M(w0, "Path");
        this.U.M(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        uub.R(this.L, wtb.f0(getThemedColor(i3), 1, -1), null, uub.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final g98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g98 g98Var = this.b;
                switch (b) {
                    case 0:
                        g98Var.B0();
                        return;
                    case 1:
                        if (g98Var.onBackPressed(true)) {
                            g98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        g98 g98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) g98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g98Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        g98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(g98Var2, g98Var2.getParentActivity(), canvas, (g98Var2.L.getMeasuredWidth() / 2.0f) + f, (g98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        g98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(g98Var2, (byte) 1));
                        g98Var2.a0.addListener(new zd5(g98Var2, (byte) 28));
                        g98Var2.a0.setDuration(400L);
                        g98Var2.a0.setInterpolator(fv3.e);
                        g98Var2.a0.start();
                        frameLayout22.addView(g98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new u58(g98Var2, (byte) 4));
                        return;
                }
            }
        });
        this.M.addView(this.L, sye.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        i88 i88Var3 = this.e;
        i88Var3.getClass();
        i88Var3.a = wtb.v0(wtb.a7, i88Var3.b);
        i88Var3.a();
        i88Var3.invalidate();
        C0();
        D0();
        View view = this.fragmentView;
        h88 h88Var = new h88(this, (byte) 0);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(view, h88Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ds7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ds7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == ds7.G3) {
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
    public final lv3 getEdgeToEdgeSupportMode() {
        return lv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return u5f.a(new r10(this, (byte) 12), wtb.d6, wtb.G6, wtb.z6, wtb.i6, wtb.a7, wtb.B6, wtb.p7, wtb.f6, wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        i88 i88Var = this.e;
        if (i88Var == null) {
            return super.isLightStatusBar();
        }
        if (lo2.h(i88Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131743386;
                }
                String M0 = of6.M0(i, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                if (z2) {
                    i2 = 2131752391;
                } else {
                    i2 = 2131743385;
                }
                pdVar.U = of6.M0(i2, null);
                alertDialog$Builder.g(of6.M0(2131751326, null), new h88(this, (byte) 1));
                alertDialog$Builder.j(of6.M0(2131754201, null), new h88(this, (byte) 2));
                showDialog(pdVar);
                uub.X((TextView) pdVar.c(-2), wtb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g98.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.i5);
        getNotificationCenter().n(this, ds7.H3);
        getNotificationCenter().n(this, ds7.G3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                J0();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(rtb rtbVar) {
        this.s = rtbVar;
    }
}
