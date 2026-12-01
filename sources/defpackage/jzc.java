package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class jzc implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public jzc(Object obj, byte b) {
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
                pzc pzcVar = (pzc) obj;
                if (i == 6) {
                    o51 o51Var = pzcVar.e0;
                    if (o51Var.e0) {
                        o51Var.performClick();
                        return true;
                    }
                }
                return false;
            case 1:
                e0d e0dVar = (e0d) obj;
                if (i != 6) {
                    return false;
                }
                e0dVar.n0();
                return true;
            default:
                q0d q0dVar = (q0d) obj;
                EditText editText = q0dVar.a;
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
                if (!lowerCase.isEmpty() && q0dVar.b()) {
                    q0dVar.setError(false);
                    q0dVar.a();
                    Runnable runnable = q0dVar.r;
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
                    q0dVar.setError(false);
                    q0dVar.a();
                    Runnable runnable2 = q0dVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                q0dVar.setError(true);
                return true;
        }
    }
}
