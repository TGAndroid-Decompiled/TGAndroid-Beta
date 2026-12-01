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
public final class q88 extends e implements jr7 {
    public final e25 E;
    public final wl0 F;
    public final e25 G;
    public final wl0 H;
    public e I;
    public vr1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public sf4 N;
    public dra O;
    public FrameLayout P;
    public FrameLayout Q;
    public o51 R;
    public j88 S;
    public boolean T;
    public r69 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public uh1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final z1b b;
    public boolean b0;
    public final z1b c;
    public lt5 c0;
    public g56 d;
    public final kd9 d0;
    public s78 e;
    public final kd9 e0;
    public final int f;
    public j88 h;
    public j88 n;
    public boolean r;
    public ysb s;
    public final SparseIntArray w;
    public final z67 x;
    public final z67 y;

    public q88() {
        super(null);
        this.f = gl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = ctb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = lt5.e;
        kd9 kd9Var = new kd9(0, false);
        this.d0 = kd9Var;
        kd9 kd9Var2 = new kd9(0, false);
        this.e0 = kd9Var2;
        e25 e25Var = new e25();
        this.E = e25Var;
        wl0 wl0Var = new wl0(e25Var, e25Var, e25Var);
        this.F = wl0Var;
        e25 e25Var2 = new e25();
        this.G = e25Var2;
        wl0 wl0Var2 = new wl0(e25Var2, e25Var2, e25Var2);
        this.H = wl0Var2;
        wl0Var.g = kd9Var;
        wl0Var.f = kd9Var2;
        wl0Var2.g = kd9Var;
        wl0Var2.f = kd9Var2;
        this.a = false;
        i2b.v(this.currentAccount, false).U();
        z1b z1bVar = new z1b(this.currentAccount, 0L, false);
        this.b = z1bVar;
        z1bVar.g(8, false);
        z1bVar.a();
        z1b z1bVar2 = new z1b(this.currentAccount, 0L, false);
        this.c = z1bVar2;
        z1bVar2.g(8, false);
        z1bVar2.f = true;
        z1bVar2.a();
        this.resourceProvider = new fd(this, (byte) 3);
        this.x = new z67(0, false, false, this.resourceProvider);
        this.y = new z67(0, false, true, this.resourceProvider);
    }

    public static boolean D0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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

    public static int y0(int i) {
        boolean z;
        float f;
        if (gl.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return ctb.a(0.5f, f, i);
    }

    public final void A0() {
        oj ojVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new np8((e) this, 23, true));
            return;
        }
        j88 E0 = E0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = E0.J;
        j88 j88Var = this.h;
        if (tL_starGiftUnique != null) {
            if (E0 == j88Var) {
                j88Var = this.n;
            }
            j88Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = E0.J;
            n78 n78Var = new n78(this, (byte) 1);
            long e = bgc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                ojVar = oj.b;
            } else {
                ojVar = oj.a;
            }
            i2b.u(this.currentAccount, ojVar).E(tL_starGiftUnique2, e, null, true, new p78(this, ojVar, tL_starGiftUnique2, e, n78Var));
            return;
        }
        if (E0 == j88Var) {
            j88Var = this.n;
        }
        if (j88Var.J != null) {
            j88Var.c();
        }
        z0();
        finishFragment();
        H0();
    }

    public final void B0() {
        this.E.a(getThemedColor(ctb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((ul0) this.P.getBackground()).updateColors();
        C0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((ul0) it.next()).updateColors();
        }
    }

    public final void C0() {
        int themedColor;
        if (gl.B(getThemedColor(ctb.d6)) > 0.72d) {
            themedColor = yn2.f(0.085f, getThemedColor(ctb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(ctb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        e25 e25Var = this.G;
        if (e25Var.b != themedColor) {
            e25Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((ul0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final j88 E0() {
        vr1 vr1Var = this.J;
        if (vr1Var != null && vr1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void F0(oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, n78 n78Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        zya zyaVar = new zya(ojVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        bza bzaVar = new bza(getParentActivity(), this.resourceProvider, tL_starGiftUnique, zyaVar, this.currentAccount, j, sw6.m(tL_starGiftUnique.num, ',', sb), false, new q78(this, zArr, tL_starGiftUnique, j, n78Var, (byte) 0));
        bzaVar.h.setOnDismissListener(new ff(zArr, n78Var, (byte) 13));
        bzaVar.b();
    }

    public final void G0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, n78 n78Var, zya zyaVar, x01 x01Var) {
        zArr[0] = true;
        x01Var.d();
        i2b.u(this.currentAccount, zyaVar.a).f(zyaVar.b, tL_starGiftUnique, j, null, true, new td7(x01Var, n78Var, (byte) 7));
    }

    public final void H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q88.H0():void");
    }

    public final void I0() {
        dra draVar = this.O;
        if (draVar != null) {
            draVar.setTextColor(getThemedColor(ctb.A8));
        }
        this.h.g();
        this.n.g();
        s78 s78Var = this.e;
        if (s78Var != null) {
            s78Var.a = ctb.v0(ctb.a7, s78Var.b);
            s78Var.a();
            s78Var.invalidate();
        }
        J0();
        B0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void J0() {
        float positionAnimated;
        if (this.e != null) {
            C0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                vr1 vr1Var = this.J;
                if (vr1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = vr1Var.getPositionAnimated();
                }
                float a = aze.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                sf4 sf4Var = this.N;
                int f = yn2.f(a, tabsViewBackgroundColor, getThemedColor(ctb.d6));
                int f2 = yn2.f(a, -1, getThemedColor(ctb.a7));
                int f3 = yn2.f(a, -1, getThemedColor(ctb.z6));
                int f4 = yn2.f(a, tabsViewBackgroundColor, getThemedColor(ctb.G6));
                sf4Var.a.setColor(f);
                sf4Var.b.setColor(f2);
                sf4Var.d = f3;
                sf4Var.e = f4;
                sf4Var.invalidate();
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
        g56 g56Var = new g56((byte) 6, context, this);
        this.d = g56Var;
        this.fragmentView = g56Var;
        this.h = new j88(this, context, 1);
        this.n = new j88(this, context, 0);
        s78 s78Var = new s78(this, context, this.resourceProvider);
        this.e = s78Var;
        s78Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, uxe.e(-1, -2, 55));
        vr1 vr1Var = new vr1((byte) 5, context, this);
        this.J = vr1Var;
        vr1Var.setAdapter(new pn2(this, (byte) 4));
        g56Var.addView(this.J, uxe.e(-1, -1, 119));
        o51 o51Var = new o51(getResourceProvider(), context, true);
        this.R = o51Var;
        o51Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final q88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q88 q88Var = this.b;
                switch (b) {
                    case 0:
                        q88Var.A0();
                        return;
                    case 1:
                        if (q88Var.onBackPressed(true)) {
                            q88Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        q88 q88Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) q88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        q88Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        q88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        q88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(q88Var2, q88Var2.getParentActivity(), canvas, (q88Var2.L.getMeasuredWidth() / 2.0f) + f, (q88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        q88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        q88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        q88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(q88Var2, (byte) 1));
                        q88Var2.a0.addListener(new gd5(q88Var2, (byte) 28));
                        q88Var2.a0.setDuration(400L);
                        q88Var2.a0.setInterpolator(mu3.e);
                        q88Var2.a0.start();
                        frameLayout2.addView(q88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new a78(q88Var2, (byte) 2));
                        return;
                }
            }
        });
        this.P.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.P.addView(this.R, uxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        ul0 c = this.F.c(frameLayout2, null, false);
        c.q(hzd.j(this.resourceProvider));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        frameLayout2.setBackground(c);
        f4f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, uxe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        cm0 cm0Var = new cm0(this.H.c(this.Q, null, false));
        cm0Var.b(gl.M(40.0f), true);
        cm0Var.H = 220;
        this.Q.setBackground(cm0Var);
        j88 E0 = E0();
        o51 o51Var2 = this.R;
        if (o51Var2 != null && E0 != null && E0 != this.S) {
            this.S = E0;
            jl4 jl4Var = E0.e;
            o51Var2.i((CharSequence) jl4Var.b, false, true);
            this.R.g((SpannableStringBuilder) jl4Var.c, false);
        }
        g56Var.addView(this.Q, uxe.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        g56Var.addView(frameLayout4, uxe.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            sf4 sf4Var = new sf4(context);
            this.N = sf4Var;
            if (z) {
                i = 2131752394;
            } else {
                i = 2131743393;
            }
            String M0 = ve6.M0(i, null);
            if (z) {
                i2 = 2131752395;
            } else {
                i2 = 2131743394;
            }
            sf4Var.setTabs(M0, ve6.M0(i2, null));
            this.N.r = new n78(this, (byte) 0);
            J0();
            this.M.addView(this.N, uxe.e(-1, 40, 17));
        } else {
            dra draVar = new dra(context);
            this.O = draVar;
            draVar.l(ve6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            aub.W(this.O, ctb.A8, getResourceProvider());
            this.O.setTypeface(gl.o());
            this.M.addView(this.O, uxe.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        s78 s78Var2 = this.e;
        if (s78Var2 != null) {
            s78Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                gl.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = ctb.u8;
        aub.R(imageView2, ctb.f0(getThemedColor(i3), 1, -1), null, aub.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final q88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q88 q88Var = this.b;
                switch (b) {
                    case 0:
                        q88Var.A0();
                        return;
                    case 1:
                        if (q88Var.onBackPressed(true)) {
                            q88Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        q88 q88Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) q88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        q88Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        q88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        q88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(q88Var2, q88Var2.getParentActivity(), canvas, (q88Var2.L.getMeasuredWidth() / 2.0f) + f, (q88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        q88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        q88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        q88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(q88Var2, (byte) 1));
                        q88Var2.a0.addListener(new gd5(q88Var2, (byte) 28));
                        q88Var2.a0.setDuration(400L);
                        q88Var2.a0.setInterpolator(mu3.e);
                        q88Var2.a0.start();
                        frameLayout22.addView(q88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new a78(q88Var2, (byte) 2));
                        return;
                }
            }
        });
        f4f.a(this.K);
        this.M.addView(this.K, uxe.e(54, 54, 19));
        r69 r69Var = new r69(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
        this.U = r69Var;
        r69Var.h = true;
        if (!this.T) {
            r69Var.K(0);
            this.U.H(0);
        } else {
            r69Var.H(35);
            this.U.K(36);
        }
        this.U.a0 = true;
        int w0 = ctb.w0(null, ctb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        aub.R(this.L, ctb.f0(getThemedColor(i3), 1, -1), null, aub.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final q88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q88 q88Var = this.b;
                switch (b) {
                    case 0:
                        q88Var.A0();
                        return;
                    case 1:
                        if (q88Var.onBackPressed(true)) {
                            q88Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        q88 q88Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) q88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        q88Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        q88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        q88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(q88Var2, q88Var2.getParentActivity(), canvas, (q88Var2.L.getMeasuredWidth() / 2.0f) + f, (q88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        q88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        q88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        q88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(q88Var2, (byte) 1));
                        q88Var2.a0.addListener(new gd5(q88Var2, (byte) 28));
                        q88Var2.a0.setDuration(400L);
                        q88Var2.a0.setInterpolator(mu3.e);
                        q88Var2.a0.start();
                        frameLayout22.addView(q88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new a78(q88Var2, (byte) 2));
                        return;
                }
            }
        });
        this.M.addView(this.L, uxe.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        s78 s78Var3 = this.e;
        s78Var3.getClass();
        s78Var3.a = ctb.v0(ctb.a7, s78Var3.b);
        s78Var3.a();
        s78Var3.invalidate();
        B0();
        C0();
        View view = this.fragmentView;
        r78 r78Var = new r78(this, (byte) 0);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(view, r78Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == nr7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == nr7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == nr7.G3) {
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
        return v4f.a(new e10(this, (byte) 12), ctb.d6, ctb.G6, ctb.z6, ctb.i6, ctb.a7, ctb.B6, ctb.p7, ctb.f6, ctb.g6, ctb.O6, ctb.P6, ctb.Q6, ctb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        s78 s78Var = this.e;
        if (s78Var == null) {
            return super.isLightStatusBar();
        }
        if (yn2.h(s78Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131743392;
                }
                String M0 = ve6.M0(i, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                if (z2) {
                    i2 = 2131752391;
                } else {
                    i2 = 2131743391;
                }
                hdVar.U = ve6.M0(i2, null);
                alertDialog$Builder.g(ve6.M0(2131751326, null), new r78(this, (byte) 1));
                alertDialog$Builder.j(ve6.M0(2131754201, null), new r78(this, (byte) 2));
                showDialog(hdVar);
                aub.X((TextView) hdVar.c(-2), ctb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q88.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.i5);
        getNotificationCenter().n(this, nr7.H3);
        getNotificationCenter().n(this, nr7.G3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                I0();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(ysb ysbVar) {
        this.s = ysbVar;
    }

    public final void z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q88.z0():void");
    }
}
