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
public final class br4 {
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
    public final dr4 Q;
    public final Context a;
    public final View b;
    public final PopupWindow c;
    public final int d;
    public final int e;
    public final RelativeLayout f;
    public final oje g;
    public final zq4 h;
    public final FrameLayout i;
    public final View j;
    public final wq4 k;
    public final TextView l;
    public final Drawable m;
    public final Drawable n;
    public final AnimatedVectorDrawable o;
    public final AnimatedVectorDrawable p;
    public final ar4 q;
    public final yq4 r;
    public final Interpolator s;
    public final Interpolator t;
    public final Interpolator u;
    public final AnimatorSet v;
    public final AnimatorSet w;
    public final AnimatorSet x;
    public final AnimationSet y;
    public final AnimationSet z;

    public br4(dr4 dr4Var, Context context, View view) {
        float f;
        float f2;
        int i;
        int i2;
        int u0;
        int i3;
        this.Q = dr4Var;
        new qu3(this, (byte) 9);
        this.F = true;
        this.L = new g6(this, (byte) 6);
        this.P = -4;
        this.b = view;
        this.a = context;
        wie wieVar = dr4Var.n;
        int i4 = dr4Var.i;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int M = nm.M(20.0f);
        marginLayoutParams.rightMargin = M;
        marginLayoutParams.topMargin = M;
        marginLayoutParams.leftMargin = M;
        marginLayoutParams.bottomMargin = M;
        relativeLayout.setLayoutParams(marginLayoutParams);
        relativeLayout.setElevation(nm.M(1.0f));
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        kn0 kn0Var = dr4Var.o;
        if (kn0Var != null) {
            in0 c = kn0Var.c(relativeLayout, null, true);
            nn0 nn0Var = new nn0(wieVar);
            f = 1.0f;
            f2 = 12.0f;
            nn0Var.e = new jz((byte) 21);
            nn0Var.f(687865855, 687865855);
            nn0Var.e(352321535, 352321535);
            float O = nm.O(0.6666667f);
            float O2 = nm.O(0.6666667f);
            nn0Var.f = O;
            nn0Var.h = O2;
            c.q(nn0Var);
            c.s(nm.M(12.0f));
            relativeLayout.setBackground(c);
        } else {
            f = 1.0f;
            f2 = 12.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float M2 = nm.M(12.0f);
            gradientDrawable.setCornerRadii(new float[]{M2, M2, M2, M2, M2, M2, M2, M2});
            if (i4 == 0) {
                i = aje.b5;
            } else {
                if (i4 == 2) {
                    gradientDrawable.setColor(-115203550);
                } else if (i4 == 1) {
                    i = aje.X5;
                }
                i = -1;
            }
            if (i >= 0) {
                gradientDrawable.setColor(-1);
            }
            relativeLayout.setBackground(gradientDrawable);
            if (i >= 0) {
                cke.x(relativeLayout, gradientDrawable, i, wieVar, PorterDuff.Mode.SRC_IN);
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
        this.d = nm.M(16.0f);
        this.e = nm.M(8.0f);
        this.E = nm.M(48.0f);
        int M3 = nm.M(8.0f);
        this.r = new yq4();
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
        wq4 wq4Var = new wq4(this, context);
        this.k = wq4Var;
        wq4Var.setLayoutParams(new ViewGroup.LayoutParams(nm.M(56.0f), nm.M(48.0f)));
        wq4Var.setPaddingRelative(nm.M(16.0f), nm.M(f2), nm.M(16.0f), nm.M(f2));
        wq4Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        wq4Var.setImageDrawable(mutate2);
        TextView textView = new TextView(context);
        this.l = textView;
        rh4.u(16.0f, 2131753710, 1, textView, null);
        textView.setAlpha(0.0f);
        View view2 = new View(context);
        this.j = view2;
        if (i4 == 0) {
            int i5 = aje.d5;
            int u02 = aje.u0(i5, wieVar);
            int i6 = aje.c6;
            i2 = M3;
            wu9 d0 = aje.d0(aje.u0(i6, wieVar), 1, -1);
            yje M4 = cke.M(i6);
            wq4Var.setBackground(d0);
            cke.j(wq4Var, d0, null, M4, wieVar);
            wu9 d02 = aje.d0(aje.u0(i6, wieVar), 2, -1);
            yje M5 = cke.M(i6);
            frameLayout.setBackground(d02);
            cke.j(frameLayout, d02, null, M5, wieVar);
            cke.i(view2, cke.K(0.4f, i5), wieVar);
            u0 = u02;
        } else {
            i2 = M3;
            if (i4 == 2) {
                wq4Var.setBackground(aje.d0(553648127, 1, -1));
                frameLayout.setBackground(aje.d0(553648127, 2, -1));
                view2.setBackgroundColor(553648127);
                u0 = -328966;
            } else {
                u0 = aje.u0(aje.A6, wieVar);
                int i7 = aje.c6;
                wu9 d03 = aje.d0(aje.u0(i7, wieVar), 1, -1);
                yje M6 = cke.M(i7);
                wq4Var.setBackground(d03);
                cke.j(wq4Var, d03, null, M6, wieVar);
                wu9 d04 = aje.d0(aje.u0(i7, wieVar), 2, -1);
                yje M7 = cke.M(i7);
                frameLayout.setBackground(d04);
                cke.j(frameLayout, d04, null, M7, wieVar);
                cke.h(aje.X6, wieVar, view2);
            }
        }
        mutate2.setTint(u0);
        mutate.setTint(u0);
        animatedVectorDrawable.setTint(u0);
        animatedVectorDrawable2.setTint(u0);
        textView.setTextColor(u0);
        if (i4 != 2) {
            if (i4 == 0) {
                i3 = aje.d5;
            } else {
                i3 = aje.A6;
            }
            cke.X(textView, i3, wieVar);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            cke.x(wq4Var, mutate2, i3, wieVar, mode);
            cke.x(wq4Var, mutate, i3, wieVar, mode);
            cke.x(wq4Var, animatedVectorDrawable, i3, wieVar, mode);
            cke.x(wq4Var, animatedVectorDrawable2, i3, wieVar, mode);
        }
        wq4Var.setOnClickListener(new rq4(this, (byte) 2));
        frameLayout.addView(wq4Var, nqh.e(-2, -2, 19));
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 19, 56.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.addView(view2, nqh.a(-1.0f, f / nm.p, 55));
        wq4Var.measure(0, 0);
        this.H = new Size(wq4Var.getMeasuredWidth(), wq4Var.getMeasuredHeight());
        this.g = new oje((byte) 7, context, this);
        this.q = new ar4(this, context, i2);
        final zq4 zq4Var = new zq4(this);
        zq4Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        zq4Var.setDivider(null);
        zq4Var.setDividerHeight(0);
        vq4 vq4Var = new vq4(this, context);
        zq4Var.setPadding(0, nm.M(4.0f), 0, nm.M(2.0f));
        zq4Var.setClipToPadding(false);
        zq4Var.setAdapter((ListAdapter) vq4Var);
        zq4Var.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public final void onItemClick(AdapterView adapterView, View view3, int i8, long j) {
                MenuItem menuItem = (MenuItem) zq4Var.getAdapter().getItem(i8);
                br4 br4Var = br4.this;
                dr4 dr4Var2 = br4Var.Q;
                if (dr4Var2.j != null && dr4.r.contains(Integer.valueOf(menuItem.getItemId()))) {
                    int i9 = -br4Var.P;
                    br4Var.P = i9;
                    nm.F3(i9, view3, null);
                    oy0.APP_ERROR.a();
                    dr4Var2.j.run();
                    return;
                }
                MenuItem.OnMenuItemClickListener onMenuItemClickListener = br4Var.K;
                if (onMenuItemClickListener != null) {
                    onMenuItemClickListener.onMenuItemClick(menuItem);
                }
            }
        });
        this.h = zq4Var;
        df dfVar = new df(this, (byte) 1);
        AnimationSet animationSet = new AnimationSet(true);
        this.y = animationSet;
        animationSet.setAnimationListener(dfVar);
        AnimationSet animationSet2 = new AnimationSet(true);
        this.z = animationSet2;
        animationSet2.setAnimationListener(dfVar);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(relativeLayout, View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        this.v = animatorSet;
        this.w = dr4.a(relativeLayout, 150, new xq4(this, (byte) 0));
        this.x = dr4.a(relativeLayout, 0, new xq4(this, (byte) 1));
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
        zq4 zq4Var = this.h;
        int min = Math.min(4, Math.min(max, zq4Var.getCount()));
        int count = zq4Var.getCount();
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
        zq4 zq4Var = this.h;
        oje ojeVar = this.g;
        yq4 yq4Var = this.r;
        Interpolator interpolator2 = this.s;
        FrameLayout frameLayout = this.i;
        RelativeLayout relativeLayout = this.f;
        wq4 wq4Var = this.k;
        if (z) {
            AnimatedVectorDrawable animatedVectorDrawable = this.p;
            wq4Var.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
            int width = this.J.getWidth();
            int width2 = relativeLayout.getWidth();
            float x = relativeLayout.getX();
            tq4 tq4Var = new tq4(this, width, width2, x, relativeLayout.getWidth() + x, (byte) 3);
            tq4 tq4Var2 = new tq4(this, this.J.getHeight(), relativeLayout.getHeight(), relativeLayout.getY() + relativeLayout.getHeight(), (byte) 0);
            float x2 = frameLayout.getX();
            uq4 uq4Var = new uq4(this, x2, (width2 + x2) - wq4Var.getWidth(), width2, (byte) 0);
            tq4Var.setInterpolator(interpolator2);
            tq4Var.setDuration(c());
            tq4Var2.setInterpolator(yq4Var);
            tq4Var2.setDuration(c());
            uq4Var.setInterpolator(interpolator2);
            uq4Var.setDuration(c());
            AnimationSet animationSet = this.z;
            animationSet.getAnimations().clear();
            animationSet.addAnimation(tq4Var);
            animationSet.addAnimation(tq4Var2);
            animationSet.addAnimation(uq4Var);
            relativeLayout.startAnimation(animationSet);
            this.N = false;
            n();
            ojeVar.animate().alpha(1.0f).withLayer().setInterpolator(this.u).setDuration(100L).start();
            zq4Var.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(150L).start();
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = this.o;
        wq4Var.setImageDrawable(animatedVectorDrawable2);
        animatedVectorDrawable2.start();
        int width3 = this.I.getWidth();
        int height = this.I.getHeight();
        int width4 = relativeLayout.getWidth();
        int height2 = relativeLayout.getHeight();
        float y = relativeLayout.getY();
        float x3 = relativeLayout.getX();
        tq4 tq4Var3 = new tq4(this, width3, width4, x3, x3 + relativeLayout.getWidth(), (byte) 1);
        tq4 tq4Var4 = new tq4(this, height, height2, y, (byte) 2);
        float x4 = frameLayout.getX();
        uq4 uq4Var2 = new uq4(this, x4, wq4Var.getWidth() + (x4 - width3), width4, (byte) 1);
        tq4Var3.setInterpolator(yq4Var);
        tq4Var3.setDuration(c());
        tq4Var4.setInterpolator(interpolator2);
        tq4Var4.setDuration(c());
        uq4Var2.setInterpolator(interpolator2);
        uq4Var2.setDuration(c());
        AnimationSet animationSet2 = this.y;
        animationSet2.getAnimations().clear();
        animationSet2.addAnimation(tq4Var3);
        animationSet2.addAnimation(tq4Var4);
        animationSet2.addAnimation(uq4Var2);
        relativeLayout.startAnimation(animationSet2);
        this.N = true;
        n();
        ojeVar.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(250L).start();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.width = zq4Var.getWidth();
        frameLayout.setLayoutParams(layoutParams);
        zq4Var.setAlpha(1.0f);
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
        zq4 zq4Var = this.h;
        zq4Var.awakenScrollBars();
        boolean z = this.N;
        PopupWindow popupWindow = this.c;
        wq4 wq4Var = this.k;
        int i = this.d;
        Size size = this.H;
        int i2 = this.e;
        RelativeLayout relativeLayout = this.f;
        oje ojeVar = this.g;
        if (z) {
            Size size2 = this.I;
            m(relativeLayout, size2);
            ojeVar.setAlpha(0.0f);
            ojeVar.setVisibility(4);
            zq4Var.setAlpha(1.0f);
            zq4Var.setVisibility(0);
            wq4Var.setImageDrawable(this.m);
            frameLayout.setContentDescription(ki6.M0(2131754834, null));
            relativeLayout.setX((popupWindow.getWidth() - size2.getWidth()) - i);
            ojeVar.setX(-relativeLayout.getX());
            frameLayout.setX(0.0f);
            zq4Var.setX(0.0f);
            if (this.M) {
                relativeLayout.setY(i2);
                ojeVar.setY(size2.getHeight() - relativeLayout.getHeight());
                frameLayout.setY(size2.getHeight() - size.getHeight());
                zq4Var.setY(0.0f);
                return;
            }
            relativeLayout.setY(i2);
            ojeVar.setY(0.0f);
            frameLayout.setY(0.0f);
            zq4Var.setY(size.getHeight());
            return;
        }
        Size size3 = this.J;
        m(relativeLayout, size3);
        ojeVar.setAlpha(1.0f);
        ojeVar.setVisibility(0);
        zq4Var.setAlpha(0.0f);
        zq4Var.setVisibility(4);
        wq4Var.setImageDrawable(this.n);
        frameLayout.setContentDescription(ki6.M0(2131754834, null));
        if (this.I != null) {
            relativeLayout.setX((popupWindow.getWidth() - size3.getWidth()) - i);
            ojeVar.setX(0.0f);
            frameLayout.setX(size3.getWidth() - size.getWidth());
            zq4Var.setX(size3.getWidth() - this.I.getWidth());
            if (this.M) {
                relativeLayout.setY((this.I.getHeight() + i2) - size3.getHeight());
                ojeVar.setY(0.0f);
                frameLayout.setY(0.0f);
                zq4Var.setY(size3.getHeight() - this.I.getHeight());
                return;
            }
            relativeLayout.setY(i2);
            ojeVar.setY(0.0f);
            frameLayout.setY(0.0f);
            zq4Var.setY(size.getHeight());
            return;
        }
        relativeLayout.setX(i);
        relativeLayout.setY(i2);
        ojeVar.setX(0.0f);
        ojeVar.setY(0.0f);
    }

    public final void n() {
        boolean z = this.N;
        wq4 wq4Var = this.k;
        FrameLayout frameLayout = this.i;
        if (z) {
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(new rq4(this, (byte) 0));
            wq4Var.setClickable(false);
            wq4Var.setOnClickListener(null);
            return;
        }
        frameLayout.setClickable(false);
        frameLayout.setOnClickListener(null);
        wq4Var.setClickable(true);
        wq4Var.setOnClickListener(new rq4(this, (byte) 1));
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
