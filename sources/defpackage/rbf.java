package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class rbf {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, n16 n16Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new l16(inputConnection, n16Var);
            }
            if (o04.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new m16(inputConnection, n16Var);
        }
        ild.c("editorInfo must be non-null");
        return null;
    }
}
