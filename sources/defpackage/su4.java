package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class su4 implements LayoutInflater.Factory2 {
    public final cv4 a;

    public su4(cv4 cv4Var) {
        this.a = cv4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        au4 au4Var;
        Activity activity;
        pv4 g;
        int i;
        Activity activity2;
        boolean equals = eu4.class.getName().equals(str);
        cv4 cv4Var = this.a;
        if (equals) {
            return new eu4(context, attributeSet, cv4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bc9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = au4.class.isAssignableFrom(wu4.b(context.getClassLoader(), attributeValue));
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
                        au4Var = cv4Var.C(resourceId);
                    } else {
                        au4Var = null;
                    }
                    if (au4Var == null && string != null) {
                        au4Var = cv4Var.D(string);
                    }
                    if (au4Var == null && i2 != -1) {
                        au4Var = cv4Var.C(i2);
                    }
                    if (au4Var == null) {
                        wu4 H = cv4Var.H();
                        context.getClassLoader();
                        au4Var = H.a(attributeValue);
                        au4Var.H = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        au4Var.R = i;
                        au4Var.S = i2;
                        au4Var.T = string;
                        au4Var.I = true;
                        au4Var.N = cv4Var;
                        cu4 cu4Var = cv4Var.w;
                        au4Var.O = cu4Var;
                        Context context2 = cu4Var.b;
                        au4Var.Y = true;
                        if (cu4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = cu4Var.a;
                        }
                        if (activity2 != null) {
                            au4Var.Y = true;
                        }
                        g = cv4Var.a(au4Var);
                        if (cv4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + au4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!au4Var.I) {
                        au4Var.I = true;
                        au4Var.N = cv4Var;
                        cu4 cu4Var2 = cv4Var.w;
                        au4Var.O = cu4Var2;
                        Context context3 = cu4Var2.b;
                        au4Var.Y = true;
                        if (cu4Var2 == null) {
                            activity = null;
                        } else {
                            activity = cu4Var2.a;
                        }
                        if (activity != null) {
                            au4Var.Y = true;
                        }
                        g = cv4Var.g(au4Var);
                        if (cv4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + au4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    qv4 qv4Var = rv4.a;
                    rv4.b(new hv4(au4Var, "Attempting to use <fragment> tag to add fragment " + au4Var + " to container " + viewGroup));
                    rv4.a(au4Var).getClass();
                    au4Var.Z = viewGroup;
                    g.j();
                    g.i();
                    rfe.b(zt6.o("Fragment ", attributeValue, " did not create a view."));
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
