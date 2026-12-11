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
public final class sb8 extends e implements nu7 {
    public final s45 E;
    public final tm0 F;
    public final s45 G;
    public final tm0 H;
    public e I;
    public rs1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public eh4 N;
    public kua O;
    public FrameLayout P;
    public FrameLayout Q;
    public l61 R;
    public lb8 S;
    public boolean T;
    public z99 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public pi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final f5b b;
    public boolean b0;
    public final f5b c;
    public xv5 c0;
    public u76 d;
    public final lg9 d0;
    public ua8 e;
    public final lg9 e0;
    public final int f;
    public lb8 h;
    public lb8 n;
    public boolean r;
    public ewb s;
    public final SparseIntArray w;
    public final b97 x;
    public final b97 y;

    public sb8() {
        super(null);
        this.f = am.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = jwb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = xv5.e;
        lg9 lg9Var = new lg9(0, false);
        this.d0 = lg9Var;
        lg9 lg9Var2 = new lg9(0, false);
        this.e0 = lg9Var2;
        s45 s45Var = new s45();
        this.E = s45Var;
        tm0 tm0Var = new tm0(s45Var, s45Var, s45Var);
        this.F = tm0Var;
        s45 s45Var2 = new s45();
        this.G = s45Var2;
        tm0 tm0Var2 = new tm0(s45Var2, s45Var2, s45Var2);
        this.H = tm0Var2;
        tm0Var.g = lg9Var;
        tm0Var.f = lg9Var2;
        tm0Var2.g = lg9Var;
        tm0Var2.f = lg9Var2;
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
        this.resourceProvider = new yd(this, (byte) 3);
        this.x = new b97(0, false, false, this.resourceProvider);
        this.y = new b97(0, false, true, this.resourceProvider);
    }

    public static int A0(int i) {
        boolean z;
        float f;
        if (am.B(i) < 0.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 0.28f;
        } else {
            f = -0.28f;
        }
        return jwb.a(0.5f, f, i);
    }

    public static boolean F0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb8.B0():void");
    }

    public final void C0() {
        ik ikVar;
        if (this.r) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new os8((e) this, 23, true));
            return;
        }
        lb8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        lb8 lb8Var = this.h;
        if (tL_starGiftUnique != null) {
            if (G0 == lb8Var) {
                lb8Var = this.n;
            }
            lb8Var.c();
            this.r = true;
            this.R.setLoading(true);
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
            pa8 pa8Var = new pa8(this, (byte) 1);
            long e = djc.h(this.currentAccount).e();
            if (tL_starGiftUnique2.resale_ton_only) {
                ikVar = ik.b;
            } else {
                ikVar = ik.a;
            }
            o5b.u(this.currentAccount, ikVar).E(tL_starGiftUnique2, e, null, true, new ra8(this, ikVar, tL_starGiftUnique2, e, pa8Var));
            return;
        }
        if (G0 == lb8Var) {
            lb8Var = this.n;
        }
        if (lb8Var.J != null) {
            lb8Var.c();
        }
        B0();
        finishFragment();
        J0();
    }

    public final void D0() {
        this.E.a(getThemedColor(jwb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((rm0) this.P.getBackground()).updateColors();
        E0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((rm0) it.next()).updateColors();
        }
    }

    public final void E0() {
        int themedColor;
        if (am.B(getThemedColor(jwb.d6)) > 0.72d) {
            themedColor = vo2.f(0.085f, getThemedColor(jwb.a7), this.e.getColor());
        } else {
            themedColor = getThemedColor(jwb.a7);
        }
        this.d.setBackgroundColor(themedColor);
        s45 s45Var = this.G;
        if (s45Var.b != themedColor) {
            s45Var.a(themedColor);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((rm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final lb8 G0() {
        rs1 rs1Var = this.J;
        if (rs1Var != null && rs1Var.getPositionAnimated() >= 0.5f) {
            return this.h;
        }
        return this.n;
    }

    public final void H0(ik ikVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, pa8 pa8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        f2b f2bVar = new f2b(ikVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        h2b h2bVar = new h2b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, f2bVar, this.currentAccount, j, xz6.m(tL_starGiftUnique.num, ',', sb), false, new sa8(this, zArr, tL_starGiftUnique, j, pa8Var, (byte) 0));
        h2bVar.h.setOnDismissListener(new ag(zArr, pa8Var, (byte) 13));
        h2bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, pa8 pa8Var, f2b f2bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        o5b.u(this.currentAccount, f2bVar.a).f(f2bVar.b, tL_starGiftUnique, j, null, true, new yf7(u11Var, pa8Var, (byte) 7));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb8.J0():void");
    }

    public final void K0() {
        kua kuaVar = this.O;
        if (kuaVar != null) {
            kuaVar.setTextColor(getThemedColor(jwb.A8));
        }
        this.h.g();
        this.n.g();
        ua8 ua8Var = this.e;
        if (ua8Var != null) {
            ua8Var.a = jwb.w0(jwb.a7, ua8Var.b);
            ua8Var.a();
            ua8Var.invalidate();
        }
        L0();
        D0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void L0() {
        float positionAnimated;
        if (this.e != null) {
            E0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                rs1 rs1Var = this.J;
                if (rs1Var == null) {
                    positionAnimated = 0.0f;
                } else {
                    positionAnimated = rs1Var.getPositionAnimated();
                }
                float a = i2f.a((positionAnimated - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                eh4 eh4Var = this.N;
                int f = vo2.f(a, tabsViewBackgroundColor, getThemedColor(jwb.d6));
                int f2 = vo2.f(a, -1, getThemedColor(jwb.a7));
                int f3 = vo2.f(a, -1, getThemedColor(jwb.z6));
                int f4 = vo2.f(a, tabsViewBackgroundColor, getThemedColor(jwb.G6));
                eh4Var.a.setColor(f);
                eh4Var.b.setColor(f2);
                eh4Var.d = f3;
                eh4Var.e = f4;
                eh4Var.invalidate();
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
        u76 u76Var = new u76((byte) 6, context, this);
        this.d = u76Var;
        this.fragmentView = u76Var;
        this.h = new lb8(this, context, 1);
        this.n = new lb8(this, context, 0);
        ua8 ua8Var = new ua8(this, context, this.resourceProvider);
        this.e = ua8Var;
        ua8Var.F = true;
        this.n.j(false);
        this.n.addView(this.e, 2, b1f.e(-1, -2, 55));
        rs1 rs1Var = new rs1((byte) 5, context, this);
        this.J = rs1Var;
        rs1Var.setAdapter(new mo2(this, (byte) 4));
        u76Var.addView(this.J, b1f.e(-1, -1, 119));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        this.R = l61Var;
        l61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final sb8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sb8 sb8Var = this.b;
                switch (b) {
                    case 0:
                        sb8Var.C0();
                        return;
                    case 1:
                        if (sb8Var.onBackPressed(true)) {
                            sb8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        sb8 sb8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) sb8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        sb8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        sb8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        sb8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(sb8Var2, sb8Var2.getParentActivity(), canvas, (sb8Var2.L.getMeasuredWidth() / 2.0f) + f, (sb8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        sb8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new y52((byte) 13));
                        sb8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sb8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(sb8Var2, (byte) 1));
                        sb8Var2.a0.addListener(new j48(sb8Var2, (byte) 4));
                        sb8Var2.a0.setDuration(400L);
                        sb8Var2.a0.setInterpolator(nv3.e);
                        sb8Var2.a0.start();
                        frameLayout2.addView(sb8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        am.f3(new w48(sb8Var2, (byte) 11));
                        return;
                }
            }
        });
        this.P.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        this.P.addView(this.R, b1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = this.P;
        rm0 c = this.F.c(frameLayout2, null, false);
        c.q(o2e.j(this.resourceProvider));
        c.s(am.M(28.0f));
        c.r(am.M(5.0f));
        frameLayout2.setBackground(c);
        n7f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Q = frameLayout3;
        frameLayout3.addView(this.P, b1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(this.H.c(this.Q, null, false));
        an0Var.b(am.M(40.0f), true);
        an0Var.H = 220;
        this.Q.setBackground(an0Var);
        lb8 G0 = G0();
        l61 l61Var2 = this.R;
        if (l61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            bq4 bq4Var = G0.e;
            l61Var2.i((CharSequence) bq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) bq4Var.c, false);
        }
        u76Var.addView(this.Q, b1f.e(-1, -2, 80));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        u76Var.addView(frameLayout4, b1f.e(-1, -2, 55));
        boolean z = this.a;
        if (!z) {
            eh4 eh4Var = new eh4(context);
            this.N = eh4Var;
            if (z) {
                i = 2131752396;
            } else {
                i = 2131743320;
            }
            String M0 = jh6.M0(i, null);
            if (z) {
                i2 = 2131752397;
            } else {
                i2 = 2131743321;
            }
            eh4Var.setTabs(M0, jh6.M0(i2, null));
            this.N.r = new pa8(this, (byte) 0);
            L0();
            this.M.addView(this.N, b1f.e(-1, 40, 17));
        } else {
            kua kuaVar = new kua(context);
            this.O = kuaVar;
            kuaVar.l(jh6.M0(2131752395, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            hxb.W(this.O, jwb.A8, getResourceProvider());
            this.O.setTypeface(am.o());
            this.M.addView(this.O, b1f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        }
        ua8 ua8Var2 = this.e;
        if (ua8Var2 != null) {
            ua8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                am.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i3 = jwb.u8;
        hxb.R(imageView2, jwb.f0(getThemedColor(i3), 1, -1), null, hxb.M(i3), getResourceProvider());
        this.K.setImageResource(2131231246);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final sb8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sb8 sb8Var = this.b;
                switch (b) {
                    case 0:
                        sb8Var.C0();
                        return;
                    case 1:
                        if (sb8Var.onBackPressed(true)) {
                            sb8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        sb8 sb8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) sb8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        sb8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        sb8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        sb8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(sb8Var2, sb8Var2.getParentActivity(), canvas, (sb8Var2.L.getMeasuredWidth() / 2.0f) + f, (sb8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        sb8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new y52((byte) 13));
                        sb8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sb8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(sb8Var2, (byte) 1));
                        sb8Var2.a0.addListener(new j48(sb8Var2, (byte) 4));
                        sb8Var2.a0.setDuration(400L);
                        sb8Var2.a0.setInterpolator(nv3.e);
                        sb8Var2.a0.start();
                        frameLayout22.addView(sb8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        am.f3(new w48(sb8Var2, (byte) 11));
                        return;
                }
            }
        });
        n7f.a(this.K);
        this.M.addView(this.K, b1f.e(54, 54, 19));
        z99 z99Var = new z99(2131624238, am.M(28.0f), am.M(28.0f), true, null);
        this.U = z99Var;
        z99Var.h = true;
        if (!this.T) {
            z99Var.L(0);
            this.U.I(0);
        } else {
            z99Var.I(35);
            this.U.L(36);
        }
        this.U.a0 = true;
        int x0 = jwb.x0(null, jwb.J9, false);
        this.U.M(x0, "Sunny");
        this.U.M(x0, "Path 6");
        this.U.M(x0, "Path");
        this.U.M(x0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        hxb.R(this.L, jwb.f0(getThemedColor(i3), 1, -1), null, hxb.M(i3), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) {
            public final sb8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sb8 sb8Var = this.b;
                switch (b) {
                    case 0:
                        sb8Var.C0();
                        return;
                    case 1:
                        if (sb8Var.onBackPressed(true)) {
                            sb8Var.finishFragment();
                            return;
                        }
                        return;
                    default:
                        sb8 sb8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) sb8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        sb8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        sb8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        sb8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(sb8Var2, sb8Var2.getParentActivity(), canvas, (sb8Var2.L.getMeasuredWidth() / 2.0f) + f, (sb8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        sb8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new y52((byte) 13));
                        sb8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sb8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(sb8Var2, (byte) 1));
                        sb8Var2.a0.addListener(new j48(sb8Var2, (byte) 4));
                        sb8Var2.a0.setDuration(400L);
                        sb8Var2.a0.setInterpolator(nv3.e);
                        sb8Var2.a0.start();
                        frameLayout22.addView(sb8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        am.f3(new w48(sb8Var2, (byte) 11));
                        return;
                }
            }
        });
        this.M.addView(this.L, b1f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        ua8 ua8Var3 = this.e;
        ua8Var3.getClass();
        ua8Var3.a = jwb.w0(jwb.a7, ua8Var3.b);
        ua8Var3.a();
        ua8Var3.invalidate();
        D0();
        E0();
        View view = this.fragmentView;
        ta8 ta8Var = new ta8(this, (byte) 0);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(view, ta8Var);
        return this.d;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ru7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ru7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == ru7.I3) {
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
    public final tv3 getEdgeToEdgeSupportMode() {
        return tv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 12), jwb.d6, jwb.G6, jwb.z6, jwb.i6, jwb.a7, jwb.B6, jwb.p7, jwb.f6, jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
    }

    @Override
    public final boolean isLightStatusBar() {
        ua8 ua8Var = this.e;
        if (ua8Var == null) {
            return super.isLightStatusBar();
        }
        if (vo2.h(ua8Var.getColor()) > 0.699999988079071d) {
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
                    i = 2131752394;
                } else {
                    i = 2131743319;
                }
                String M0 = jh6.M0(i, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                if (z2) {
                    i2 = 2131752393;
                } else {
                    i2 = 2131743318;
                }
                ceVar.U = jh6.M0(i2, null);
                alertDialog$Builder.g(jh6.M0(2131751328, null), new ta8(this, (byte) 1));
                alertDialog$Builder.j(jh6.M0(2131754201, null), new ta8(this, (byte) 2));
                showDialog(ceVar);
                hxb.X((TextView) ceVar.d(-2), jwb.q7, getResourceProvider());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.k5);
        getNotificationCenter().n(this, ru7.J3);
        getNotificationCenter().n(this, ru7.I3);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.h != null && this.n != null) {
                K0();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void setResourceProvider(ewb ewbVar) {
        this.s = ewbVar;
    }
}
