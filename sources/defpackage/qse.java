package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class qse {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, fr5 fr5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new dr5(inputConnection, fr5Var);
            }
            if (cv3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new er5(inputConnection, fr5Var);
        }
        m6d.h("editorInfo must be non-null");
        return null;
    }
}
