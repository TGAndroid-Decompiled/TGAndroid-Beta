package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class ve7 extends pj6 implements ge7 {
    public static final Method X;
    public y2a W;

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
    public final void G(de7 de7Var, he7 he7Var) {
        y2a y2aVar = this.W;
        if (y2aVar != null) {
            y2aVar.G(de7Var, he7Var);
        }
    }

    @Override
    public final void o(de7 de7Var, he7 he7Var) {
        y2a y2aVar = this.W;
        if (y2aVar != null) {
            y2aVar.o(de7Var, he7Var);
        }
    }

    @Override
    public final jx3 p(Context context, boolean z) {
        ue7 ue7Var = new ue7(context, z);
        ue7Var.setHoverListener(this);
        return ue7Var;
    }
}
