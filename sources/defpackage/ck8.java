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
public final class ck8 extends e implements r28 {
    public final fb5 H;
    public final jo0 I;
    public final fb5 J;
    public final jo0 K;
    public e L;
    public eu1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public lm4 Q;
    public q4b R;
    public FrameLayout S;
    public FrameLayout T;
    public d81 U;
    public vj8 V;
    public boolean W;
    public vi9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final qfb b;
    public ik1 b0;
    public final qfb c;
    public float c0;
    public ff6 d;
    public ValueAnimator d0;
    public ej8 e;
    public boolean e0;
    public final int f;
    public x26 f0;
    public final hp9 g0;
    public vj8 h;
    public final hp9 h0;
    public vj8 n;
    public boolean r;
    public z6c s;
    public final SparseIntArray w;
    public final qg7 x;
    public final qg7 y;

    public ck8() {
        super(null);
        this.f = cn.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = d7c.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = x26.e;
        hp9 hp9Var = new hp9(0, false);
        this.g0 = hp9Var;
        hp9 hp9Var2 = new hp9(0, false);
        this.h0 = hp9Var2;
        fb5 fb5Var = new fb5();
        this.H = fb5Var;
        jo0 jo0Var = new jo0(fb5Var, fb5Var, fb5Var);
        this.I = jo0Var;
        fb5 fb5Var2 = new fb5();
        this.J = fb5Var2;
        jo0 jo0Var2 = new jo0(fb5Var2, fb5Var2, fb5Var2);
        this.K = jo0Var2;
        jo0Var.g = hp9Var;
        jo0Var.f = hp9Var2;
        jo0Var2.g = hp9Var;
        jo0Var2.f = hp9Var2;
        this.a = false;
        zfb.v(this.currentAccount, false).U();
        qfb qfbVar = new qfb(this.currentAccount, 0L, false);
        this.b = qfbVar;
        qfbVar.g(8, false);
        qfbVar.a();
        qfb qfbVar2 = new qfb(this.currentAccount, 0L, false);
        this.c = qfbVar2;
        qfbVar2.g(8, false);
        qfbVar2.f = true;
        qfbVar2.a();
        this.resourceProvider = new af(this, (byte) 3);
        this.x = new qg7(0, false, false, this.resourceProvider);
        this.y = new qg7(0, false, true, this.resourceProvider);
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
        return d7c.a(0.5f, f, i);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck8.I0():void");
    }

    public final void J0() {
        kl klVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new a19((e) this, 23, true));
            return;
        }
        vj8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        vj8 vj8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (N0 == vj8Var) {
                vj8Var = this.n;
            }
            vj8Var.c();
            this.r = true;
            this.U.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
            zi8 zi8Var = new zi8(this, (byte) 1);
            long e = yuc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                klVar = kl.b;
            } else {
                klVar = kl.a;
            }
            zfb.u(this.currentAccount, klVar).E(tL_starGiftUnique2, e, null, true, new bj8(this, klVar, tL_starGiftUnique2, e, zi8Var));
            return;
        }
        if (N0 == vj8Var) {
            vj8Var = this.n;
        }
        if (vj8Var.M != null) {
            vj8Var.c();
        }
        I0();
        finishFragment();
        Q0();
    }

    public final void K0() {
        this.H.a(getThemedColor(d7c.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((ho0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((ho0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int themedColor;
        if (cn.B(getThemedColor(d7c.X5)) > 0.72d) {
            themedColor = mr2.f(0.085f, getThemedColor(d7c.U6), this.e.getColor());
        } else {
            themedColor = getThemedColor(d7c.U6);
        }
        this.d.setBackgroundColor(themedColor);
        fb5 fb5Var = this.J;
        if (fb5Var.b != themedColor) {
            fb5Var.a(themedColor);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((ho0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final vj8 N0() {
        eu1 eu1Var = this.M;
        if (eu1Var != null && eu1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void O0(kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, zi8 zi8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        qcb qcbVar = new qcb(klVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        scb scbVar = new scb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, qcbVar, this.currentAccount, j, jz6.l(tL_starGiftUnique.num, ',', sb), false, new cj8(this, zArr, tL_starGiftUnique, j, zi8Var, (byte) 0));
        scbVar.h.setOnDismissListener(new ch(zArr, zi8Var, (byte) 13));
        scbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, zi8 zi8Var, qcb qcbVar, j31 j31Var) {
        zArr[0] = true;
        j31Var.d();
        zfb.u(this.currentAccount, qcbVar.a).f(qcbVar.b, tL_starGiftUnique, j, null, true, new ym7(j31Var, zi8Var, (byte) 9));
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck8.Q0():void");
    }

    public final void R0() {
        q4b q4bVar = this.R;
        if (q4bVar != null) {
            q4bVar.setTextColor(getThemedColor(d7c.u8));
        }
        this.h.g();
        this.n.g();
        ej8 ej8Var = this.e;
        if (ej8Var != null) {
            ej8Var.a = d7c.u0(d7c.U6, ej8Var.b);
            ej8Var.a();
            ej8Var.invalidate();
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
                eu1 eu1Var = this.M;
                if (eu1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = eu1Var.getPositionAnimated();
                }
                float a = igf.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                lm4 lm4Var = this.Q;
                int f = mr2.f(a, tabsViewBackgroundColor, getThemedColor(d7c.X5));
                int f2 = mr2.f(a, -1, getThemedColor(d7c.U6));
                int f3 = mr2.f(a, -1, getThemedColor(d7c.t6));
                int f4 = mr2.f(a, tabsViewBackgroundColor, getThemedColor(d7c.A6));
                lm4Var.a.setColor(f);
                lm4Var.b.setColor(f2);
                lm4Var.d = f3;
                lm4Var.e = f4;
                lm4Var.invalidate();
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
        ff6 ff6Var = new ff6((byte) 6, context, this);
        this.d = ff6Var;
        this.fragmentView = ff6Var;
        this.h = new vj8(this, context, 1);
        this.n = new vj8(this, context, 0);
        ej8 ej8Var = new ej8(this, context, this.resourceProvider);
        this.e = ej8Var;
        ej8Var.I = true;
        this.n.j(false);
        this.n.addView(this.e, 2, eff.e(-1, -2, 55));
        eu1 eu1Var = new eu1((byte) 5, context, this);
        this.M = eu1Var;
        eu1Var.setAdapter(new dr2(this, (byte) 4));
        ff6Var.addView(this.M, eff.e(-1, -1, 119));
        d81 d81Var = new d81(getResourceProvider(), context, true);
        this.U = d81Var;
        d81Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ck8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ck8 ck8Var = this.b;
                switch (b) {
                    case 0:
                        ck8Var.J0();
                        return;
                    case 1:
                        if (ck8Var.onBackPressed(true)) {
                            ck8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ck8 ck8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) ck8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ck8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        ck8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ck8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ik1 ik1Var = new ik1(ck8Var2, ck8Var2.getParentActivity(), canvas, (ck8Var2.O.getMeasuredWidth() / 2.0f) + f, (ck8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ck8Var2.b0 = ik1Var;
                        ik1Var.setOnTouchListener(new v72((byte) 13));
                        ck8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ck8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new jk1(ck8Var2, (byte) 1));
                        ck8Var2.d0.addListener(new a58(ck8Var2, (byte) 7));
                        ck8Var2.d0.setDuration(400L);
                        ck8Var2.d0.setInterpolator(xz3.e);
                        ck8Var2.d0.start();
                        frameLayout2.addView(ck8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new p18(ck8Var2, (byte) 23));
                        return;
                }
            }
        });
        this.S.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.S.addView(this.U, eff.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.S;
        ho0 c = this.I.c(frameLayout2, null, false);
        c.q(che.j(this.resourceProvider));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        frameLayout2.setBackground(c);
        slf.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T = frameLayout3;
        frameLayout3.addView(this.S, eff.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        qo0 qo0Var = new qo0(this.K.c(this.T, null, false));
        qo0Var.b(cn.M(40.0f), true);
        qo0Var.K = 220;
        this.T.setBackground(qo0Var);
        vj8 N0 = N0();
        d81 d81Var2 = this.U;
        if (d81Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            yi4 yi4Var = N0.e;
            d81Var2.i((CharSequence) yi4Var.b, false, true);
            this.U.g((SpannableStringBuilder) yi4Var.c, false);
        }
        ff6Var.addView(this.T, eff.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.P = frameLayout4;
        ff6Var.addView(frameLayout4, eff.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            lm4 lm4Var = new lm4(context);
            this.Q = lm4Var;
            if (z) {
                i = 2131752361;
            } else {
                i = 2131743195;
            }
            String M0 = uo6.M0(i, null);
            if (z) {
                i2 = 2131752362;
            } else {
                i2 = 2131743196;
            }
            lm4Var.setTabs(M0, uo6.M0(i2, null));
            this.Q.r = new zi8(this, (byte) 0);
            S0();
            this.P.addView(this.Q, eff.e(-1, 40, 17));
        } else {
            q4b q4bVar = new q4b(context);
            this.R = q4bVar;
            q4bVar.l(uo6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            f8c.W(this.R, d7c.u8, getResourceProvider());
            this.R.setTypeface(cn.o());
            this.P.addView(this.R, eff.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        ej8 ej8Var2 = this.e;
        if (ej8Var2 != null) {
            ej8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                cn.o3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i3 = d7c.o8;
        f8c.R(imageView2, d7c.d0(getThemedColor(i3), 1, -1), null, f8c.M(i3), getResourceProvider());
        this.N.setImageResource(2131231249);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final ck8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ck8 ck8Var = this.b;
                switch (b) {
                    case 0:
                        ck8Var.J0();
                        return;
                    case 1:
                        if (ck8Var.onBackPressed(true)) {
                            ck8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ck8 ck8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ck8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ck8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ck8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ck8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ik1 ik1Var = new ik1(ck8Var2, ck8Var2.getParentActivity(), canvas, (ck8Var2.O.getMeasuredWidth() / 2.0f) + f, (ck8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ck8Var2.b0 = ik1Var;
                        ik1Var.setOnTouchListener(new v72((byte) 13));
                        ck8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ck8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new jk1(ck8Var2, (byte) 1));
                        ck8Var2.d0.addListener(new a58(ck8Var2, (byte) 7));
                        ck8Var2.d0.setDuration(400L);
                        ck8Var2.d0.setInterpolator(xz3.e);
                        ck8Var2.d0.start();
                        frameLayout22.addView(ck8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new p18(ck8Var2, (byte) 23));
                        return;
                }
            }
        });
        slf.a(this.N);
        this.P.addView(this.N, eff.e(54, 54, 19));
        vi9 vi9Var = new vi9(2131624252, cn.M(28.0f), cn.M(28.0f), true, null);
        this.X = vi9Var;
        vi9Var.h = true;
        if (!this.W) {
            vi9Var.L(0);
            this.X.I(0);
        } else {
            vi9Var.I(35);
            this.X.L(36);
        }
        this.X.d0 = true;
        int v0 = d7c.v0(null, d7c.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        f8c.R(this.O, d7c.d0(getThemedColor(i3), 1, -1), null, f8c.M(i3), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) {
            public final ck8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ck8 ck8Var = this.b;
                switch (b) {
                    case 0:
                        ck8Var.J0();
                        return;
                    case 1:
                        if (ck8Var.onBackPressed(true)) {
                            ck8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        ck8 ck8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ck8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ck8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ck8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ck8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ik1 ik1Var = new ik1(ck8Var2, ck8Var2.getParentActivity(), canvas, (ck8Var2.O.getMeasuredWidth() / 2.0f) + f, (ck8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ck8Var2.b0 = ik1Var;
                        ik1Var.setOnTouchListener(new v72((byte) 13));
                        ck8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ck8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new jk1(ck8Var2, (byte) 1));
                        ck8Var2.d0.addListener(new a58(ck8Var2, (byte) 7));
                        ck8Var2.d0.setDuration(400L);
                        ck8Var2.d0.setInterpolator(xz3.e);
                        ck8Var2.d0.start();
                        frameLayout22.addView(ck8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new p18(ck8Var2, (byte) 23));
                        return;
                }
            }
        });
        this.P.addView(this.O, eff.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        ej8 ej8Var3 = this.e;
        ej8Var3.getClass();
        ej8Var3.a = d7c.u0(d7c.U6, ej8Var3.b);
        ej8Var3.a();
        ej8Var3.invalidate();
        K0();
        L0();
        View view = this.fragmentView;
        dj8 dj8Var = new dj8(this, (byte) 0);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(view, dj8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == v28.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == v28.M3) {
                this.h.d();
                this.n.d();
            } else if (i == v28.L3) {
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
    public final d04 getEdgeToEdgeSupportMode() {
        return d04.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 12), d7c.X5, d7c.A6, d7c.t6, d7c.c6, d7c.U6, d7c.v6, d7c.j7, d7c.Z5, d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
    }

    @Override
    public final boolean isLightStatusBar() {
        ej8 ej8Var = this.e;
        if (ej8Var == null) {
            return super.isLightStatusBar();
        }
        if (mr2.h(ej8Var.getColor()) > 0.699999988079071d) {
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
                String M0 = uo6.M0(i, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                if (z2) {
                    i2 = 2131752358;
                } else {
                    i2 = 2131743193;
                }
                efVar.X = uo6.M0(i2, null);
                alertDialog$Builder.g(uo6.M0(2131751292, null), new dj8(this, (byte) 1));
                alertDialog$Builder.j(uo6.M0(2131754169, null), new dj8(this, (byte) 2));
                showDialog(efVar);
                f8c.X((TextView) efVar.d(-2), d7c.k7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.o5);
        getNotificationCenter().n(this, v28.M3);
        getNotificationCenter().n(this, v28.L3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                R0();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(z6c z6cVar) {
        this.s = z6cVar;
    }
}
