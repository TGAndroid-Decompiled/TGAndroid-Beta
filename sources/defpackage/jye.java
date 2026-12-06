package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class jye {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, pu5 pu5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new nu5(inputConnection, pu5Var);
            }
            if (cx3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new ou5(inputConnection, pu5Var);
        }
        i8d.i("editorInfo must be non-null");
        return null;
    }
}
