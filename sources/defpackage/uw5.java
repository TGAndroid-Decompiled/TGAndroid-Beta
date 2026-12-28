package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class uw5 extends InputConnectionWrapper {
    public final ww5 a;

    public uw5(InputConnection inputConnection, ww5 ww5Var) {
        super(inputConnection, false);
        this.a = ww5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        mk4 mk4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            mk4Var = new mk4(new xw5(inputContentInfo));
        }
        if (this.a.b(mk4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
