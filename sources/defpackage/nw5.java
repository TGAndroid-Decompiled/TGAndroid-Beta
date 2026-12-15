package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class nw5 extends InputConnectionWrapper {
    public final pw5 a;

    public nw5(InputConnection inputConnection, pw5 pw5Var) {
        super(inputConnection, false);
        this.a = pw5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        wl4 wl4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            wl4Var = new wl4(new qw5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(wl4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
