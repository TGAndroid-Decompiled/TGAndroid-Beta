package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class qve {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, gt5 gt5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new et5(inputConnection, gt5Var);
            }
            if (dw3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new ft5(inputConnection, gt5Var);
        }
        s5d.j("editorInfo must be non-null");
        return null;
    }
}
