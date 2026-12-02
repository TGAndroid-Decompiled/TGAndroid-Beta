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
public final class r88 extends e implements kr7 {
    public final d25 E;
    public final wl0 F;
    public final d25 G;
    public final wl0 H;
    public e I;
    public vr1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public rf4 N;
    public era O;
    public FrameLayout P;
    public FrameLayout Q;
    public o51 R;
    public k88 S;
    public boolean T;
    public t69 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public uh1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final a2b b;
    public boolean b0;
    public final a2b c;
    public kt5 c0;
    public f56 d;
    public final ld9 d0;
    public t78 e;
    public final ld9 e0;
    public final int f;
    public k88 h;
    public k88 n;
    public boolean r;
    public atb s;
    public final SparseIntArray w;
    public final y67 x;
    public final y67 y;

    public r88() {
        super(null);
        this.f = gl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = etb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = kt5.e;
        ld9 ld9Var = new ld9(0, false);
        this.d0 = ld9Var;
        ld9 ld9Var2 = new ld9(0, false);
        this.e0 = ld9Var2;
        d25 d25Var = new d25();
        this.E = d25Var;
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.F = wl0Var;
        d25 d25Var2 = new d25();
        this.G = d25Var2;
        wl0 wl0Var2 = new wl0(d25Var2, d25Var2, d25Var2);
        this.H = wl0Var2;
        wl0Var.g = ld9Var;
        wl0Var.f = ld9Var2;
        wl0Var2.g = ld9Var;
        wl0Var2.f = ld9Var2;
        this.a = false;
        j2b.v(this.currentAccount, false).U();
        a2b a2bVar = new a2b(this.currentAccount, 0L, false);
        this.b = a2bVar;
        a2bVar.g(8, false);
        a2bVar.a();
        a2b a2bVar2 = new a2b(this.currentAccount, 0L, false);
        this.c = a2bVar2;
        a2bVar2.g(8, false);
        a2bVar2.f = true;
        a2bVar2.a();
        this.resourceProvider = new fd(this, (byte) 3);
        this.x = new y67(0, false, false, this.resourceProvider);
        this.y = new y67(0, false, true, this.resourceProvider);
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
        return etb.a(0.5f, f, i);
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r88.A0():void");
    }

    public final void B0() {
        oj ojVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new op8((e) this, 23, true));
            return;
        }
        k88 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        k88 k88Var = this.h;
        if (tL_starGiftUnique != null) {
            if (F0 == k88Var) {
                k88Var = this.n;
            }
            k88Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
            o78 o78Var = new o78(this, (byte) 1);
            long e = dgc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                ojVar = oj.b;
            } else {
                ojVar = oj.a;
            }
            j2b.u(this.currentAccount, ojVar).E(tL_starGiftUnique2, e, null, true, new q78(this, ojVar, tL_starGiftUnique2, e, o78Var));
            return;
        }
        if (F0 == k88Var) {
            k88Var = this.n;
        }
        if (k88Var.J != null) {
            k88Var.c();
        }
        A0();
        finishFragment();
        I0();
    }

    public final void C0() {
        this.E.a(getThemedColor(etb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((ul0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((ul0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int themedColor;
        if (gl.B(getThemedColor(etb.d6)) > 0.72d) {
            themedColor = yn2.f(0.085f, getThemedColor(etb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(etb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        d25 d25Var = this.G;
        if (d25Var.b != themedColor) {
            d25Var.a(themedColor);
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

    public final k88 F0() {
        vr1 vr1Var = this.J;
        if (vr1Var != null && vr1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void G0(oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, o78 o78Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        aza azaVar = new aza(ojVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        cza czaVar = new cza(getParentActivity(), this.resourceProvider, tL_starGiftUnique, azaVar, this.currentAccount, j, rw6.m(tL_starGiftUnique.num, ',', sb), false, new r78(this, zArr, tL_starGiftUnique, j, o78Var, (byte) 0));
        czaVar.h.setOnDismissListener(new ff(zArr, o78Var, (byte) 13));
        czaVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, o78 o78Var, aza azaVar, x01 x01Var) {
        zArr[0] = true;
        x01Var.d();
        j2b.u(this.currentAccount, azaVar.a).f(azaVar.b, tL_starGiftUnique, j, null, true, new td7(x01Var, o78Var, (byte) 7));
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r88.I0():void");
    }

    public final void J0() {
        era eraVar = this.O;
        if (eraVar != null) {
            eraVar.setTextColor(getThemedColor(etb.A8));
        }
        this.h.g();
        this.n.g();
        t78 t78Var = this.e;
        if (t78Var != null) {
            t78Var.a = etb.v0(etb.a7, t78Var.b);
            t78Var.a();
            t78Var.invalidate();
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
                vr1 vr1Var = this.J;
                if (vr1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = vr1Var.getPositionAnimated();
                }
                float a = bze.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                rf4 rf4Var = this.N;
                int f = yn2.f(a, tabsViewBackgroundColor, getThemedColor(etb.d6));
                int f2 = yn2.f(a, -1, getThemedColor(etb.a7));
                int f3 = yn2.f(a, -1, getThemedColor(etb.z6));
                int f4 = yn2.f(a, tabsViewBackgroundColor, getThemedColor(etb.G6));
                rf4Var.a.setColor(f);
                rf4Var.b.setColor(f2);
                rf4Var.d = f3;
                rf4Var.e = f4;
                rf4Var.invalidate();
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
        f56 f56Var = new f56((byte) 6, context, this);
        this.d = f56Var;
        this.fragmentView = f56Var;
        this.h = new k88(this, context, 1);
        this.n = new k88(this, context, 0);
        t78 t78Var = new t78(this, context, this.resourceProvider);
        this.e = t78Var;
        t78Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, vxe.e(-1, -2, 55));
        vr1 vr1Var = new vr1((byte) 5, context, this);
        this.J = vr1Var;
        vr1Var.setAdapter(new pn2(this, (byte) 4));
        f56Var.addView(this.J, vxe.e(-1, -1, 119));
        o51 o51Var = new o51(getResourceProvider(), context, true);
        this.R = o51Var;
        o51Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final r88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r88 r88Var = this.b;
                switch (b) {
                    case 0:
                        r88Var.B0();
                        return;
                    case 1:
                        if (r88Var.onBackPressed(true)) {
                            r88Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        r88 r88Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) r88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        r88Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        r88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        r88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(r88Var2, r88Var2.getParentActivity(), canvas, (r88Var2.L.getMeasuredWidth() / 2.0f) + f, (r88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        r88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        r88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        r88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(r88Var2, (byte) 1));
                        r88Var2.a0.addListener(new fd5(r88Var2, (byte) 28));
                        r88Var2.a0.setDuration(400L);
                        r88Var2.a0.setInterpolator(lu3.e);
                        r88Var2.a0.start();
                        frameLayout2.addView(r88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new f58(r88Var2, (byte) 5));
                        return;
                }
            }
        });
        this.P.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.P.addView(this.R, vxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        ul0 c = this.F.c(frameLayout2, null, false);
        c.q(izd.j(this.resourceProvider));
        c.s(gl.M(28.0f));
        c.r(gl.M(5.0f));
        frameLayout2.setBackground(c);
        g4f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, vxe.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        cm0 cm0Var = new cm0(this.H.c(this.Q, null, false));
        cm0Var.b(gl.M(40.0f), true);
        cm0Var.H = 220;
        this.Q.setBackground(cm0Var);
        k88 F0 = F0();
        o51 o51Var2 = this.R;
        if (o51Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            jl4 jl4Var = F0.e;
            o51Var2.i((CharSequence) jl4Var.b, false, true);
            this.R.g((SpannableStringBuilder) jl4Var.c, false);
        }
        f56Var.addView(this.Q, vxe.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        f56Var.addView(frameLayout4, vxe.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            rf4 rf4Var = new rf4(context);
            this.N = rf4Var;
            if (z) {
                i = 2131752394;
            } else {
                i = 2131743388;
            }
            String M0 = ue6.M0(i, null);
            if (z) {
                i2 = 2131752395;
            } else {
                i2 = 2131743389;
            }
            rf4Var.setTabs(M0, ue6.M0(i2, null));
            this.N.r = new o78(this, (byte) 0);
            K0();
            this.M.addView(this.N, vxe.e(-1, 40, 17));
        } else {
            era eraVar = new era(context);
            this.O = eraVar;
            eraVar.l(ue6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            cub.W(this.O, etb.A8, getResourceProvider());
            this.O.setTypeface(gl.o());
            this.M.addView(this.O, vxe.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        t78 t78Var2 = this.e;
        if (t78Var2 != null) {
            t78Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                gl.l3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = etb.u8;
        cub.R(imageView2, etb.f0(getThemedColor(i3), 1, -1), null, cub.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final r88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r88 r88Var = this.b;
                switch (b) {
                    case 0:
                        r88Var.B0();
                        return;
                    case 1:
                        if (r88Var.onBackPressed(true)) {
                            r88Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        r88 r88Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) r88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        r88Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        r88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        r88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(r88Var2, r88Var2.getParentActivity(), canvas, (r88Var2.L.getMeasuredWidth() / 2.0f) + f, (r88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        r88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        r88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        r88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(r88Var2, (byte) 1));
                        r88Var2.a0.addListener(new fd5(r88Var2, (byte) 28));
                        r88Var2.a0.setDuration(400L);
                        r88Var2.a0.setInterpolator(lu3.e);
                        r88Var2.a0.start();
                        frameLayout22.addView(r88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new f58(r88Var2, (byte) 5));
                        return;
                }
            }
        });
        g4f.a(this.K);
        this.M.addView(this.K, vxe.e(54, 54, 19));
        t69 t69Var = new t69(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
        this.U = t69Var;
        t69Var.h = true;
        if (!this.T) {
            t69Var.K(0);
            this.U.H(0);
        } else {
            t69Var.H(35);
            this.U.K(36);
        }
        this.U.a0 = true;
        int w0 = etb.w0(null, etb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        cub.R(this.L, etb.f0(getThemedColor(i3), 1, -1), null, cub.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final r88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r88 r88Var = this.b;
                switch (b) {
                    case 0:
                        r88Var.B0();
                        return;
                    case 1:
                        if (r88Var.onBackPressed(true)) {
                            r88Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        r88 r88Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) r88Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        r88Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        r88Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        r88Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        uh1 uh1Var = new uh1(r88Var2, r88Var2.getParentActivity(), canvas, (r88Var2.L.getMeasuredWidth() / 2.0f) + f, (r88Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        r88Var2.Y = uh1Var;
                        uh1Var.setOnTouchListener(new q02((byte) 17));
                        r88Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        r88Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new vh1(r88Var2, (byte) 1));
                        r88Var2.a0.addListener(new fd5(r88Var2, (byte) 28));
                        r88Var2.a0.setDuration(400L);
                        r88Var2.a0.setInterpolator(lu3.e);
                        r88Var2.a0.start();
                        frameLayout22.addView(r88Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        gl.d3(new f58(r88Var2, (byte) 5));
                        return;
                }
            }
        });
        this.M.addView(this.L, vxe.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        t78 t78Var3 = this.e;
        t78Var3.getClass();
        t78Var3.a = etb.v0(etb.a7, t78Var3.b);
        t78Var3.a();
        t78Var3.invalidate();
        C0();
        D0();
        View view = this.fragmentView;
        s78 s78Var = new s78(this, (byte) 0);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(view, s78Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == or7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == or7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == or7.G3) {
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
    public final ru3 getEdgeToEdgeSupportMode() {
        return ru3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return w4f.a(new e10(this, (byte) 12), etb.d6, etb.G6, etb.z6, etb.i6, etb.a7, etb.B6, etb.p7, etb.f6, etb.g6, etb.O6, etb.P6, etb.Q6, etb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        t78 t78Var = this.e;
        if (t78Var == null) {
            return super.isLightStatusBar();
        }
        if (yn2.h(t78Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131743387;
                }
                String M0 = ue6.M0(i, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                if (z2) {
                    i2 = 2131752391;
                } else {
                    i2 = 2131743386;
                }
                hdVar.U = ue6.M0(i2, null);
                alertDialog$Builder.g(ue6.M0(2131751326, null), new s78(this, (byte) 1));
                alertDialog$Builder.j(ue6.M0(2131754201, null), new s78(this, (byte) 2));
                showDialog(hdVar);
                cub.X((TextView) hdVar.c(-2), etb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r88.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.i5);
        getNotificationCenter().n(this, or7.H3);
        getNotificationCenter().n(this, or7.G3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                J0();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(atb atbVar) {
        this.s = atbVar;
    }
}
