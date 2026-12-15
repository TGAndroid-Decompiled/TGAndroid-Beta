package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class ut4 implements LayoutInflater.Factory2 {
    public final fu4 a;

    public ut4(fu4 fu4Var) {
        this.a = fu4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        bt4 bt4Var;
        Activity activity;
        su4 g;
        int i;
        Activity activity2;
        boolean equals = ft4.class.getName().equals(str);
        fu4 fu4Var = this.a;
        if (equals) {
            return new ft4(context, attributeSet, fu4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ta9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = bt4.class.isAssignableFrom(zt4.b(context.getClassLoader(), attributeValue));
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
                        bt4Var = fu4Var.C(resourceId);
                    } else {
                        bt4Var = null;
                    }
                    if (bt4Var == null && string != null) {
                        bt4Var = fu4Var.D(string);
                    }
                    if (bt4Var == null && i2 != -1) {
                        bt4Var = fu4Var.C(i2);
                    }
                    if (bt4Var == null) {
                        zt4 H = fu4Var.H();
                        context.getClassLoader();
                        bt4Var = H.a(attributeValue);
                        bt4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        bt4Var.O = i;
                        bt4Var.P = i2;
                        bt4Var.Q = string;
                        bt4Var.F = true;
                        bt4Var.K = fu4Var;
                        dt4 dt4Var = fu4Var.w;
                        bt4Var.L = dt4Var;
                        Context context2 = dt4Var.b;
                        bt4Var.V = true;
                        if (dt4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = dt4Var.a;
                        }
                        if (activity2 != null) {
                            bt4Var.V = true;
                        }
                        g = fu4Var.a(bt4Var);
                        if (fu4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + bt4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!bt4Var.F) {
                        bt4Var.F = true;
                        bt4Var.K = fu4Var;
                        dt4 dt4Var2 = fu4Var.w;
                        bt4Var.L = dt4Var2;
                        Context context3 = dt4Var2.b;
                        bt4Var.V = true;
                        if (dt4Var2 == null) {
                            activity = null;
                        } else {
                            activity = dt4Var2.a;
                        }
                        if (activity != null) {
                            bt4Var.V = true;
                        }
                        g = fu4Var.g(bt4Var);
                        if (fu4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + bt4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    tu4 tu4Var = uu4.a;
                    uu4.b(new ku4(bt4Var, "Attempting to use <fragment> tag to add fragment " + bt4Var + " to container " + viewGroup));
                    uu4.a(bt4Var).getClass();
                    bt4Var.W = viewGroup;
                    g.j();
                    g.i();
                    irb.b(go4.x("Fragment ", attributeValue, " did not create a view."));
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
