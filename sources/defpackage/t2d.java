package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class t2d implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public t2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a3d a3dVar = (a3d) obj;
                if (i == 6) {
                    l61 l61Var = a3dVar.e0;
                    if (l61Var.e0) {
                        l61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 1:
                q3d q3dVar = (q3d) obj;
                if (i != 6) {
                    return false;
                }
                q3dVar.n0();
                return true;
            default:
                d4d d4dVar = (d4d) obj;
                EditText editText = d4dVar.a;
                if (keyEvent != null && (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160)) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 5 && !z) {
                    return false;
                }
                if (keyEvent != null && (keyEvent.getAction() != 1 || keyEvent.isCanceled())) {
                    return true;
                }
                String lowerCase = editText.getText().toString().trim().toLowerCase();
                if (!lowerCase.isEmpty() && d4dVar.b()) {
                    d4dVar.setError(false);
                    d4dVar.a();
                    Runnable runnable = d4dVar.r;
                    if (runnable == null) {
                        return true;
                    }
                    editText.post(runnable);
                    return true;
                }
                String str = null;
                if (!lowerCase.isEmpty()) {
                    String[] mnemonicWordlist = WalletEngine2.getMnemonicWordlist();
                    int length = mnemonicWordlist.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            String str2 = mnemonicWordlist[i2];
                            if (str2.startsWith(lowerCase)) {
                                str = str2;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                if (str != null) {
                    editText.setText(str);
                    editText.setSelection(str.length());
                    d4dVar.setError(false);
                    d4dVar.a();
                    Runnable runnable2 = d4dVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                d4dVar.setError(true);
                return true;
        }
    }
}
