package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class u67 extends pb6 implements f67 {
    public static final Method U;
    public ks9 T;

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
    public final void g(c67 c67Var, g67 g67Var) {
        ks9 ks9Var = this.T;
        if (ks9Var != null) {
            ks9Var.g(c67Var, g67Var);
        }
    }

    @Override
    public final void o(c67 c67Var, g67 g67Var) {
        ks9 ks9Var = this.T;
        if (ks9Var != null) {
            ks9Var.o(c67Var, g67Var);
        }
    }

    @Override
    public final wt3 q(Context context, boolean z) {
        t67 t67Var = new t67(context, z);
        t67Var.setHoverListener(this);
        return t67Var;
    }
}
