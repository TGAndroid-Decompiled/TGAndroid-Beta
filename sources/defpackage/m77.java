package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class m77 extends gc6 implements x67 {
    public static final Method U;
    public mhd T;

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
    public final void e(u67 u67Var, y67 y67Var) {
        mhd mhdVar = this.T;
        if (mhdVar != null) {
            mhdVar.e(u67Var, y67Var);
        }
    }

    @Override
    public final void n(u67 u67Var, y67 y67Var) {
        mhd mhdVar = this.T;
        if (mhdVar != null) {
            mhdVar.n(u67Var, y67Var);
        }
    }

    @Override
    public final cu3 q(Context context, boolean z) {
        l77 l77Var = new l77(context, z);
        l77Var.setHoverListener(this);
        return l77Var;
    }
}
