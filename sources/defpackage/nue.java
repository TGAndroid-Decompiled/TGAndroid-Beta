package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class nue {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, js5 js5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new hs5(inputConnection, js5Var);
            }
            if (fv3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new is5(inputConnection, js5Var);
        }
        p4d.j("editorInfo must be non-null");
        return null;
    }
}
