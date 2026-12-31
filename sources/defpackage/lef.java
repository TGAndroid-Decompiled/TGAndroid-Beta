package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class lef implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public lef(Object obj, byte b) {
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
                nef nefVar = (nef) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                nefVar.K0();
                return true;
            case 1:
                ejf ejfVar = (ejf) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(ejfVar.O);
                }
                return false;
            case 2:
                o2g o2gVar = (o2g) obj;
                if (i != 3) {
                    return false;
                }
                pm.x1(o2gVar.b);
                return true;
            case 3:
                e3g e3gVar = (e3g) obj;
                if (i == 6) {
                    k61 k61Var = e3gVar.h0;
                    if (k61Var.h0) {
                        k61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 4:
                t3g t3gVar = (t3g) obj;
                if (i != 6) {
                    return false;
                }
                t3gVar.v0();
                return true;
            default:
                d4g d4gVar = (d4g) obj;
                EditText editText = d4gVar.a;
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
                if (!lowerCase.isEmpty() && d4gVar.b()) {
                    d4gVar.setError(false);
                    d4gVar.a();
                    Runnable runnable = d4gVar.r;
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
                    d4gVar.setError(false);
                    d4gVar.a();
                    Runnable runnable2 = d4gVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                d4gVar.setError(true);
                return true;
        }
    }
}
