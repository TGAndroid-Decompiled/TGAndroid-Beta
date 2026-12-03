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
public final class es4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public es4(Context context, AttributeSet attributeSet, dt4 dt4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e79.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        as4 C = dt4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                knb.g(en4.x("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            xs4 H = dt4Var.H();
            context.getClassLoader();
            as4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = dt4Var;
            cs4 cs4Var = dt4Var.w;
            a.L = cs4Var;
            a.V = true;
            if (cs4Var == null) {
                activity = null;
            } else {
                activity = cs4Var.a;
            }
            if (activity != null) {
                a.V = true;
            }
            ie0 ie0Var = new ie0(dt4Var);
            ie0Var.o = true;
            a.W = this;
            a.G = true;
            ie0Var.f(getId(), a, string);
            if (!ie0Var.g) {
                dt4 dt4Var2 = ie0Var.q;
                if (dt4Var2.w != null && !dt4Var2.J) {
                    dt4Var2.z(true);
                    ie0 ie0Var2 = dt4Var2.h;
                    if (ie0Var2 != null) {
                        ie0Var2.r = false;
                        ie0Var2.d();
                        if (dt4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + dt4Var2.h + " as part of execSingleAction for action " + ie0Var);
                        }
                        dt4Var2.h.e(false, false);
                        dt4Var2.h.a(dt4Var2.L, dt4Var2.M);
                        ArrayList arrayList = dt4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            as4 as4Var = ((tt4) obj).b;
                            if (as4Var != null) {
                                as4Var.y = false;
                            }
                        }
                        dt4Var2.h = null;
                    }
                    ie0Var.a(dt4Var2.L, dt4Var2.M);
                    dt4Var2.b = true;
                    try {
                        dt4Var2.W(dt4Var2.L, dt4Var2.M);
                        dt4Var2.d();
                        dt4Var2.h0();
                        dt4Var2.v();
                        ((HashMap) dt4Var2.c.b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        dt4Var2.d();
                        throw th;
                    }
                }
            } else {
                knb.g("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList p = dt4Var.c.p();
        int size2 = p.size();
        while (i < size2) {
            Object obj2 = p.get(i);
            i++;
            as4 as4Var2 = ((qt4) obj2).c;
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
        as4 as4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof as4) {
            as4Var = (as4) tag;
        } else {
            as4Var = null;
        }
        if (as4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        d9d i;
        windowInsets.getClass();
        d9d h = d9d.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = d9d.h(null, onApplyWindowInsets);
        } else {
            i = knc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                knc.b(getChildAt(i2), i);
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

    public final <F extends as4> F getFragment() {
        as4 as4Var;
        ds4 ds4Var;
        dt4 u;
        es4 es4Var = this;
        while (true) {
            if (es4Var != 0) {
                Object tag = es4Var.getTag(2131296441);
                if (tag instanceof as4) {
                    as4Var = (as4) tag;
                } else {
                    as4Var = null;
                }
                if (as4Var != null) {
                    break;
                }
                ViewParent parent = es4Var.getParent();
                if (parent instanceof View) {
                    es4Var = (View) parent;
                } else {
                    es4Var = 0;
                }
            } else {
                as4Var = null;
                break;
            }
        }
        if (as4Var != null) {
            if (as4Var.t()) {
                u = as4Var.l();
            } else {
                el4.k("The Fragment ", as4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof ds4) {
                        ds4Var = (ds4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    ds4Var = null;
                    break;
                }
            }
            if (ds4Var != null) {
                u = ds4Var.u();
            } else {
                el4.g(this, " is not within a subclass of FragmentActivity.", "View ");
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
