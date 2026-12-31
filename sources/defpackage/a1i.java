package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class a1i {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, ot5 ot5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new mt5(inputConnection, ot5Var);
            }
            if (yw3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new nt5(inputConnection, ot5Var);
        }
        scg.i("editorInfo must be non-null");
        return null;
    }
}
