package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class es4 implements LayoutInflater.Factory2 {
    public final os4 a;

    public es4(os4 os4Var) {
        this.a = os4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        mr4 mr4Var;
        Activity activity;
        bt4 g;
        int i;
        Activity activity2;
        boolean equals = qr4.class.getName().equals(str);
        os4 os4Var = this.a;
        if (equals) {
            return new qr4(context, attributeSet, os4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t69.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = mr4.class.isAssignableFrom(is4.b(context.getClassLoader(), attributeValue));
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
                        mr4Var = os4Var.C(resourceId);
                    } else {
                        mr4Var = null;
                    }
                    if (mr4Var == null && string != null) {
                        mr4Var = os4Var.D(string);
                    }
                    if (mr4Var == null && i2 != -1) {
                        mr4Var = os4Var.C(i2);
                    }
                    if (mr4Var == null) {
                        is4 H = os4Var.H();
                        context.getClassLoader();
                        mr4Var = H.a(attributeValue);
                        mr4Var.H = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        mr4Var.R = i;
                        mr4Var.S = i2;
                        mr4Var.T = string;
                        mr4Var.I = true;
                        mr4Var.N = os4Var;
                        or4 or4Var = os4Var.w;
                        mr4Var.O = or4Var;
                        Context context2 = or4Var.b;
                        mr4Var.Y = true;
                        if (or4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = or4Var.a;
                        }
                        if (activity2 != null) {
                            mr4Var.Y = true;
                        }
                        g = os4Var.a(mr4Var);
                        if (os4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + mr4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!mr4Var.I) {
                        mr4Var.I = true;
                        mr4Var.N = os4Var;
                        or4 or4Var2 = os4Var.w;
                        mr4Var.O = or4Var2;
                        Context context3 = or4Var2.b;
                        mr4Var.Y = true;
                        if (or4Var2 == null) {
                            activity = null;
                        } else {
                            activity = or4Var2.a;
                        }
                        if (activity != null) {
                            mr4Var.Y = true;
                        }
                        g = os4Var.g(mr4Var);
                        if (os4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + mr4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    ct4 ct4Var = dt4.a;
                    dt4.b(new ts4(mr4Var, "Attempting to use <fragment> tag to add fragment " + mr4Var + " to container " + viewGroup));
                    dt4.a(mr4Var).getClass();
                    mr4Var.Z = viewGroup;
                    g.j();
                    g.i();
                    une.b(zo6.o("Fragment ", attributeValue, " did not create a view."));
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
