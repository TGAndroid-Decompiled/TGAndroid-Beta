package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class fye {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, iu5 iu5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new gu5(inputConnection, iu5Var);
            }
            if (yw3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new hu5(inputConnection, iu5Var);
        }
        b8d.i("editorInfo must be non-null");
        return null;
    }
}
