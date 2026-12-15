package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class qw5 extends InputConnectionWrapper {
    public final sw5 a;

    public qw5(InputConnection inputConnection, sw5 sw5Var) {
        super(inputConnection, false);
        this.a = sw5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        xl4 xl4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            xl4Var = new xl4(new tw5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(xl4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
