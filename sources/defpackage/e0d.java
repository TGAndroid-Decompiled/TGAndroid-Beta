package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class e0d implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public e0d(Object obj, byte b) {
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
                k0d k0dVar = (k0d) obj;
                if (i == 6) {
                    a61 a61Var = k0dVar.e0;
                    if (a61Var.e0) {
                        a61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 1:
                z0d z0dVar = (z0d) obj;
                if (i != 6) {
                    return false;
                }
                z0dVar.n0();
                return true;
            default:
                l1d l1dVar = (l1d) obj;
                EditText editText = l1dVar.a;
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
                if (!lowerCase.isEmpty() && l1dVar.b()) {
                    l1dVar.setError(false);
                    l1dVar.a();
                    Runnable runnable = l1dVar.r;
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
                    l1dVar.setError(false);
                    l1dVar.a();
                    Runnable runnable2 = l1dVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                l1dVar.setError(true);
                return true;
        }
    }
}
