package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class bsh {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, yw5 yw5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new ww5(inputConnection, yw5Var);
            }
            if (py3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new xw5(inputConnection, yw5Var);
        }
        i3g.j("editorInfo must be non-null");
        return null;
    }
}
