package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class d1f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, sw5 sw5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new qw5(inputConnection, sw5Var);
            }
            if (vx3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new rw5(inputConnection, sw5Var);
        }
        bbd.f("editorInfo must be non-null");
        return null;
    }
}
