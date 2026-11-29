package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class cr4 implements LayoutInflater.Factory2 {
    public final mr4 a;

    public cr4(mr4 mr4Var) {
        this.a = mr4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        jq4 jq4Var;
        Activity activity;
        zr4 g;
        int i;
        Activity activity2;
        boolean equals = nq4.class.getName().equals(str);
        mr4 mr4Var = this.a;
        if (equals) {
            return new nq4(context, attributeSet, mr4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j49.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = jq4.class.isAssignableFrom(gr4.b(context.getClassLoader(), attributeValue));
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
                        jq4Var = mr4Var.C(resourceId);
                    } else {
                        jq4Var = null;
                    }
                    if (jq4Var == null && string != null) {
                        jq4Var = mr4Var.D(string);
                    }
                    if (jq4Var == null && i2 != -1) {
                        jq4Var = mr4Var.C(i2);
                    }
                    if (jq4Var == null) {
                        gr4 H = mr4Var.H();
                        context.getClassLoader();
                        jq4Var = H.a(attributeValue);
                        jq4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        jq4Var.O = i;
                        jq4Var.P = i2;
                        jq4Var.Q = string;
                        jq4Var.F = true;
                        jq4Var.K = mr4Var;
                        lq4 lq4Var = mr4Var.w;
                        jq4Var.L = lq4Var;
                        Context context2 = lq4Var.b;
                        jq4Var.V = true;
                        if (lq4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = lq4Var.a;
                        }
                        if (activity2 != null) {
                            jq4Var.V = true;
                        }
                        g = mr4Var.a(jq4Var);
                        if (mr4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + jq4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!jq4Var.F) {
                        jq4Var.F = true;
                        jq4Var.K = mr4Var;
                        lq4 lq4Var2 = mr4Var.w;
                        jq4Var.L = lq4Var2;
                        Context context3 = lq4Var2.b;
                        jq4Var.V = true;
                        if (lq4Var2 == null) {
                            activity = null;
                        } else {
                            activity = lq4Var2.a;
                        }
                        if (activity != null) {
                            jq4Var.V = true;
                        }
                        g = mr4Var.g(jq4Var);
                        if (mr4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + jq4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    as4 as4Var = bs4.a;
                    bs4.b(new rr4(jq4Var, "Attempting to use <fragment> tag to add fragment " + jq4Var + " to container " + viewGroup));
                    bs4.a(jq4Var).getClass();
                    jq4Var.W = viewGroup;
                    g.j();
                    g.i();
                    okb.g(te4.y("Fragment ", attributeValue, " did not create a view."));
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
