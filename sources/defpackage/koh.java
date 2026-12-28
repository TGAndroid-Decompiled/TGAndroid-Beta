package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class koh {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, ww5 ww5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new uw5(inputConnection, ww5Var);
            }
            if (oy3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new vw5(inputConnection, ww5Var);
        }
        i1g.h("editorInfo must be non-null");
        return null;
    }
}
