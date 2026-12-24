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
public final class fv4 {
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
    public final h6 L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public final hv4 Q;
    public final Context a;
    public final View b;
    public final PopupWindow c;
    public final int d;
    public final int e;
    public final RelativeLayout f;
    public final z8c g;
    public final dv4 h;
    public final FrameLayout i;
    public final View j;
    public final av4 k;
    public final TextView l;
    public final Drawable m;
    public final Drawable n;
    public final AnimatedVectorDrawable o;
    public final AnimatedVectorDrawable p;
    public final ev4 q;
    public final cv4 r;
    public final Interpolator s;
    public final Interpolator t;
    public final Interpolator u;
    public final AnimatorSet v;
    public final AnimatorSet w;
    public final AnimatorSet x;
    public final AnimationSet y;
    public final AnimationSet z;

    public fv4(hv4 hv4Var, Context context, View view) {
        float f;
        float f2;
        int i;
        int i2;
        int u0;
        int i3;
        this.Q = hv4Var;
        new z04(this, (byte) 7);
        this.F = true;
        this.L = new h6(this, (byte) 6);
        this.P = -4;
        this.b = view;
        this.a = context;
        h8c h8cVar = hv4Var.n;
        int i4 = hv4Var.i;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int M = cn.M(20.0f);
        marginLayoutParams.rightMargin = M;
        marginLayoutParams.topMargin = M;
        marginLayoutParams.leftMargin = M;
        marginLayoutParams.bottomMargin = M;
        relativeLayout.setLayoutParams(marginLayoutParams);
        relativeLayout.setElevation(cn.M(1.0f));
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        ko0 ko0Var = hv4Var.o;
        if (ko0Var != null) {
            io0 c = ko0Var.c(relativeLayout, null, true);
            no0 no0Var = new no0(h8cVar);
            f = 1.0f;
            f2 = 12.0f;
            no0Var.e = new a00((byte) 21);
            no0Var.f(687865855, 687865855);
            no0Var.e(352321535, 352321535);
            float O = cn.O(0.6666667f);
            float O2 = cn.O(0.6666667f);
            no0Var.f = O;
            no0Var.h = O2;
            c.q(no0Var);
            c.s(cn.M(12.0f));
            relativeLayout.setBackground(c);
        } else {
            f = 1.0f;
            f2 = 12.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float M2 = cn.M(12.0f);
            gradientDrawable.setCornerRadii(new float[]{M2, M2, M2, M2, M2, M2, M2, M2});
            if (i4 == 0) {
                i = l8c.b5;
            } else {
                if (i4 == 2) {
                    gradientDrawable.setColor(-115203550);
                } else if (i4 == 1) {
                    i = l8c.X5;
                }
                i = -1;
            }
            if (i >= 0) {
                gradientDrawable.setColor(-1);
            }
            relativeLayout.setBackground(gradientDrawable);
            if (i >= 0) {
                n9c.x(relativeLayout, gradientDrawable, i, h8cVar, PorterDuff.Mode.SRC_IN);
            }
        }
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        relativeLayout.setClipToOutline(true);
        this.f = relativeLayout;
        h7 h7Var = new h7(relativeLayout.getContext());
        PopupWindow popupWindow = new PopupWindow(h7Var);
        popupWindow.setClippingEnabled(false);
        popupWindow.setAnimationStyle(0);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setSplitTouchEnabled(true);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        h7Var.addView(relativeLayout);
        this.c = popupWindow;
        this.d = cn.M(16.0f);
        this.e = cn.M(8.0f);
        this.E = cn.M(48.0f);
        int M3 = cn.M(8.0f);
        this.r = new cv4();
        this.s = AnimationUtils.loadInterpolator(context, 17563661);
        this.t = AnimationUtils.loadInterpolator(context, 17563662);
        this.u = AnimationUtils.loadInterpolator(context, 17563663);
        Drawable mutate = context.getDrawable(2131231221).mutate();
        this.m = mutate;
        mutate.setAutoMirrored(true);
        Drawable mutate2 = context.getDrawable(2131231219).mutate();
        this.n = mutate2;
        mutate2.setAutoMirrored(true);
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) context.getDrawable(2131231220).mutate();
        this.o = animatedVectorDrawable;
        animatedVectorDrawable.setAutoMirrored(true);
        AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) context.getDrawable(2131231222).mutate();
        this.p = animatedVectorDrawable2;
        animatedVectorDrawable2.setAutoMirrored(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i = frameLayout;
        av4 av4Var = new av4(this, context);
        this.k = av4Var;
        av4Var.setLayoutParams(new ViewGroup.LayoutParams(cn.M(56.0f), cn.M(48.0f)));
        av4Var.setPaddingRelative(cn.M(16.0f), cn.M(f2), cn.M(16.0f), cn.M(f2));
        av4Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        av4Var.setImageDrawable(mutate2);
        TextView textView = new TextView(context);
        this.l = textView;
        rl4.u(16.0f, 2131753710, 1, textView, null);
        textView.setAlpha(0.0f);
        View view2 = new View(context);
        this.j = view2;
        if (i4 == 0) {
            int i5 = l8c.d5;
            int u02 = l8c.u0(i5, h8cVar);
            int i6 = l8c.c6;
            i2 = M3;
            l4a d0 = l8c.d0(l8c.u0(i6, h8cVar), 1, -1);
            j9c M4 = n9c.M(i6);
            av4Var.setBackground(d0);
            n9c.j(av4Var, d0, null, M4, h8cVar);
            l4a d02 = l8c.d0(l8c.u0(i6, h8cVar), 2, -1);
            j9c M5 = n9c.M(i6);
            frameLayout.setBackground(d02);
            n9c.j(frameLayout, d02, null, M5, h8cVar);
            n9c.i(view2, n9c.K(0.4f, i5), h8cVar);
            u0 = u02;
        } else {
            i2 = M3;
            if (i4 == 2) {
                av4Var.setBackground(l8c.d0(553648127, 1, -1));
                frameLayout.setBackground(l8c.d0(553648127, 2, -1));
                view2.setBackgroundColor(553648127);
                u0 = -328966;
            } else {
                u0 = l8c.u0(l8c.A6, h8cVar);
                int i7 = l8c.c6;
                l4a d03 = l8c.d0(l8c.u0(i7, h8cVar), 1, -1);
                j9c M6 = n9c.M(i7);
                av4Var.setBackground(d03);
                n9c.j(av4Var, d03, null, M6, h8cVar);
                l4a d04 = l8c.d0(l8c.u0(i7, h8cVar), 2, -1);
                j9c M7 = n9c.M(i7);
                frameLayout.setBackground(d04);
                n9c.j(frameLayout, d04, null, M7, h8cVar);
                n9c.h(l8c.X6, h8cVar, view2);
            }
        }
        mutate2.setTint(u0);
        mutate.setTint(u0);
        animatedVectorDrawable.setTint(u0);
        animatedVectorDrawable2.setTint(u0);
        textView.setTextColor(u0);
        if (i4 != 2) {
            if (i4 == 0) {
                i3 = l8c.d5;
            } else {
                i3 = l8c.A6;
            }
            n9c.X(textView, i3, h8cVar);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            n9c.x(av4Var, mutate2, i3, h8cVar, mode);
            n9c.x(av4Var, mutate, i3, h8cVar, mode);
            n9c.x(av4Var, animatedVectorDrawable, i3, h8cVar, mode);
            n9c.x(av4Var, animatedVectorDrawable2, i3, h8cVar, mode);
        }
        av4Var.setOnClickListener(new vu4(this, (byte) 2));
        frameLayout.addView(av4Var, mgf.e(-2, -2, 19));
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 19, 56.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.addView(view2, mgf.a(-1.0f, f / cn.p, 55));
        av4Var.measure(0, 0);
        this.H = new Size(av4Var.getMeasuredWidth(), av4Var.getMeasuredHeight());
        this.g = new z8c((byte) 6, context, this);
        this.q = new ev4(this, context, i2);
        final dv4 dv4Var = new dv4(this);
        dv4Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        dv4Var.setDivider(null);
        dv4Var.setDividerHeight(0);
        zu4 zu4Var = new zu4(this, context);
        dv4Var.setPadding(0, cn.M(4.0f), 0, cn.M(2.0f));
        dv4Var.setClipToPadding(false);
        dv4Var.setAdapter((ListAdapter) zu4Var);
        dv4Var.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public final void onItemClick(AdapterView adapterView, View view3, int i8, long j) {
                MenuItem menuItem = (MenuItem) dv4Var.getAdapter().getItem(i8);
                fv4 fv4Var = fv4.this;
                hv4 hv4Var2 = fv4Var.Q;
                if (hv4Var2.j != null && hv4.r.contains(Integer.valueOf(menuItem.getItemId()))) {
                    int i9 = -fv4Var.P;
                    fv4Var.P = i9;
                    cn.E3(i9, view3, null);
                    tz0.APP_ERROR.a();
                    hv4Var2.j.run();
                    return;
                }
                MenuItem.OnMenuItemClickListener onMenuItemClickListener = fv4Var.K;
                if (onMenuItemClickListener != null) {
                    onMenuItemClickListener.onMenuItemClick(menuItem);
                }
            }
        });
        this.h = dv4Var;
        jf jfVar = new jf(this, (byte) 1);
        AnimationSet animationSet = new AnimationSet(true);
        this.y = animationSet;
        animationSet.setAnimationListener(jfVar);
        AnimationSet animationSet2 = new AnimationSet(true);
        this.z = animationSet2;
        animationSet2.setAnimationListener(jfVar);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(relativeLayout, View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        this.v = animatorSet;
        this.w = hv4.a(relativeLayout, 150, new bv4(this, (byte) 0));
        this.x = hv4.a(relativeLayout, 0, new bv4(this, (byte) 1));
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
        dv4 dv4Var = this.h;
        int min = Math.min(4, Math.min(max, dv4Var.getCount()));
        int count = dv4Var.getCount();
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
        dv4 dv4Var = this.h;
        z8c z8cVar = this.g;
        cv4 cv4Var = this.r;
        Interpolator interpolator2 = this.s;
        FrameLayout frameLayout = this.i;
        RelativeLayout relativeLayout = this.f;
        av4 av4Var = this.k;
        if (z) {
            AnimatedVectorDrawable animatedVectorDrawable = this.p;
            av4Var.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
            int width = this.J.getWidth();
            int width2 = relativeLayout.getWidth();
            float x = relativeLayout.getX();
            xu4 xu4Var = new xu4(this, width, width2, x, relativeLayout.getWidth() + x, (byte) 3);
            xu4 xu4Var2 = new xu4(this, this.J.getHeight(), relativeLayout.getHeight(), relativeLayout.getY() + relativeLayout.getHeight(), (byte) 0);
            float x2 = frameLayout.getX();
            yu4 yu4Var = new yu4(this, x2, (width2 + x2) - av4Var.getWidth(), width2, (byte) 0);
            xu4Var.setInterpolator(interpolator2);
            xu4Var.setDuration(c());
            xu4Var2.setInterpolator(cv4Var);
            xu4Var2.setDuration(c());
            yu4Var.setInterpolator(interpolator2);
            yu4Var.setDuration(c());
            AnimationSet animationSet = this.z;
            animationSet.getAnimations().clear();
            animationSet.addAnimation(xu4Var);
            animationSet.addAnimation(xu4Var2);
            animationSet.addAnimation(yu4Var);
            relativeLayout.startAnimation(animationSet);
            this.N = false;
            n();
            z8cVar.animate().alpha(1.0f).withLayer().setInterpolator(this.u).setDuration(100L).start();
            dv4Var.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(150L).start();
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = this.o;
        av4Var.setImageDrawable(animatedVectorDrawable2);
        animatedVectorDrawable2.start();
        int width3 = this.I.getWidth();
        int height = this.I.getHeight();
        int width4 = relativeLayout.getWidth();
        int height2 = relativeLayout.getHeight();
        float y = relativeLayout.getY();
        float x3 = relativeLayout.getX();
        xu4 xu4Var3 = new xu4(this, width3, width4, x3, x3 + relativeLayout.getWidth(), (byte) 1);
        xu4 xu4Var4 = new xu4(this, height, height2, y, (byte) 2);
        float x4 = frameLayout.getX();
        yu4 yu4Var2 = new yu4(this, x4, av4Var.getWidth() + (x4 - width3), width4, (byte) 1);
        xu4Var3.setInterpolator(cv4Var);
        xu4Var3.setDuration(c());
        xu4Var4.setInterpolator(interpolator2);
        xu4Var4.setDuration(c());
        yu4Var2.setInterpolator(interpolator2);
        yu4Var2.setDuration(c());
        AnimationSet animationSet2 = this.y;
        animationSet2.getAnimations().clear();
        animationSet2.addAnimation(xu4Var3);
        animationSet2.addAnimation(xu4Var4);
        animationSet2.addAnimation(yu4Var2);
        relativeLayout.startAnimation(animationSet2);
        this.N = true;
        n();
        z8cVar.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(250L).start();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.width = dv4Var.getWidth();
        frameLayout.setLayoutParams(layoutParams);
        dv4Var.setAlpha(1.0f);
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
        dv4 dv4Var = this.h;
        dv4Var.awakenScrollBars();
        boolean z = this.N;
        PopupWindow popupWindow = this.c;
        av4 av4Var = this.k;
        int i = this.d;
        Size size = this.H;
        int i2 = this.e;
        RelativeLayout relativeLayout = this.f;
        z8c z8cVar = this.g;
        if (z) {
            Size size2 = this.I;
            m(relativeLayout, size2);
            z8cVar.setAlpha(0.0f);
            z8cVar.setVisibility(4);
            dv4Var.setAlpha(1.0f);
            dv4Var.setVisibility(0);
            av4Var.setImageDrawable(this.m);
            frameLayout.setContentDescription(xo6.M0(2131754834, null));
            relativeLayout.setX((popupWindow.getWidth() - size2.getWidth()) - i);
            z8cVar.setX(-relativeLayout.getX());
            frameLayout.setX(0.0f);
            dv4Var.setX(0.0f);
            if (this.M) {
                relativeLayout.setY(i2);
                z8cVar.setY(size2.getHeight() - relativeLayout.getHeight());
                frameLayout.setY(size2.getHeight() - size.getHeight());
                dv4Var.setY(0.0f);
                return;
            }
            relativeLayout.setY(i2);
            z8cVar.setY(0.0f);
            frameLayout.setY(0.0f);
            dv4Var.setY(size.getHeight());
            return;
        }
        Size size3 = this.J;
        m(relativeLayout, size3);
        z8cVar.setAlpha(1.0f);
        z8cVar.setVisibility(0);
        dv4Var.setAlpha(0.0f);
        dv4Var.setVisibility(4);
        av4Var.setImageDrawable(this.n);
        frameLayout.setContentDescription(xo6.M0(2131754834, null));
        if (this.I != null) {
            relativeLayout.setX((popupWindow.getWidth() - size3.getWidth()) - i);
            z8cVar.setX(0.0f);
            frameLayout.setX(size3.getWidth() - size.getWidth());
            dv4Var.setX(size3.getWidth() - this.I.getWidth());
            if (this.M) {
                relativeLayout.setY((this.I.getHeight() + i2) - size3.getHeight());
                z8cVar.setY(0.0f);
                frameLayout.setY(0.0f);
                dv4Var.setY(size3.getHeight() - this.I.getHeight());
                return;
            }
            relativeLayout.setY(i2);
            z8cVar.setY(0.0f);
            frameLayout.setY(0.0f);
            dv4Var.setY(size.getHeight());
            return;
        }
        relativeLayout.setX(i);
        relativeLayout.setY(i2);
        z8cVar.setX(0.0f);
        z8cVar.setY(0.0f);
    }

    public final void n() {
        boolean z = this.N;
        av4 av4Var = this.k;
        FrameLayout frameLayout = this.i;
        if (z) {
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(new vu4(this, (byte) 0));
            av4Var.setClickable(false);
            av4Var.setOnClickListener(null);
            return;
        }
        frameLayout.setClickable(false);
        frameLayout.setOnClickListener(null);
        av4Var.setClickable(true);
        av4Var.setOnClickListener(new vu4(this, (byte) 1));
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
