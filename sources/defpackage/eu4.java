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
public final class eu4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public eu4(Context context, AttributeSet attributeSet, cv4 cv4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bc9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        au4 C = cv4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                rfe.b(zt6.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            wu4 H = cv4Var.H();
            context.getClassLoader();
            au4 a = H.a(classAttribute);
            a.getClass();
            a.R = id;
            a.S = id;
            a.T = string;
            a.N = cv4Var;
            cu4 cu4Var = cv4Var.w;
            a.O = cu4Var;
            a.Y = true;
            if (cu4Var == null) {
                activity = null;
            } else {
                activity = cu4Var.a;
            }
            if (activity != null) {
                a.Y = true;
            }
            jf0 jf0Var = new jf0(cv4Var);
            jf0Var.o = true;
            a.Z = this;
            a.J = true;
            jf0Var.f(getId(), a, string);
            if (!jf0Var.g) {
                cv4 cv4Var2 = jf0Var.q;
                if (cv4Var2.w != null && !cv4Var2.J) {
                    cv4Var2.z(true);
                    jf0 jf0Var2 = cv4Var2.h;
                    if (jf0Var2 != null) {
                        jf0Var2.r = false;
                        jf0Var2.d();
                        if (cv4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + cv4Var2.h + " as part of execSingleAction for action " + jf0Var);
                        }
                        cv4Var2.h.e(false, false);
                        cv4Var2.h.a(cv4Var2.L, cv4Var2.M);
                        ArrayList arrayList = cv4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            au4 au4Var = ((sv4) obj).b;
                            if (au4Var != null) {
                                au4Var.y = false;
                            }
                        }
                        cv4Var2.h = null;
                    }
                    jf0Var.a(cv4Var2.L, cv4Var2.M);
                    cv4Var2.b = true;
                    try {
                        cv4Var2.W(cv4Var2.L, cv4Var2.M);
                        cv4Var2.d();
                        cv4Var2.h0();
                        cv4Var2.v();
                        ((HashMap) cv4Var2.c.c).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        cv4Var2.d();
                        throw th;
                    }
                }
            } else {
                rfe.b("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList q = cv4Var.c.q();
        int size2 = q.size();
        while (i < size2) {
            Object obj2 = q.get(i);
            i++;
            au4 au4Var2 = ((pv4) obj2).c;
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
        au4 au4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof au4) {
            au4Var = (au4) tag;
        } else {
            au4Var = null;
        }
        if (au4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        b4g i;
        windowInsets.getClass();
        b4g h = b4g.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = b4g.h(null, onApplyWindowInsets);
        } else {
            i = cif.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                cif.b(getChildAt(i2), i);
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

    public final <F extends au4> F getFragment() {
        au4 au4Var;
        du4 du4Var;
        cv4 s;
        eu4 eu4Var = this;
        while (true) {
            if (eu4Var != 0) {
                Object tag = eu4Var.getTag(2131296441);
                if (tag instanceof au4) {
                    au4Var = (au4) tag;
                } else {
                    au4Var = null;
                }
                if (au4Var != null) {
                    break;
                }
                ViewParent parent = eu4Var.getParent();
                if (parent instanceof View) {
                    eu4Var = (View) parent;
                } else {
                    eu4Var = 0;
                }
            } else {
                au4Var = null;
                break;
            }
        }
        if (au4Var != null) {
            if (au4Var.t()) {
                s = au4Var.l();
            } else {
                gn4.i("The Fragment ", au4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof du4) {
                        du4Var = (du4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    du4Var = null;
                    break;
                }
            }
            if (du4Var != null) {
                s = du4Var.s();
            } else {
                gn4.f(this, " is not within a subclass of FragmentActivity.", "View ");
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
