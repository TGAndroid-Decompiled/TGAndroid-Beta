package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class e87 extends kd6 implements p77 {
    public static final Method U;
    public ou9 T;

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
    public final void g(m77 m77Var, q77 q77Var) {
        ou9 ou9Var = this.T;
        if (ou9Var != null) {
            ou9Var.g(m77Var, q77Var);
        }
    }

    @Override
    public final void p(m77 m77Var, q77 q77Var) {
        ou9 ou9Var = this.T;
        if (ou9Var != null) {
            ou9Var.p(m77Var, q77Var);
        }
    }

    @Override
    public final eu3 q(Context context, boolean z) {
        d87 d87Var = new d87(context, z);
        d87Var.setHoverListener(this);
        return d87Var;
    }
}
