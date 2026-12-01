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
public final class jr4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public jr4(Context context, AttributeSet attributeSet, is4 is4Var) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h69.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        fr4 C = is4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                nmb.g(rw6.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
                throw null;
            }
            cs4 H = is4Var.H();
            context.getClassLoader();
            fr4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = is4Var;
            hr4 hr4Var = is4Var.w;
            a.L = hr4Var;
            a.V = true;
            if (hr4Var == null) {
                activity = null;
            } else {
                activity = hr4Var.a;
            }
            if (activity != null) {
                a.V = true;
            }
            ud0 ud0Var = new ud0(is4Var);
            ud0Var.o = true;
            a.W = this;
            a.G = true;
            ud0Var.f(getId(), a, string);
            if (!ud0Var.g) {
                is4 is4Var2 = ud0Var.q;
                if (is4Var2.w != null && !is4Var2.J) {
                    is4Var2.z(true);
                    ud0 ud0Var2 = is4Var2.h;
                    if (ud0Var2 != null) {
                        ud0Var2.r = false;
                        ud0Var2.d();
                        if (is4.K(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + is4Var2.h + " as part of execSingleAction for action " + ud0Var);
                        }
                        is4Var2.h.e(false, false);
                        is4Var2.h.a(is4Var2.L, is4Var2.M);
                        ArrayList arrayList = is4Var2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            fr4 fr4Var = ((ys4) obj).b;
                            if (fr4Var != null) {
                                fr4Var.y = false;
                            }
                        }
                        is4Var2.h = null;
                    }
                    ud0Var.a(is4Var2.L, is4Var2.M);
                    is4Var2.b = true;
                    try {
                        is4Var2.W(is4Var2.L, is4Var2.M);
                        is4Var2.d();
                        is4Var2.h0();
                        is4Var2.v();
                        ((HashMap) is4Var2.c.b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        is4Var2.d();
                        throw th;
                    }
                }
            } else {
                nmb.g("This transaction is already being added to the back stack");
                throw null;
            }
        }
        ArrayList p = is4Var.c.p();
        int size2 = p.size();
        while (i < size2) {
            Object obj2 = p.get(i);
            i++;
            fr4 fr4Var2 = ((vs4) obj2).c;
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
        fr4 fr4Var;
        view.getClass();
        Object tag = view.getTag(2131296441);
        if (tag instanceof fr4) {
            fr4Var = (fr4) tag;
        } else {
            fr4Var = null;
        }
        if (fr4Var != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        b8d i;
        windowInsets.getClass();
        b8d h = b8d.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = b8d.h(null, onApplyWindowInsets);
        } else {
            i = imc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                imc.b(getChildAt(i2), i);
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

    public final <F extends fr4> F getFragment() {
        fr4 fr4Var;
        ir4 ir4Var;
        is4 u;
        jr4 jr4Var = this;
        while (true) {
            if (jr4Var != 0) {
                Object tag = jr4Var.getTag(2131296441);
                if (tag instanceof fr4) {
                    fr4Var = (fr4) tag;
                } else {
                    fr4Var = null;
                }
                if (fr4Var != null) {
                    break;
                }
                ViewParent parent = jr4Var.getParent();
                if (parent instanceof View) {
                    jr4Var = (View) parent;
                } else {
                    jr4Var = 0;
                }
            } else {
                fr4Var = null;
                break;
            }
        }
        if (fr4Var != null) {
            if (fr4Var.t()) {
                u = fr4Var.l();
            } else {
                kk4.k("The Fragment ", fr4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
        } else {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof ir4) {
                        ir4Var = (ir4) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    ir4Var = null;
                    break;
                }
            }
            if (ir4Var != null) {
                u = ir4Var.u();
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
