package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class nu5 extends InputConnectionWrapper {
    public final pu5 a;

    public nu5(InputConnection inputConnection, pu5 pu5Var) {
        super(inputConnection, false);
        this.a = pu5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        kt4 kt4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            kt4Var = new kt4(new qu5(inputContentInfo), (byte) 6);
        }
        if (this.a.e(kt4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
