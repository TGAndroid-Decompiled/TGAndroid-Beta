package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class tx4 implements LayoutInflater.Factory2 {
    public final dy4 a;

    public tx4(dy4 dy4Var) {
        this.a = dy4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        ax4 ax4Var;
        Activity activity;
        qy4 g;
        int i;
        Activity activity2;
        boolean equals = ex4.class.getName().equals(str);
        dy4 dy4Var = this.a;
        if (equals) {
            return new ex4(context, attributeSet, dy4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uh9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = ax4.class.isAssignableFrom(xx4.b(context.getClassLoader(), attributeValue));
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
                        ax4Var = dy4Var.C(resourceId);
                    } else {
                        ax4Var = null;
                    }
                    if (ax4Var == null && string != null) {
                        ax4Var = dy4Var.D(string);
                    }
                    if (ax4Var == null && i2 != -1) {
                        ax4Var = dy4Var.C(i2);
                    }
                    if (ax4Var == null) {
                        xx4 H = dy4Var.H();
                        context.getClassLoader();
                        ax4Var = H.a(attributeValue);
                        ax4Var.H = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        ax4Var.R = i;
                        ax4Var.S = i2;
                        ax4Var.T = string;
                        ax4Var.I = true;
                        ax4Var.N = dy4Var;
                        cx4 cx4Var = dy4Var.w;
                        ax4Var.O = cx4Var;
                        Context context2 = cx4Var.b;
                        ax4Var.Y = true;
                        if (cx4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = cx4Var.a;
                        }
                        if (activity2 != null) {
                            ax4Var.Y = true;
                        }
                        g = dy4Var.a(ax4Var);
                        if (dy4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + ax4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!ax4Var.I) {
                        ax4Var.I = true;
                        ax4Var.N = dy4Var;
                        cx4 cx4Var2 = dy4Var.w;
                        ax4Var.O = cx4Var2;
                        Context context3 = cx4Var2.b;
                        ax4Var.Y = true;
                        if (cx4Var2 == null) {
                            activity = null;
                        } else {
                            activity = cx4Var2.a;
                        }
                        if (activity != null) {
                            ax4Var.Y = true;
                        }
                        g = dy4Var.g(ax4Var);
                        if (dy4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + ax4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    ry4 ry4Var = sy4.a;
                    sy4.b(new iy4(ax4Var, "Attempting to use <fragment> tag to add fragment " + ax4Var + " to container " + viewGroup));
                    sy4.a(ax4Var).getClass();
                    ax4Var.Z = viewGroup;
                    g.j();
                    g.i();
                    wzb.b(ny6.m("Fragment ", attributeValue, " did not create a view."));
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
