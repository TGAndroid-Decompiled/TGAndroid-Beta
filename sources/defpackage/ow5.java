package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class ow5 extends InputConnectionWrapper {
    public final qw5 a;

    public ow5(InputConnection inputConnection, qw5 qw5Var) {
        super(inputConnection, false);
        this.a = qw5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        xl4 xl4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            xl4Var = new xl4(new rw5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(xl4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
