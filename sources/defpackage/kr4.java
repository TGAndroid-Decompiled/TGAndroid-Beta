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
public final class kr4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public kr4(Context context, AttributeSet attributeSet, js4 js4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k69.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        gr4 C = js4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                qmb.g(sw6.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            ds4 H = js4Var.H();
            context.getClassLoader();
            gr4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = js4Var;
            ir4 ir4Var = js4Var.w;
            a.L = ir4Var;
            a.V = true;
            if (ir4Var == null) {
                activity = null;
            } else {
                activity = ir4Var.a;
            }
            if (activity != null) {
                a.V = true;
            }
            ud0 ud0Var = new ud0(js4Var);
            ud0Var.o = true;
            a.W = this;
            a.G = true;
            ud0Var.f(getId(), a, string);
            if (!ud0Var.g) {
                js4 js4Var2 = ud0Var.q;
                if (js4Var2.w != null && !js4Var2.J) {
                    js4Var2.z(true);
                    ud0 ud0Var2 = js4Var2.h;
                    if (ud0Var2 != null) {
                        ud0Var2.r = false;
                        ud0Var2.d();
                        if (js4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + js4Var2.h + " as part of execSingleAction for action " + ud0Var);
                        }
                        js4Var2.h.e(false, false);
                        js4Var2.h.a(js4Var2.L, js4Var2.M);
                        ArrayList arrayList = js4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            gr4 gr4Var = ((zs4) obj).b;
                            if (gr4Var != null) {
                                gr4Var.y = false;
                            }
                        }
                        js4Var2.h = null;
                    }
                    ud0Var.a(js4Var2.L, js4Var2.M);
                    js4Var2.b = true;
                    try {
                        js4Var2.W(js4Var2.L, js4Var2.M);
                        js4Var2.d();
                        js4Var2.h0();
                        js4Var2.v();
                        ((HashMap) js4Var2.c.b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        js4Var2.d();
                        throw th;
                    }
                }
            } else {
                qmb.g("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList p = js4Var.c.p();
        int size2 = p.size();
        while (i < size2) {
            Object obj2 = p.get(i);
            i++;
            gr4 gr4Var2 = ((ws4) obj2).c;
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
        gr4 gr4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof gr4) {
            gr4Var = (gr4) tag;
        } else {
            gr4Var = null;
        }
        if (gr4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        e8d i;
        windowInsets.getClass();
        e8d h = e8d.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = e8d.h(null, onApplyWindowInsets);
        } else {
            i = lmc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                lmc.b(getChildAt(i2), i);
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

    public final <F extends gr4> F getFragment() {
        gr4 gr4Var;
        jr4 jr4Var;
        js4 u;
        kr4 kr4Var = this;
        while (true) {
            if (kr4Var != 0) {
                Object tag = kr4Var.getTag(2131296441);
                if (tag instanceof gr4) {
                    gr4Var = (gr4) tag;
                } else {
                    gr4Var = null;
                }
                if (gr4Var != null) {
                    break;
                }
                ViewParent parent = kr4Var.getParent();
                if (parent instanceof View) {
                    kr4Var = (View) parent;
                } else {
                    kr4Var = 0;
                }
            } else {
                gr4Var = null;
                break;
            }
        }
        if (gr4Var != null) {
            if (gr4Var.t()) {
                u = gr4Var.l();
            } else {
                kk4.k("The Fragment ", gr4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof jr4) {
                        jr4Var = (jr4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    jr4Var = null;
                    break;
                }
            }
            if (jr4Var != null) {
                u = jr4Var.u();
            } else {
                kk4.g(this, " is not within a subclass of FragmentActivity.", "View ");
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
