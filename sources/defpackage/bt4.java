package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class bt4 implements LayoutInflater.Factory2 {
    public final lt4 a;

    public bt4(lt4 lt4Var) {
        this.a = lt4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        is4 is4Var;
        Activity activity;
        yt4 g;
        int i;
        Activity activity2;
        boolean equals = ms4.class.getName().equals(str);
        lt4 lt4Var = this.a;
        if (equals) {
            return new ms4(context, attributeSet, lt4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n89.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = is4.class.isAssignableFrom(ft4.b(context.getClassLoader(), attributeValue));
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
                        is4Var = lt4Var.C(resourceId);
                    } else {
                        is4Var = null;
                    }
                    if (is4Var == null && string != null) {
                        is4Var = lt4Var.D(string);
                    }
                    if (is4Var == null && i2 != -1) {
                        is4Var = lt4Var.C(i2);
                    }
                    if (is4Var == null) {
                        ft4 H = lt4Var.H();
                        context.getClassLoader();
                        is4Var = H.a(attributeValue);
                        is4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        is4Var.O = i;
                        is4Var.P = i2;
                        is4Var.Q = string;
                        is4Var.F = true;
                        is4Var.K = lt4Var;
                        ks4 ks4Var = lt4Var.w;
                        is4Var.L = ks4Var;
                        Context context2 = ks4Var.b;
                        is4Var.V = true;
                        if (ks4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = ks4Var.a;
                        }
                        if (activity2 != null) {
                            is4Var.V = true;
                        }
                        g = lt4Var.a(is4Var);
                        if (lt4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + is4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!is4Var.F) {
                        is4Var.F = true;
                        is4Var.K = lt4Var;
                        ks4 ks4Var2 = lt4Var.w;
                        is4Var.L = ks4Var2;
                        Context context3 = ks4Var2.b;
                        is4Var.V = true;
                        if (ks4Var2 == null) {
                            activity = null;
                        } else {
                            activity = ks4Var2.a;
                        }
                        if (activity != null) {
                            is4Var.V = true;
                        }
                        g = lt4Var.g(is4Var);
                        if (lt4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + is4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    zt4 zt4Var = au4.a;
                    au4.b(new qt4(is4Var, "Attempting to use <fragment> tag to add fragment " + is4Var + " to container " + viewGroup));
                    au4.a(is4Var).getClass();
                    is4Var.W = viewGroup;
                    g.j();
                    g.i();
                    xob.c(wx6.o("Fragment ", attributeValue, " did not create a view."));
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
