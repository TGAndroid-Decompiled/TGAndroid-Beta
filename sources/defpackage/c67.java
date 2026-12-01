package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class c67 extends wa6 implements n57 {
    public static final Method U;
    public tr9 T;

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
    public final void g(k57 k57Var, o57 o57Var) {
        tr9 tr9Var = this.T;
        if (tr9Var != null) {
            tr9Var.g(k57Var, o57Var);
        }
    }

    @Override
    public final void o(k57 k57Var, o57 o57Var) {
        tr9 tr9Var = this.T;
        if (tr9Var != null) {
            tr9Var.o(k57Var, o57Var);
        }
    }

    @Override
    public final dt3 q(Context context, boolean z) {
        b67 b67Var = new b67(context, z);
        b67Var.setHoverListener(this);
        return b67Var;
    }
}
