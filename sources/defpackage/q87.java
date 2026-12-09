package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class q87 extends ld6 implements b87 {
    public static final Method U;
    public fid T;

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
    public final void e(y77 y77Var, c87 c87Var) {
        fid fidVar = this.T;
        if (fidVar != null) {
            fidVar.e(y77Var, c87Var);
        }
    }

    @Override
    public final gu3 p(Context context, boolean z) {
        p87 p87Var = new p87(context, z);
        p87Var.setHoverListener(this);
        return p87Var;
    }

    @Override
    public final void q(y77 y77Var, c87 c87Var) {
        fid fidVar = this.T;
        if (fidVar != null) {
            fidVar.q(y77Var, c87Var);
        }
    }
}
