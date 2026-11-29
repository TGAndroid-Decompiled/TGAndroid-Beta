package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class dte {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, bs5 bs5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new zr5(inputConnection, bs5Var);
            }
            if (yv3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new as5(inputConnection, bs5Var);
        }
        w3d.j("editorInfo must be non-null");
        return null;
    }
}
