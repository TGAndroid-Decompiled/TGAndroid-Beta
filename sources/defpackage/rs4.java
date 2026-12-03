package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class rs4 implements LayoutInflater.Factory2 {
    public final bt4 a;

    public rs4(bt4 bt4Var) {
        this.a = bt4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        yr4 yr4Var;
        Activity activity;
        ot4 g;
        int i;
        Activity activity2;
        boolean equals = cs4.class.getName().equals(str);
        bt4 bt4Var = this.a;
        if (equals) {
            return new cs4(context, attributeSet, bt4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d79.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = yr4.class.isAssignableFrom(vs4.b(context.getClassLoader(), attributeValue));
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
                        yr4Var = bt4Var.C(resourceId);
                    } else {
                        yr4Var = null;
                    }
                    if (yr4Var == null && string != null) {
                        yr4Var = bt4Var.D(string);
                    }
                    if (yr4Var == null && i2 != -1) {
                        yr4Var = bt4Var.C(i2);
                    }
                    if (yr4Var == null) {
                        vs4 H = bt4Var.H();
                        context.getClassLoader();
                        yr4Var = H.a(attributeValue);
                        yr4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        yr4Var.O = i;
                        yr4Var.P = i2;
                        yr4Var.Q = string;
                        yr4Var.F = true;
                        yr4Var.K = bt4Var;
                        as4 as4Var = bt4Var.w;
                        yr4Var.L = as4Var;
                        Context context2 = as4Var.b;
                        yr4Var.V = true;
                        if (as4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = as4Var.a;
                        }
                        if (activity2 != null) {
                            yr4Var.V = true;
                        }
                        g = bt4Var.a(yr4Var);
                        if (bt4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + yr4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!yr4Var.F) {
                        yr4Var.F = true;
                        yr4Var.K = bt4Var;
                        as4 as4Var2 = bt4Var.w;
                        yr4Var.L = as4Var2;
                        Context context3 = as4Var2.b;
                        yr4Var.V = true;
                        if (as4Var2 == null) {
                            activity = null;
                        } else {
                            activity = as4Var2.a;
                        }
                        if (activity != null) {
                            yr4Var.V = true;
                        }
                        g = bt4Var.g(yr4Var);
                        if (bt4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + yr4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    pt4 pt4Var = qt4.a;
                    qt4.b(new gt4(yr4Var, "Attempting to use <fragment> tag to add fragment " + yr4Var + " to container " + viewGroup));
                    qt4.a(yr4Var).getClass();
                    yr4Var.W = viewGroup;
                    g.j();
                    g.i();
                    jnb.g(ig4.y("Fragment ", attributeValue, " did not create a view."));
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
