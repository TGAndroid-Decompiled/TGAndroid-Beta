package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class j4f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, cx5 cx5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new ax5(inputConnection, cx5Var);
            }
            if (wx3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new bx5(inputConnection, cx5Var);
        }
        hed.f("editorInfo must be non-null");
        return null;
    }
}
