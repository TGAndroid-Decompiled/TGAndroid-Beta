package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class eze {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, tv5 tv5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new rv5(inputConnection, tv5Var);
            }
            if (gx3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new sv5(inputConnection, tv5Var);
        }
        c9d.i("editorInfo must be non-null");
        return null;
    }
}
