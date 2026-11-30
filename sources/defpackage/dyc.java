package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class dyc implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public dyc(Object obj, byte b) {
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
                kyc kycVar = (kyc) obj;
                if (i == 6) {
                    d51 d51Var = kycVar.e0;
                    if (d51Var.e0) {
                        d51Var.performClick();
                        return true;
                    }
                }
                return false;
            case 1:
                azc azcVar = (azc) obj;
                if (i != 6) {
                    return false;
                }
                azcVar.m0();
                return true;
            default:
                mzc mzcVar = (mzc) obj;
                EditText editText = mzcVar.a;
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
                if (!lowerCase.isEmpty() && mzcVar.b()) {
                    mzcVar.setError(false);
                    mzcVar.a();
                    Runnable runnable = mzcVar.r;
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
                    mzcVar.setError(false);
                    mzcVar.a();
                    Runnable runnable2 = mzcVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                mzcVar.setError(true);
                return true;
        }
    }
}
