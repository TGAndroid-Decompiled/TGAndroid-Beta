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
public final class bc8 extends e implements zu7 {
    public final s45 E;
    public final sm0 F;
    public final s45 G;
    public final sm0 H;
    public e I;
    public ts1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public fh4 N;
    public qua O;
    public FrameLayout P;
    public FrameLayout Q;
    public l61 R;
    public ub8 S;
    public boolean T;
    public ia9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ri1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final j5b b;
    public boolean b0;
    public final j5b c;
    public yv5 c0;
    public i46 d;
    public final ug9 d0;
    public db8 e;
    public final ug9 e0;
    public final int f;
    public ub8 h;
    public ub8 n;
    public boolean r;
    public iwb s;
    public final SparseIntArray w;
    public final n97 x;
    public final n97 y;

    public bc8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = nwb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = yv5.e;
        ug9 ug9Var = new ug9(0, false);
        this.d0 = ug9Var;
        ug9 ug9Var2 = new ug9(0, false);
        this.e0 = ug9Var2;
        s45 s45Var = new s45();
        this.E = s45Var;
        sm0 sm0Var = new sm0(s45Var, s45Var, s45Var);
        this.F = sm0Var;
        s45 s45Var2 = new s45();
        this.G = s45Var2;
        sm0 sm0Var2 = new sm0(s45Var2, s45Var2, s45Var2);
        this.H = sm0Var2;
        sm0Var.g = ug9Var;
        sm0Var.f = ug9Var2;
        sm0Var2.g = ug9Var;
        sm0Var2.f = ug9Var2;
        this.a = false;
        s5b.v(this.currentAccount, false).U();
        j5b j5bVar = new j5b(this.currentAccount, 0L, false);
        this.b = j5bVar;
        j5bVar.g(8, false);
        j5bVar.a();
        j5b j5bVar2 = new j5b(this.currentAccount, 0L, false);
        this.c = j5bVar2;
        j5bVar2.g(8, false);
        j5bVar2.f = true;
        j5bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new n97(0, false, false, this.resourceProvider);
        this.y = new n97(0, false, true, this.resourceProvider);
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
        return nwb.a(0.5f, f, i);
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc8.A0():void");
    }

    public final void B0() {
        jk jkVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new ys8((e) this, 23, true));
            return;
        }
        ub8 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        ub8 ub8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (F0 == ub8Var) {
                ub8Var = this.n;
            }
            ub8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
            ya8 ya8Var = new ya8(this, (byte) 1);
            long e = njc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                jkVar = jk.b;
            } else {
                jkVar = jk.a;
            }
            s5b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new ab8(this, jkVar, tL_starGiftUnique2, e, ya8Var));
            return;
        }
        if (F0 == ub8Var) {
            ub8Var = this.n;
        }
        if (ub8Var.J != null) {
            ub8Var.c();
        }
        A0();
        finishFragment();
        I0();
    }

    public final void C0() {
        this.E.a(getThemedColor(nwb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((qm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((qm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int themedColor;
        if (bm.B(getThemedColor(nwb.d6)) > 0.72d) {
            themedColor = vo2.f(0.085f, getThemedColor(nwb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(nwb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        s45 s45Var = this.G;
        if (s45Var.b != themedColor) {
            s45Var.a(themedColor);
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

    public final ub8 F0() {
        ts1 ts1Var = this.J;
        if (ts1Var != null && ts1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void G0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ya8 ya8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        k2b k2bVar = new k2b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        m2b m2bVar = new m2b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, k2bVar, this.currentAccount, j, j07.m(tL_starGiftUnique.num, ',', sb), false, new bb8(this, zArr, tL_starGiftUnique, j, ya8Var, (byte) 0));
        m2bVar.h.setOnDismissListener(new bg(zArr, ya8Var, (byte) 13));
        m2bVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ya8 ya8Var, k2b k2bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        s5b.u(this.currentAccount, k2bVar.a).f(k2bVar.b, tL_starGiftUnique, j, null, true, new lg7(u11Var, ya8Var, (byte) 7));
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc8.I0():void");
    }

    public final void J0() {
        qua quaVar = this.O;
        if (quaVar != null) {
            quaVar.setTextColor(getThemedColor(nwb.A8));
        }
        this.h.g();
        this.n.g();
        db8 db8Var = this.e;
        if (db8Var != null) {
            db8Var.a = nwb.w0(nwb.a7, db8Var.b);
            db8Var.a();
            db8Var.invalidate();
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
                ts1 ts1Var = this.J;
                if (ts1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = ts1Var.getPositionAnimated();
                }
                float a = r2f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                fh4 fh4Var = this.N;
                int f = vo2.f(a, tabsViewBackgroundColor, getThemedColor(nwb.d6));
                int f2 = vo2.f(a, -1, getThemedColor(nwb.a7));
                int f3 = vo2.f(a, -1, getThemedColor(nwb.z6));
                int f4 = vo2.f(a, tabsViewBackgroundColor, getThemedColor(nwb.G6));
                fh4Var.a.setColor(f);
                fh4Var.b.setColor(f2);
                fh4Var.d = f3;
                fh4Var.e = f4;
                fh4Var.invalidate();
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
        i46 i46Var = new i46((byte) 7, context, this);
        this.d = i46Var;
        this.fragmentView = i46Var;
        this.h = new ub8(this, context, 1);
        this.n = new ub8(this, context, 0);
        db8 db8Var = new db8(this, context, this.resourceProvider);
        this.e = db8Var;
        db8Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, k1f.e(-1, -2, 55));
        ts1 ts1Var = new ts1((byte) 5, context, this);
        this.J = ts1Var;
        ts1Var.setAdapter(new mo2(this, (byte) 4));
        i46Var.addView(this.J, k1f.e(-1, -1, 119));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        this.R = l61Var;
        l61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final bc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bc8 bc8Var = this.b;
                switch (b) {
                    case 0:
                        bc8Var.B0();
                        return;
                    case 1:
                        if (bc8Var.onBackPressed(true)) {
                            bc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        bc8 bc8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) bc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bc8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        bc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ri1 ri1Var = new ri1(bc8Var2, bc8Var2.getParentActivity(), canvas, (bc8Var2.L.getMeasuredWidth() / 2.0f) + f, (bc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        bc8Var2.Y = ri1Var;
                        ri1Var.setOnTouchListener(new m12((byte) 17));
                        bc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new si1(bc8Var2, (byte) 1));
                        bc8Var2.a0.addListener(new v48(bc8Var2, (byte) 4));
                        bc8Var2.a0.setDuration(400L);
                        bc8Var2.a0.setInterpolator(pv3.e);
                        bc8Var2.a0.start();
                        frameLayout2.addView(bc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new o28(bc8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, k1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        qm0 c = this.F.c(frameLayout2, null, false);
        c.q(v2e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        w7f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, k1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        zm0 zm0Var = new zm0(this.H.c(this.Q, null, false));
        zm0Var.b(bm.M(40.0f), true);
        zm0Var.H = 220;
        this.Q.setBackground(zm0Var);
        ub8 F0 = F0();
        l61 l61Var2 = this.R;
        if (l61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            dq4 dq4Var = F0.e;
            l61Var2.i((CharSequence) dq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) dq4Var.c, false);
        }
        i46Var.addView(this.Q, k1f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        i46Var.addView(frameLayout4, k1f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            fh4 fh4Var = new fh4(context);
            this.N = fh4Var;
            if (z) {
                i = 2131752395;
            } else {
                i = 2131743334;
            }
            String M0 = kh6.M0(i, null);
            if (z) {
                i2 = 2131752396;
            } else {
                i2 = 2131743335;
            }
            fh4Var.setTabs(M0, kh6.M0(i2, null));
            this.N.r = new ya8(this, (byte) 0);
            K0();
            this.M.addView(this.N, k1f.e(-1, 40, 17));
        } else {
            qua quaVar = new qua(context);
            this.O = quaVar;
            quaVar.l(kh6.M0(2131752394, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            lxb.W(this.O, nwb.A8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, k1f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        db8 db8Var2 = this.e;
        if (db8Var2 != null) {
            db8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = nwb.u8;
        lxb.R(imageView2, nwb.f0(getThemedColor(i3), 1, -1), null, lxb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final bc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bc8 bc8Var = this.b;
                switch (b) {
                    case 0:
                        bc8Var.B0();
                        return;
                    case 1:
                        if (bc8Var.onBackPressed(true)) {
                            bc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        bc8 bc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) bc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        bc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ri1 ri1Var = new ri1(bc8Var2, bc8Var2.getParentActivity(), canvas, (bc8Var2.L.getMeasuredWidth() / 2.0f) + f, (bc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        bc8Var2.Y = ri1Var;
                        ri1Var.setOnTouchListener(new m12((byte) 17));
                        bc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new si1(bc8Var2, (byte) 1));
                        bc8Var2.a0.addListener(new v48(bc8Var2, (byte) 4));
                        bc8Var2.a0.setDuration(400L);
                        bc8Var2.a0.setInterpolator(pv3.e);
                        bc8Var2.a0.start();
                        frameLayout22.addView(bc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new o28(bc8Var2, (byte) 13));
                        return;
                }
            }
        });
        w7f.a(this.K);
        this.M.addView(this.K, k1f.e(54, 54, 19));
        ia9 ia9Var = new ia9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = ia9Var;
        ia9Var.h = true;
        if (!this.T) {
            ia9Var.L(0);
            this.U.I(0);
        } else {
            ia9Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int x0 = nwb.x0(null, nwb.J9, false);
        this.U.M(x0, "Sunny");
        this.U.M(x0, "Path 6");
        this.U.M(x0, "Path");
        this.U.M(x0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        lxb.R(this.L, nwb.f0(getThemedColor(i3), 1, -1), null, lxb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final bc8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bc8 bc8Var = this.b;
                switch (b) {
                    case 0:
                        bc8Var.B0();
                        return;
                    case 1:
                        if (bc8Var.onBackPressed(true)) {
                            bc8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        bc8 bc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) bc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        bc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ri1 ri1Var = new ri1(bc8Var2, bc8Var2.getParentActivity(), canvas, (bc8Var2.L.getMeasuredWidth() / 2.0f) + f, (bc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        bc8Var2.Y = ri1Var;
                        ri1Var.setOnTouchListener(new m12((byte) 17));
                        bc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new si1(bc8Var2, (byte) 1));
                        bc8Var2.a0.addListener(new v48(bc8Var2, (byte) 4));
                        bc8Var2.a0.setDuration(400L);
                        bc8Var2.a0.setInterpolator(pv3.e);
                        bc8Var2.a0.start();
                        frameLayout22.addView(bc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new o28(bc8Var2, (byte) 13));
                        return;
                }
            }
        });
        this.M.addView(this.L, k1f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        db8 db8Var3 = this.e;
        db8Var3.getClass();
        db8Var3.a = nwb.w0(nwb.a7, db8Var3.b);
        db8Var3.a();
        db8Var3.invalidate();
        C0();
        D0();
        View view = this.fragmentView;
        cb8 cb8Var = new cb8(this, (byte) 0);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(view, cb8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == dv7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == dv7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == dv7.I3) {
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
    public final vv3 getEdgeToEdgeSupportMode() {
        return vv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 12), nwb.d6, nwb.G6, nwb.z6, nwb.i6, nwb.a7, nwb.B6, nwb.p7, nwb.f6, nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        db8 db8Var = this.e;
        if (db8Var == null) {
            return super.isLightStatusBar();
        }
        if (vo2.h(db8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131752393;
                } else {
                    i = 2131743333;
                }
                String M0 = kh6.M0(i, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (z2) {
                    i2 = 2131752392;
                } else {
                    i2 = 2131743332;
                }
                deVar.U = kh6.M0(i2, null);
                alertDialog$Builder.g(kh6.M0(2131751327, null), new cb8(this, (byte) 1));
                alertDialog$Builder.j(kh6.M0(2131754201, null), new cb8(this, (byte) 2));
                showDialog(deVar);
                lxb.X((TextView) deVar.d(-2), nwb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.k5);
        getNotificationCenter().n(this, dv7.J3);
        getNotificationCenter().n(this, dv7.I3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                J0();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(iwb iwbVar) {
        this.s = iwbVar;
    }
}
