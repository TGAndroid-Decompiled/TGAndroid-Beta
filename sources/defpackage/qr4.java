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
public final class qr4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public qr4(Context context, AttributeSet attributeSet, os4 os4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t69.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        mr4 C = os4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                une.b(zo6.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            is4 H = os4Var.H();
            context.getClassLoader();
            mr4 a = H.a(classAttribute);
            a.getClass();
            a.R = id;
            a.S = id;
            a.T = string;
            a.N = os4Var;
            or4 or4Var = os4Var.w;
            a.O = or4Var;
            a.Y = true;
            if (or4Var == null) {
                activity = null;
            } else {
                activity = or4Var.a;
            }
            if (activity != null) {
                a.Y = true;
            }
            df0 df0Var = new df0(os4Var);
            df0Var.o = true;
            a.Z = this;
            a.J = true;
            df0Var.f(getId(), a, string);
            if (!df0Var.g) {
                os4 os4Var2 = df0Var.q;
                if (os4Var2.w != null && !os4Var2.J) {
                    os4Var2.z(true);
                    df0 df0Var2 = os4Var2.h;
                    if (df0Var2 != null) {
                        df0Var2.r = false;
                        df0Var2.d();
                        if (os4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + os4Var2.h + " as part of execSingleAction for action " + df0Var);
                        }
                        os4Var2.h.e(false, false);
                        os4Var2.h.a(os4Var2.L, os4Var2.M);
                        ArrayList arrayList = os4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            mr4 mr4Var = ((et4) obj).b;
                            if (mr4Var != null) {
                                mr4Var.y = false;
                            }
                        }
                        os4Var2.h = null;
                    }
                    df0Var.a(os4Var2.L, os4Var2.M);
                    os4Var2.b = true;
                    try {
                        os4Var2.W(os4Var2.L, os4Var2.M);
                        os4Var2.d();
                        os4Var2.h0();
                        os4Var2.v();
                        ((HashMap) os4Var2.c.b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        os4Var2.d();
                        throw th;
                    }
                }
            } else {
                une.b("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList u = os4Var.c.u();
        int size2 = u.size();
        while (i < size2) {
            Object obj2 = u.get(i);
            i++;
            mr4 mr4Var2 = ((bt4) obj2).c;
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
        mr4 mr4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof mr4) {
            mr4Var = (mr4) tag;
        } else {
            mr4Var = null;
        }
        if (mr4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        qbg i;
        windowInsets.getClass();
        qbg h = qbg.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = qbg.h(null, onApplyWindowInsets);
        } else {
            i = fqf.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                fqf.b(getChildAt(i2), i);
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

    public final <F extends mr4> F getFragment() {
        mr4 mr4Var;
        pr4 pr4Var;
        os4 s;
        qr4 qr4Var = this;
        while (true) {
            if (qr4Var != 0) {
                Object tag = qr4Var.getTag(2131296441);
                if (tag instanceof mr4) {
                    mr4Var = (mr4) tag;
                } else {
                    mr4Var = null;
                }
                if (mr4Var != null) {
                    break;
                }
                ViewParent parent = qr4Var.getParent();
                if (parent instanceof View) {
                    qr4Var = (View) parent;
                } else {
                    qr4Var = 0;
                }
            } else {
                mr4Var = null;
                break;
            }
        }
        if (mr4Var != null) {
            if (mr4Var.t()) {
                s = mr4Var.l();
            } else {
                tk4.i("The Fragment ", mr4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof pr4) {
                        pr4Var = (pr4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    pr4Var = null;
                    break;
                }
            }
            if (pr4Var != null) {
                s = pr4Var.s();
            } else {
                tk4.f(this, " is not within a subclass of FragmentActivity.", "View ");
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
