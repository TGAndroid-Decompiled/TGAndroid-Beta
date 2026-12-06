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
public final class os4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public os4(Context context, AttributeSet attributeSet, pt4 pt4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w89.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        ks4 C = pt4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                fpb.c(xg4.y("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            it4 H = pt4Var.H();
            context.getClassLoader();
            ks4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = pt4Var;
            ms4 ms4Var = pt4Var.w;
            a.L = ms4Var;
            a.V = true;
            if (ms4Var == null) {
                activity = null;
            } else {
                activity = ms4Var.a;
            }
            if (activity != null) {
                a.V = true;
            }
            ne0 ne0Var = new ne0(pt4Var);
            ne0Var.o = true;
            a.W = this;
            a.G = true;
            ne0Var.f(getId(), a, string);
            if (!ne0Var.g) {
                pt4 pt4Var2 = ne0Var.q;
                if (pt4Var2.w != null && !pt4Var2.J) {
                    pt4Var2.z(true);
                    ne0 ne0Var2 = pt4Var2.h;
                    if (ne0Var2 != null) {
                        ne0Var2.r = false;
                        ne0Var2.d();
                        if (pt4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + pt4Var2.h + " as part of execSingleAction for action " + ne0Var);
                        }
                        pt4Var2.h.e(false, false);
                        pt4Var2.h.a(pt4Var2.L, pt4Var2.M);
                        ArrayList arrayList = pt4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ks4 ks4Var = ((fu4) obj).b;
                            if (ks4Var != null) {
                                ks4Var.y = false;
                            }
                        }
                        pt4Var2.h = null;
                    }
                    ne0Var.a(pt4Var2.L, pt4Var2.M);
                    pt4Var2.b = true;
                    try {
                        pt4Var2.W(pt4Var2.L, pt4Var2.M);
                        pt4Var2.d();
                        pt4Var2.h0();
                        pt4Var2.v();
                        ((HashMap) pt4Var2.c.b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        pt4Var2.d();
                        throw th;
                    }
                }
            } else {
                fpb.c("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList q = pt4Var.c.q();
        int size2 = q.size();
        while (i < size2) {
            Object obj2 = q.get(i);
            i++;
            ks4 ks4Var2 = ((cu4) obj2).c;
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
        ks4 ks4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof ks4) {
            ks4Var = (ks4) tag;
        } else {
            ks4Var = null;
        }
        if (ks4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        zad i;
        windowInsets.getClass();
        zad h = zad.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = zad.h(null, onApplyWindowInsets);
        } else {
            i = gpc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                gpc.b(getChildAt(i2), i);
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

    public final <F extends ks4> F getFragment() {
        ks4 ks4Var;
        ns4 ns4Var;
        pt4 t;
        os4 os4Var = this;
        while (true) {
            if (os4Var != 0) {
                Object tag = os4Var.getTag(2131296441);
                if (tag instanceof ks4) {
                    ks4Var = (ks4) tag;
                } else {
                    ks4Var = null;
                }
                if (ks4Var != null) {
                    break;
                }
                ViewParent parent = os4Var.getParent();
                if (parent instanceof View) {
                    os4Var = (View) parent;
                } else {
                    os4Var = 0;
                }
            } else {
                ks4Var = null;
                break;
            }
        }
        if (ks4Var != null) {
            if (ks4Var.t()) {
                t = ks4Var.l();
            } else {
                ql4.j("The Fragment ", ks4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof ns4) {
                        ns4Var = (ns4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    ns4Var = null;
                    break;
                }
            }
            if (ns4Var != null) {
                t = ns4Var.t();
            } else {
                ql4.g(this, " is not within a subclass of FragmentActivity.", "View ");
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
