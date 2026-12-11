package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class qv5 extends InputConnectionWrapper {
    public final sv5 a;

    public qv5(InputConnection inputConnection, sv5 sv5Var) {
        super(inputConnection, false);
        this.a = sv5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        dd3 dd3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            dd3Var = new dd3(new tv5(inputContentInfo), (byte) 14);
        }
        if (this.a.e(dd3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
