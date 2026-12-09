package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class jt4 implements LayoutInflater.Factory2 {
    public final ut4 a;

    public jt4(ut4 ut4Var) {
        this.a = ut4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        qs4 qs4Var;
        Activity activity;
        hu4 g;
        int i;
        Activity activity2;
        boolean equals = us4.class.getName().equals(str);
        ut4 ut4Var = this.a;
        if (equals) {
            return new us4(context, attributeSet, ut4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ba9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = qs4.class.isAssignableFrom(ot4.b(context.getClassLoader(), attributeValue));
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
                        qs4Var = ut4Var.C(resourceId);
                    } else {
                        qs4Var = null;
                    }
                    if (qs4Var == null && string != null) {
                        qs4Var = ut4Var.D(string);
                    }
                    if (qs4Var == null && i2 != -1) {
                        qs4Var = ut4Var.C(i2);
                    }
                    if (qs4Var == null) {
                        ot4 H = ut4Var.H();
                        context.getClassLoader();
                        qs4Var = H.a(attributeValue);
                        qs4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        qs4Var.O = i;
                        qs4Var.P = i2;
                        qs4Var.Q = string;
                        qs4Var.F = true;
                        qs4Var.K = ut4Var;
                        ss4 ss4Var = ut4Var.w;
                        qs4Var.L = ss4Var;
                        Context context2 = ss4Var.b;
                        qs4Var.V = true;
                        if (ss4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = ss4Var.a;
                        }
                        if (activity2 != null) {
                            qs4Var.V = true;
                        }
                        g = ut4Var.a(qs4Var);
                        if (ut4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + qs4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!qs4Var.F) {
                        qs4Var.F = true;
                        qs4Var.K = ut4Var;
                        ss4 ss4Var2 = ut4Var.w;
                        qs4Var.L = ss4Var2;
                        Context context3 = ss4Var2.b;
                        qs4Var.V = true;
                        if (ss4Var2 == null) {
                            activity = null;
                        } else {
                            activity = ss4Var2.a;
                        }
                        if (activity != null) {
                            qs4Var.V = true;
                        }
                        g = ut4Var.g(qs4Var);
                        if (ut4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + qs4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    iu4 iu4Var = ju4.a;
                    ju4.b(new zt4(qs4Var, "Attempting to use <fragment> tag to add fragment " + qs4Var + " to container " + viewGroup));
                    ju4.a(qs4Var).getClass();
                    qs4Var.W = viewGroup;
                    g.j();
                    g.i();
                    bqb.d(bh4.y("Fragment ", attributeValue, " did not create a view."));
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
