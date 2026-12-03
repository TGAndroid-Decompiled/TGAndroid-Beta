package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class ts4 implements LayoutInflater.Factory2 {
    public final dt4 a;

    public ts4(dt4 dt4Var) {
        this.a = dt4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        as4 as4Var;
        Activity activity;
        qt4 g;
        int i;
        Activity activity2;
        boolean equals = es4.class.getName().equals(str);
        dt4 dt4Var = this.a;
        if (equals) {
            return new es4(context, attributeSet, dt4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e79.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = as4.class.isAssignableFrom(xs4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    if (view != null) {
                        i2 = view.getId();
                    }
                    if (i2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    if (resourceId != -1) {
                        as4Var = dt4Var.C(resourceId);
                    } else {
                        as4Var = null;
                    }
                    if (as4Var == null && string != null) {
                        as4Var = dt4Var.D(string);
                    }
                    if (as4Var == null && i2 != -1) {
                        as4Var = dt4Var.C(i2);
                    }
                    if (as4Var == null) {
                        xs4 H = dt4Var.H();
                        context.getClassLoader();
                        as4Var = H.a(attributeValue);
                        as4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        as4Var.O = i;
                        as4Var.P = i2;
                        as4Var.Q = string;
                        as4Var.F = true;
                        as4Var.K = dt4Var;
                        cs4 cs4Var = dt4Var.w;
                        as4Var.L = cs4Var;
                        Context context2 = cs4Var.b;
                        as4Var.V = true;
                        if (cs4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = cs4Var.a;
                        }
                        if (activity2 != null) {
                            as4Var.V = true;
                        }
                        g = dt4Var.a(as4Var);
                        if (dt4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + as4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!as4Var.F) {
                        as4Var.F = true;
                        as4Var.K = dt4Var;
                        cs4 cs4Var2 = dt4Var.w;
                        as4Var.L = cs4Var2;
                        Context context3 = cs4Var2.b;
                        as4Var.V = true;
                        if (cs4Var2 == null) {
                            activity = null;
                        } else {
                            activity = cs4Var2.a;
                        }
                        if (activity != null) {
                            as4Var.V = true;
                        }
                        g = dt4Var.g(as4Var);
                        if (dt4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + as4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    rt4 rt4Var = st4.a;
                    st4.b(new it4(as4Var, "Attempting to use <fragment> tag to add fragment " + as4Var + " to container " + viewGroup));
                    st4.a(as4Var).getClass();
                    as4Var.W = viewGroup;
                    g.j();
                    g.i();
                    knb.g(en4.x("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
