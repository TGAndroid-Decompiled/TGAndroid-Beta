package defpackage;

import android.animation.LayoutTransition;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
public final class iq4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public iq4(Context context, AttributeSet attributeSet, hr4 hr4Var) {
        super(context, attributeSet);
        Activity activity;
        String str;
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c49.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        eq4 C = hr4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                wtb.i(me4.y("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            br4 H = hr4Var.H();
            context.getClassLoader();
            eq4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = hr4Var;
            gq4 gq4Var = hr4Var.w;
            a.L = gq4Var;
            a.V = true;
            if (gq4Var == null) {
                activity = null;
            } else {
                activity = gq4Var.a;
            }
            if (activity != null) {
                a.V = true;
            }
            kd0 kd0Var = new kd0(hr4Var);
            kd0Var.o = true;
            a.W = this;
            a.G = true;
            kd0Var.f(getId(), a, string);
            if (!kd0Var.g) {
                hr4 hr4Var2 = kd0Var.q;
                if (hr4Var2.w != null && !hr4Var2.J) {
                    hr4Var2.z(true);
                    kd0 kd0Var2 = hr4Var2.h;
                    if (kd0Var2 != null) {
                        kd0Var2.r = false;
                        kd0Var2.d();
                        if (hr4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + hr4Var2.h + " as part of execSingleAction for action " + kd0Var);
                        }
                        hr4Var2.h.e(false, false);
                        hr4Var2.h.a(hr4Var2.L, hr4Var2.M);
                        ArrayList arrayList = hr4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            eq4 eq4Var = ((xr4) obj).b;
                            if (eq4Var != null) {
                                eq4Var.y = false;
                            }
                        }
                        hr4Var2.h = null;
                    }
                    kd0Var.a(hr4Var2.L, hr4Var2.M);
                    hr4Var2.b = true;
                    try {
                        hr4Var2.W(hr4Var2.L, hr4Var2.M);
                        hr4Var2.d();
                        hr4Var2.h0();
                        hr4Var2.v();
                        ((HashMap) hr4Var2.c.b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        hr4Var2.d();
                        throw th;
                    }
                }
            } else {
                wtb.i("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList r = hr4Var.c.r();
        int size2 = r.size();
        while (i < size2) {
            Object obj2 = r.get(i);
            i++;
            eq4 eq4Var2 = ((ur4) obj2).c;
            getId();
        }
    }

    public final void a(View view) {
        if (this.b.contains(view)) {
            this.a.add(view);
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        eq4 eq4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof eq4) {
            eq4Var = (eq4) tag;
        } else {
            eq4Var = null;
        }
        if (eq4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        i5d i;
        windowInsets.getClass();
        i5d h = i5d.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = i5d.h(null, onApplyWindowInsets);
        } else {
            i = zjc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                zjc.b(getChildAt(i2), i);
            }
        }
        return windowInsets;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.d) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.d) {
            ArrayList arrayList = this.a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void endViewTransition(View view) {
        view.getClass();
        this.b.remove(view);
        if (this.a.remove(view)) {
            this.d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends eq4> F getFragment() {
        eq4 eq4Var;
        hq4 hq4Var;
        hr4 u;
        iq4 iq4Var = this;
        while (true) {
            if (iq4Var != 0) {
                Object tag = iq4Var.getTag(2131296441);
                if (tag instanceof eq4) {
                    eq4Var = (eq4) tag;
                } else {
                    eq4Var = null;
                }
                if (eq4Var != null) {
                    break;
                }
                ViewParent parent = iq4Var.getParent();
                if (parent instanceof View) {
                    iq4Var = (View) parent;
                } else {
                    iq4Var = 0;
                }
            } else {
                eq4Var = null;
                break;
            }
        }
        if (eq4Var != null) {
            if (eq4Var.t()) {
                u = eq4Var.l();
            } else {
                uj4.n("The Fragment ", eq4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof hq4) {
                        hq4Var = (hq4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    hq4Var = null;
                    break;
                }
            }
            if (hq4Var != null) {
                u = hq4Var.u();
            } else {
                uj4.i(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
        }
        return (F) u.C(getId());
    }

    @Override
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 < childCount) {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                a(childAt);
            } else {
                super.removeAllViewsInLayout();
                return;
            }
        }
    }

    @Override
    public final void removeView(View view) {
        view.getClass();
        a(view);
        super.removeView(view);
    }

    @Override
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        a(childAt);
        super.removeViewAt(i);
    }

    @Override
    public final void removeViewInLayout(View view) {
        view.getClass();
        a(view);
        super.removeViewInLayout(view);
    }

    @Override
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.d = z;
    }

    @Override
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.c = onApplyWindowInsetsListener;
    }

    @Override
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.b.add(view);
        }
        super.startViewTransition(view);
    }
}
