package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class v47 extends q96 implements g47 {
    public static final Method U;
    public tp9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override
    public final void B(d47 d47Var, h47 h47Var) {
        tp9 tp9Var = this.T;
        if (tp9Var != null) {
            tp9Var.B(d47Var, h47Var);
        }
    }

    @Override
    public final void f0(d47 d47Var, h47 h47Var) {
        tp9 tp9Var = this.T;
        if (tp9Var != null) {
            tp9Var.f0(d47Var, h47Var);
        }
    }

    @Override
    public final dt3 o(Context context, boolean z) {
        u47 u47Var = new u47(context, z);
        u47Var.setHoverListener(this);
        return u47Var;
    }
}
