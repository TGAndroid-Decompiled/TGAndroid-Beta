package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class b1f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, qw5 qw5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new ow5(inputConnection, qw5Var);
            }
            if (vx3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new pw5(inputConnection, qw5Var);
        }
        zad.f("editorInfo must be non-null");
        return null;
    }
}
