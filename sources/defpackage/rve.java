package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class rve {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, ft5 ft5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new dt5(inputConnection, ft5Var);
            }
            if (cw3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new et5(inputConnection, ft5Var);
        }
        u5d.j("editorInfo must be non-null");
        return null;
    }
}
