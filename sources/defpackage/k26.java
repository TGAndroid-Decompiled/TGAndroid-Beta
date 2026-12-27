package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class k26 extends InputConnectionWrapper {
    public final m26 a;

    public k26(InputConnection inputConnection, m26 m26Var) {
        super(inputConnection, false);
        this.a = m26Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        hk3 hk3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            hk3Var = new hk3(new n26(inputContentInfo), (byte) 16);
        }
        if (this.a.b(hk3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
