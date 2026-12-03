package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class owe {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, zt5 zt5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new xt5(inputConnection, zt5Var);
            }
            if (ww3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new yt5(inputConnection, zt5Var);
        }
        g7d.j("editorInfo must be non-null");
        return null;
    }
}
