package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class ry4 implements LayoutInflater.Factory2 {
    public final bz4 a;

    public ry4(bz4 bz4Var) {
        this.a = bz4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        yx4 yx4Var;
        Activity activity;
        oz4 g;
        int i;
        Activity activity2;
        boolean equals = cy4.class.getName().equals(str);
        bz4 bz4Var = this.a;
        if (equals) {
            return new cy4(context, attributeSet, bz4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jj9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = yx4.class.isAssignableFrom(vy4.b(context.getClassLoader(), attributeValue));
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
                        yx4Var = bz4Var.C(resourceId);
                    } else {
                        yx4Var = null;
                    }
                    if (yx4Var == null && string != null) {
                        yx4Var = bz4Var.D(string);
                    }
                    if (yx4Var == null && i2 != -1) {
                        yx4Var = bz4Var.C(i2);
                    }
                    if (yx4Var == null) {
                        vy4 H = bz4Var.H();
                        context.getClassLoader();
                        yx4Var = H.a(attributeValue);
                        yx4Var.H = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        yx4Var.R = i;
                        yx4Var.S = i2;
                        yx4Var.T = string;
                        yx4Var.I = true;
                        yx4Var.N = bz4Var;
                        ay4 ay4Var = bz4Var.w;
                        yx4Var.O = ay4Var;
                        Context context2 = ay4Var.b;
                        yx4Var.Y = true;
                        if (ay4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = ay4Var.a;
                        }
                        if (activity2 != null) {
                            yx4Var.Y = true;
                        }
                        g = bz4Var.a(yx4Var);
                        if (bz4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + yx4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!yx4Var.I) {
                        yx4Var.I = true;
                        yx4Var.N = bz4Var;
                        ay4 ay4Var2 = bz4Var.w;
                        yx4Var.O = ay4Var2;
                        Context context3 = ay4Var2.b;
                        yx4Var.Y = true;
                        if (ay4Var2 == null) {
                            activity = null;
                        } else {
                            activity = ay4Var2.a;
                        }
                        if (activity != null) {
                            yx4Var.Y = true;
                        }
                        g = bz4Var.g(yx4Var);
                        if (bz4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + yx4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    pz4 pz4Var = qz4.a;
                    qz4.b(new gz4(yx4Var, "Attempting to use <fragment> tag to add fragment " + yx4Var + " to container " + viewGroup));
                    qz4.a(yx4Var).getClass();
                    yx4Var.Z = viewGroup;
                    g.j();
                    g.i();
                    dld.b(qz6.n("Fragment ", attributeValue, " did not create a view."));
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
