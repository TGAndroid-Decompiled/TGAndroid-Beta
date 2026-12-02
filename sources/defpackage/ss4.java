package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class ss4 implements LayoutInflater.Factory2 {
    public final ct4 a;

    public ss4(ct4 ct4Var) {
        this.a = ct4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        zr4 zr4Var;
        Activity activity;
        pt4 g;
        int i;
        Activity activity2;
        boolean equals = ds4.class.getName().equals(str);
        ct4 ct4Var = this.a;
        if (equals) {
            return new ds4(context, attributeSet, ct4Var);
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
                    z = zr4.class.isAssignableFrom(ws4.b(context.getClassLoader(), attributeValue));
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
                        zr4Var = ct4Var.C(resourceId);
                    } else {
                        zr4Var = null;
                    }
                    if (zr4Var == null && string != null) {
                        zr4Var = ct4Var.D(string);
                    }
                    if (zr4Var == null && i2 != -1) {
                        zr4Var = ct4Var.C(i2);
                    }
                    if (zr4Var == null) {
                        ws4 H = ct4Var.H();
                        context.getClassLoader();
                        zr4Var = H.a(attributeValue);
                        zr4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        zr4Var.O = i;
                        zr4Var.P = i2;
                        zr4Var.Q = string;
                        zr4Var.F = true;
                        zr4Var.K = ct4Var;
                        bs4 bs4Var = ct4Var.w;
                        zr4Var.L = bs4Var;
                        Context context2 = bs4Var.b;
                        zr4Var.V = true;
                        if (bs4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = bs4Var.a;
                        }
                        if (activity2 != null) {
                            zr4Var.V = true;
                        }
                        g = ct4Var.a(zr4Var);
                        if (ct4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + zr4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!zr4Var.F) {
                        zr4Var.F = true;
                        zr4Var.K = ct4Var;
                        bs4 bs4Var2 = ct4Var.w;
                        zr4Var.L = bs4Var2;
                        Context context3 = bs4Var2.b;
                        zr4Var.V = true;
                        if (bs4Var2 == null) {
                            activity = null;
                        } else {
                            activity = bs4Var2.a;
                        }
                        if (activity != null) {
                            zr4Var.V = true;
                        }
                        g = ct4Var.g(zr4Var);
                        if (ct4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + zr4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    qt4 qt4Var = rt4.a;
                    rt4.b(new ht4(zr4Var, "Attempting to use <fragment> tag to add fragment " + zr4Var + " to container " + viewGroup));
                    rt4.a(zr4Var).getClass();
                    zr4Var.W = viewGroup;
                    g.j();
                    g.i();
                    knb.g(jg4.y("Fragment ", attributeValue, " did not create a view."));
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
