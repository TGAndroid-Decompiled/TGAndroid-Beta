package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class et5 extends InputConnectionWrapper {
    public final gt5 a;

    public et5(InputConnection inputConnection, gt5 gt5Var) {
        super(inputConnection, false);
        this.a = gt5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        uh4 uh4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            uh4Var = new uh4(new ht5(inputContentInfo), (byte) 10);
        }
        if (this.a.b(uh4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
