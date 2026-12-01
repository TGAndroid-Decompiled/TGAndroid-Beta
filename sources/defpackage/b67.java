package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class b67 extends wa6 implements m57 {
    public static final Method U;
    public vr9 T;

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
    public final void g(j57 j57Var, n57 n57Var) {
        vr9 vr9Var = this.T;
        if (vr9Var != null) {
            vr9Var.g(j57Var, n57Var);
        }
    }

    @Override
    public final void o(j57 j57Var, n57 n57Var) {
        vr9 vr9Var = this.T;
        if (vr9Var != null) {
            vr9Var.o(j57Var, n57Var);
        }
    }

    @Override
    public final ct3 q(Context context, boolean z) {
        a67 a67Var = new a67(context, z);
        a67Var.setHoverListener(this);
        return a67Var;
    }
}
