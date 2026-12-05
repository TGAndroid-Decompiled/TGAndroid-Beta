package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class gu5 extends InputConnectionWrapper {
    public final iu5 a;

    public gu5(InputConnection inputConnection, iu5 iu5Var) {
        super(inputConnection, false);
        this.a = iu5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        yi4 yi4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            yi4Var = new yi4(new ju5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(yi4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
