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
public final class pa8 extends e implements nt7 {
    public final h35 E;
    public final jm0 F;
    public final h35 G;
    public final jm0 H;
    public e I;
    public is1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public xg4 N;
    public gta O;
    public FrameLayout P;
    public FrameLayout Q;
    public b61 R;
    public ia8 S;
    public boolean T;
    public u89 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public hi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final f4b b;
    public boolean b0;
    public final f4b c;
    public nu5 c0;
    public k66 d;
    public final gf9 d0;
    public r98 e;
    public final gf9 e0;
    public final int f;
    public ia8 h;
    public ia8 n;
    public boolean r;
    public hvb s;
    public final SparseIntArray w;
    public final d87 x;
    public final d87 y;

    public pa8() {
        super(null);
        this.f = pl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = lvb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = nu5.e;
        gf9 gf9Var = new gf9(0, false);
        this.d0 = gf9Var;
        gf9 gf9Var2 = new gf9(0, false);
        this.e0 = gf9Var2;
        h35 h35Var = new h35();
        this.E = h35Var;
        jm0 jm0Var = new jm0(h35Var, h35Var, h35Var);
        this.F = jm0Var;
        h35 h35Var2 = new h35();
        this.G = h35Var2;
        jm0 jm0Var2 = new jm0(h35Var2, h35Var2, h35Var2);
        this.H = jm0Var2;
        jm0Var.g = gf9Var;
        jm0Var.f = gf9Var2;
        jm0Var2.g = gf9Var;
        jm0Var2.f = gf9Var2;
        this.a = false;
        o4b.v(this.currentAccount, false).U();
        f4b f4bVar = new f4b(this.currentAccount, 0L, false);
        this.b = f4bVar;
        f4bVar.g(8, false);
        f4bVar.a();
        f4b f4bVar2 = new f4b(this.currentAccount, 0L, false);
        this.c = f4bVar2;
        f4bVar2.g(8, false);
        f4bVar2.f = true;
        f4bVar2.a();
        this.resourceProvider = new od(this, (byte) 3);
        this.x = new d87(0, false, false, this.resourceProvider);
        this.y = new d87(0, false, true, this.resourceProvider);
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
        if (pl.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return lvb.a(0.5f, f, i);
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa8.A0():void");
    }

    public final void B0() {
        xj xjVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new mr8((e) this, 23, true));
            return;
        }
        ia8 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        ia8 ia8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (F0 == ia8Var) {
                ia8Var = this.n;
            }
            ia8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
            m98 m98Var = new m98(this, (byte) 1);
            long e = nic.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                xjVar = xj.b;
            } else {
                xjVar = xj.a;
            }
            o4b.u(this.currentAccount, xjVar).E(tL_starGiftUnique2, e, null, true, new o98(this, xjVar, tL_starGiftUnique2, e, m98Var));
            return;
        }
        if (F0 == ia8Var) {
            ia8Var = this.n;
        }
        if (ia8Var.J != null) {
            ia8Var.c();
        }
        A0();
        finishFragment();
        I0();
    }

    public final void C0() {
        this.E.a(getThemedColor(lvb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((hm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((hm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int themedColor;
        if (pl.B(getThemedColor(lvb.d6)) > 0.72d) {
            themedColor = mo2.f(0.085f, getThemedColor(lvb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(lvb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        h35 h35Var = this.G;
        if (h35Var.b != themedColor) {
            h35Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((hm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final ia8 F0() {
        is1 is1Var = this.J;
        if (is1Var != null && is1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void G0(xj xjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, m98 m98Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        g1b g1bVar = new g1b(xjVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        i1b i1bVar = new i1b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, g1bVar, this.currentAccount, j, wx6.m(tL_starGiftUnique.num, ',', sb), false, new p98(this, zArr, tL_starGiftUnique, j, m98Var, (byte) 0));
        i1bVar.h.setOnDismissListener(new pf(zArr, m98Var, (byte) 13));
        i1bVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, m98 m98Var, g1b g1bVar, k11 k11Var) {
        zArr[0] = true;
        k11Var.d();
        o4b.u(this.currentAccount, g1bVar.a).f(g1bVar.b, tL_starGiftUnique, j, null, true, new xe7(k11Var, m98Var, (byte) 7));
    }

    public final void I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa8.I0():void");
    }

    public final void J0() {
        gta gtaVar = this.O;
        if (gtaVar != null) {
            gtaVar.setTextColor(getThemedColor(lvb.A8));
        }
        this.h.g();
        this.n.g();
        r98 r98Var = this.e;
        if (r98Var != null) {
            r98Var.a = lvb.v0(lvb.a7, r98Var.b);
            r98Var.a();
            r98Var.invalidate();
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
                float a = p1f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                xg4 xg4Var = this.N;
                int f = mo2.f(a, tabsViewBackgroundColor, getThemedColor(lvb.d6));
                int f2 = mo2.f(a, -1, getThemedColor(lvb.a7));
                int f3 = mo2.f(a, -1, getThemedColor(lvb.z6));
                int f4 = mo2.f(a, tabsViewBackgroundColor, getThemedColor(lvb.G6));
                xg4Var.a.setColor(f);
                xg4Var.b.setColor(f2);
                xg4Var.d = f3;
                xg4Var.e = f4;
                xg4Var.invalidate();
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
        k66 k66Var = new k66((byte) 6, context, this);
        this.d = k66Var;
        this.fragmentView = k66Var;
        this.h = new ia8(this, context, 1);
        this.n = new ia8(this, context, 0);
        r98 r98Var = new r98(this, context, this.resourceProvider);
        this.e = r98Var;
        r98Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, j0f.e(-1, -2, 55));
        is1 is1Var = new is1((byte) 5, context, this);
        this.J = is1Var;
        is1Var.setAdapter(new do2(this, (byte) 4));
        k66Var.addView(this.J, j0f.e(-1, -1, 119));
        b61 b61Var = new b61(getResourceProvider(), context, true);
        this.R = b61Var;
        b61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final pa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pa8 pa8Var = this.b;
                switch (b) {
                    case 0:
                        pa8Var.B0();
                        return;
                    case 1:
                        if (pa8Var.onBackPressed(true)) {
                            pa8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        pa8 pa8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) pa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        pa8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        pa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        pa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(pa8Var2, pa8Var2.getParentActivity(), canvas, (pa8Var2.L.getMeasuredWidth() / 2.0f) + f, (pa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        pa8Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        pa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        pa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(pa8Var2, (byte) 1));
                        pa8Var2.a0.addListener(new e58(pa8Var2, (byte) 2));
                        pa8Var2.a0.setDuration(400L);
                        pa8Var2.a0.setInterpolator(hv3.e);
                        pa8Var2.a0.start();
                        frameLayout2.addView(pa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        pl.e3(new s58(pa8Var2, (byte) 8));
                        return;
                }
            }
        });
        this.P.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.P.addView(this.R, j0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        hm0 c = this.F.c(frameLayout2, null, false);
        c.q(x1e.j(this.resourceProvider));
        c.s(pl.M(28.0f));
        c.r(pl.M(5.0f));
        frameLayout2.setBackground(c);
        x6f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, j0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        pm0 pm0Var = new pm0(this.H.c(this.Q, null, false));
        pm0Var.b(pl.M(40.0f), true);
        pm0Var.H = 220;
        this.Q.setBackground(pm0Var);
        ia8 F0 = F0();
        b61 b61Var2 = this.R;
        if (b61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            nm4 nm4Var = F0.e;
            b61Var2.i((CharSequence) nm4Var.b, false, true);
            this.R.g((SpannableStringBuilder) nm4Var.c, false);
        }
        k66Var.addView(this.Q, j0f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        k66Var.addView(frameLayout4, j0f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            xg4 xg4Var = new xg4(context);
            this.N = xg4Var;
            if (z) {
                i = 2131752394;
            } else {
                i = 2131743342;
            }
            String M0 = ag6.M0(i, null);
            if (z) {
                i2 = 2131752395;
            } else {
                i2 = 2131743343;
            }
            xg4Var.setTabs(M0, ag6.M0(i2, null));
            this.N.r = new m98(this, (byte) 0);
            K0();
            this.M.addView(this.N, j0f.e(-1, 40, 17));
        } else {
            gta gtaVar = new gta(context);
            this.O = gtaVar;
            gtaVar.l(ag6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            jwb.W(this.O, lvb.A8, getResourceProvider());
            this.O.setTypeface(pl.o());
            this.M.addView(this.O, j0f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        r98 r98Var2 = this.e;
        if (r98Var2 != null) {
            r98Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                pl.m3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = lvb.u8;
        jwb.R(imageView2, lvb.f0(getThemedColor(i3), 1, -1), null, jwb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final pa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pa8 pa8Var = this.b;
                switch (b) {
                    case 0:
                        pa8Var.B0();
                        return;
                    case 1:
                        if (pa8Var.onBackPressed(true)) {
                            pa8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        pa8 pa8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) pa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        pa8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        pa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        pa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(pa8Var2, pa8Var2.getParentActivity(), canvas, (pa8Var2.L.getMeasuredWidth() / 2.0f) + f, (pa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        pa8Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        pa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        pa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(pa8Var2, (byte) 1));
                        pa8Var2.a0.addListener(new e58(pa8Var2, (byte) 2));
                        pa8Var2.a0.setDuration(400L);
                        pa8Var2.a0.setInterpolator(hv3.e);
                        pa8Var2.a0.start();
                        frameLayout22.addView(pa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        pl.e3(new s58(pa8Var2, (byte) 8));
                        return;
                }
            }
        });
        x6f.a(this.K);
        this.M.addView(this.K, j0f.e(54, 54, 19));
        u89 u89Var = new u89(2131624237, pl.M(28.0f), pl.M(28.0f), true, null);
        this.U = u89Var;
        u89Var.h = true;
        if (!this.T) {
            u89Var.L(0);
            this.U.I(0);
        } else {
            u89Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int w0 = lvb.w0(null, lvb.J9, false);
        this.U.M(w0, "Sunny");
        this.U.M(w0, "Path 6");
        this.U.M(w0, "Path");
        this.U.M(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        jwb.R(this.L, lvb.f0(getThemedColor(i3), 1, -1), null, jwb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final pa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pa8 pa8Var = this.b;
                switch (b) {
                    case 0:
                        pa8Var.B0();
                        return;
                    case 1:
                        if (pa8Var.onBackPressed(true)) {
                            pa8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        pa8 pa8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) pa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        pa8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        pa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        pa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(pa8Var2, pa8Var2.getParentActivity(), canvas, (pa8Var2.L.getMeasuredWidth() / 2.0f) + f, (pa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        pa8Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        pa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        pa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(pa8Var2, (byte) 1));
                        pa8Var2.a0.addListener(new e58(pa8Var2, (byte) 2));
                        pa8Var2.a0.setDuration(400L);
                        pa8Var2.a0.setInterpolator(hv3.e);
                        pa8Var2.a0.start();
                        frameLayout22.addView(pa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        pl.e3(new s58(pa8Var2, (byte) 8));
                        return;
                }
            }
        });
        this.M.addView(this.L, j0f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        r98 r98Var3 = this.e;
        r98Var3.getClass();
        r98Var3.a = lvb.v0(lvb.a7, r98Var3.b);
        r98Var3.a();
        r98Var3.invalidate();
        C0();
        D0();
        View view = this.fragmentView;
        q98 q98Var = new q98(this, (byte) 0);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(view, q98Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == rt7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == rt7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == rt7.I3) {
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
    public final nv3 getEdgeToEdgeSupportMode() {
        return nv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 12), lvb.d6, lvb.G6, lvb.z6, lvb.i6, lvb.a7, lvb.B6, lvb.p7, lvb.f6, lvb.g6, lvb.O6, lvb.P6, lvb.Q6, lvb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        r98 r98Var = this.e;
        if (r98Var == null) {
            return super.isLightStatusBar();
        }
        if (mo2.h(r98Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131743341;
                }
                String M0 = ag6.M0(i, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                if (z2) {
                    i2 = 2131752391;
                } else {
                    i2 = 2131743340;
                }
                qdVar.U = ag6.M0(i2, null);
                alertDialog$Builder.g(ag6.M0(2131751326, null), new q98(this, (byte) 1));
                alertDialog$Builder.j(ag6.M0(2131754201, null), new q98(this, (byte) 2));
                showDialog(qdVar);
                jwb.X((TextView) qdVar.c(-2), lvb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rt7.k5);
        getNotificationCenter().n(this, rt7.J3);
        getNotificationCenter().n(this, rt7.I3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                J0();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(hvb hvbVar) {
        this.s = hvbVar;
    }
}
