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
public final class gy4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public gy4(Context context, AttributeSet attributeSet, fz4 fz4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oi9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        cy4 C = fz4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                qac.g(jz6.n("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            zy4 H = fz4Var.H();
            context.getClassLoader();
            cy4 a = H.a(classAttribute);
            a.getClass();
            a.R = id;
            a.S = id;
            a.T = string;
            a.N = fz4Var;
            ey4 ey4Var = fz4Var.w;
            a.O = ey4Var;
            a.Y = true;
            if (ey4Var == null) {
                activity = null;
            } else {
                activity = ey4Var.a;
            }
            if (activity != null) {
                a.Y = true;
            }
            eg0 eg0Var = new eg0(fz4Var);
            eg0Var.o = true;
            a.Z = this;
            a.J = true;
            eg0Var.f(getId(), a, string);
            if (!eg0Var.g) {
                fz4 fz4Var2 = eg0Var.q;
                if (fz4Var2.w != null && !fz4Var2.J) {
                    fz4Var2.z(true);
                    eg0 eg0Var2 = fz4Var2.h;
                    if (eg0Var2 != null) {
                        eg0Var2.r = false;
                        eg0Var2.d();
                        if (fz4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + fz4Var2.h + " as part of execSingleAction for action " + eg0Var);
                        }
                        fz4Var2.h.e(false, false);
                        fz4Var2.h.a(fz4Var2.L, fz4Var2.M);
                        ArrayList arrayList = fz4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            cy4 cy4Var = ((vz4) obj).b;
                            if (cy4Var != null) {
                                cy4Var.y = false;
                            }
                        }
                        fz4Var2.h = null;
                    }
                    eg0Var.a(fz4Var2.L, fz4Var2.M);
                    fz4Var2.b = true;
                    try {
                        fz4Var2.W(fz4Var2.L, fz4Var2.M);
                        fz4Var2.d();
                        fz4Var2.h0();
                        fz4Var2.v();
                        ((HashMap) fz4Var2.c.c).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        fz4Var2.d();
                        throw th;
                    }
                }
            } else {
                qac.g("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList w = fz4Var.c.w();
        int size2 = w.size();
        while (i < size2) {
            Object obj2 = w.get(i);
            i++;
            cy4 cy4Var2 = ((sz4) obj2).c;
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
        cy4 cy4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof cy4) {
            cy4Var = (cy4) tag;
        } else {
            cy4Var = null;
        }
        if (cy4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ipd i;
        windowInsets.getClass();
        ipd h = ipd.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = ipd.h(null, onApplyWindowInsets);
        } else {
            i = b3d.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                b3d.b(getChildAt(i2), i);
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

    public final <F extends cy4> F getFragment() {
        cy4 cy4Var;
        fy4 fy4Var;
        fz4 s;
        gy4 gy4Var = this;
        while (true) {
            if (gy4Var != 0) {
                Object tag = gy4Var.getTag(2131296441);
                if (tag instanceof cy4) {
                    cy4Var = (cy4) tag;
                } else {
                    cy4Var = null;
                }
                if (cy4Var != null) {
                    break;
                }
                ViewParent parent = gy4Var.getParent();
                if (parent instanceof View) {
                    gy4Var = (View) parent;
                } else {
                    gy4Var = 0;
                }
            } else {
                cy4Var = null;
                break;
            }
        }
        if (cy4Var != null) {
            if (cy4Var.t()) {
                s = cy4Var.l();
            } else {
                hr4.h("The Fragment ", cy4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof fy4) {
                        fy4Var = (fy4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    fy4Var = null;
                    break;
                }
            }
            if (fy4Var != null) {
                s = fy4Var.s();
            } else {
                hr4.e(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
        }
        return (F) s.C(getId());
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
