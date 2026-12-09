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
public final class us4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public us4(Context context, AttributeSet attributeSet, ut4 ut4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ba9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        qs4 C = ut4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                bqb.d(bh4.y("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            ot4 H = ut4Var.H();
            context.getClassLoader();
            qs4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = ut4Var;
            ss4 ss4Var = ut4Var.w;
            a.L = ss4Var;
            a.V = true;
            if (ss4Var == null) {
                activity = null;
            } else {
                activity = ss4Var.a;
            }
            if (activity != null) {
                a.V = true;
            }
            se0 se0Var = new se0(ut4Var);
            se0Var.o = true;
            a.W = this;
            a.G = true;
            se0Var.f(getId(), a, string);
            if (!se0Var.g) {
                ut4 ut4Var2 = se0Var.q;
                if (ut4Var2.w != null && !ut4Var2.J) {
                    ut4Var2.z(true);
                    se0 se0Var2 = ut4Var2.h;
                    if (se0Var2 != null) {
                        se0Var2.r = false;
                        se0Var2.d();
                        if (ut4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + ut4Var2.h + " as part of execSingleAction for action " + se0Var);
                        }
                        ut4Var2.h.e(false, false);
                        ut4Var2.h.a(ut4Var2.L, ut4Var2.M);
                        ArrayList arrayList = ut4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            qs4 qs4Var = ((ku4) obj).b;
                            if (qs4Var != null) {
                                qs4Var.y = false;
                            }
                        }
                        ut4Var2.h = null;
                    }
                    se0Var.a(ut4Var2.L, ut4Var2.M);
                    ut4Var2.b = true;
                    try {
                        ut4Var2.W(ut4Var2.L, ut4Var2.M);
                        ut4Var2.d();
                        ut4Var2.h0();
                        ut4Var2.v();
                        ((HashMap) ut4Var2.c.c).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        ut4Var2.d();
                        throw th;
                    }
                }
            } else {
                bqb.d("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList y = ut4Var.c.y();
        int size2 = y.size();
        while (i < size2) {
            Object obj2 = y.get(i);
            i++;
            qs4 qs4Var2 = ((hu4) obj2).c;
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
        qs4 qs4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof qs4) {
            qs4Var = (qs4) tag;
        } else {
            qs4Var = null;
        }
        if (qs4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        sbd i;
        windowInsets.getClass();
        sbd h = sbd.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = sbd.h(null, onApplyWindowInsets);
        } else {
            i = aqc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                aqc.b(getChildAt(i2), i);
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

    public final <F extends qs4> F getFragment() {
        qs4 qs4Var;
        ts4 ts4Var;
        ut4 t;
        us4 us4Var = this;
        while (true) {
            if (us4Var != 0) {
                Object tag = us4Var.getTag(2131296441);
                if (tag instanceof qs4) {
                    qs4Var = (qs4) tag;
                } else {
                    qs4Var = null;
                }
                if (qs4Var != null) {
                    break;
                }
                ViewParent parent = us4Var.getParent();
                if (parent instanceof View) {
                    us4Var = (View) parent;
                } else {
                    us4Var = 0;
                }
            } else {
                qs4Var = null;
                break;
            }
        }
        if (qs4Var != null) {
            if (qs4Var.t()) {
                t = qs4Var.l();
            } else {
                ul4.k("The Fragment ", qs4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof ts4) {
                        ts4Var = (ts4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    ts4Var = null;
                    break;
                }
            }
            if (ts4Var != null) {
                t = ts4Var.t();
            } else {
                ul4.g(this, " is not within a subclass of FragmentActivity.", "View ");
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
