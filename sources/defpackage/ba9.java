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
public class ba9 extends e {
    public boolean H;
    public boolean I;
    public t99 J;
    public boolean K;
    public final x99 L;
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
    public be3 c;
    public int c0;
    public pa9 d;
    public h99 d0;
    public fa9 e;
    public int e0;
    public FrameLayout f;
    public int f0;
    public int g0;
    public z99 h;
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
    public final jw9 s0;
    public final RectF t0;
    public boolean u0;
    public Boolean v0;
    public float w;
    public float x;
    public h24 y;

    public ba9(Bundle bundle) {
        super(bundle);
        this.L = new x99(this, (byte) 0);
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
        this.s0 = new jw9();
        this.t0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void i0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void l0(e eVar) {
        cc1.r0(eVar.getParentActivity(), 1, new ne(eVar.getCurrentAccount(), eVar, (byte) 13));
    }

    public static LinearGradient r0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = mob.B(f, 2.0f, 3.0f, f * f);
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
        t99 t99Var = this.J;
        if (t99Var != null) {
            t99Var.g();
            this.J = null;
        }
        fa9 fa9Var = this.e;
        if (fa9Var != null) {
            fa9Var.l();
            this.e = null;
        }
        super.clearViews();
        pa9 pa9Var = this.d;
        if (pa9Var != null) {
            pa9Var.O0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba9.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            nm.m3(parentActivity, false);
            nm.s3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.v0 == null) {
                    this.v0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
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

    public final void j0(AnimatorSet animatorSet) {
        u0();
        boolean z = !this.H;
        int i = this.currentAccount;
        this.c0 = i;
        this.a0 = ex7.f(i).p(null, -1, z);
        this.b0 = ex7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void k0() {
        pa9 pa9Var;
        if (this.h != null && (pa9Var = this.d) != null && pa9Var.getWidth() != 0) {
            int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
            this.d.getClass();
            int width = (int) (this.f.getWidth() - (this.d.getWidth() - nm.M(10.0f)));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
            if (layoutParams.height != max || layoutParams.leftMargin != r2 || layoutParams.rightMargin != width) {
                layoutParams.height = max;
                layoutParams.leftMargin = r2;
                layoutParams.rightMargin = width;
                this.h.setLayoutParams(layoutParams);
            }
        }
    }

    public final void m0() {
        if (getParentActivity() == null) {
            return;
        }
        x45 x45Var = new x45(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!x45Var.m2) {
            x45Var.m2 = true;
            r8b r8bVar = x45Var.p2;
            if (r8bVar != null && (r8bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) x45Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(x45Var.p2);
                viewGroup.removeView(x45Var.p2);
                r8b r8bVar2 = new r8b(x45Var.getContext(), 250, 2);
                x45Var.p2 = r8bVar2;
                viewGroup.addView(r8bVar2, indexOfChild, euh.c(-1.0f, -1));
            }
            od6 od6Var = x45Var.q2;
            if (od6Var != null) {
                String M0 = fj6.M0(2131750166, null);
                ik ikVar = x45Var.d2;
                ikVar.setText(M0);
                ikVar.setBreakStrategy(2);
                od6Var.setVisibility(8);
            }
            x45Var.S1.O(false);
        }
        x45Var.show();
    }

    public final void n0() {
        if (this.J == null && this.d != null && this.f != null && getParentActivity() != null) {
            RectF rectF = new RectF();
            RectF rectF2 = new RectF();
            rectF.set(this.d.s7);
            rectF2.set(this.d.p7);
            if (rectF.isEmpty()) {
                rectF.set((this.f.getWidth() / 2.0f) - nm.M(20.0f), (this.f.getHeight() / 2.0f) - nm.M(20.0f), (this.f.getWidth() / 2.0f) + nm.M(20.0f), (this.f.getHeight() / 2.0f) + nm.M(20.0f));
            }
            this.d.setScanHidden(true);
            t99 t99Var = new t99(getParentActivity(), rectF, rectF2, new hj8(this, (byte) 5));
            this.J = t99Var;
            t99Var.setButtonLabel(fj6.M0(2131746001, null));
            t99 t99Var2 = this.J;
            t99Var2.setOnGallery(new n99(this, t99Var2, (byte) 6));
            this.f.addView(this.J, euh.c(-1.0f, -1));
        }
    }

    public final void o0(float f, float f2, boolean z) {
        int i;
        int i2;
        z99 z99Var = this.h;
        if (!z) {
            if (z99Var != null && z99Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            h24 h24Var = this.y;
            if (h24Var != null && h24Var.getVisibility() == 0) {
                this.y.setVisibility(4);
                return;
            }
            return;
        }
        if (z99Var == null) {
            if (getParentActivity() != null) {
                z99 z99Var2 = new z99(this, getParentActivity(), this.currentAccount, new y99(this));
                this.h = z99Var2;
                z99Var2.setOutlineProvider(new aa9(this, (byte) 0));
                this.h.setClipToOutline(true);
                h24 h24Var2 = new h24(getParentActivity(), new v87(this, (byte) 13));
                this.y = h24Var2;
                h24Var2.b = this.h;
                this.d.setOnPicksChanged(new x99(this, (byte) 1));
                this.y.setOutlineProvider(this.h.getOutlineProvider());
                this.y.setClipToOutline(true);
                this.f.addView(this.h, euh.e(-1, -1, 48));
                k0();
                this.f.post(new x99(this, (byte) 2));
            } else {
                return;
            }
        }
        k0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = layoutParams.leftMargin;
        int i5 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, euh.e(-1, -1, 48));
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
        na9 na9Var = this.d.n;
        if (na9Var != null) {
            i = na9Var.h;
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
        z99 z99Var3 = this.h;
        pa9 pa9Var = this.d;
        na9 na9Var2 = pa9Var.n;
        if (na9Var2 != null) {
            i2 = na9Var2.b;
        } else {
            i2 = -16777216;
        }
        if (i2 != pa9Var.f2) {
            pa9Var.f2 = i2;
            pa9Var.g2 = (so2.f(0.13f, -1, pa9.D0(0.75f, 1.3f, 0.16f, i2)) & 16777215) | (-1728053248);
        }
        z99Var3.setHeaderColor(pa9Var.g2);
        if (this.h.getVisibility() != 0) {
            z99 z99Var4 = this.h;
            if (z99Var4.N) {
                z99Var4.N = false;
                z99Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (!this.u0) {
            t0();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        t99 t99Var = this.J;
        if (t99Var != null) {
            if (z) {
                t99Var.e();
            }
            return false;
        }
        pa9 pa9Var = this.d;
        if (pa9Var != null) {
            float f = pa9Var.o1;
            if (f > 0.5f || pa9Var.j1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        pa9Var.p1 = 0.0f;
                    } else if (pa9Var.j1 > 0.5f) {
                        pa9Var.k1 = 0.0f;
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
        if (this.d != null && !nm.S1()) {
            this.d.setRevealOpening(z);
            pa9 pa9Var = this.d;
            float f2 = 1.0f;
            float f3 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            pa9Var.setReveal(f);
            if (!z) {
                f3 = 1.0f;
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            ofFloat.addUpdateListener(new h09(this, (byte) 8));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofFloat);
            if (z) {
                j = 860;
            } else {
                j = 200;
            }
            animatorSet.setDuration(j);
            animatorSet.setInterpolator(new LinearInterpolator());
            animatorSet.addListener(new yx(this, z, runnable, (byte) 9));
            nm.h3(new n99(this, animatorSet, (byte) 4));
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
        if (bundle3 != null && bundle3.getBoolean("immediate") && apa.o() == 2) {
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
        u0();
        be3 be3Var = this.c;
        if (be3Var != null) {
            r48 r48Var = (r48) be3Var.b;
            if (r48Var.b.remove(be3Var)) {
                r48Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        t99 t99Var = this.J;
        if (t99Var != null) {
            t99Var.g();
            this.J = null;
        }
        fa9 fa9Var = this.e;
        if (fa9Var != null) {
            fa9Var.l();
            this.e = null;
        }
        pa9 pa9Var = this.d;
        if (pa9Var != null) {
            pa9Var.O0();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        t99 t99Var = this.J;
        if (t99Var != null) {
            t99Var.g();
            t99 t99Var2 = this.J;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(t99Var2);
            }
            if (this.J == t99Var2) {
                this.J = null;
            }
            pa9 pa9Var = this.d;
            if (pa9Var != null) {
                pa9Var.setScanHidden(false);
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
                p0();
            }
            this.I = false;
        } else if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                n0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746034, null));
            alertDialog$Builder.j(fj6.M0(2131746832, null), new u99(this));
            alertDialog$Builder.g(fj6.M0(2131751695, null), null);
            int i2 = yle.F5;
            alertDialog$Builder.l(2131624137, 72, yle.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        h0();
        if (getParentActivity() != null) {
            nm.m3(getParentActivity(), false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.K = true;
            pa9 pa9Var = this.d;
            if (pa9Var != null) {
                pa9Var.setReveal(1.0f);
            }
        }
        if (z && !z2 && this.f != null) {
            float f = a99.S;
            long j = 0;
            if (Build.VERSION.SDK_INT >= 29 && apa.o() == 2) {
                j = Math.max(0L, Math.round(wig.b[51]) - 860);
            }
            FrameLayout frameLayout = this.f;
            x99 x99Var = this.L;
            frameLayout.removeCallbacks(x99Var);
            this.f.postDelayed(x99Var, j + 680);
        }
    }

    public final void p0() {
        pa9 pa9Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && (pa9Var = this.d) != null && pa9Var.getCurrentLink() != null) {
            if ((Build.VERSION.SDK_INT <= 28 || z21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.I = true;
                parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new n99(this, T0, (byte) 5));
            }
        }
    }

    public final void q0(String str) {
        pa9 pa9Var;
        Uri uri;
        if (getParentActivity() != null && (pa9Var = this.d) != null && pa9Var.getCurrentLink() != null) {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                uri = nm.D0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG);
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
                getParentActivity().startActivity(Intent.createChooser(intent, fj6.M0(2131748812, null)));
            } catch (ActivityNotFoundException e) {
                ug4.g(e, true);
            }
        }
    }

    public final void s0(Canvas canvas, View view, float f, float f2, float f3) {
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
            pa9 pa9Var = this.d;
            int[] iArr2 = this.o0;
            pa9Var.getLocationOnScreen(iArr2);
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
            pa9 pa9Var2 = this.d;
            int i2 = iArr[0];
            int i3 = iArr2[0];
            int i4 = iArr[1];
            int i5 = iArr2[1];
            Paint paint = pa9Var2.D1;
            paint.setColor(pa9Var2.t0());
            canvas.drawRect(rectF2, paint);
            canvas.restore();
            Paint paint2 = this.r0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.r0 = paint2;
            }
            na9 na9Var = this.d.n;
            if (na9Var != null) {
                i = na9Var.h;
            } else {
                i = 872415231;
            }
            paint2.setColor(i);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.r0);
        }
    }

    public final void t0() {
        z99 z99Var;
        if (this.u0 || (z99Var = this.h) == null) {
            return;
        }
        l99 tabs = z99Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(nm.M(20.0f));
        float[] fArr = wig.a[0];
        int ceil = (int) Math.ceil(nm.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.e0 = Math.max(0, i);
        this.f0 = Math.max(0, i);
        this.g0 = Math.max(0, ceil - 4);
        tabs.a = new ve8(this, tabs, (byte) 23);
        tabs.b = new u99(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.e0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.f0, i2, this.g0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new aa9(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = nm.M(10.0f);
            int M2 = nm.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        h99 grid = this.h.getGrid();
        this.u0 = true;
        grid.j3 = new v99(this, grid, tabs);
        grid.i3 = new r03(this, grid, (byte) 2);
        h24 h24Var = this.y;
        if (h24Var.a0 != grid) {
            h24Var.a0 = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.l(new fq2(h24Var, (byte) 11));
        }
        int M3 = nm.M(44.0f);
        this.d0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, nm.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        v0();
        grid.setClipToPadding(false);
        grid.l(new sk1(this, tabs, (byte) 10));
        tabs.bringToFront();
    }

    public final void u0() {
        if (this.a0 >= 0) {
            ex7.f(this.c0).j(this.a0);
        }
        if (this.b0 >= 0) {
            ex7.e().j(this.b0);
        }
        this.b0 = -1;
        this.a0 = -1;
    }

    public final void v0() {
        pa9 pa9Var;
        float f;
        h99 h99Var = this.d0;
        if (h99Var != null && (pa9Var = this.d) != null) {
            if (pa9Var.M.isEmpty()) {
                f = 12.0f;
            } else {
                f = 73.0f;
            }
            int M = nm.M(f);
            if (h99Var.getPaddingBottom() != M) {
                h99Var.setPadding(h99Var.getPaddingLeft(), h99Var.getPaddingTop(), h99Var.getPaddingRight(), M);
            }
        }
    }
}
