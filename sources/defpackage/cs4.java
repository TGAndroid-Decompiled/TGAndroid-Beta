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
public final class cs4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public cs4(Context context, AttributeSet attributeSet, bt4 bt4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d79.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        yr4 C = bt4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                jnb.g(ig4.y("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            vs4 H = bt4Var.H();
            context.getClassLoader();
            yr4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = bt4Var;
            as4 as4Var = bt4Var.w;
            a.L = as4Var;
            a.V = true;
            if (as4Var == null) {
                activity = null;
            } else {
                activity = as4Var.a;
            }
            if (activity != null) {
                a.V = true;
            }
            he0 he0Var = new he0(bt4Var);
            he0Var.o = true;
            a.W = this;
            a.G = true;
            he0Var.f(getId(), a, string);
            if (!he0Var.g) {
                bt4 bt4Var2 = he0Var.q;
                if (bt4Var2.w != null && !bt4Var2.J) {
                    bt4Var2.z(true);
                    he0 he0Var2 = bt4Var2.h;
                    if (he0Var2 != null) {
                        he0Var2.r = false;
                        he0Var2.d();
                        if (bt4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + bt4Var2.h + " as part of execSingleAction for action " + he0Var);
                        }
                        bt4Var2.h.e(false, false);
                        bt4Var2.h.a(bt4Var2.L, bt4Var2.M);
                        ArrayList arrayList = bt4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            yr4 yr4Var = ((rt4) obj).b;
                            if (yr4Var != null) {
                                yr4Var.y = false;
                            }
                        }
                        bt4Var2.h = null;
                    }
                    he0Var.a(bt4Var2.L, bt4Var2.M);
                    bt4Var2.b = true;
                    try {
                        bt4Var2.W(bt4Var2.L, bt4Var2.M);
                        bt4Var2.d();
                        bt4Var2.h0();
                        bt4Var2.v();
                        ((HashMap) bt4Var2.c.b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        bt4Var2.d();
                        throw th;
                    }
                }
            } else {
                jnb.g("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList p = bt4Var.c.p();
        int size2 = p.size();
        while (i < size2) {
            Object obj2 = p.get(i);
            i++;
            yr4 yr4Var2 = ((ot4) obj2).c;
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
        yr4 yr4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof yr4) {
            yr4Var = (yr4) tag;
        } else {
            yr4Var = null;
        }
        if (yr4Var != null) {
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
            i = jnc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                jnc.b(getChildAt(i2), i);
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

    public final <F extends yr4> F getFragment() {
        yr4 yr4Var;
        bs4 bs4Var;
        bt4 u;
        cs4 cs4Var = this;
        while (true) {
            if (cs4Var != 0) {
                Object tag = cs4Var.getTag(2131296441);
                if (tag instanceof yr4) {
                    yr4Var = (yr4) tag;
                } else {
                    yr4Var = null;
                }
                if (yr4Var != null) {
                    break;
                }
                ViewParent parent = cs4Var.getParent();
                if (parent instanceof View) {
                    cs4Var = (View) parent;
                } else {
                    cs4Var = 0;
                }
            } else {
                yr4Var = null;
                break;
            }
        }
        if (yr4Var != null) {
            if (yr4Var.t()) {
                u = yr4Var.l();
            } else {
                dl4.k("The Fragment ", yr4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof bs4) {
                        bs4Var = (bs4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    bs4Var = null;
                    break;
                }
            }
            if (bs4Var != null) {
                u = bs4Var.u();
            } else {
                dl4.g(this, " is not within a subclass of FragmentActivity.", "View ");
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
