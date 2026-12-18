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
public final class ex4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public ex4(Context context, AttributeSet attributeSet, dy4 dy4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uh9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        ax4 C = dy4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                wzb.b(ny6.m("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            xx4 H = dy4Var.H();
            context.getClassLoader();
            ax4 a = H.a(classAttribute);
            a.getClass();
            a.R = id;
            a.S = id;
            a.T = string;
            a.N = dy4Var;
            cx4 cx4Var = dy4Var.w;
            a.O = cx4Var;
            a.Y = true;
            if (cx4Var == null) {
                activity = null;
            } else {
                activity = cx4Var.a;
            }
            if (activity != null) {
                a.Y = true;
            }
            ef0 ef0Var = new ef0(dy4Var);
            ef0Var.o = true;
            a.Z = this;
            a.J = true;
            ef0Var.f(getId(), a, string);
            if (!ef0Var.g) {
                dy4 dy4Var2 = ef0Var.q;
                if (dy4Var2.w != null && !dy4Var2.J) {
                    dy4Var2.z(true);
                    ef0 ef0Var2 = dy4Var2.h;
                    if (ef0Var2 != null) {
                        ef0Var2.r = false;
                        ef0Var2.d();
                        if (dy4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + dy4Var2.h + " as part of execSingleAction for action " + ef0Var);
                        }
                        dy4Var2.h.e(false, false);
                        dy4Var2.h.a(dy4Var2.L, dy4Var2.M);
                        ArrayList arrayList = dy4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ax4 ax4Var = ((ty4) obj).b;
                            if (ax4Var != null) {
                                ax4Var.y = false;
                            }
                        }
                        dy4Var2.h = null;
                    }
                    ef0Var.a(dy4Var2.L, dy4Var2.M);
                    dy4Var2.b = true;
                    try {
                        dy4Var2.W(dy4Var2.L, dy4Var2.M);
                        dy4Var2.d();
                        dy4Var2.h0();
                        dy4Var2.v();
                        ((HashMap) dy4Var2.c.c).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        dy4Var2.d();
                        throw th;
                    }
                }
            } else {
                wzb.b("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList w = dy4Var.c.w();
        int size2 = w.size();
        while (i < size2) {
            Object obj2 = w.get(i);
            i++;
            ax4 ax4Var2 = ((qy4) obj2).c;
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
        ax4 ax4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof ax4) {
            ax4Var = (ax4) tag;
        } else {
            ax4Var = null;
        }
        if (ax4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        cod i;
        windowInsets.getClass();
        cod h = cod.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = cod.h(null, onApplyWindowInsets);
        } else {
            i = c2d.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                c2d.b(getChildAt(i2), i);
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

    public final <F extends ax4> F getFragment() {
        ax4 ax4Var;
        dx4 dx4Var;
        dy4 s;
        ex4 ex4Var = this;
        while (true) {
            if (ex4Var != 0) {
                Object tag = ex4Var.getTag(2131296441);
                if (tag instanceof ax4) {
                    ax4Var = (ax4) tag;
                } else {
                    ax4Var = null;
                }
                if (ax4Var != null) {
                    break;
                }
                ViewParent parent = ex4Var.getParent();
                if (parent instanceof View) {
                    ex4Var = (View) parent;
                } else {
                    ex4Var = 0;
                }
            } else {
                ax4Var = null;
                break;
            }
        }
        if (ax4Var != null) {
            if (ax4Var.t()) {
                s = ax4Var.l();
            } else {
                cq4.j("The Fragment ", ax4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof dx4) {
                        dx4Var = (dx4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    dx4Var = null;
                    break;
                }
            }
            if (dx4Var != null) {
                s = dx4Var.s();
            } else {
                cq4.f(this, " is not within a subclass of FragmentActivity.", "View ");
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
