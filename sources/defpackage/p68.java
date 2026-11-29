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
public final class p68 extends e implements kp7 {
    public final h15 E;
    public final lm0 F;
    public final h15 G;
    public final lm0 H;
    public e I;
    public is1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public xe4 N;
    public yoa O;
    public FrameLayout P;
    public FrameLayout Q;
    public c61 R;
    public i68 S;
    public boolean T;
    public q49 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public gi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final vza b;
    public boolean b0;
    public final vza c;
    public gs5 c0;
    public a46 d;
    public final jb9 d0;
    public r58 e;
    public final jb9 e0;
    public final int f;
    public i68 h;
    public i68 n;
    public boolean r;
    public wqb s;
    public final SparseIntArray w;
    public final s57 x;
    public final s57 y;

    public p68() {
        super(null);
        this.f = hm.L(6.0f);
        this.w = new SparseIntArray();
        boolean o = brb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = gs5.e;
        jb9 jb9Var = new jb9(0, false);
        this.d0 = jb9Var;
        jb9 jb9Var2 = new jb9(0, false);
        this.e0 = jb9Var2;
        h15 h15Var = new h15();
        this.E = h15Var;
        lm0 lm0Var = new lm0(h15Var, h15Var, h15Var);
        this.F = lm0Var;
        h15 h15Var2 = new h15();
        this.G = h15Var2;
        lm0 lm0Var2 = new lm0(h15Var2, h15Var2, h15Var2);
        this.H = lm0Var2;
        lm0Var.g = jb9Var;
        lm0Var.f = jb9Var2;
        lm0Var2.g = jb9Var;
        lm0Var2.f = jb9Var2;
        this.a = false;
        e0b.v(this.currentAccount, false).U();
        vza vzaVar = new vza(this.currentAccount, 0L, false);
        this.b = vzaVar;
        vzaVar.g(8, false);
        vzaVar.a();
        vza vzaVar2 = new vza(this.currentAccount, 0L, false);
        this.c = vzaVar2;
        vzaVar2.g(8, false);
        vzaVar2.f = true;
        vzaVar2.a();
        this.resourceProvider = new ge(this, (byte) 3);
        this.x = new s57(0, false, false, this.resourceProvider);
        this.y = new s57(0, false, true, this.resourceProvider);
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
        if (hm.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return brb.a(0.5f, f, i);
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p68.A0():void");
    }

    public final void B0() {
        pk pkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new jn8((e) this, 23, true));
            return;
        }
        i68 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        i68 i68Var = this.h;
        if (tL_starGiftUnique != null) {
            if (F0 == i68Var) {
                i68Var = this.n;
            }
            i68Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
            m58 m58Var = new m58(this, (byte) 1);
            long e = aec.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                pkVar = pk.b;
            } else {
                pkVar = pk.a;
            }
            e0b.u(this.currentAccount, pkVar).E(tL_starGiftUnique2, e, null, true, new o58(this, pkVar, tL_starGiftUnique2, e, m58Var));
            return;
        }
        if (F0 == i68Var) {
            i68Var = this.n;
        }
        if (i68Var.J != null) {
            i68Var.c();
        }
        A0();
        finishFragment();
        I0();
    }

    public final void C0() {
        this.E.a(getThemedColor(brb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((jm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((jm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int themedColor;
        if (hm.B(getThemedColor(brb.d6)) > 0.72d) {
            themedColor = co2.f(0.085f, getThemedColor(brb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(brb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        h15 h15Var = this.G;
        if (h15Var.b != themedColor) {
            h15Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((jm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final i68 F0() {
        is1 is1Var = this.J;
        if (is1Var != null && is1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void G0(pk pkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, m58 m58Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        vwa vwaVar = new vwa(pkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        xwa xwaVar = new xwa(getParentActivity(), this.resourceProvider, tL_starGiftUnique, vwaVar, this.currentAccount, j, ow6.m(tL_starGiftUnique.num, ',', sb), false, new p58(this, zArr, tL_starGiftUnique, j, m58Var, (byte) 0));
        xwaVar.h.setOnDismissListener(new hg(zArr, m58Var, (byte) 13));
        xwaVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, m58 m58Var, vwa vwaVar, l11 l11Var) {
        zArr[0] = true;
        l11Var.d();
        e0b.u(this.currentAccount, vwaVar.a).f(vwaVar.b, tL_starGiftUnique, j, null, true, new yb7(l11Var, m58Var, (byte) 8));
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p68.I0():void");
    }

    public final void J0() {
        yoa yoaVar = this.O;
        if (yoaVar != null) {
            yoaVar.setTextColor(getThemedColor(brb.A8));
        }
        this.h.g();
        this.n.g();
        r58 r58Var = this.e;
        if (r58Var != null) {
            r58Var.a = brb.v0(brb.a7, r58Var.b);
            r58Var.a();
            r58Var.invalidate();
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
                float a = owe.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                xe4 xe4Var = this.N;
                int f = co2.f(a, tabsViewBackgroundColor, getThemedColor(brb.d6));
                int f2 = co2.f(a, -1, getThemedColor(brb.a7));
                int f3 = co2.f(a, -1, getThemedColor(brb.z6));
                int f4 = co2.f(a, tabsViewBackgroundColor, getThemedColor(brb.G6));
                xe4Var.a.setColor(f);
                xe4Var.b.setColor(f2);
                xe4Var.d = f3;
                xe4Var.e = f4;
                xe4Var.invalidate();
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
        a46 a46Var = new a46((byte) 6, context, this);
        this.d = a46Var;
        this.fragmentView = a46Var;
        this.h = new i68(this, context, 1);
        this.n = new i68(this, context, 0);
        r58 r58Var = new r58(this, context, this.resourceProvider);
        this.e = r58Var;
        r58Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, dve.e(-1, -2, 55));
        is1 is1Var = new is1((byte) 5, context, this);
        this.J = is1Var;
        is1Var.setAdapter(new tn2(this, (byte) 4));
        a46Var.addView(this.J, dve.e(-1, -1, 119));
        c61 c61Var = new c61(getResourceProvider(), context, true);
        this.R = c61Var;
        c61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final p68 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p68 p68Var = this.b;
                switch (b) {
                    case 0:
                        p68Var.B0();
                        return;
                    case 1:
                        if (p68Var.onBackPressed(true)) {
                            p68Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        p68 p68Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) p68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        p68Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        p68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        p68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        gi1 gi1Var = new gi1(p68Var2, p68Var2.getParentActivity(), canvas, (p68Var2.L.getMeasuredWidth() / 2.0f) + f, (p68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        p68Var2.Y = gi1Var;
                        gi1Var.setOnTouchListener(new a12((byte) 17));
                        p68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        p68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new hi1(p68Var2, (byte) 1));
                        p68Var2.a0.addListener(new zb5(p68Var2, (byte) 28));
                        p68Var2.a0.setDuration(400L);
                        p68Var2.a0.setInterpolator(mu3.e);
                        p68Var2.a0.start();
                        frameLayout2.addView(p68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hm.c3(new z48(p68Var2, (byte) 2));
                        return;
                }
            }
        });
        this.P.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.P.addView(this.R, dve.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        jm0 c = this.F.c(frameLayout2, null, false);
        c.q(swd.j(this.resourceProvider));
        c.s(hm.L(28.0f));
        c.r(hm.L(5.0f));
        frameLayout2.setBackground(c);
        s1f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, dve.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rm0 rm0Var = new rm0(this.H.c(this.Q, null, false));
        rm0Var.b(hm.L(40.0f), true);
        rm0Var.H = 220;
        this.Q.setBackground(rm0Var);
        i68 F0 = F0();
        c61 c61Var2 = this.R;
        if (c61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            pk4 pk4Var = F0.e;
            c61Var2.i((CharSequence) pk4Var.b, false, true);
            this.R.g((SpannableStringBuilder) pk4Var.c, false);
        }
        a46Var.addView(this.Q, dve.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        a46Var.addView(frameLayout4, dve.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            xe4 xe4Var = new xe4(context);
            this.N = xe4Var;
            if (z) {
                i = 2131752370;
            } else {
                i = 2131743369;
            }
            String M0 = nd6.M0(i, null);
            if (z) {
                i2 = 2131752371;
            } else {
                i2 = 2131743370;
            }
            xe4Var.setTabs(M0, nd6.M0(i2, null));
            this.N.r = new m58(this, (byte) 0);
            K0();
            this.M.addView(this.N, dve.e(-1, 40, 17));
        } else {
            yoa yoaVar = new yoa(context);
            this.O = yoaVar;
            yoaVar.l(nd6.M0(2131752369, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            asb.W(this.O, brb.A8, getResourceProvider());
            this.O.setTypeface(hm.o());
            this.M.addView(this.O, dve.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        r58 r58Var2 = this.e;
        if (r58Var2 != null) {
            r58Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                hm.k3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = brb.u8;
        asb.R(imageView2, brb.f0(getThemedColor(i3), 1, -1), null, asb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231244);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final p68 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p68 p68Var = this.b;
                switch (b) {
                    case 0:
                        p68Var.B0();
                        return;
                    case 1:
                        if (p68Var.onBackPressed(true)) {
                            p68Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        p68 p68Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) p68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        p68Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        p68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        p68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        gi1 gi1Var = new gi1(p68Var2, p68Var2.getParentActivity(), canvas, (p68Var2.L.getMeasuredWidth() / 2.0f) + f, (p68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        p68Var2.Y = gi1Var;
                        gi1Var.setOnTouchListener(new a12((byte) 17));
                        p68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        p68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new hi1(p68Var2, (byte) 1));
                        p68Var2.a0.addListener(new zb5(p68Var2, (byte) 28));
                        p68Var2.a0.setDuration(400L);
                        p68Var2.a0.setInterpolator(mu3.e);
                        p68Var2.a0.start();
                        frameLayout22.addView(p68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hm.c3(new z48(p68Var2, (byte) 2));
                        return;
                }
            }
        });
        s1f.a(this.K);
        this.M.addView(this.K, dve.e(54, 54, 19));
        q49 q49Var = new q49(2131624235, hm.L(28.0f), hm.L(28.0f), true, null);
        this.U = q49Var;
        q49Var.h = true;
        if (!this.T) {
            q49Var.K(0);
            this.U.H(0);
        } else {
            q49Var.H(35);
            this.U.K(36);
        }
        this.U.a0 = true;
        int w0 = brb.w0(null, brb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        asb.R(this.L, brb.f0(getThemedColor(i3), 1, -1), null, asb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final p68 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p68 p68Var = this.b;
                switch (b) {
                    case 0:
                        p68Var.B0();
                        return;
                    case 1:
                        if (p68Var.onBackPressed(true)) {
                            p68Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        p68 p68Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) p68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        p68Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        p68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        p68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        gi1 gi1Var = new gi1(p68Var2, p68Var2.getParentActivity(), canvas, (p68Var2.L.getMeasuredWidth() / 2.0f) + f, (p68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        p68Var2.Y = gi1Var;
                        gi1Var.setOnTouchListener(new a12((byte) 17));
                        p68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        p68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new hi1(p68Var2, (byte) 1));
                        p68Var2.a0.addListener(new zb5(p68Var2, (byte) 28));
                        p68Var2.a0.setDuration(400L);
                        p68Var2.a0.setInterpolator(mu3.e);
                        p68Var2.a0.start();
                        frameLayout22.addView(p68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hm.c3(new z48(p68Var2, (byte) 2));
                        return;
                }
            }
        });
        this.M.addView(this.L, dve.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        r58 r58Var3 = this.e;
        r58Var3.getClass();
        r58Var3.a = brb.v0(brb.a7, r58Var3.b);
        r58Var3.a();
        r58Var3.invalidate();
        C0();
        D0();
        View view = this.fragmentView;
        q58 q58Var = new q58(this, (byte) 0);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(view, q58Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == op7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == op7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == op7.G3) {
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
    public final su3 getEdgeToEdgeSupportMode() {
        return su3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return j2f.a(new t10(this, (byte) 12), brb.d6, brb.G6, brb.z6, brb.i6, brb.a7, brb.B6, brb.p7, brb.f6, brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        r58 r58Var = this.e;
        if (r58Var == null) {
            return super.isLightStatusBar();
        }
        if (co2.h(r58Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131752368;
                } else {
                    i = 2131743368;
                }
                String M0 = nd6.M0(i, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                if (z2) {
                    i2 = 2131752367;
                } else {
                    i2 = 2131743367;
                }
                ieVar.U = nd6.M0(i2, null);
                alertDialog$Builder.g(nd6.M0(2131751302, null), new q58(this, (byte) 1));
                alertDialog$Builder.j(nd6.M0(2131754177, null), new q58(this, (byte) 2));
                showDialog(ieVar);
                asb.X((TextView) ieVar.c(-2), brb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p68.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.i5);
        getNotificationCenter().n(this, op7.H3);
        getNotificationCenter().n(this, op7.G3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                J0();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(wqb wqbVar) {
        this.s = wqbVar;
    }
}
