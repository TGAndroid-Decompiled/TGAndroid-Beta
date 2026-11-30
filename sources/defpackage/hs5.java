package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class hs5 extends InputConnectionWrapper {
    public final js5 a;

    public hs5(InputConnection inputConnection, js5 js5Var) {
        super(inputConnection, false);
        this.a = js5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        bj4 bj4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            bj4Var = new bj4(new ks5(inputContentInfo), (byte) 8);
        }
        if (this.a.e(bj4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
