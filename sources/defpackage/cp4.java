package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Size;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class cp4 {
    public final Rect A = new Rect();
    public final Point B = new Point();
    public final int[] C = new int[2];
    public final Region D = new Region();
    public final int E;
    public boolean F;
    public boolean G;
    public final Size H;
    public Size I;
    public Size J;
    public MenuItem.OnMenuItemClickListener K;
    public final g6 L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public final ep4 Q;
    public final Context a;
    public final View b;
    public final PopupWindow c;
    public final int d;
    public final int e;
    public final RelativeLayout f;
    public final lub g;
    public final ap4 h;
    public final FrameLayout i;
    public final View j;
    public final xo4 k;
    public final TextView l;
    public final Drawable m;
    public final Drawable n;
    public final AnimatedVectorDrawable o;
    public final AnimatedVectorDrawable p;
    public final bp4 q;
    public final zo4 r;
    public final Interpolator s;
    public final Interpolator t;
    public final Interpolator u;
    public final AnimatorSet v;
    public final AnimatorSet w;
    public final AnimatorSet x;
    public final AnimationSet y;
    public final AnimationSet z;

    public cp4(ep4 ep4Var, Context context, View view) {
        float f;
        float f2;
        int i;
        int i2;
        int v0;
        int i3;
        this.Q = ep4Var;
        new fw3(this, (byte) 7);
        this.F = true;
        this.L = new g6(this, (byte) 6);
        this.P = -4;
        this.b = view;
        this.a = context;
        stb stbVar = ep4Var.n;
        int i4 = ep4Var.i;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int M = ol.M(20.0f);
        marginLayoutParams.rightMargin = M;
        marginLayoutParams.topMargin = M;
        marginLayoutParams.leftMargin = M;
        marginLayoutParams.bottomMargin = M;
        relativeLayout.setLayoutParams(marginLayoutParams);
        relativeLayout.setElevation(ol.M(1.0f));
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        im0 im0Var = ep4Var.o;
        if (im0Var != null) {
            gm0 c = im0Var.c(relativeLayout, null, true);
            lm0 lm0Var = new lm0(stbVar);
            f = 1.0f;
            f2 = 12.0f;
            lm0Var.e = new v00((byte) 18);
            lm0Var.f(687865855, 687865855);
            lm0Var.e(352321535, 352321535);
            float O = ol.O(0.6666667f);
            float O2 = ol.O(0.6666667f);
            lm0Var.f = O;
            lm0Var.h = O2;
            c.q(lm0Var);
            c.s(ol.M(12.0f));
            relativeLayout.setBackground(c);
        } else {
            f = 1.0f;
            f2 = 12.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float M2 = ol.M(12.0f);
            gradientDrawable.setCornerRadii(new float[]{M2, M2, M2, M2, M2, M2, M2, M2});
            if (i4 == 0) {
                i = xtb.h5;
            } else {
                if (i4 == 2) {
                    gradientDrawable.setColor(-115203550);
                } else if (i4 == 1) {
                    i = xtb.d6;
                }
                i = -1;
            }
            if (i >= 0) {
                gradientDrawable.setColor(-1);
            }
            relativeLayout.setBackground(gradientDrawable);
            if (i >= 0) {
                vub.x(relativeLayout, gradientDrawable, i, stbVar, PorterDuff.Mode.SRC_IN);
            }
        }
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        relativeLayout.setClipToOutline(true);
        this.f = relativeLayout;
        f7 f7Var = new f7(relativeLayout.getContext());
        PopupWindow popupWindow = new PopupWindow(f7Var);
        popupWindow.setClippingEnabled(false);
        popupWindow.setAnimationStyle(0);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setSplitTouchEnabled(true);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        f7Var.addView(relativeLayout);
        this.c = popupWindow;
        this.d = ol.M(16.0f);
        this.e = ol.M(8.0f);
        this.E = ol.M(48.0f);
        int M3 = ol.M(8.0f);
        this.r = new zo4();
        this.s = AnimationUtils.loadInterpolator(context, 17563661);
        this.t = AnimationUtils.loadInterpolator(context, 17563662);
        this.u = AnimationUtils.loadInterpolator(context, 17563663);
        Drawable mutate = context.getDrawable(2131231218).mutate();
        this.m = mutate;
        mutate.setAutoMirrored(true);
        Drawable mutate2 = context.getDrawable(2131231216).mutate();
        this.n = mutate2;
        mutate2.setAutoMirrored(true);
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) context.getDrawable(2131231217).mutate();
        this.o = animatedVectorDrawable;
        animatedVectorDrawable.setAutoMirrored(true);
        AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) context.getDrawable(2131231219).mutate();
        this.p = animatedVectorDrawable2;
        animatedVectorDrawable2.setAutoMirrored(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i = frameLayout;
        xo4 xo4Var = new xo4(this, context);
        this.k = xo4Var;
        xo4Var.setLayoutParams(new ViewGroup.LayoutParams(ol.M(56.0f), ol.M(48.0f)));
        xo4Var.setPaddingRelative(ol.M(16.0f), ol.M(f2), ol.M(16.0f), ol.M(f2));
        xo4Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        xo4Var.setImageDrawable(mutate2);
        TextView textView = new TextView(context);
        this.l = textView;
        jg4.u(16.0f, 2131753741, 1, textView, null);
        textView.setAlpha(0.0f);
        View view2 = new View(context);
        this.j = view2;
        if (i4 == 0) {
            int i5 = xtb.j5;
            int v02 = xtb.v0(i5, stbVar);
            int i6 = xtb.i6;
            i2 = M3;
            eg0 f0 = xtb.f0(xtb.v0(i6, stbVar), 1, -1);
            rub M4 = vub.M(i6);
            xo4Var.setBackground(f0);
            vub.j(xo4Var, f0, null, M4, stbVar);
            eg0 f02 = xtb.f0(xtb.v0(i6, stbVar), 2, -1);
            rub M5 = vub.M(i6);
            frameLayout.setBackground(f02);
            vub.j(frameLayout, f02, null, M5, stbVar);
            vub.i(view2, vub.K(0.4f, i5), stbVar);
            v0 = v02;
        } else {
            i2 = M3;
            if (i4 == 2) {
                xo4Var.setBackground(xtb.f0(553648127, 1, -1));
                frameLayout.setBackground(xtb.f0(553648127, 2, -1));
                view2.setBackgroundColor(553648127);
                v0 = -328966;
            } else {
                v0 = xtb.v0(xtb.G6, stbVar);
                int i7 = xtb.i6;
                eg0 f03 = xtb.f0(xtb.v0(i7, stbVar), 1, -1);
                rub M6 = vub.M(i7);
                xo4Var.setBackground(f03);
                vub.j(xo4Var, f03, null, M6, stbVar);
                eg0 f04 = xtb.f0(xtb.v0(i7, stbVar), 2, -1);
                rub M7 = vub.M(i7);
                frameLayout.setBackground(f04);
                vub.j(frameLayout, f04, null, M7, stbVar);
                vub.h(xtb.d7, stbVar, view2);
            }
        }
        mutate2.setTint(v0);
        mutate.setTint(v0);
        animatedVectorDrawable.setTint(v0);
        animatedVectorDrawable2.setTint(v0);
        textView.setTextColor(v0);
        if (i4 != 2) {
            if (i4 == 0) {
                i3 = xtb.j5;
            } else {
                i3 = xtb.G6;
            }
            vub.X(textView, i3, stbVar);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            vub.x(xo4Var, mutate2, i3, stbVar, mode);
            vub.x(xo4Var, mutate, i3, stbVar, mode);
            vub.x(xo4Var, animatedVectorDrawable, i3, stbVar, mode);
            vub.x(xo4Var, animatedVectorDrawable2, i3, stbVar, mode);
        }
        xo4Var.setOnClickListener(new so4(this, (byte) 2));
        frameLayout.addView(xo4Var, tye.e(-2, -2, 19));
        frameLayout.addView(textView, tye.d(-1, -2.0f, 19, 56.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.addView(view2, tye.a(-1.0f, f / ol.p, 55));
        xo4Var.measure(0, 0);
        this.H = new Size(xo4Var.getMeasuredWidth(), xo4Var.getMeasuredHeight());
        this.g = new lub((byte) 6, context, this);
        this.q = new bp4(this, context, i2);
        final ap4 ap4Var = new ap4(this);
        ap4Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ap4Var.setDivider(null);
        ap4Var.setDividerHeight(0);
        wo4 wo4Var = new wo4(this, context);
        ap4Var.setPadding(0, ol.M(4.0f), 0, ol.M(2.0f));
        ap4Var.setClipToPadding(false);
        ap4Var.setAdapter((ListAdapter) wo4Var);
        ap4Var.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public final void onItemClick(AdapterView adapterView, View view3, int i8, long j) {
                MenuItem menuItem = (MenuItem) ap4Var.getAdapter().getItem(i8);
                cp4 cp4Var = cp4.this;
                ep4 ep4Var2 = cp4Var.Q;
                if (ep4Var2.j != null && ep4.r.contains(Integer.valueOf(menuItem.getItemId()))) {
                    int i9 = -cp4Var.P;
                    cp4Var.P = i9;
                    ol.B3(i9, view3, null);
                    vx0.APP_ERROR.a();
                    ep4Var2.j.run();
                    return;
                }
                MenuItem.OnMenuItemClickListener onMenuItemClickListener = cp4Var.K;
                if (onMenuItemClickListener != null) {
                    onMenuItemClickListener.onMenuItemClick(menuItem);
                }
            }
        });
        this.h = ap4Var;
        td tdVar = new td(this, (byte) 1);
        AnimationSet animationSet = new AnimationSet(true);
        this.y = animationSet;
        animationSet.setAnimationListener(tdVar);
        AnimationSet animationSet2 = new AnimationSet(true);
        this.z = animationSet2;
        animationSet2.setAnimationListener(tdVar);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(relativeLayout, View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        this.v = animatorSet;
        this.w = ep4.a(relativeLayout, 150, new yo4(this, (byte) 0));
        this.x = ep4.a(relativeLayout, 0, new yo4(this, (byte) 1));
    }

    public static void l(View view, int i, int i2) {
        view.setMinimumWidth(i);
        view.setMinimumHeight(i2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(0, 0);
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void m(View view, Size size) {
        l(view, size.getWidth(), size.getHeight());
    }

    public final int a(int i) {
        int i2;
        int max = Math.max(2, i);
        ap4 ap4Var = this.h;
        int min = Math.min(4, Math.min(max, ap4Var.getCount()));
        int count = ap4Var.getCount();
        int i3 = this.E;
        if (min < count) {
            i2 = (int) (i3 * 0.5f);
        } else {
            i2 = 0;
        }
        return this.H.getHeight() + (min * i3) + i2;
    }

    public final void b() {
        this.f.clearAnimation();
        this.g.animate().cancel();
        this.h.animate().cancel();
        this.o.stop();
        this.p.stop();
    }

    public final int c() {
        int i = this.O;
        if (i < 150) {
            return 200;
        }
        if (i > 300) {
            return 300;
        }
        return 250;
    }

    public final boolean d() {
        boolean z;
        boolean z2;
        AnimationSet animationSet = this.y;
        if (animationSet.hasStarted() && !animationSet.hasEnded()) {
            z = true;
        } else {
            z = false;
        }
        AnimationSet animationSet2 = this.z;
        if (animationSet2.hasStarted() && !animationSet2.hasEnded()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (!this.F && !this.G) {
            return true;
        }
        return false;
    }

    public final void f() {
        boolean z = this.N;
        Interpolator interpolator = this.t;
        ap4 ap4Var = this.h;
        lub lubVar = this.g;
        zo4 zo4Var = this.r;
        Interpolator interpolator2 = this.s;
        FrameLayout frameLayout = this.i;
        RelativeLayout relativeLayout = this.f;
        xo4 xo4Var = this.k;
        if (z) {
            AnimatedVectorDrawable animatedVectorDrawable = this.p;
            xo4Var.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
            int width = this.J.getWidth();
            int width2 = relativeLayout.getWidth();
            float x = relativeLayout.getX();
            uo4 uo4Var = new uo4(this, width, width2, x, relativeLayout.getWidth() + x, (byte) 3);
            uo4 uo4Var2 = new uo4(this, this.J.getHeight(), relativeLayout.getHeight(), relativeLayout.getY() + relativeLayout.getHeight(), (byte) 0);
            float x2 = frameLayout.getX();
            vo4 vo4Var = new vo4(this, x2, (width2 + x2) - xo4Var.getWidth(), width2, (byte) 0);
            uo4Var.setInterpolator(interpolator2);
            uo4Var.setDuration(c());
            uo4Var2.setInterpolator(zo4Var);
            uo4Var2.setDuration(c());
            vo4Var.setInterpolator(interpolator2);
            vo4Var.setDuration(c());
            AnimationSet animationSet = this.z;
            animationSet.getAnimations().clear();
            animationSet.addAnimation(uo4Var);
            animationSet.addAnimation(uo4Var2);
            animationSet.addAnimation(vo4Var);
            relativeLayout.startAnimation(animationSet);
            this.N = false;
            n();
            lubVar.animate().alpha(1.0f).withLayer().setInterpolator(this.u).setDuration(100L).start();
            ap4Var.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(150L).start();
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = this.o;
        xo4Var.setImageDrawable(animatedVectorDrawable2);
        animatedVectorDrawable2.start();
        int width3 = this.I.getWidth();
        int height = this.I.getHeight();
        int width4 = relativeLayout.getWidth();
        int height2 = relativeLayout.getHeight();
        float y = relativeLayout.getY();
        float x3 = relativeLayout.getX();
        uo4 uo4Var3 = new uo4(this, width3, width4, x3, x3 + relativeLayout.getWidth(), (byte) 1);
        uo4 uo4Var4 = new uo4(this, height, height2, y, (byte) 2);
        float x4 = frameLayout.getX();
        vo4 vo4Var2 = new vo4(this, x4, xo4Var.getWidth() + (x4 - width3), width4, (byte) 1);
        uo4Var3.setInterpolator(zo4Var);
        uo4Var3.setDuration(c());
        uo4Var4.setInterpolator(interpolator2);
        uo4Var4.setDuration(c());
        vo4Var2.setInterpolator(interpolator2);
        vo4Var2.setDuration(c());
        AnimationSet animationSet2 = this.y;
        animationSet2.getAnimations().clear();
        animationSet2.addAnimation(uo4Var3);
        animationSet2.addAnimation(uo4Var4);
        animationSet2.addAnimation(vo4Var2);
        relativeLayout.startAnimation(animationSet2);
        this.N = true;
        n();
        lubVar.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(250L).start();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.width = ap4Var.getWidth();
        frameLayout.setLayoutParams(layoutParams);
        ap4Var.setAlpha(1.0f);
    }

    public final void g() {
        if (this.M) {
            RelativeLayout relativeLayout = this.f;
            this.g.setY(relativeLayout.getHeight() - this.J.getHeight());
            int height = relativeLayout.getHeight();
            FrameLayout frameLayout = this.i;
            frameLayout.setY(height - frameLayout.getHeight());
            this.h.setY(relativeLayout.getHeight() - this.I.getHeight());
        }
    }

    public final void h() {
        RelativeLayout relativeLayout = this.f;
        relativeLayout.removeAllViews();
        if (this.I != null) {
            relativeLayout.addView(this.h);
        }
        relativeLayout.addView(this.g);
        if (this.I != null) {
            relativeLayout.addView(this.i);
        }
        k();
        j();
    }

    public final void i(Rect rect) {
        View view = this.b;
        Rect rect2 = this.A;
        view.getWindowVisibleDisplayFrame(rect2);
        int centerX = rect.centerX();
        PopupWindow popupWindow = this.c;
        int min = Math.min(centerX - (popupWindow.getWidth() / 2), rect2.right - popupWindow.getWidth());
        int i = rect.top;
        int i2 = rect2.top;
        int i3 = i - i2;
        int i4 = rect2.bottom;
        int i5 = rect.bottom;
        int i6 = i4 - i5;
        int i7 = this.e;
        int i8 = i7 << 1;
        int i9 = this.E;
        int i10 = i9 + i8;
        if (this.I != null) {
            int a = a(2) + i8;
            int i11 = (rect2.bottom - rect.top) + i10;
            int i12 = (rect.bottom - rect2.top) + i10;
            if (i3 >= a) {
                o(i3 - i8);
                i5 = rect.top - popupWindow.getHeight();
                this.M = true;
            } else if (i3 >= i10 && i11 >= a) {
                o(i11 - i8);
                i5 = rect.top - i10;
                this.M = false;
            } else if (i6 >= a) {
                o(i6 - i8);
                i5 = rect.bottom;
                this.M = false;
            } else if (i6 >= i10 && rect2.height() >= a) {
                o(i12 - i8);
                i5 = (rect.bottom + i10) - popupWindow.getHeight();
                this.M = true;
            } else {
                o(rect2.height() - i8);
                i5 = rect2.top;
                this.M = false;
            }
        } else if (i3 >= i10) {
            i5 = i - i10;
        } else if (i6 < i10) {
            if (i6 >= i9) {
                i5 -= i7;
            } else {
                i5 = Math.max(i2, i - i10);
            }
        }
        View rootView = view.getRootView();
        int[] iArr = this.C;
        rootView.getLocationOnScreen(iArr);
        int i13 = iArr[0];
        int i14 = iArr[1];
        view.getRootView().getLocationInWindow(iArr);
        this.B.set(Math.max(0, min - (i13 - iArr[0])), Math.max(0, i5 - (i14 - iArr[1])));
    }

    public final void j() {
        int width;
        int height;
        if (this.N) {
            width = this.I.getWidth();
            height = this.I.getHeight();
        } else {
            width = this.J.getWidth();
            height = this.J.getHeight();
        }
        RelativeLayout relativeLayout = this.f;
        this.D.set((int) relativeLayout.getX(), (int) relativeLayout.getY(), ((int) relativeLayout.getX()) + width, ((int) relativeLayout.getY()) + height);
    }

    public final void k() {
        FrameLayout frameLayout = this.i;
        frameLayout.setEnabled(true);
        ap4 ap4Var = this.h;
        ap4Var.awakenScrollBars();
        boolean z = this.N;
        PopupWindow popupWindow = this.c;
        xo4 xo4Var = this.k;
        int i = this.d;
        Size size = this.H;
        int i2 = this.e;
        RelativeLayout relativeLayout = this.f;
        lub lubVar = this.g;
        if (z) {
            Size size2 = this.I;
            m(relativeLayout, size2);
            lubVar.setAlpha(0.0f);
            lubVar.setVisibility(4);
            ap4Var.setAlpha(1.0f);
            ap4Var.setVisibility(0);
            xo4Var.setImageDrawable(this.m);
            frameLayout.setContentDescription(pf6.M0(2131754834, null));
            relativeLayout.setX((popupWindow.getWidth() - size2.getWidth()) - i);
            lubVar.setX(-relativeLayout.getX());
            frameLayout.setX(0.0f);
            ap4Var.setX(0.0f);
            if (this.M) {
                relativeLayout.setY(i2);
                lubVar.setY(size2.getHeight() - relativeLayout.getHeight());
                frameLayout.setY(size2.getHeight() - size.getHeight());
                ap4Var.setY(0.0f);
                return;
            }
            relativeLayout.setY(i2);
            lubVar.setY(0.0f);
            frameLayout.setY(0.0f);
            ap4Var.setY(size.getHeight());
            return;
        }
        Size size3 = this.J;
        m(relativeLayout, size3);
        lubVar.setAlpha(1.0f);
        lubVar.setVisibility(0);
        ap4Var.setAlpha(0.0f);
        ap4Var.setVisibility(4);
        xo4Var.setImageDrawable(this.n);
        frameLayout.setContentDescription(pf6.M0(2131754834, null));
        if (this.I != null) {
            relativeLayout.setX((popupWindow.getWidth() - size3.getWidth()) - i);
            lubVar.setX(0.0f);
            frameLayout.setX(size3.getWidth() - size.getWidth());
            ap4Var.setX(size3.getWidth() - this.I.getWidth());
            if (this.M) {
                relativeLayout.setY((this.I.getHeight() + i2) - size3.getHeight());
                lubVar.setY(0.0f);
                frameLayout.setY(0.0f);
                ap4Var.setY(size3.getHeight() - this.I.getHeight());
                return;
            }
            relativeLayout.setY(i2);
            lubVar.setY(0.0f);
            frameLayout.setY(0.0f);
            ap4Var.setY(size.getHeight());
            return;
        }
        relativeLayout.setX(i);
        relativeLayout.setY(i2);
        lubVar.setX(0.0f);
        lubVar.setY(0.0f);
    }

    public final void n() {
        boolean z = this.N;
        xo4 xo4Var = this.k;
        FrameLayout frameLayout = this.i;
        if (z) {
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(new so4(this, (byte) 0));
            xo4Var.setClickable(false);
            xo4Var.setOnClickListener(null);
            return;
        }
        frameLayout.setClickable(false);
        frameLayout.setOnClickListener(null);
        xo4Var.setClickable(true);
        xo4Var.setOnClickListener(new so4(this, (byte) 1));
    }

    public final void o(int i) {
        if (this.I != null) {
            int a = a((i - this.H.getHeight()) / this.E);
            if (this.I.getHeight() != a) {
                this.I = new Size(this.I.getWidth(), a);
            }
            m(this.h, this.I);
            boolean z = this.N;
            RelativeLayout relativeLayout = this.f;
            if (z) {
                m(relativeLayout, this.I);
                if (this.M) {
                    float height = this.I.getHeight() - a;
                    relativeLayout.setY(relativeLayout.getY() + height);
                    FrameLayout frameLayout = this.i;
                    frameLayout.setY(frameLayout.getY() - height);
                }
            } else {
                m(relativeLayout, this.J);
            }
            p();
        }
    }

    public final void p() {
        int i;
        Size size = this.J;
        int i2 = 0;
        if (size != null) {
            i2 = Math.max(0, size.getWidth());
            i = Math.max(0, this.J.getHeight());
        } else {
            i = 0;
        }
        Size size2 = this.I;
        if (size2 != null) {
            i2 = Math.max(i2, size2.getWidth());
            i = Math.max(i, this.I.getHeight());
        }
        int i3 = i2 + (this.d << 1);
        PopupWindow popupWindow = this.c;
        popupWindow.setWidth(i3);
        popupWindow.setHeight(i + (this.e << 1));
        Size size3 = this.J;
        if (size3 != null && this.I != null) {
            int width = size3.getWidth() - this.I.getWidth();
            int height = this.I.getHeight() - this.J.getHeight();
            this.O = (int) (Math.sqrt((height * height) + (width * width)) / this.f.getContext().getResources().getDisplayMetrics().density);
        }
    }
}
