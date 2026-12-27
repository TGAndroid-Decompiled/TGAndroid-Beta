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
public final class cy4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public cy4(Context context, AttributeSet attributeSet, bz4 bz4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jj9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        yx4 C = bz4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                dld.b(qz6.n("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            vy4 H = bz4Var.H();
            context.getClassLoader();
            yx4 a = H.a(classAttribute);
            a.getClass();
            a.R = id;
            a.S = id;
            a.T = string;
            a.N = bz4Var;
            ay4 ay4Var = bz4Var.w;
            a.O = ay4Var;
            a.Y = true;
            if (ay4Var == null) {
                activity = null;
            } else {
                activity = ay4Var.a;
            }
            if (activity != null) {
                a.Y = true;
            }
            cg0 cg0Var = new cg0(bz4Var);
            cg0Var.o = true;
            a.Z = this;
            a.J = true;
            cg0Var.f(getId(), a, string);
            if (!cg0Var.g) {
                bz4 bz4Var2 = cg0Var.q;
                if (bz4Var2.w != null && !bz4Var2.J) {
                    bz4Var2.z(true);
                    cg0 cg0Var2 = bz4Var2.h;
                    if (cg0Var2 != null) {
                        cg0Var2.r = false;
                        cg0Var2.d();
                        if (bz4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + bz4Var2.h + " as part of execSingleAction for action " + cg0Var);
                        }
                        bz4Var2.h.e(false, false);
                        bz4Var2.h.a(bz4Var2.L, bz4Var2.M);
                        ArrayList arrayList = bz4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            yx4 yx4Var = ((rz4) obj).b;
                            if (yx4Var != null) {
                                yx4Var.y = false;
                            }
                        }
                        bz4Var2.h = null;
                    }
                    cg0Var.a(bz4Var2.L, bz4Var2.M);
                    bz4Var2.b = true;
                    try {
                        bz4Var2.W(bz4Var2.L, bz4Var2.M);
                        bz4Var2.d();
                        bz4Var2.h0();
                        bz4Var2.v();
                        ((HashMap) bz4Var2.c.c).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        bz4Var2.d();
                        throw th;
                    }
                }
            } else {
                dld.b("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList r = bz4Var.c.r();
        int size2 = r.size();
        while (i < size2) {
            Object obj2 = r.get(i);
            i++;
            yx4 yx4Var2 = ((oz4) obj2).c;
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
        yx4 yx4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof yx4) {
            yx4Var = (yx4) tag;
        } else {
            yx4Var = null;
        }
        if (yx4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        w9f i;
        windowInsets.getClass();
        w9f h = w9f.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = w9f.h(null, onApplyWindowInsets);
        } else {
            i = sne.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                sne.b(getChildAt(i2), i);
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

    public final <F extends yx4> F getFragment() {
        yx4 yx4Var;
        by4 by4Var;
        bz4 t;
        cy4 cy4Var = this;
        while (true) {
            if (cy4Var != 0) {
                Object tag = cy4Var.getTag(2131296441);
                if (tag instanceof yx4) {
                    yx4Var = (yx4) tag;
                } else {
                    yx4Var = null;
                }
                if (yx4Var != null) {
                    break;
                }
                ViewParent parent = cy4Var.getParent();
                if (parent instanceof View) {
                    cy4Var = (View) parent;
                } else {
                    cy4Var = 0;
                }
            } else {
                yx4Var = null;
                break;
            }
        }
        if (yx4Var != null) {
            if (yx4Var.t()) {
                t = yx4Var.l();
            } else {
                ar4.j("The Fragment ", yx4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof by4) {
                        by4Var = (by4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    by4Var = null;
                    break;
                }
            }
            if (by4Var != null) {
                t = by4Var.t();
            } else {
                ar4.f(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
        }
        return (F) t.C(getId());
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
