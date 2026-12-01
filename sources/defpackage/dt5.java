package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class dt5 extends InputConnectionWrapper {
    public final ft5 a;

    public dt5(InputConnection inputConnection, ft5 ft5Var) {
        super(inputConnection, false);
        this.a = ft5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        th4 th4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            th4Var = new th4(new gt5(inputContentInfo), (byte) 10);
        }
        if (this.a.b(th4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
