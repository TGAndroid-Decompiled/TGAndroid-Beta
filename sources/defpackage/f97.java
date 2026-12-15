package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class f97 extends le6 implements q87 {
    public static final Method U;
    public bw9 T;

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
    public final void j(n87 n87Var, r87 r87Var) {
        bw9 bw9Var = this.T;
        if (bw9Var != null) {
            bw9Var.j(n87Var, r87Var);
        }
    }

    @Override
    public final vu3 p(Context context, boolean z) {
        e97 e97Var = new e97(context, z);
        e97Var.setHoverListener(this);
        return e97Var;
    }

    @Override
    public final void t(n87 n87Var, r87 r87Var) {
        bw9 bw9Var = this.T;
        if (bw9Var != null) {
            bw9Var.t(n87Var, r87Var);
        }
    }
}
