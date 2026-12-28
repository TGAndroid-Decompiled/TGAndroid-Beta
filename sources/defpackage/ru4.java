package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class ru4 implements LayoutInflater.Factory2 {
    public final bv4 a;

    public ru4(bv4 bv4Var) {
        this.a = bv4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        zt4 zt4Var;
        Activity activity;
        ov4 g;
        int i;
        Activity activity2;
        boolean equals = du4.class.getName().equals(str);
        bv4 bv4Var = this.a;
        if (equals) {
            return new du4(context, attributeSet, bv4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ia9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = zt4.class.isAssignableFrom(vu4.b(context.getClassLoader(), attributeValue));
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
                        zt4Var = bv4Var.C(resourceId);
                    } else {
                        zt4Var = null;
                    }
                    if (zt4Var == null && string != null) {
                        zt4Var = bv4Var.D(string);
                    }
                    if (zt4Var == null && i2 != -1) {
                        zt4Var = bv4Var.C(i2);
                    }
                    if (zt4Var == null) {
                        vu4 H = bv4Var.H();
                        context.getClassLoader();
                        zt4Var = H.a(attributeValue);
                        zt4Var.H = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        zt4Var.R = i;
                        zt4Var.S = i2;
                        zt4Var.T = string;
                        zt4Var.I = true;
                        zt4Var.N = bv4Var;
                        bu4 bu4Var = bv4Var.w;
                        zt4Var.O = bu4Var;
                        Context context2 = bu4Var.b;
                        zt4Var.Y = true;
                        if (bu4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = bu4Var.a;
                        }
                        if (activity2 != null) {
                            zt4Var.Y = true;
                        }
                        g = bv4Var.a(zt4Var);
                        if (bv4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + zt4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!zt4Var.I) {
                        zt4Var.I = true;
                        zt4Var.N = bv4Var;
                        bu4 bu4Var2 = bv4Var.w;
                        zt4Var.O = bu4Var2;
                        Context context3 = bu4Var2.b;
                        zt4Var.Y = true;
                        if (bu4Var2 == null) {
                            activity = null;
                        } else {
                            activity = bu4Var2.a;
                        }
                        if (activity != null) {
                            zt4Var.Y = true;
                        }
                        g = bv4Var.g(zt4Var);
                        if (bv4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + zt4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    pv4 pv4Var = qv4.a;
                    qv4.b(new gv4(zt4Var, "Attempting to use <fragment> tag to add fragment " + zt4Var + " to container " + viewGroup));
                    qv4.a(zt4Var).getClass();
                    zt4Var.Z = viewGroup;
                    g.j();
                    g.i();
                    vce.b(ss6.o("Fragment ", attributeValue, " did not create a view."));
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
