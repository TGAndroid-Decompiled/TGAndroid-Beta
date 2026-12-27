package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class lxg {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, m26 m26Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new k26(inputConnection, m26Var);
            }
            if (q14.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new l26(inputConnection, m26Var);
        }
        yaf.i("editorInfo must be non-null");
        return null;
    }
}
