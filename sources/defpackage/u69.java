package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public class u69 extends e {
    public boolean E;
    public boolean F;
    public m69 G;
    public boolean H;
    public final q69 I;
    public int J;
    public final Paint K;
    public float L;
    public final int[] M;
    public final int[] N;
    public LinearGradient O;
    public final Paint P;
    public final Matrix Q;
    public final Paint R;
    public final RectF S;
    public final float[] T;
    public final int[] U;
    public final int[] V;
    public LinearGradient W;
    public int X;
    public int Y;
    public int Z;
    public long a;
    public a69 a0;
    public long b;
    public int b0;
    public pm4 c;
    public int c0;
    public i79 d;
    public int d0;
    public y69 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public s69 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final st9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public v04 y;

    public u69(Bundle bundle) {
        super(bundle);
        this.I = new q69(this, (byte) 0);
        this.K = new Paint();
        this.L = Float.NaN;
        this.M = new int[2];
        this.N = new int[2];
        this.P = new Paint();
        this.Q = new Matrix();
        this.R = new Paint(1);
        this.S = new RectF();
        this.T = new float[2];
        this.U = new int[2];
        this.V = new int[2];
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.h0 = new Paint();
        this.i0 = new RectF();
        this.j0 = new int[2];
        this.k0 = new int[2];
        this.l0 = new int[2];
        this.m0 = new Path();
        this.n0 = new RectF();
        this.p0 = new st9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void a0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                a0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void d0(e eVar) {
        rb1.j0(eVar.getParentActivity(), 1, new rd(eVar.getCurrentAccount(), eVar, (byte) 13));
    }

    public static LinearGradient j0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = pvb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void Z() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            ul.j3(parentActivity, false);
            ul.p3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void b0(AnimatorSet animatorSet) {
        m0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = yt7.f(i).p(null, -1, z);
        this.Y = yt7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void c0() {
        i79 i79Var;
        if (this.h != null && (i79Var = this.d) != null && i79Var.getWidth() != 0) {
            int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
            this.d.getClass();
            int width = (int) (this.f.getWidth() - (this.d.getWidth() - ul.M(10.0f)));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
            if (layoutParams.height != max || layoutParams.leftMargin != r2 || layoutParams.rightMargin != width) {
                layoutParams.height = max;
                layoutParams.leftMargin = r2;
                layoutParams.rightMargin = width;
                this.h.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        return false;
    }

    @Override
    public final void clearViews() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        m69 m69Var = this.G;
        if (m69Var != null) {
            m69Var.g();
            this.G = null;
        }
        y69 y69Var = this.e;
        if (y69Var != null) {
            y69Var.l();
            this.e = null;
        }
        super.clearViews();
        i79 i79Var = this.d;
        if (i79Var != null) {
            i79Var.O0();
            this.d = null;
        }
        this.f = null;
        this.h = null;
        this.y = null;
        this.a0 = null;
    }

    @Override
    public final a createActionBar(Context context) {
        return null;
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u69.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        if (getParentActivity() == null) {
            return;
        }
        w15 w15Var = new w15(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!w15Var.j2) {
            w15Var.j2 = true;
            h6b h6bVar = w15Var.l2;
            if (h6bVar != null && (h6bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) w15Var.l2.getParent();
                int indexOfChild = viewGroup.indexOfChild(w15Var.l2);
                viewGroup.removeView(w15Var.l2);
                h6b h6bVar2 = new h6b(w15Var.getContext(), 250, 2);
                w15Var.l2 = h6bVar2;
                viewGroup.addView(h6bVar2, indexOfChild, n0f.c(-1.0f, -1));
            }
            db6 db6Var = w15Var.m2;
            if (db6Var != null) {
                String M0 = fg6.M0(2131750240, null);
                f31 f31Var = w15Var.a2;
                f31Var.setText(M0);
                f31Var.setBreakStrategy(2);
                db6Var.setVisibility(8);
            }
            w15Var.P1.O(false);
        }
        w15Var.show();
    }

    public final void f0() {
        if (this.G == null && this.d != null && this.f != null && getParentActivity() != null) {
            RectF rectF = new RectF();
            RectF rectF2 = new RectF();
            rectF.set(this.d.k7);
            rectF2.set(this.d.h7);
            if (rectF.isEmpty()) {
                rectF.set((this.f.getWidth() / 2.0f) - ul.M(20.0f), (this.f.getHeight() / 2.0f) - ul.M(20.0f), (this.f.getWidth() / 2.0f) + ul.M(20.0f), (this.f.getHeight() / 2.0f) + ul.M(20.0f));
            }
            this.d.setScanHidden(true);
            m69 m69Var = new m69(getParentActivity(), rectF, rectF2, new pm4(this));
            this.G = m69Var;
            m69Var.setButtonLabel(fg6.M0(2131746145, null));
            m69 m69Var2 = this.G;
            m69Var2.setOnGallery(new zy8(this, m69Var2, (byte) 13));
            this.f.addView(this.G, n0f.c(-1.0f, -1));
        }
    }

    public final void g0(float f, float f2, boolean z) {
        int i;
        int i2;
        s69 s69Var = this.h;
        if (!z) {
            if (s69Var != null && s69Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            v04 v04Var = this.y;
            if (v04Var != null && v04Var.getVisibility() == 0) {
                this.y.setVisibility(4);
                return;
            }
            return;
        }
        if (s69Var == null) {
            if (getParentActivity() != null) {
                s69 s69Var2 = new s69(this, getParentActivity(), this.currentAccount, new r69(this));
                this.h = s69Var2;
                s69Var2.setOutlineProvider(new t69(this, (byte) 0));
                this.h.setClipToOutline(true);
                v04 v04Var2 = new v04(getParentActivity(), new cp8(this, (byte) 3));
                this.y = v04Var2;
                v04Var2.b = this.h;
                this.d.setOnPicksChanged(new q69(this, (byte) 1));
                this.y.setOutlineProvider(this.h.getOutlineProvider());
                this.y.setClipToOutline(true);
                this.f.addView(this.h, n0f.e(-1, -1, 48));
                c0();
                this.f.post(new q69(this, (byte) 2));
            } else {
                return;
            }
        }
        c0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = layoutParams.leftMargin;
        int i5 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, n0f.e(-1, -1, 48));
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.y.getLayoutParams();
        if (layoutParams2.height != i3 || layoutParams2.leftMargin != i4 || layoutParams2.rightMargin != i5) {
            layoutParams2.height = i3;
            layoutParams2.leftMargin = i4;
            layoutParams2.rightMargin = i5;
            this.y.setLayoutParams(layoutParams2);
        }
        this.y.setTranslationY(f);
        this.y.setAlpha(f2);
        this.y.invalidateOutline();
        this.y.invalidate();
        if (this.y.getVisibility() != 0) {
            this.y.setVisibility(0);
        }
        int t0 = this.d.t0();
        g79 g79Var = this.d.n;
        if (g79Var != null) {
            i = g79Var.h;
        } else {
            i = 872415231;
        }
        int i6 = t0 ^ i;
        if (this.h.getTranslationY() != f || i6 != this.J) {
            this.h.setTranslationY(f);
            this.J = i6;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        s69 s69Var3 = this.h;
        i79 i79Var = this.d;
        g79 g79Var2 = i79Var.n;
        if (g79Var2 != null) {
            i2 = g79Var2.b;
        } else {
            i2 = -16777216;
        }
        if (i2 != i79Var.c2) {
            i79Var.c2 = i2;
            i79Var.d2 = (qo2.f(0.13f, -1, i79.D0(0.75f, 1.3f, 0.16f, i2)) & 16777215) | (-1728053248);
        }
        s69Var3.setHeaderColor(i79Var.d2);
        if (this.h.getVisibility() != 0) {
            s69 s69Var4 = this.h;
            if (s69Var4.K) {
                s69Var4.K = false;
                s69Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (!this.r0) {
            l0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0() {
        i79 i79Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && (i79Var = this.d) != null && i79Var.getCurrentLink() != null) {
            if ((Build.VERSION.SDK_INT <= 28 || j21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.F = true;
                parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new zy8(this, T0, (byte) 12));
            }
        }
    }

    public final void i0(String str) {
        i79 i79Var;
        Uri uri;
        if (getParentActivity() != null && (i79Var = this.d) != null && i79Var.getCurrentLink() != null) {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                uri = ul.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG);
            } else {
                uri = null;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            if (uri != null) {
                intent.setType("image/*");
                intent.putExtra("android.intent.extra.STREAM", uri);
                intent.addFlags(1);
            } else if (!TextUtils.isEmpty(str)) {
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", str);
            } else {
                return;
            }
            try {
                getParentActivity().startActivity(Intent.createChooser(intent, fg6.M0(2131748917, null)));
            } catch (ActivityNotFoundException e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void k0(Canvas canvas, View view, float f, float f2, float f3) {
        int i;
        if (this.a0 != null && this.d != null) {
            float f4 = this.b0;
            RectF rectF = this.i0;
            rectF.set(f + f4, this.c0 + 0.0f, f2 - f4, f3 - this.d0);
            canvas.save();
            this.m0.rewind();
            this.m0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.m0);
            int[] iArr = this.j0;
            view.getLocationOnScreen(iArr);
            i79 i79Var = this.d;
            int[] iArr2 = this.l0;
            i79Var.getLocationOnScreen(iArr2);
            float max = Math.max(0.01f, view.getScaleX());
            canvas.translate(f, 0.0f);
            float f5 = 1.0f / max;
            canvas.scale(f5, f5);
            float f6 = (rectF.left - f) * max;
            float f7 = (rectF.top - 0.0f) * max;
            float f8 = (rectF.right - f) * max;
            float f9 = (rectF.bottom - 0.0f) * max;
            RectF rectF2 = this.n0;
            rectF2.set(f6, f7, f8, f9);
            i79 i79Var2 = this.d;
            int i2 = iArr[0];
            int i3 = iArr2[0];
            int i4 = iArr[1];
            int i5 = iArr2[1];
            Paint paint = i79Var2.A1;
            paint.setColor(i79Var2.t0());
            canvas.drawRect(rectF2, paint);
            canvas.restore();
            Paint paint2 = this.o0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.o0 = paint2;
            }
            g79 g79Var = this.d.n;
            if (g79Var != null) {
                i = g79Var.h;
            } else {
                i = 872415231;
            }
            paint2.setColor(i);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
        }
    }

    public final void l0() {
        s69 s69Var;
        if (this.r0 || (s69Var = this.h) == null) {
            return;
        }
        e69 tabs = s69Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(ul.M(20.0f));
        float[] fArr = xpd.a[0];
        int ceil = (int) Math.ceil(ul.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new bf8(this, tabs, (byte) 17);
        tabs.b = new n69(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new t69(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = ul.M(10.0f);
            int M2 = ul.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        a69 grid = this.h.getGrid();
        this.r0 = true;
        grid.h3 = new o69(this, grid, tabs);
        grid.g3 = new w03(this, grid, (byte) 2);
        v04 v04Var = this.y;
        if (v04Var.U != grid) {
            v04Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new lq2(v04Var, (byte) 10));
        }
        int M3 = ul.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, ul.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        n0();
        grid.setClipToPadding(false);
        grid.j(new ik1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void m0() {
        if (this.X >= 0) {
            yt7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            yt7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void n0() {
        i79 i79Var;
        float f;
        a69 a69Var = this.a0;
        if (a69Var != null && (i79Var = this.d) != null) {
            if (i79Var.J.isEmpty()) {
                f = 12.0f;
            } else {
                f = 73.0f;
            }
            int M = ul.M(f);
            if (a69Var.getPaddingBottom() != M) {
                a69Var.setPadding(a69Var.getPaddingLeft(), a69Var.getPaddingTop(), a69Var.getPaddingRight(), M);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        m69 m69Var = this.G;
        if (m69Var != null) {
            if (z) {
                m69Var.e();
            }
            return false;
        }
        i79 i79Var = this.d;
        if (i79Var != null) {
            float f = i79Var.l1;
            if (f > 0.5f || i79Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        i79Var.m1 = 0.0f;
                    } else if (i79Var.g1 > 0.5f) {
                        i79Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        float f;
        long j;
        if (this.d != null && !ul.Q1()) {
            this.d.setRevealOpening(z);
            i79 i79Var = this.d;
            float f2 = 1.0f;
            float f3 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            i79Var.setReveal(f);
            if (!z) {
                f3 = 1.0f;
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            ofFloat.addUpdateListener(new n49(this, (byte) 2));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofFloat);
            if (z) {
                j = 860;
            } else {
                j = 200;
            }
            animatorSet.setDuration(j);
            animatorSet.setInterpolator(new LinearInterpolator());
            animatorSet.addListener(new ix(this, z, runnable, (byte) 9));
            ul.e3(new zy8(this, animatorSet, (byte) 11));
            return animatorSet;
        }
        return null;
    }

    @Override
    public final boolean onFragmentCreate() {
        long j;
        long j2;
        boolean z;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            j = bundle.getLong("user_id");
        } else {
            j = 0;
        }
        this.a = j;
        Bundle bundle2 = this.arguments;
        if (bundle2 != null) {
            j2 = bundle2.getLong("chat_id");
        } else {
            j2 = 0;
        }
        this.b = j2;
        Bundle bundle3 = this.arguments;
        if (bundle3 != null && bundle3.getBoolean("immediate") && fma.o() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m0();
        pm4 pm4Var = this.c;
        if (pm4Var != null) {
            s08 s08Var = (s08) pm4Var.a;
            if (s08Var.b.remove(pm4Var)) {
                s08Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        m69 m69Var = this.G;
        if (m69Var != null) {
            m69Var.g();
            this.G = null;
        }
        y69 y69Var = this.e;
        if (y69Var != null) {
            y69Var.l();
            this.e = null;
        }
        i79 i79Var = this.d;
        if (i79Var != null) {
            i79Var.O0();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        m69 m69Var = this.G;
        if (m69Var != null) {
            m69Var.g();
            m69 m69Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(m69Var2);
            }
            if (this.G == m69Var2) {
                this.G = null;
            }
            i79 i79Var = this.d;
            if (i79Var != null) {
                i79Var.setScanHidden(false);
            }
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && Build.VERSION.SDK_INT >= 29 && this.s0 != null) {
            parentActivity.getWindow().setNavigationBarContrastEnforced(this.s0.booleanValue());
            this.s0 = null;
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 4) {
            if (iArr.length > 0 && iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.F && z) {
                this.F = false;
                h0();
            }
            this.F = false;
        } else if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                f0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = ul.U2(fg6.M0(2131746178, null));
            alertDialog$Builder.j(fg6.M0(2131746975, null), new n69(this));
            alertDialog$Builder.g(fg6.M0(2131751730, null), null);
            int i2 = svb.L5;
            alertDialog$Builder.l(2131624120, 72, svb.x0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        Z();
        if (getParentActivity() != null) {
            ul.j3(getParentActivity(), false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            i79 i79Var = this.d;
            if (i79Var != null) {
                i79Var.setReveal(1.0f);
            }
        }
        if (z && !z2 && this.f != null) {
            float f = u59.S;
            long j = 0;
            if (Build.VERSION.SDK_INT >= 29 && fma.o() == 2) {
                j = Math.max(0L, Math.round(xpd.b[51]) - 860);
            }
            FrameLayout frameLayout = this.f;
            q69 q69Var = this.I;
            frameLayout.removeCallbacks(q69Var);
            this.f.postDelayed(q69Var, j + 680);
        }
    }
}
