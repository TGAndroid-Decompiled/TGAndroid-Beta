package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class mt5 extends InputConnectionWrapper {
    public final ot5 a;

    public mt5(InputConnection inputConnection, ot5 ot5Var) {
        super(inputConnection, false);
        this.a = ot5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        lh3 lh3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            lh3Var = new lh3(new pt5(inputContentInfo), (byte) 13);
        }
        if (this.a.b(lh3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
