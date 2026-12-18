package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class l16 extends InputConnectionWrapper {
    public final n16 a;

    public l16(InputConnection inputConnection, n16 n16Var) {
        super(inputConnection, false);
        this.a = n16Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        kn4 kn4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            kn4Var = new kn4(new o16(inputContentInfo));
        }
        if (this.a.b(kn4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
