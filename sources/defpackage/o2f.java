package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class o2f implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public o2f(Object obj, byte b) {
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
                q2f q2fVar = (q2f) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                q2fVar.K0();
                return true;
            case 1:
                j7f j7fVar = (j7f) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    nm.x1(j7fVar.O);
                }
                return false;
            case 2:
                xqf xqfVar = (xqf) obj;
                if (i != 3) {
                    return false;
                }
                nm.x1(xqfVar.b);
                return true;
            case 3:
                nrf nrfVar = (nrf) obj;
                if (i == 6) {
                    v61 v61Var = nrfVar.h0;
                    if (v61Var.h0) {
                        v61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 4:
                dsf dsfVar = (dsf) obj;
                if (i != 6) {
                    return false;
                }
                dsfVar.w0();
                return true;
            default:
                psf psfVar = (psf) obj;
                EditText editText = psfVar.a;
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
                if (!lowerCase.isEmpty() && psfVar.b()) {
                    psfVar.setError(false);
                    psfVar.a();
                    Runnable runnable = psfVar.r;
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
                    psfVar.setError(false);
                    psfVar.a();
                    Runnable runnable2 = psfVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                psfVar.setError(true);
                return true;
        }
    }
}
