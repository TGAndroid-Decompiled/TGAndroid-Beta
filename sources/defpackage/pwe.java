package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
public abstract class pwe {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, au5 au5Var) {
        if (editorInfo != null) {
            if (Build.VERSION.SDK_INT >= 25) {
                return new yt5(inputConnection, au5Var);
            }
            if (ww3.a(editorInfo).length == 0) {
                return inputConnection;
            }
            return new zt5(inputConnection, au5Var);
        }
        h7d.j("editorInfo must be non-null");
        return null;
    }
}
