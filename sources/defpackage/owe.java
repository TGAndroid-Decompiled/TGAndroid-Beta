package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class owe {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, bu5 bu5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new zt5(inputConnection, bu5Var);
            }
            if (xw3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new au5(inputConnection, bu5Var);
        }
        h7d.j("editorInfo must be non-null");
        return null;
    }
}
