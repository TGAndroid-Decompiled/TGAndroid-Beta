package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class h67 extends db6 implements s57 {
    public static final Method X;
    public tm6 W;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                X = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override
    public final void g(p57 p57Var, t57 t57Var) {
        tm6 tm6Var = this.W;
        if (tm6Var != null) {
            tm6Var.g(p57Var, t57Var);
        }
    }

    @Override
    public final void k(p57 p57Var, t57 t57Var) {
        tm6 tm6Var = this.W;
        if (tm6Var != null) {
            tm6Var.k(p57Var, t57Var);
        }
    }

    @Override
    public final vt3 q(Context context, boolean z) {
        g67 g67Var = new g67(context, z);
        g67Var.setHoverListener(this);
        return g67Var;
    }
}
