package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class d57 extends y96 implements o47 {
    public static final Method U;
    public rq9 T;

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
    public final void B(l47 l47Var, p47 p47Var) {
        rq9 rq9Var = this.T;
        if (rq9Var != null) {
            rq9Var.B(l47Var, p47Var);
        }
    }

    @Override
    public final void f0(l47 l47Var, p47 p47Var) {
        rq9 rq9Var = this.T;
        if (rq9Var != null) {
            rq9Var.f0(l47Var, p47Var);
        }
    }

    @Override
    public final is3 o(Context context, boolean z) {
        c57 c57Var = new c57(context, z);
        c57Var.setHoverListener(this);
        return c57Var;
    }
}
