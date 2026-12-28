package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class b97 extends ne6 implements m87 {
    public static final Method X;
    public pp6 W;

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
    public final void c(j87 j87Var, n87 n87Var) {
        pp6 pp6Var = this.W;
        if (pp6Var != null) {
            pp6Var.c(j87Var, n87Var);
        }
    }

    @Override
    public final void k(j87 j87Var, n87 n87Var) {
        pp6 pp6Var = this.W;
        if (pp6Var != null) {
            pp6Var.k(j87Var, n87Var);
        }
    }

    @Override
    public final kv3 q(Context context, boolean z) {
        a97 a97Var = new a97(context, z);
        a97Var.setHoverListener(this);
        return a97Var;
    }
}
