package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class ax5 extends InputConnectionWrapper {
    public final cx5 a;

    public ax5(InputConnection inputConnection, cx5 cx5Var) {
        super(inputConnection, false);
        this.a = cx5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        pr4 pr4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            pr4Var = new pr4(new dx5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(pr4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
