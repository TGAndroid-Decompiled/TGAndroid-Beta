package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class s26 extends InputConnectionWrapper {
    public final u26 a;

    public s26(InputConnection inputConnection, u26 u26Var) {
        super(inputConnection, false);
        this.a = u26Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        oo4 oo4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            oo4Var = new oo4(new v26(inputContentInfo), (byte) 10);
        }
        if (this.a.b(oo4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
