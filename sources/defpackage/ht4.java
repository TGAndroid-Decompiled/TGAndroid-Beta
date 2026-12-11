package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class ht4 implements LayoutInflater.Factory2 {
    public final st4 a;

    public ht4(st4 st4Var) {
        this.a = st4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        os4 os4Var;
        Activity activity;
        fu4 g;
        int i;
        Activity activity2;
        boolean equals = ss4.class.getName().equals(str);
        st4 st4Var = this.a;
        if (equals) {
            return new ss4(context, attributeSet, st4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s99.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = os4.class.isAssignableFrom(mt4.b(context.getClassLoader(), attributeValue));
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
                        os4Var = st4Var.C(resourceId);
                    } else {
                        os4Var = null;
                    }
                    if (os4Var == null && string != null) {
                        os4Var = st4Var.D(string);
                    }
                    if (os4Var == null && i2 != -1) {
                        os4Var = st4Var.C(i2);
                    }
                    if (os4Var == null) {
                        mt4 H = st4Var.H();
                        context.getClassLoader();
                        os4Var = H.a(attributeValue);
                        os4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        os4Var.O = i;
                        os4Var.P = i2;
                        os4Var.Q = string;
                        os4Var.F = true;
                        os4Var.K = st4Var;
                        qs4 qs4Var = st4Var.w;
                        os4Var.L = qs4Var;
                        Context context2 = qs4Var.b;
                        os4Var.V = true;
                        if (qs4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = qs4Var.a;
                        }
                        if (activity2 != null) {
                            os4Var.V = true;
                        }
                        g = st4Var.a(os4Var);
                        if (st4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + os4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!os4Var.F) {
                        os4Var.F = true;
                        os4Var.K = st4Var;
                        qs4 qs4Var2 = st4Var.w;
                        os4Var.L = qs4Var2;
                        Context context3 = qs4Var2.b;
                        os4Var.V = true;
                        if (qs4Var2 == null) {
                            activity = null;
                        } else {
                            activity = qs4Var2.a;
                        }
                        if (activity != null) {
                            os4Var.V = true;
                        }
                        g = st4Var.g(os4Var);
                        if (st4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + os4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    gu4 gu4Var = hu4.a;
                    hu4.b(new xt4(os4Var, "Attempting to use <fragment> tag to add fragment " + os4Var + " to container " + viewGroup));
                    hu4.a(os4Var).getClass();
                    os4Var.W = viewGroup;
                    g.j();
                    g.i();
                    xpb.d(ah4.y("Fragment ", attributeValue, " did not create a view."));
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
