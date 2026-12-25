package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class tf7 extends wk6 implements ef7 {
    public static final Method X;
    public m3a W;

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
    public final void G(bf7 bf7Var, ff7 ff7Var) {
        m3a m3aVar = this.W;
        if (m3aVar != null) {
            m3aVar.G(bf7Var, ff7Var);
        }
    }

    @Override
    public final void i(bf7 bf7Var, ff7 ff7Var) {
        m3a m3aVar = this.W;
        if (m3aVar != null) {
            m3aVar.i(bf7Var, ff7Var);
        }
    }

    @Override
    public final py3 p(Context context, boolean z) {
        sf7 sf7Var = new sf7(context, z);
        sf7Var.setHoverListener(this);
        return sf7Var;
    }
}
