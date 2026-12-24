package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class ig7 extends yk6 implements tf7 {
    public static final Method X;
    public n4a W;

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
    public final void G(qf7 qf7Var, uf7 uf7Var) {
        n4a n4aVar = this.W;
        if (n4aVar != null) {
            n4aVar.G(qf7Var, uf7Var);
        }
    }

    @Override
    public final void i(qf7 qf7Var, uf7 uf7Var) {
        n4a n4aVar = this.W;
        if (n4aVar != null) {
            n4aVar.i(qf7Var, uf7Var);
        }
    }

    @Override
    public final ry3 p(Context context, boolean z) {
        hg7 hg7Var = new hg7(context, z);
        hg7Var.setHoverListener(this);
        return hg7Var;
    }
}
