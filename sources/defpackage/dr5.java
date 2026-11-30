package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class dr5 extends InputConnectionWrapper {
    public final fr5 a;

    public dr5(InputConnection inputConnection, fr5 fr5Var) {
        super(inputConnection, false);
        this.a = fr5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        hk4 hk4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            hk4Var = new hk4(new gr5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(hk4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
