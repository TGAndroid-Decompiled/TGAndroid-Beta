package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class b47 extends v86 implements m37 {
    public static final Method U;
    public kp9 T;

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
    public final void C(j37 j37Var, n37 n37Var) {
        kp9 kp9Var = this.T;
        if (kp9Var != null) {
            kp9Var.C(j37Var, n37Var);
        }
    }

    @Override
    public final void k0(j37 j37Var, n37 n37Var) {
        kp9 kp9Var = this.T;
        if (kp9Var != null) {
            kp9Var.k0(j37Var, n37Var);
        }
    }

    @Override
    public final fs3 o(Context context, boolean z) {
        a47 a47Var = new a47(context, z);
        a47Var.setHoverListener(this);
        return a47Var;
    }
}
