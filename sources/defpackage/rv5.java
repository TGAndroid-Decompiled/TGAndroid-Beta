package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class rv5 extends InputConnectionWrapper {
    public final tv5 a;

    public rv5(InputConnection inputConnection, tv5 tv5Var) {
        super(inputConnection, false);
        this.a = tv5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        wr3 wr3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            wr3Var = new wr3(new uv5(inputContentInfo), (byte) 11);
        }
        if (this.a.e(wr3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
