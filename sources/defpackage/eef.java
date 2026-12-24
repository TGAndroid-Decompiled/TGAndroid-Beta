package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class eef {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, u26 u26Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new s26(inputConnection, u26Var);
            }
            if (v14.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new t26(inputConnection, u26Var);
        }
        uod.j("editorInfo must be non-null");
        return null;
    }
}
