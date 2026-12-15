package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class p0f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, nw5 nw5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new lw5(inputConnection, nw5Var);
            }
            if (sx3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new mw5(inputConnection, nw5Var);
        }
        oad.f("editorInfo must be non-null");
        return null;
    }
}
