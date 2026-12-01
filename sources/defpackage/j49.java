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
public class j49 extends e {
    public boolean E;
    public boolean F;
    public a49 G;
    public boolean H;
    public final e49 I;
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
    public p39 a0;
    public long b;
    public int b0;
    public mi4 c;
    public int c0;
    public x49 d;
    public int d0;
    public n49 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public h49 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final lr9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public wz3 y;

    public j49(Bundle bundle) {
        super(bundle);
        this.I = new e49(this, (byte) 0);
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
        this.p0 = new lr9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void Z(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Z(viewGroup.getChildAt(i));
            }
        }
    }

    public static void c0(e eVar) {
        za1.i0(eVar.getParentActivity(), 1, new dd(eVar.getCurrentAccount(), eVar, (byte) 14));
    }

    public static LinearGradient i0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = nsb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void Y() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            gl.i3(parentActivity, false);
            gl.o3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void a0(AnimatorSet animatorSet) {
        l0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = nr7.f(i).p(null, -1, z);
        this.Y = nr7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void b0() {
        x49 x49Var;
        if (this.h != null && (x49Var = this.d) != null && x49Var.getWidth() != 0) {
            int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
            this.d.getClass();
            int width = (int) (this.f.getWidth() - (this.d.getWidth() - gl.M(10.0f)));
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
        a49 a49Var = this.G;
        if (a49Var != null) {
            a49Var.g();
            this.G = null;
        }
        n49 n49Var = this.e;
        if (n49Var != null) {
            n49Var.l();
            this.e = null;
        }
        super.clearViews();
        x49 x49Var = this.d;
        if (x49Var != null) {
            x49Var.O0();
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
    public final android.view.View createView(android.content.Context r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j49.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        n05 n05Var = new n05(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!n05Var.j2) {
            n05Var.j2 = true;
            s3b s3bVar = n05Var.l2;
            if (s3bVar != null && (s3bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) n05Var.l2.getParent();
                int indexOfChild = viewGroup.indexOfChild(n05Var.l2);
                viewGroup.removeView(n05Var.l2);
                s3b s3bVar2 = new s3b(n05Var.getContext(), 250, 2);
                n05Var.l2 = s3bVar2;
                viewGroup.addView(s3bVar2, indexOfChild, uxe.c(-1.0f, -1));
            }
            t96 t96Var = n05Var.m2;
            if (t96Var != null) {
                String M0 = ve6.M0(2131750239, null);
                n21 n21Var = n05Var.a2;
                n21Var.setText(M0);
                n21Var.setBreakStrategy(2);
                t96Var.setVisibility(8);
            }
            n05Var.P1.O(false);
        }
        n05Var.show();
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        if (this.G == null && this.d != null && this.f != null && getParentActivity() != null) {
            RectF rectF = new RectF();
            RectF rectF2 = new RectF();
            rectF.set(this.d.k7);
            rectF2.set(this.d.h7);
            if (rectF.isEmpty()) {
                rectF.set((this.f.getWidth() / 2.0f) - gl.M(20.0f), (this.f.getHeight() / 2.0f) - gl.M(20.0f), (this.f.getWidth() / 2.0f) + gl.M(20.0f), (this.f.getHeight() / 2.0f) + gl.M(20.0f));
            }
            this.d.setScanHidden(true);
            a49 a49Var = new a49(getParentActivity(), rectF, rectF2, new wm8(this, (byte) 4));
            this.G = a49Var;
            a49Var.setButtonLabel(ve6.M0(2131746189, null));
            a49 a49Var2 = this.G;
            a49Var2.setOnGallery(new f49(this, a49Var2, (byte) 2));
            this.f.addView(this.G, uxe.c(-1.0f, -1));
        }
    }

    public final void f0(float f, float f2, boolean z) {
        int i;
        int i2;
        h49 h49Var = this.h;
        if (!z) {
            if (h49Var != null && h49Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            wz3 wz3Var = this.y;
            if (wz3Var != null && wz3Var.getVisibility() == 0) {
                this.y.setVisibility(4);
                return;
            }
            return;
        }
        if (h49Var == null) {
            if (getParentActivity() != null) {
                h49 h49Var2 = new h49(this, getParentActivity(), this.currentAccount, new g49(this));
                this.h = h49Var2;
                h49Var2.setOutlineProvider(new i49(this, (byte) 0));
                this.h.setClipToOutline(true);
                wz3 wz3Var2 = new wz3(getParentActivity(), new mi4(this, (byte) 28));
                this.y = wz3Var2;
                wz3Var2.b = this.h;
                this.d.setOnPicksChanged(new e49(this, (byte) 1));
                this.y.setOutlineProvider(this.h.getOutlineProvider());
                this.y.setClipToOutline(true);
                this.f.addView(this.h, uxe.e(-1, -1, 48));
                b0();
                this.f.post(new e49(this, (byte) 2));
            } else {
                return;
            }
        }
        b0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = layoutParams.leftMargin;
        int i5 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, uxe.e(-1, -1, 48));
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
        v49 v49Var = this.d.n;
        if (v49Var != null) {
            i = v49Var.h;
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
        h49 h49Var3 = this.h;
        x49 x49Var = this.d;
        v49 v49Var2 = x49Var.n;
        if (v49Var2 != null) {
            i2 = v49Var2.b;
        } else {
            i2 = -16777216;
        }
        if (i2 != x49Var.c2) {
            x49Var.c2 = i2;
            x49Var.d2 = (yn2.f(0.13f, -1, x49.D0(0.75f, 1.3f, 0.16f, i2)) & 16777215) | (-1728053248);
        }
        h49Var3.setHeaderColor(x49Var.d2);
        if (this.h.getVisibility() != 0) {
            h49 h49Var4 = this.h;
            if (h49Var4.K) {
                h49Var4.K = false;
                h49Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (!this.r0) {
            k0();
        }
    }

    public final void g0() {
        x49 x49Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && (x49Var = this.d) != null && x49Var.getCurrentLink() != null) {
            if ((Build.VERSION.SDK_INT <= 28 || r11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.F = true;
                parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.c(new f49(this, T0, (byte) 1));
            }
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0(String str) {
        x49 x49Var;
        Uri uri;
        if (getParentActivity() != null && (x49Var = this.d) != null && x49Var.getCurrentLink() != null) {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                uri = gl.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG);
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
                getParentActivity().startActivity(Intent.createChooser(intent, ve6.M0(2131748916, null)));
            } catch (ActivityNotFoundException e) {
                ae4.g(e, true);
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

    public final void j0(Canvas canvas, View view, float f, float f2, float f3) {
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
            x49 x49Var = this.d;
            int[] iArr2 = this.l0;
            x49Var.getLocationOnScreen(iArr2);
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
            x49 x49Var2 = this.d;
            int i2 = iArr[0];
            int i3 = iArr2[0];
            int i4 = iArr[1];
            int i5 = iArr2[1];
            Paint paint = x49Var2.A1;
            paint.setColor(x49Var2.t0());
            canvas.drawRect(rectF2, paint);
            canvas.restore();
            Paint paint2 = this.o0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.o0 = paint2;
            }
            v49 v49Var = this.d.n;
            if (v49Var != null) {
                i = v49Var.h;
            } else {
                i = 872415231;
            }
            paint2.setColor(i);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
        }
    }

    public final void k0() {
        h49 h49Var;
        if (this.r0 || (h49Var = this.h) == null) {
            return;
        }
        t39 tabs = h49Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(gl.M(20.0f));
        float[] fArr = dnd.a[0];
        int ceil = (int) Math.ceil(gl.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new vc8(this, tabs, (byte) 18);
        tabs.b = new b49(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new i49(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = gl.M(10.0f);
            int M2 = gl.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        p39 grid = this.h.getGrid();
        this.r0 = true;
        grid.g3 = new c49(this, grid, tabs);
        grid.f3 = new yz2(this, grid, (byte) 2);
        wz3 wz3Var = this.y;
        if (wz3Var.U != grid) {
            wz3Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new tp2(wz3Var, (byte) 10));
        }
        int M3 = gl.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, gl.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        m0();
        grid.setClipToPadding(false);
        grid.j(new pj1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void l0() {
        if (this.X >= 0) {
            nr7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            nr7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void m0() {
        x49 x49Var;
        float f;
        p39 p39Var = this.a0;
        if (p39Var != null && (x49Var = this.d) != null) {
            if (x49Var.J.isEmpty()) {
                f = 12.0f;
            } else {
                f = 73.0f;
            }
            int M = gl.M(f);
            if (p39Var.getPaddingBottom() != M) {
                p39Var.setPadding(p39Var.getPaddingLeft(), p39Var.getPaddingTop(), p39Var.getPaddingRight(), M);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        a49 a49Var = this.G;
        if (a49Var != null) {
            if (z) {
                a49Var.e();
            }
            return false;
        }
        x49 x49Var = this.d;
        if (x49Var != null) {
            float f = x49Var.l1;
            if (f > 0.5f || x49Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        x49Var.m1 = 0.0f;
                    } else if (x49Var.g1 > 0.5f) {
                        x49Var.h1 = 0.0f;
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
        if (this.d != null && !gl.P1()) {
            this.d.setRevealOpening(z);
            x49 x49Var = this.d;
            float f2 = 1.0f;
            float f3 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            x49Var.setReveal(f);
            if (!z) {
                f3 = 1.0f;
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            ofFloat.addUpdateListener(new vs7(this, (byte) 28));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofFloat);
            if (z) {
                j = 860;
            } else {
                j = 200;
            }
            animatorSet.setDuration(j);
            animatorSet.setInterpolator(new LinearInterpolator());
            animatorSet.addListener(new pw(this, z, runnable, (byte) 9));
            gl.d3(new f49(this, animatorSet, (byte) 0));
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
        if (bundle3 != null && bundle3.getBoolean("immediate") && vja.o() == 2) {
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
        l0();
        mi4 mi4Var = this.c;
        if (mi4Var != null) {
            my7 my7Var = (my7) mi4Var.b;
            if (my7Var.b.remove(mi4Var)) {
                my7Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        a49 a49Var = this.G;
        if (a49Var != null) {
            a49Var.g();
            this.G = null;
        }
        n49 n49Var = this.e;
        if (n49Var != null) {
            n49Var.l();
            this.e = null;
        }
        x49 x49Var = this.d;
        if (x49Var != null) {
            x49Var.O0();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        a49 a49Var = this.G;
        if (a49Var != null) {
            a49Var.g();
            a49 a49Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(a49Var2);
            }
            if (this.G == a49Var2) {
                this.G = null;
            }
            x49 x49Var = this.d;
            if (x49Var != null) {
                x49Var.setScanHidden(false);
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
                g0();
            }
            this.F = false;
        } else if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                e0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = gl.T2(ve6.M0(2131746222, null));
            alertDialog$Builder.j(ve6.M0(2131747019, null), new b49(this));
            alertDialog$Builder.g(ve6.M0(2131751729, null), null);
            int i2 = ctb.L5;
            alertDialog$Builder.l(2131624119, 72, ctb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        Y();
        if (getParentActivity() != null) {
            gl.i3(getParentActivity(), false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            x49 x49Var = this.d;
            if (x49Var != null) {
                x49Var.setReveal(1.0f);
            }
        }
        if (z && !z2 && this.f != null) {
            float f = j39.S;
            long j = 0;
            if (Build.VERSION.SDK_INT >= 29 && vja.o() == 2) {
                j = Math.max(0L, Math.round(dnd.b[51]) - 860);
            }
            FrameLayout frameLayout = this.f;
            e49 e49Var = this.I;
            frameLayout.removeCallbacks(e49Var);
            this.f.postDelayed(e49Var, j + 680);
        }
    }
}
