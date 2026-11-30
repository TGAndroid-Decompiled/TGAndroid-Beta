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
public final class gn4 {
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
    public final in4 Q;
    public final Context a;
    public final View b;
    public final PopupWindow c;
    public final int d;
    public final int e;
    public final RelativeLayout f;
    public final drb g;
    public final en4 h;
    public final FrameLayout i;
    public final View j;
    public final bn4 k;
    public final TextView l;
    public final Drawable m;
    public final Drawable n;
    public final AnimatedVectorDrawable o;
    public final AnimatedVectorDrawable p;
    public final fn4 q;
    public final dn4 r;
    public final Interpolator s;
    public final Interpolator t;
    public final Interpolator u;
    public final AnimatorSet v;
    public final AnimatorSet w;
    public final AnimatorSet x;
    public final AnimationSet y;
    public final AnimationSet z;

    public gn4(in4 in4Var, Context context, View view) {
        float f;
        float f2;
        int i;
        int i2;
        int v0;
        int i3;
        this.Q = in4Var;
        new i04(this, (byte) 5);
        this.F = true;
        this.L = new g6(this, (byte) 6);
        this.P = -4;
        this.b = view;
        this.a = context;
        kqb kqbVar = in4Var.n;
        int i4 = in4Var.i;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int M = gl.M(20.0f);
        marginLayoutParams.rightMargin = M;
        marginLayoutParams.topMargin = M;
        marginLayoutParams.leftMargin = M;
        marginLayoutParams.bottomMargin = M;
        relativeLayout.setLayoutParams(marginLayoutParams);
        relativeLayout.setElevation(gl.M(1.0f));
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        ll0 ll0Var = in4Var.o;
        if (ll0Var != null) {
            jl0 c = ll0Var.c(relativeLayout, null, true);
            ol0 ol0Var = new ol0(kqbVar);
            f = 1.0f;
            f2 = 12.0f;
            ol0Var.e = new wz((byte) 18);
            ol0Var.f(687865855, 687865855);
            ol0Var.e(352321535, 352321535);
            float O = gl.O(0.6666667f);
            float O2 = gl.O(0.6666667f);
            ol0Var.f = O;
            ol0Var.h = O2;
            c.q(ol0Var);
            c.s(gl.M(12.0f));
            relativeLayout.setBackground(c);
        } else {
            f = 1.0f;
            f2 = 12.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float M2 = gl.M(12.0f);
            gradientDrawable.setCornerRadii(new float[]{M2, M2, M2, M2, M2, M2, M2, M2});
            if (i4 == 0) {
                i = pqb.h5;
            } else {
                if (i4 == 2) {
                    gradientDrawable.setColor(-115203550);
                } else if (i4 == 1) {
                    i = pqb.d6;
                }
                i = -1;
            }
            if (i >= 0) {
                gradientDrawable.setColor(-1);
            }
            relativeLayout.setBackground(gradientDrawable);
            if (i >= 0) {
                nrb.x(relativeLayout, gradientDrawable, i, kqbVar, PorterDuff.Mode.SRC_IN);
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
        this.d = gl.M(16.0f);
        this.e = gl.M(8.0f);
        this.E = gl.M(48.0f);
        int M3 = gl.M(8.0f);
        this.r = new dn4();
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
        bn4 bn4Var = new bn4(this, context);
        this.k = bn4Var;
        bn4Var.setLayoutParams(new ViewGroup.LayoutParams(gl.M(56.0f), gl.M(48.0f)));
        bn4Var.setPaddingRelative(gl.M(16.0f), gl.M(f2), gl.M(16.0f), gl.M(f2));
        bn4Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        bn4Var.setImageDrawable(mutate2);
        TextView textView = new TextView(context);
        this.l = textView;
        me4.u(16.0f, 2131753741, 1, textView, null);
        textView.setAlpha(0.0f);
        View view2 = new View(context);
        this.j = view2;
        if (i4 == 0) {
            int i5 = pqb.j5;
            int v02 = pqb.v0(i5, kqbVar);
            int i6 = pqb.i6;
            i2 = M3;
            hf0 f0 = pqb.f0(pqb.v0(i6, kqbVar), 1, -1);
            jrb M4 = nrb.M(i6);
            bn4Var.setBackground(f0);
            nrb.j(bn4Var, f0, null, M4, kqbVar);
            hf0 f02 = pqb.f0(pqb.v0(i6, kqbVar), 2, -1);
            jrb M5 = nrb.M(i6);
            frameLayout.setBackground(f02);
            nrb.j(frameLayout, f02, null, M5, kqbVar);
            nrb.i(view2, nrb.K(0.4f, i5), kqbVar);
            v0 = v02;
        } else {
            i2 = M3;
            if (i4 == 2) {
                bn4Var.setBackground(pqb.f0(553648127, 1, -1));
                frameLayout.setBackground(pqb.f0(553648127, 2, -1));
                view2.setBackgroundColor(553648127);
                v0 = -328966;
            } else {
                v0 = pqb.v0(pqb.G6, kqbVar);
                int i7 = pqb.i6;
                hf0 f03 = pqb.f0(pqb.v0(i7, kqbVar), 1, -1);
                jrb M6 = nrb.M(i7);
                bn4Var.setBackground(f03);
                nrb.j(bn4Var, f03, null, M6, kqbVar);
                hf0 f04 = pqb.f0(pqb.v0(i7, kqbVar), 2, -1);
                jrb M7 = nrb.M(i7);
                frameLayout.setBackground(f04);
                nrb.j(frameLayout, f04, null, M7, kqbVar);
                nrb.h(pqb.d7, kqbVar, view2);
            }
        }
        mutate2.setTint(v0);
        mutate.setTint(v0);
        animatedVectorDrawable.setTint(v0);
        animatedVectorDrawable2.setTint(v0);
        textView.setTextColor(v0);
        if (i4 != 2) {
            if (i4 == 0) {
                i3 = pqb.j5;
            } else {
                i3 = pqb.G6;
            }
            nrb.X(textView, i3, kqbVar);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            nrb.x(bn4Var, mutate2, i3, kqbVar, mode);
            nrb.x(bn4Var, mutate, i3, kqbVar, mode);
            nrb.x(bn4Var, animatedVectorDrawable, i3, kqbVar, mode);
            nrb.x(bn4Var, animatedVectorDrawable2, i3, kqbVar, mode);
        }
        bn4Var.setOnClickListener(new wm4(this, (byte) 2));
        frameLayout.addView(bn4Var, que.e(-2, -2, 19));
        frameLayout.addView(textView, que.d(-1, -2.0f, 19, 56.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.addView(view2, que.a(-1.0f, f / gl.p, 55));
        bn4Var.measure(0, 0);
        this.H = new Size(bn4Var.getMeasuredWidth(), bn4Var.getMeasuredHeight());
        this.g = new drb((byte) 6, context, this);
        this.q = new fn4(this, context, i2);
        final en4 en4Var = new en4(this);
        en4Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        en4Var.setDivider(null);
        en4Var.setDividerHeight(0);
        an4 an4Var = new an4(this, context);
        en4Var.setPadding(0, gl.M(4.0f), 0, gl.M(2.0f));
        en4Var.setClipToPadding(false);
        en4Var.setAdapter((ListAdapter) an4Var);
        en4Var.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public final void onItemClick(AdapterView adapterView, View view3, int i8, long j) {
                MenuItem menuItem = (MenuItem) en4Var.getAdapter().getItem(i8);
                gn4 gn4Var = gn4.this;
                in4 in4Var2 = gn4Var.Q;
                if (in4Var2.j != null && in4.r.contains(Integer.valueOf(menuItem.getItemId()))) {
                    int i9 = -gn4Var.P;
                    gn4Var.P = i9;
                    gl.B3(i9, view3, null);
                    yw0.APP_ERROR.a();
                    in4Var2.j.run();
                    return;
                }
                MenuItem.OnMenuItemClickListener onMenuItemClickListener = gn4Var.K;
                if (onMenuItemClickListener != null) {
                    onMenuItemClickListener.onMenuItemClick(menuItem);
                }
            }
        });
        this.h = en4Var;
        ld ldVar = new ld(this, (byte) 1);
        AnimationSet animationSet = new AnimationSet(true);
        this.y = animationSet;
        animationSet.setAnimationListener(ldVar);
        AnimationSet animationSet2 = new AnimationSet(true);
        this.z = animationSet2;
        animationSet2.setAnimationListener(ldVar);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(relativeLayout, View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        this.v = animatorSet;
        this.w = in4.a(relativeLayout, 150, new cn4(this, (byte) 0));
        this.x = in4.a(relativeLayout, 0, new cn4(this, (byte) 1));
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
        en4 en4Var = this.h;
        int min = Math.min(4, Math.min(max, en4Var.getCount()));
        int count = en4Var.getCount();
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
        en4 en4Var = this.h;
        drb drbVar = this.g;
        dn4 dn4Var = this.r;
        Interpolator interpolator2 = this.s;
        FrameLayout frameLayout = this.i;
        RelativeLayout relativeLayout = this.f;
        bn4 bn4Var = this.k;
        if (z) {
            AnimatedVectorDrawable animatedVectorDrawable = this.p;
            bn4Var.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
            int width = this.J.getWidth();
            int width2 = relativeLayout.getWidth();
            float x = relativeLayout.getX();
            ym4 ym4Var = new ym4(this, width, width2, x, relativeLayout.getWidth() + x, (byte) 3);
            ym4 ym4Var2 = new ym4(this, this.J.getHeight(), relativeLayout.getHeight(), relativeLayout.getY() + relativeLayout.getHeight(), (byte) 0);
            float x2 = frameLayout.getX();
            zm4 zm4Var = new zm4(this, x2, (width2 + x2) - bn4Var.getWidth(), width2, (byte) 0);
            ym4Var.setInterpolator(interpolator2);
            ym4Var.setDuration(c());
            ym4Var2.setInterpolator(dn4Var);
            ym4Var2.setDuration(c());
            zm4Var.setInterpolator(interpolator2);
            zm4Var.setDuration(c());
            AnimationSet animationSet = this.z;
            animationSet.getAnimations().clear();
            animationSet.addAnimation(ym4Var);
            animationSet.addAnimation(ym4Var2);
            animationSet.addAnimation(zm4Var);
            relativeLayout.startAnimation(animationSet);
            this.N = false;
            n();
            drbVar.animate().alpha(1.0f).withLayer().setInterpolator(this.u).setDuration(100L).start();
            en4Var.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(150L).start();
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = this.o;
        bn4Var.setImageDrawable(animatedVectorDrawable2);
        animatedVectorDrawable2.start();
        int width3 = this.I.getWidth();
        int height = this.I.getHeight();
        int width4 = relativeLayout.getWidth();
        int height2 = relativeLayout.getHeight();
        float y = relativeLayout.getY();
        float x3 = relativeLayout.getX();
        ym4 ym4Var3 = new ym4(this, width3, width4, x3, x3 + relativeLayout.getWidth(), (byte) 1);
        ym4 ym4Var4 = new ym4(this, height, height2, y, (byte) 2);
        float x4 = frameLayout.getX();
        zm4 zm4Var2 = new zm4(this, x4, bn4Var.getWidth() + (x4 - width3), width4, (byte) 1);
        ym4Var3.setInterpolator(dn4Var);
        ym4Var3.setDuration(c());
        ym4Var4.setInterpolator(interpolator2);
        ym4Var4.setDuration(c());
        zm4Var2.setInterpolator(interpolator2);
        zm4Var2.setDuration(c());
        AnimationSet animationSet2 = this.y;
        animationSet2.getAnimations().clear();
        animationSet2.addAnimation(ym4Var3);
        animationSet2.addAnimation(ym4Var4);
        animationSet2.addAnimation(zm4Var2);
        relativeLayout.startAnimation(animationSet2);
        this.N = true;
        n();
        drbVar.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(250L).start();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.width = en4Var.getWidth();
        frameLayout.setLayoutParams(layoutParams);
        en4Var.setAlpha(1.0f);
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
        en4 en4Var = this.h;
        en4Var.awakenScrollBars();
        boolean z = this.N;
        PopupWindow popupWindow = this.c;
        bn4 bn4Var = this.k;
        int i = this.d;
        Size size = this.H;
        int i2 = this.e;
        RelativeLayout relativeLayout = this.f;
        drb drbVar = this.g;
        if (z) {
            Size size2 = this.I;
            m(relativeLayout, size2);
            drbVar.setAlpha(0.0f);
            drbVar.setVisibility(4);
            en4Var.setAlpha(1.0f);
            en4Var.setVisibility(0);
            bn4Var.setImageDrawable(this.m);
            frameLayout.setContentDescription(sc6.M0(2131754834, null));
            relativeLayout.setX((popupWindow.getWidth() - size2.getWidth()) - i);
            drbVar.setX(-relativeLayout.getX());
            frameLayout.setX(0.0f);
            en4Var.setX(0.0f);
            if (this.M) {
                relativeLayout.setY(i2);
                drbVar.setY(size2.getHeight() - relativeLayout.getHeight());
                frameLayout.setY(size2.getHeight() - size.getHeight());
                en4Var.setY(0.0f);
                return;
            }
            relativeLayout.setY(i2);
            drbVar.setY(0.0f);
            frameLayout.setY(0.0f);
            en4Var.setY(size.getHeight());
            return;
        }
        Size size3 = this.J;
        m(relativeLayout, size3);
        drbVar.setAlpha(1.0f);
        drbVar.setVisibility(0);
        en4Var.setAlpha(0.0f);
        en4Var.setVisibility(4);
        bn4Var.setImageDrawable(this.n);
        frameLayout.setContentDescription(sc6.M0(2131754834, null));
        if (this.I != null) {
            relativeLayout.setX((popupWindow.getWidth() - size3.getWidth()) - i);
            drbVar.setX(0.0f);
            frameLayout.setX(size3.getWidth() - size.getWidth());
            en4Var.setX(size3.getWidth() - this.I.getWidth());
            if (this.M) {
                relativeLayout.setY((this.I.getHeight() + i2) - size3.getHeight());
                drbVar.setY(0.0f);
                frameLayout.setY(0.0f);
                en4Var.setY(size3.getHeight() - this.I.getHeight());
                return;
            }
            relativeLayout.setY(i2);
            drbVar.setY(0.0f);
            frameLayout.setY(0.0f);
            en4Var.setY(size.getHeight());
            return;
        }
        relativeLayout.setX(i);
        relativeLayout.setY(i2);
        drbVar.setX(0.0f);
        drbVar.setY(0.0f);
    }

    public final void n() {
        boolean z = this.N;
        bn4 bn4Var = this.k;
        FrameLayout frameLayout = this.i;
        if (z) {
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(new wm4(this, (byte) 0));
            bn4Var.setClickable(false);
            bn4Var.setOnClickListener(null);
            return;
        }
        frameLayout.setClickable(false);
        frameLayout.setOnClickListener(null);
        bn4Var.setClickable(true);
        bn4Var.setOnClickListener(new wm4(this, (byte) 1));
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
