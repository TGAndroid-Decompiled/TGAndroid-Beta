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
public class mh9 extends e {
    public boolean H;
    public boolean I;
    public eh9 J;
    public boolean K;
    public final ih9 L;
    public int M;
    public final Paint N;
    public float O;
    public final int[] P;
    public final int[] Q;
    public LinearGradient R;
    public final Paint S;
    public final Matrix T;
    public final Paint U;
    public final RectF V;
    public final float[] W;
    public final int[] X;
    public final int[] Y;
    public LinearGradient Z;
    public long a;
    public int a0;
    public long b;
    public int b0;
    public up4 c;
    public int c0;
    public bi9 d;
    public sg9 d0;
    public qh9 e;
    public int e0;
    public FrameLayout f;
    public int f0;
    public int g0;
    public kh9 h;
    public float h0;
    public boolean i0;
    public LinearGradient j0;
    public final Paint k0;
    public final RectF l0;
    public final int[] m0;
    public float n;
    public final int[] n0;
    public final int[] o0;
    private final Path p0;
    public final RectF q0;
    public float r;
    public Paint r0;
    public float s;
    public final e4a s0;
    public final RectF t0;
    public boolean u0;
    public Boolean v0;
    public float w;
    public float x;
    public q54 y;

    public mh9(Bundle bundle) {
        super(bundle);
        this.L = new ih9(this, (byte) 0);
        this.N = new Paint();
        this.O = Float.NaN;
        this.P = new int[2];
        this.Q = new int[2];
        this.S = new Paint();
        this.T = new Matrix();
        this.U = new Paint(1);
        this.V = new RectF();
        this.W = new float[2];
        this.X = new int[2];
        this.Y = new int[2];
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.k0 = new Paint();
        this.l0 = new RectF();
        this.m0 = new int[2];
        this.n0 = new int[2];
        this.o0 = new int[2];
        this.p0 = new Path();
        this.q0 = new RectF();
        this.s0 = new e4a();
        this.t0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void h0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void k0(e eVar) {
        pd1.q0(eVar.getParentActivity(), 1, new re(eVar.getCurrentAccount(), eVar, (byte) 12));
    }

    public static LinearGradient q0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = xyb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    @Override
    public final boolean canBeginSlide() {
        return false;
    }

    @Override
    public final void clearViews() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        eh9 eh9Var = this.J;
        if (eh9Var != null) {
            eh9Var.g();
            this.J = null;
        }
        qh9 qh9Var = this.e;
        if (qh9Var != null) {
            qh9Var.l();
            this.e = null;
        }
        super.clearViews();
        bi9 bi9Var = this.d;
        if (bi9Var != null) {
            bi9Var.O0();
            this.d = null;
        }
        this.f = null;
        this.h = null;
        this.y = null;
        this.d0 = null;
    }

    @Override
    public final a createActionBar(Context context) {
        return null;
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            cn.l3(parentActivity, false);
            cn.r3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.v0 == null) {
                    this.v0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void i0(AnimatorSet animatorSet) {
        t0();
        boolean z = !this.H;
        int i = this.currentAccount;
        this.c0 = i;
        this.a0 = j38.f(i).p(null, -1, z);
        this.b0 = j38.e().p(null, -1, z);
        animatorSet.start();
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

    public final void j0() {
        bi9 bi9Var;
        if (this.h != null && (bi9Var = this.d) != null && bi9Var.getWidth() != 0) {
            int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
            this.d.getClass();
            int width = (int) (this.f.getWidth() - (this.d.getWidth() - cn.M(10.0f)));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
            if (layoutParams.height != max || layoutParams.leftMargin != r2 || layoutParams.rightMargin != width) {
                layoutParams.height = max;
                layoutParams.leftMargin = r2;
                layoutParams.rightMargin = width;
                this.h.setLayoutParams(layoutParams);
            }
        }
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        c95 c95Var = new c95(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!c95Var.m2) {
            c95Var.m2 = true;
            iib iibVar = c95Var.p2;
            if (iibVar != null && (iibVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) c95Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(c95Var.p2);
                viewGroup.removeView(c95Var.p2);
                iib iibVar2 = new iib(c95Var.getContext(), 250, 2);
                c95Var.p2 = iibVar2;
                viewGroup.addView(iibVar2, indexOfChild, mgf.c(-1.0f, -1));
            }
            vj6 vj6Var = c95Var.q2;
            if (vj6Var != null) {
                String M0 = xo6.M0(2131750167, null);
                c51 c51Var = c95Var.d2;
                c51Var.setText(M0);
                c51Var.setBreakStrategy(2);
                vj6Var.setVisibility(8);
            }
            c95Var.S1.O(false);
        }
        c95Var.show();
    }

    public final void m0() {
        if (this.J == null && this.d != null && this.f != null && getParentActivity() != null) {
            RectF rectF = new RectF();
            RectF rectF2 = new RectF();
            rectF.set(this.d.n7);
            rectF2.set(this.d.k7);
            if (rectF.isEmpty()) {
                rectF.set((this.f.getWidth() / 2.0f) - cn.M(20.0f), (this.f.getHeight() / 2.0f) - cn.M(20.0f), (this.f.getWidth() / 2.0f) + cn.M(20.0f), (this.f.getHeight() / 2.0f) + cn.M(20.0f));
            }
            this.d.setScanHidden(true);
            eh9 eh9Var = new eh9(getParentActivity(), rectF, rectF2, new zp8(this, (byte) 8));
            this.J = eh9Var;
            eh9Var.setButtonLabel(xo6.M0(2131746031, null));
            eh9 eh9Var2 = this.J;
            eh9Var2.setOnGallery(new bh9(this, eh9Var2));
            this.f.addView(this.J, mgf.c(-1.0f, -1));
        }
    }

    public final void n0(float f, float f2, boolean z) {
        int i;
        int i2;
        kh9 kh9Var = this.h;
        if (!z) {
            if (kh9Var != null && kh9Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            q54 q54Var = this.y;
            if (q54Var != null && q54Var.getVisibility() == 0) {
                this.y.setVisibility(4);
                return;
            }
            return;
        }
        if (kh9Var == null) {
            if (getParentActivity() != null) {
                kh9 kh9Var2 = new kh9(this, getParentActivity(), this.currentAccount, new jh9(this));
                this.h = kh9Var2;
                kh9Var2.setOutlineProvider(new lh9(this, (byte) 0));
                this.h.setClipToOutline(true);
                q54 q54Var2 = new q54(getParentActivity(), new dw8(this, (byte) 5));
                this.y = q54Var2;
                q54Var2.b = this.h;
                this.d.setOnPicksChanged(new ih9(this, (byte) 1));
                this.y.setOutlineProvider(this.h.getOutlineProvider());
                this.y.setClipToOutline(true);
                this.f.addView(this.h, mgf.e(-1, -1, 48));
                j0();
                this.f.post(new ih9(this, (byte) 2));
            } else {
                return;
            }
        }
        j0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = layoutParams.leftMargin;
        int i5 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, mgf.e(-1, -1, 48));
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
        zh9 zh9Var = this.d.n;
        if (zh9Var != null) {
            i = zh9Var.h;
        } else {
            i = 872415231;
        }
        int i6 = t0 ^ i;
        if (this.h.getTranslationY() != f || i6 != this.M) {
            this.h.setTranslationY(f);
            this.M = i6;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        kh9 kh9Var3 = this.h;
        bi9 bi9Var = this.d;
        zh9 zh9Var2 = bi9Var.n;
        if (zh9Var2 != null) {
            i2 = zh9Var2.b;
        } else {
            i2 = -16777216;
        }
        if (i2 != bi9Var.f2) {
            bi9Var.f2 = i2;
            bi9Var.g2 = (or2.f(0.13f, -1, bi9.D0(0.75f, 1.3f, 0.16f, i2)) & 16777215) | (-1728053248);
        }
        kh9Var3.setHeaderColor(bi9Var.g2);
        if (this.h.getVisibility() != 0) {
            kh9 kh9Var4 = this.h;
            if (kh9Var4.N) {
                kh9Var4.N = false;
                kh9Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (!this.u0) {
            s0();
        }
    }

    public final void o0() {
        bi9 bi9Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && (bi9Var = this.d) != null && bi9Var.getCurrentLink() != null) {
            if ((Build.VERSION.SDK_INT <= 28 || g41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.I = true;
                parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new bh9(this, T0, (byte) 3));
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        eh9 eh9Var = this.J;
        if (eh9Var != null) {
            if (z) {
                eh9Var.e();
            }
            return false;
        }
        bi9 bi9Var = this.d;
        if (bi9Var != null) {
            float f = bi9Var.o1;
            if (f > 0.5f || bi9Var.j1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        bi9Var.p1 = 0.0f;
                    } else if (bi9Var.j1 > 0.5f) {
                        bi9Var.k1 = 0.0f;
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
        if (this.d != null && !cn.S1()) {
            this.d.setRevealOpening(z);
            bi9 bi9Var = this.d;
            float f2 = 1.0f;
            float f3 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            bi9Var.setReveal(f);
            if (!z) {
                f3 = 1.0f;
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            ofFloat.addUpdateListener(new f99(this, (byte) 7));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofFloat);
            if (z) {
                j = 860;
            } else {
                j = 200;
            }
            animatorSet.setDuration(j);
            animatorSet.setInterpolator(new LinearInterpolator());
            animatorSet.addListener(new qy(this, z, runnable, (byte) 9));
            cn.g3(new bh9(this, animatorSet, (byte) 2));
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
        if (bundle3 != null && bundle3.getBoolean("immediate") && yxa.o() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        t0();
        up4 up4Var = this.c;
        if (up4Var != null) {
            va8 va8Var = (va8) up4Var.b;
            if (va8Var.b.remove(up4Var)) {
                va8Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        eh9 eh9Var = this.J;
        if (eh9Var != null) {
            eh9Var.g();
            this.J = null;
        }
        qh9 qh9Var = this.e;
        if (qh9Var != null) {
            qh9Var.l();
            this.e = null;
        }
        bi9 bi9Var = this.d;
        if (bi9Var != null) {
            bi9Var.O0();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        eh9 eh9Var = this.J;
        if (eh9Var != null) {
            eh9Var.g();
            eh9 eh9Var2 = this.J;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(eh9Var2);
            }
            if (this.J == eh9Var2) {
                this.J = null;
            }
            bi9 bi9Var = this.d;
            if (bi9Var != null) {
                bi9Var.setScanHidden(false);
            }
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && Build.VERSION.SDK_INT >= 29 && this.v0 != null) {
            parentActivity.getWindow().setNavigationBarContrastEnforced(this.v0.booleanValue());
            this.v0 = null;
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
            if (this.I && z) {
                this.I = false;
                o0();
            }
            this.I = false;
        } else if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = cn.W2(xo6.M0(2131746064, null));
            alertDialog$Builder.j(xo6.M0(2131746862, null), new fh9(this));
            alertDialog$Builder.g(xo6.M0(2131751695, null), null);
            int i2 = l8c.F5;
            alertDialog$Builder.l(2131624137, 72, l8c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        g0();
        if (getParentActivity() != null) {
            cn.l3(getParentActivity(), false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.K = true;
            bi9 bi9Var = this.d;
            if (bi9Var != null) {
                bi9Var.setReveal(1.0f);
            }
        }
        if (z && !z2 && this.f != null) {
            float f = lg9.S;
            long j = 0;
            if (Build.VERSION.SDK_INT >= 29 && yxa.o() == 2) {
                j = Math.max(0L, Math.round(l5e.b[51]) - 860);
            }
            FrameLayout frameLayout = this.f;
            ih9 ih9Var = this.L;
            frameLayout.removeCallbacks(ih9Var);
            this.f.postDelayed(ih9Var, j + 680);
        }
    }

    public final void p0(String str) {
        bi9 bi9Var;
        Uri uri;
        if (getParentActivity() != null && (bi9Var = this.d) != null && bi9Var.getCurrentLink() != null) {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                uri = cn.D0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG);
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
                getParentActivity().startActivity(Intent.createChooser(intent, xo6.M0(2131748809, null)));
            } catch (ActivityNotFoundException e) {
                tk4.g(e, true);
            }
        }
    }

    public final void r0(Canvas canvas, View view, float f, float f2, float f3) {
        int i;
        if (this.d0 != null && this.d != null) {
            float f4 = this.e0;
            RectF rectF = this.l0;
            rectF.set(f + f4, this.f0 + 0.0f, f2 - f4, f3 - this.g0);
            canvas.save();
            this.p0.rewind();
            this.p0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.p0);
            int[] iArr = this.m0;
            view.getLocationOnScreen(iArr);
            bi9 bi9Var = this.d;
            int[] iArr2 = this.o0;
            bi9Var.getLocationOnScreen(iArr2);
            float max = Math.max(0.01f, view.getScaleX());
            canvas.translate(f, 0.0f);
            float f5 = 1.0f / max;
            canvas.scale(f5, f5);
            float f6 = (rectF.left - f) * max;
            float f7 = (rectF.top - 0.0f) * max;
            float f8 = (rectF.right - f) * max;
            float f9 = (rectF.bottom - 0.0f) * max;
            RectF rectF2 = this.q0;
            rectF2.set(f6, f7, f8, f9);
            bi9 bi9Var2 = this.d;
            int i2 = iArr[0];
            int i3 = iArr2[0];
            int i4 = iArr[1];
            int i5 = iArr2[1];
            Paint paint = bi9Var2.D1;
            paint.setColor(bi9Var2.t0());
            canvas.drawRect(rectF2, paint);
            canvas.restore();
            Paint paint2 = this.r0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.r0 = paint2;
            }
            zh9 zh9Var = this.d.n;
            if (zh9Var != null) {
                i = zh9Var.h;
            } else {
                i = 872415231;
            }
            paint2.setColor(i);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.r0);
        }
    }

    public final void s0() {
        kh9 kh9Var;
        if (this.u0 || (kh9Var = this.h) == null) {
            return;
        }
        wg9 tabs = kh9Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(cn.M(20.0f));
        float[] fArr = l5e.a[0];
        int ceil = (int) Math.ceil(cn.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.e0 = Math.max(0, i);
        this.f0 = Math.max(0, i);
        this.g0 = Math.max(0, ceil - 4);
        tabs.a = new ol8(this, tabs, (byte) 21);
        tabs.b = new fh9(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.e0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.f0, i2, this.g0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new lh9(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = cn.M(10.0f);
            int M2 = cn.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        sg9 grid = this.h.getGrid();
        this.u0 = true;
        grid.j3 = new gh9(this, grid, tabs);
        grid.i3 = new s33(this, grid, (byte) 2);
        q54 q54Var = this.y;
        if (q54Var.a0 != grid) {
            q54Var.a0 = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.l(new bt2(q54Var, (byte) 11));
        }
        int M3 = cn.M(44.0f);
        this.d0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, cn.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        u0();
        grid.setClipToPadding(false);
        grid.l(new im1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void t0() {
        if (this.a0 >= 0) {
            j38.f(this.c0).j(this.a0);
        }
        if (this.b0 >= 0) {
            j38.e().j(this.b0);
        }
        this.b0 = -1;
        this.a0 = -1;
    }

    public final void u0() {
        bi9 bi9Var;
        float f;
        sg9 sg9Var = this.d0;
        if (sg9Var != null && (bi9Var = this.d) != null) {
            if (bi9Var.M.isEmpty()) {
                f = 12.0f;
            } else {
                f = 73.0f;
            }
            int M = cn.M(f);
            if (sg9Var.getPaddingBottom() != M) {
                sg9Var.setPadding(sg9Var.getPaddingLeft(), sg9Var.getPaddingTop(), sg9Var.getPaddingRight(), M);
            }
        }
    }
}
