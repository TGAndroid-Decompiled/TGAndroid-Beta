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
public final class h98 extends e implements as7 {
    public final y25 E;
    public final im0 F;
    public final y25 G;
    public final im0 H;
    public e I;
    public is1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public ng4 N;
    public ura O;
    public FrameLayout P;
    public FrameLayout Q;
    public a61 R;
    public a98 S;
    public boolean T;
    public l79 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public hi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final t2b b;
    public boolean b0;
    public final t2b c;
    public fu5 c0;
    public a66 d;
    public final be9 d0;
    public j88 e;
    public final be9 e0;
    public final int f;
    public a98 h;
    public a98 n;
    public boolean r;
    public stb s;
    public final SparseIntArray w;
    public final s77 x;
    public final s77 y;

    public h98() {
        super(null);
        this.f = ol.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = xtb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = fu5.e;
        be9 be9Var = new be9(0, false);
        this.d0 = be9Var;
        be9 be9Var2 = new be9(0, false);
        this.e0 = be9Var2;
        y25 y25Var = new y25();
        this.E = y25Var;
        im0 im0Var = new im0(y25Var, y25Var, y25Var);
        this.F = im0Var;
        y25 y25Var2 = new y25();
        this.G = y25Var2;
        im0 im0Var2 = new im0(y25Var2, y25Var2, y25Var2);
        this.H = im0Var2;
        im0Var.g = be9Var;
        im0Var.f = be9Var2;
        im0Var2.g = be9Var;
        im0Var2.f = be9Var2;
        this.a = false;
        c3b.v(this.currentAccount, false).U();
        t2b t2bVar = new t2b(this.currentAccount, 0L, false);
        this.b = t2bVar;
        t2bVar.g(8, false);
        t2bVar.a();
        t2b t2bVar2 = new t2b(this.currentAccount, 0L, false);
        this.c = t2bVar2;
        t2bVar2.g(8, false);
        t2bVar2.f = true;
        t2bVar2.a();
        this.resourceProvider = new nd(this, (byte) 3);
        this.x = new s77(0, false, false, this.resourceProvider);
        this.y = new s77(0, false, true, this.resourceProvider);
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
        return xtb.a(0.5f, f, i);
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h98.A0():void");
    }

    public final void B0() {
        wj wjVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new dq8((e) this, 23, true));
            return;
        }
        a98 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        a98 a98Var = this.h;
        if (tL_starGiftUnique != null) {
            if (F0 == a98Var) {
                a98Var = this.n;
            }
            a98Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
            e88 e88Var = new e88(this, (byte) 1);
            long e = ygc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                wjVar = wj.b;
            } else {
                wjVar = wj.a;
            }
            c3b.u(this.currentAccount, wjVar).E(tL_starGiftUnique2, e, null, true, new g88(this, wjVar, tL_starGiftUnique2, e, e88Var));
            return;
        }
        if (F0 == a98Var) {
            a98Var = this.n;
        }
        if (a98Var.J != null) {
            a98Var.c();
        }
        A0();
        finishFragment();
        I0();
    }

    public final void C0() {
        this.E.a(getThemedColor(xtb.d6));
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
        if (ol.B(getThemedColor(xtb.d6)) > 0.72d) {
            themedColor = lo2.f(0.085f, getThemedColor(xtb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(xtb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        y25 y25Var = this.G;
        if (y25Var.b != themedColor) {
            y25Var.a(themedColor);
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

    public final a98 F0() {
        is1 is1Var = this.J;
        if (is1Var != null && is1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void G0(wj wjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, e88 e88Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        tza tzaVar = new tza(wjVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        vza vzaVar = new vza(getParentActivity(), this.resourceProvider, tL_starGiftUnique, tzaVar, this.currentAccount, j, ny6.m(tL_starGiftUnique.num, ',', sb), false, new h88(this, zArr, tL_starGiftUnique, j, e88Var, (byte) 0));
        vzaVar.h.setOnDismissListener(new of(zArr, e88Var, (byte) 13));
        vzaVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, e88 e88Var, tza tzaVar, j11 j11Var) {
        zArr[0] = true;
        j11Var.d();
        c3b.u(this.currentAccount, tzaVar.a).f(tzaVar.b, tL_starGiftUnique, j, null, true, new me7(j11Var, e88Var, (byte) 7));
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h98.I0():void");
    }

    public final void J0() {
        ura uraVar = this.O;
        if (uraVar != null) {
            uraVar.setTextColor(getThemedColor(xtb.A8));
        }
        this.h.g();
        this.n.g();
        j88 j88Var = this.e;
        if (j88Var != null) {
            j88Var.a = xtb.v0(xtb.a7, j88Var.b);
            j88Var.a();
            j88Var.invalidate();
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
                float a = zze.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                ng4 ng4Var = this.N;
                int f = lo2.f(a, tabsViewBackgroundColor, getThemedColor(xtb.d6));
                int f2 = lo2.f(a, -1, getThemedColor(xtb.a7));
                int f3 = lo2.f(a, -1, getThemedColor(xtb.z6));
                int f4 = lo2.f(a, tabsViewBackgroundColor, getThemedColor(xtb.G6));
                ng4Var.a.setColor(f);
                ng4Var.b.setColor(f2);
                ng4Var.d = f3;
                ng4Var.e = f4;
                ng4Var.invalidate();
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
        a66 a66Var = new a66((byte) 6, context, this);
        this.d = a66Var;
        this.fragmentView = a66Var;
        this.h = new a98(this, context, 1);
        this.n = new a98(this, context, 0);
        j88 j88Var = new j88(this, context, this.resourceProvider);
        this.e = j88Var;
        j88Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, tye.e(-1, -2, 55));
        is1 is1Var = new is1((byte) 5, context, this);
        this.J = is1Var;
        is1Var.setAdapter(new do2(this, (byte) 4));
        a66Var.addView(this.J, tye.e(-1, -1, 119));
        a61 a61Var = new a61(getResourceProvider(), context, true);
        this.R = a61Var;
        a61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final h98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h98 h98Var = this.b;
                switch (b) {
                    case 0:
                        h98Var.B0();
                        return;
                    case 1:
                        if (h98Var.onBackPressed(true)) {
                            h98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        h98 h98Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) h98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        h98Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        h98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        h98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(h98Var2, h98Var2.getParentActivity(), canvas, (h98Var2.L.getMeasuredWidth() / 2.0f) + f, (h98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        h98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        h98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        h98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(h98Var2, (byte) 1));
                        h98Var2.a0.addListener(new ae5(h98Var2, (byte) 28));
                        h98Var2.a0.setDuration(400L);
                        h98Var2.a0.setInterpolator(fv3.e);
                        h98Var2.a0.start();
                        frameLayout2.addView(h98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new v58(h98Var2, (byte) 4));
                        return;
                }
            }
        });
        this.P.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.P.addView(this.R, tye.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        gm0 c = this.F.c(frameLayout2, null, false);
        c.q(i0e.j(this.resourceProvider));
        c.s(ol.M(28.0f));
        c.r(ol.M(5.0f));
        frameLayout2.setBackground(c);
        e5f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, tye.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        om0 om0Var = new om0(this.H.c(this.Q, null, false));
        om0Var.b(ol.M(40.0f), true);
        om0Var.H = 220;
        this.Q.setBackground(om0Var);
        a98 F0 = F0();
        a61 a61Var2 = this.R;
        if (a61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            em4 em4Var = F0.e;
            a61Var2.i((CharSequence) em4Var.b, false, true);
            this.R.g((SpannableStringBuilder) em4Var.c, false);
        }
        a66Var.addView(this.Q, tye.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        a66Var.addView(frameLayout4, tye.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            ng4 ng4Var = new ng4(context);
            this.N = ng4Var;
            if (z) {
                i = 2131752394;
            } else {
                i = 2131743387;
            }
            String M0 = pf6.M0(i, null);
            if (z) {
                i2 = 2131752395;
            } else {
                i2 = 2131743388;
            }
            ng4Var.setTabs(M0, pf6.M0(i2, null));
            this.N.r = new e88(this, (byte) 0);
            K0();
            this.M.addView(this.N, tye.e(-1, 40, 17));
        } else {
            ura uraVar = new ura(context);
            this.O = uraVar;
            uraVar.l(pf6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            vub.W(this.O, xtb.A8, getResourceProvider());
            this.O.setTypeface(ol.o());
            this.M.addView(this.O, tye.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        j88 j88Var2 = this.e;
        if (j88Var2 != null) {
            j88Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                ol.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = xtb.u8;
        vub.R(imageView2, xtb.f0(getThemedColor(i3), 1, -1), null, vub.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final h98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h98 h98Var = this.b;
                switch (b) {
                    case 0:
                        h98Var.B0();
                        return;
                    case 1:
                        if (h98Var.onBackPressed(true)) {
                            h98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        h98 h98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) h98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        h98Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        h98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        h98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(h98Var2, h98Var2.getParentActivity(), canvas, (h98Var2.L.getMeasuredWidth() / 2.0f) + f, (h98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        h98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        h98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        h98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(h98Var2, (byte) 1));
                        h98Var2.a0.addListener(new ae5(h98Var2, (byte) 28));
                        h98Var2.a0.setDuration(400L);
                        h98Var2.a0.setInterpolator(fv3.e);
                        h98Var2.a0.start();
                        frameLayout22.addView(h98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new v58(h98Var2, (byte) 4));
                        return;
                }
            }
        });
        e5f.a(this.K);
        this.M.addView(this.K, tye.e(54, 54, 19));
        l79 l79Var = new l79(2131624237, ol.M(28.0f), ol.M(28.0f), true, null);
        this.U = l79Var;
        l79Var.h = true;
        if (!this.T) {
            l79Var.K(0);
            this.U.H(0);
        } else {
            l79Var.H(35);
            this.U.K(36);
        }
        this.U.a0 = true;
        int w0 = xtb.w0(null, xtb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        vub.R(this.L, xtb.f0(getThemedColor(i3), 1, -1), null, vub.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final h98 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h98 h98Var = this.b;
                switch (b) {
                    case 0:
                        h98Var.B0();
                        return;
                    case 1:
                        if (h98Var.onBackPressed(true)) {
                            h98Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        h98 h98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) h98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        h98Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        h98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        h98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(h98Var2, h98Var2.getParentActivity(), canvas, (h98Var2.L.getMeasuredWidth() / 2.0f) + f, (h98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        h98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        h98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        h98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(h98Var2, (byte) 1));
                        h98Var2.a0.addListener(new ae5(h98Var2, (byte) 28));
                        h98Var2.a0.setDuration(400L);
                        h98Var2.a0.setInterpolator(fv3.e);
                        h98Var2.a0.start();
                        frameLayout22.addView(h98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new v58(h98Var2, (byte) 4));
                        return;
                }
            }
        });
        this.M.addView(this.L, tye.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        j88 j88Var3 = this.e;
        j88Var3.getClass();
        j88Var3.a = xtb.v0(xtb.a7, j88Var3.b);
        j88Var3.a();
        j88Var3.invalidate();
        C0();
        D0();
        View view = this.fragmentView;
        i88 i88Var = new i88(this, (byte) 0);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(view, i88Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == es7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == es7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == es7.G3) {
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
        return v5f.a(new r10(this, (byte) 12), xtb.d6, xtb.G6, xtb.z6, xtb.i6, xtb.a7, xtb.B6, xtb.p7, xtb.f6, xtb.g6, xtb.O6, xtb.P6, xtb.Q6, xtb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        j88 j88Var = this.e;
        if (j88Var == null) {
            return super.isLightStatusBar();
        }
        if (lo2.h(j88Var.getColor()) > 0.699999988079071d) {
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
                String M0 = pf6.M0(i, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                if (z2) {
                    i2 = 2131752391;
                } else {
                    i2 = 2131743385;
                }
                pdVar.U = pf6.M0(i2, null);
                alertDialog$Builder.g(pf6.M0(2131751326, null), new i88(this, (byte) 1));
                alertDialog$Builder.j(pf6.M0(2131754201, null), new i88(this, (byte) 2));
                showDialog(pdVar);
                vub.X((TextView) pdVar.c(-2), xtb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h98.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.i5);
        getNotificationCenter().n(this, es7.H3);
        getNotificationCenter().n(this, es7.G3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                J0();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(stb stbVar) {
        this.s = stbVar;
    }
}
