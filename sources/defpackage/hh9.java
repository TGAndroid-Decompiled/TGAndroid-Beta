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
public class hh9 extends e {
    public boolean H;
    public boolean I;
    public zg9 J;
    public boolean K;
    public final dh9 L;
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
    public zo4 c;
    public int c0;
    public vh9 d;
    public ng9 d0;
    public lh9 e;
    public int e0;
    public FrameLayout f;
    public int f0;
    public int g0;
    public fh9 h;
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
    public final x3a s0;
    public final RectF t0;
    public boolean u0;
    public Boolean v0;
    public float w;
    public float x;
    public k54 y;

    public hh9(Bundle bundle) {
        super(bundle);
        this.L = new dh9(this, (byte) 0);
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
        this.s0 = new x3a();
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
        jd1.r0(eVar.getParentActivity(), 1, new re(eVar.getCurrentAccount(), eVar, (byte) 12));
    }

    public static LinearGradient r0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = ayb.B(f, 2.0f, 3.0f, f * f);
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
        zg9 zg9Var = this.J;
        if (zg9Var != null) {
            zg9Var.g();
            this.J = null;
        }
        lh9 lh9Var = this.e;
        if (lh9Var != null) {
            lh9Var.l();
            this.e = null;
        }
        super.clearViews();
        vh9 vh9Var = this.d;
        if (vh9Var != null) {
            vh9Var.O0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh9.createView(android.content.Context):android.view.View");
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
            an.m3(parentActivity, false);
            an.s3(window, false);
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
        this.a0 = e38.f(i).p(null, -1, z);
        this.b0 = e38.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void k0() {
        vh9 vh9Var;
        if (this.h != null && (vh9Var = this.d) != null && vh9Var.getWidth() != 0) {
            int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
            this.d.getClass();
            int width = (int) (this.f.getWidth() - (this.d.getWidth() - an.M(10.0f)));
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
        x85 x85Var = new x85(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!x85Var.m2) {
            x85Var.m2 = true;
            cib cibVar = x85Var.p2;
            if (cibVar != null && (cibVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) x85Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(x85Var.p2);
                viewGroup.removeView(x85Var.p2);
                cib cibVar2 = new cib(x85Var.getContext(), 250, 2);
                x85Var.p2 = cibVar2;
                viewGroup.addView(cibVar2, indexOfChild, tzg.c(-1.0f, -1));
            }
            pj6 pj6Var = x85Var.q2;
            if (pj6Var != null) {
                String M0 = qo6.M0(2131750166, null);
                w41 w41Var = x85Var.d2;
                w41Var.setText(M0);
                w41Var.setBreakStrategy(2);
                pj6Var.setVisibility(8);
            }
            x85Var.S1.O(false);
        }
        x85Var.show();
    }

    public final void n0() {
        if (this.J == null && this.d != null && this.f != null && getParentActivity() != null) {
            RectF rectF = new RectF();
            RectF rectF2 = new RectF();
            rectF.set(this.d.n7);
            rectF2.set(this.d.k7);
            if (rectF.isEmpty()) {
                rectF.set((this.f.getWidth() / 2.0f) - an.M(20.0f), (this.f.getHeight() / 2.0f) - an.M(20.0f), (this.f.getWidth() / 2.0f) + an.M(20.0f), (this.f.getHeight() / 2.0f) + an.M(20.0f));
            }
            this.d.setScanHidden(true);
            zg9 zg9Var = new zg9(getParentActivity(), rectF, rectF2, new qs8(this, (byte) 5));
            this.J = zg9Var;
            zg9Var.setButtonLabel(qo6.M0(2131746034, null));
            zg9 zg9Var2 = this.J;
            zg9Var2.setOnGallery(new wg9(this, zg9Var2));
            this.f.addView(this.J, tzg.c(-1.0f, -1));
        }
    }

    public final void o0(float f, float f2, boolean z) {
        int i;
        int i2;
        fh9 fh9Var = this.h;
        if (!z) {
            if (fh9Var != null && fh9Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            k54 k54Var = this.y;
            if (k54Var != null && k54Var.getVisibility() == 0) {
                this.y.setVisibility(4);
                return;
            }
            return;
        }
        if (fh9Var == null) {
            if (getParentActivity() != null) {
                fh9 fh9Var2 = new fh9(this, getParentActivity(), this.currentAccount, new eh9(this));
                this.h = fh9Var2;
                fh9Var2.setOutlineProvider(new gh9(this, (byte) 0));
                this.h.setClipToOutline(true);
                k54 k54Var2 = new k54(getParentActivity(), new c89(this, (byte) 2));
                this.y = k54Var2;
                k54Var2.b = this.h;
                this.d.setOnPicksChanged(new dh9(this, (byte) 1));
                this.y.setOutlineProvider(this.h.getOutlineProvider());
                this.y.setClipToOutline(true);
                this.f.addView(this.h, tzg.e(-1, -1, 48));
                k0();
                this.f.post(new dh9(this, (byte) 2));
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
            this.f.addView(this.y, tzg.e(-1, -1, 48));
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
        th9 th9Var = this.d.n;
        if (th9Var != null) {
            i = th9Var.h;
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
        fh9 fh9Var3 = this.h;
        vh9 vh9Var = this.d;
        th9 th9Var2 = vh9Var.n;
        if (th9Var2 != null) {
            i2 = th9Var2.b;
        } else {
            i2 = -16777216;
        }
        if (i2 != vh9Var.f2) {
            vh9Var.f2 = i2;
            vh9Var.g2 = (gr2.f(0.13f, -1, vh9.D0(0.75f, 1.3f, 0.16f, i2)) & 16777215) | (-1728053248);
        }
        fh9Var3.setHeaderColor(vh9Var.g2);
        if (this.h.getVisibility() != 0) {
            fh9 fh9Var4 = this.h;
            if (fh9Var4.N) {
                fh9Var4.N = false;
                fh9Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (!this.u0) {
            t0();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        zg9 zg9Var = this.J;
        if (zg9Var != null) {
            if (z) {
                zg9Var.e();
            }
            return false;
        }
        vh9 vh9Var = this.d;
        if (vh9Var != null) {
            float f = vh9Var.o1;
            if (f > 0.5f || vh9Var.j1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        vh9Var.p1 = 0.0f;
                    } else if (vh9Var.j1 > 0.5f) {
                        vh9Var.k1 = 0.0f;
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
        if (this.d != null && !an.S1()) {
            this.d.setRevealOpening(z);
            vh9 vh9Var = this.d;
            float f2 = 1.0f;
            float f3 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            vh9Var.setReveal(f);
            if (!z) {
                f3 = 1.0f;
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            ofFloat.addUpdateListener(new d79(this, (byte) 8));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofFloat);
            if (z) {
                j = 860;
            } else {
                j = 200;
            }
            animatorSet.setDuration(j);
            animatorSet.setInterpolator(new LinearInterpolator());
            animatorSet.addListener(new oy(this, z, runnable, (byte) 9));
            an.h3(new wg9(this, animatorSet, (byte) 2));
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
        if (bundle3 != null && bundle3.getBoolean("immediate") && pxa.o() == 2) {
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
        zo4 zo4Var = this.c;
        if (zo4Var != null) {
            ra8 ra8Var = (ra8) zo4Var.b;
            if (ra8Var.b.remove(zo4Var)) {
                ra8Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        zg9 zg9Var = this.J;
        if (zg9Var != null) {
            zg9Var.g();
            this.J = null;
        }
        lh9 lh9Var = this.e;
        if (lh9Var != null) {
            lh9Var.l();
            this.e = null;
        }
        vh9 vh9Var = this.d;
        if (vh9Var != null) {
            vh9Var.O0();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        zg9 zg9Var = this.J;
        if (zg9Var != null) {
            zg9Var.g();
            zg9 zg9Var2 = this.J;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(zg9Var2);
            }
            if (this.J == zg9Var2) {
                this.J = null;
            }
            vh9 vh9Var = this.d;
            if (vh9Var != null) {
                vh9Var.setScanHidden(false);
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
            alertDialog$Builder.a.X = an.X2(qo6.M0(2131746067, null));
            alertDialog$Builder.j(qo6.M0(2131746865, null), new ah9(this));
            alertDialog$Builder.g(qo6.M0(2131751695, null), null);
            int i2 = ord.F5;
            alertDialog$Builder.l(2131624137, 72, ord.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        h0();
        if (getParentActivity() != null) {
            an.m3(getParentActivity(), false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.K = true;
            vh9 vh9Var = this.d;
            if (vh9Var != null) {
                vh9Var.setReveal(1.0f);
            }
        }
        if (z && !z2 && this.f != null) {
            float f = gg9.S;
            long j = 0;
            if (Build.VERSION.SDK_INT >= 29 && pxa.o() == 2) {
                j = Math.max(0L, Math.round(wof.b[51]) - 860);
            }
            FrameLayout frameLayout = this.f;
            dh9 dh9Var = this.L;
            frameLayout.removeCallbacks(dh9Var);
            this.f.postDelayed(dh9Var, j + 680);
        }
    }

    public final void p0() {
        vh9 vh9Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && (vh9Var = this.d) != null && vh9Var.getCurrentLink() != null) {
            if ((Build.VERSION.SDK_INT <= 28 || a41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.I = true;
                parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new wg9(this, T0, (byte) 3));
            }
        }
    }

    public final void q0(String str) {
        vh9 vh9Var;
        Uri uri;
        if (getParentActivity() != null && (vh9Var = this.d) != null && vh9Var.getCurrentLink() != null) {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                uri = an.D0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG);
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
                getParentActivity().startActivity(Intent.createChooser(intent, qo6.M0(2131748812, null)));
            } catch (ActivityNotFoundException e) {
                mk4.g(e, true);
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
            vh9 vh9Var = this.d;
            int[] iArr2 = this.o0;
            vh9Var.getLocationOnScreen(iArr2);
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
            vh9 vh9Var2 = this.d;
            int i2 = iArr[0];
            int i3 = iArr2[0];
            int i4 = iArr[1];
            int i5 = iArr2[1];
            Paint paint = vh9Var2.D1;
            paint.setColor(vh9Var2.t0());
            canvas.drawRect(rectF2, paint);
            canvas.restore();
            Paint paint2 = this.r0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.r0 = paint2;
            }
            th9 th9Var = this.d.n;
            if (th9Var != null) {
                i = th9Var.h;
            } else {
                i = 872415231;
            }
            paint2.setColor(i);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.r0);
        }
    }

    public final void t0() {
        fh9 fh9Var;
        if (this.u0 || (fh9Var = this.h) == null) {
            return;
        }
        rg9 tabs = fh9Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(an.M(20.0f));
        float[] fArr = wof.a[0];
        int ceil = (int) Math.ceil(an.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.e0 = Math.max(0, i);
        this.f0 = Math.max(0, i);
        this.g0 = Math.max(0, ceil - 4);
        tabs.a = new il8(this, tabs, (byte) 22);
        tabs.b = new ah9(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.e0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.f0, i2, this.g0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new gh9(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = an.M(10.0f);
            int M2 = an.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        ng9 grid = this.h.getGrid();
        this.u0 = true;
        grid.j3 = new bh9(this, grid, tabs);
        grid.i3 = new k33(this, grid, (byte) 2);
        k54 k54Var = this.y;
        if (k54Var.a0 != grid) {
            k54Var.a0 = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.l(new ts2(k54Var, (byte) 11));
        }
        int M3 = an.M(44.0f);
        this.d0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, an.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        v0();
        grid.setClipToPadding(false);
        grid.l(new cm1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void u0() {
        if (this.a0 >= 0) {
            e38.f(this.c0).j(this.a0);
        }
        if (this.b0 >= 0) {
            e38.e().j(this.b0);
        }
        this.b0 = -1;
        this.a0 = -1;
    }

    public final void v0() {
        vh9 vh9Var;
        float f;
        ng9 ng9Var = this.d0;
        if (ng9Var != null && (vh9Var = this.d) != null) {
            if (vh9Var.M.isEmpty()) {
                f = 12.0f;
            } else {
                f = 73.0f;
            }
            int M = an.M(f);
            if (ng9Var.getPaddingBottom() != M) {
                ng9Var.setPadding(ng9Var.getPaddingLeft(), ng9Var.getPaddingTop(), ng9Var.getPaddingRight(), M);
            }
        }
    }
}
