package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class dt4 implements LayoutInflater.Factory2 {
    public final pt4 a;

    public dt4(pt4 pt4Var) {
        this.a = pt4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        ks4 ks4Var;
        Activity activity;
        cu4 g;
        int i;
        Activity activity2;
        boolean equals = os4.class.getName().equals(str);
        pt4 pt4Var = this.a;
        if (equals) {
            return new os4(context, attributeSet, pt4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w89.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = ks4.class.isAssignableFrom(it4.b(context.getClassLoader(), attributeValue));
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
                        ks4Var = pt4Var.C(resourceId);
                    } else {
                        ks4Var = null;
                    }
                    if (ks4Var == null && string != null) {
                        ks4Var = pt4Var.D(string);
                    }
                    if (ks4Var == null && i2 != -1) {
                        ks4Var = pt4Var.C(i2);
                    }
                    if (ks4Var == null) {
                        it4 H = pt4Var.H();
                        context.getClassLoader();
                        ks4Var = H.a(attributeValue);
                        ks4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        ks4Var.O = i;
                        ks4Var.P = i2;
                        ks4Var.Q = string;
                        ks4Var.F = true;
                        ks4Var.K = pt4Var;
                        ms4 ms4Var = pt4Var.w;
                        ks4Var.L = ms4Var;
                        Context context2 = ms4Var.b;
                        ks4Var.V = true;
                        if (ms4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = ms4Var.a;
                        }
                        if (activity2 != null) {
                            ks4Var.V = true;
                        }
                        g = pt4Var.a(ks4Var);
                        if (pt4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + ks4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!ks4Var.F) {
                        ks4Var.F = true;
                        ks4Var.K = pt4Var;
                        ms4 ms4Var2 = pt4Var.w;
                        ks4Var.L = ms4Var2;
                        Context context3 = ms4Var2.b;
                        ks4Var.V = true;
                        if (ms4Var2 == null) {
                            activity = null;
                        } else {
                            activity = ms4Var2.a;
                        }
                        if (activity != null) {
                            ks4Var.V = true;
                        }
                        g = pt4Var.g(ks4Var);
                        if (pt4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + ks4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    du4 du4Var = eu4.a;
                    eu4.b(new ut4(ks4Var, "Attempting to use <fragment> tag to add fragment " + ks4Var + " to container " + viewGroup));
                    eu4.a(ks4Var).getClass();
                    ks4Var.W = viewGroup;
                    g.j();
                    g.i();
                    fpb.c(xg4.y("Fragment ", attributeValue, " did not create a view."));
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
