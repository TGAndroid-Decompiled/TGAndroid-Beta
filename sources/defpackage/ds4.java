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
public final class ds4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public ds4(Context context, AttributeSet attributeSet, ct4 ct4Var) {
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
        zr4 C = ct4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                knb.g(jg4.y("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            ws4 H = ct4Var.H();
            context.getClassLoader();
            zr4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = ct4Var;
            bs4 bs4Var = ct4Var.w;
            a.L = bs4Var;
            a.V = true;
            if (bs4Var == null) {
                activity = null;
            } else {
                activity = bs4Var.a;
            }
            if (activity != null) {
                a.V = true;
            }
            he0 he0Var = new he0(ct4Var);
            he0Var.o = true;
            a.W = this;
            a.G = true;
            he0Var.f(getId(), a, string);
            if (!he0Var.g) {
                ct4 ct4Var2 = he0Var.q;
                if (ct4Var2.w != null && !ct4Var2.J) {
                    ct4Var2.z(true);
                    he0 he0Var2 = ct4Var2.h;
                    if (he0Var2 != null) {
                        he0Var2.r = false;
                        he0Var2.d();
                        if (ct4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + ct4Var2.h + " as part of execSingleAction for action " + he0Var);
                        }
                        ct4Var2.h.e(false, false);
                        ct4Var2.h.a(ct4Var2.L, ct4Var2.M);
                        ArrayList arrayList = ct4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            zr4 zr4Var = ((st4) obj).b;
                            if (zr4Var != null) {
                                zr4Var.y = false;
                            }
                        }
                        ct4Var2.h = null;
                    }
                    he0Var.a(ct4Var2.L, ct4Var2.M);
                    ct4Var2.b = true;
                    try {
                        ct4Var2.W(ct4Var2.L, ct4Var2.M);
                        ct4Var2.d();
                        ct4Var2.h0();
                        ct4Var2.v();
                        ((HashMap) ct4Var2.c.b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        ct4Var2.d();
                        throw th;
                    }
                }
            } else {
                knb.g("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList p = ct4Var.c.p();
        int size2 = p.size();
        while (i < size2) {
            Object obj2 = p.get(i);
            i++;
            zr4 zr4Var2 = ((pt4) obj2).c;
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
        zr4 zr4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof zr4) {
            zr4Var = (zr4) tag;
        } else {
            zr4Var = null;
        }
        if (zr4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        e9d i;
        windowInsets.getClass();
        e9d h = e9d.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = e9d.h(null, onApplyWindowInsets);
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

    public final <F extends zr4> F getFragment() {
        zr4 zr4Var;
        cs4 cs4Var;
        ct4 u;
        ds4 ds4Var = this;
        while (true) {
            if (ds4Var != 0) {
                Object tag = ds4Var.getTag(2131296441);
                if (tag instanceof zr4) {
                    zr4Var = (zr4) tag;
                } else {
                    zr4Var = null;
                }
                if (zr4Var != null) {
                    break;
                }
                ViewParent parent = ds4Var.getParent();
                if (parent instanceof View) {
                    ds4Var = (View) parent;
                } else {
                    ds4Var = 0;
                }
            } else {
                zr4Var = null;
                break;
            }
        }
        if (zr4Var != null) {
            if (zr4Var.t()) {
                u = zr4Var.l();
            } else {
                el4.k("The Fragment ", zr4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof cs4) {
                        cs4Var = (cs4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    cs4Var = null;
                    break;
                }
            }
            if (cs4Var != null) {
                u = cs4Var.u();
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
