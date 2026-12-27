package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class vbe implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public vbe(Object obj, byte b) {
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
                ybe ybeVar = (ybe) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                ybeVar.K0();
                return true;
            case 1:
                wge wgeVar = (wge) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(wgeVar.O);
                }
                return false;
            case 2:
                k0f k0fVar = (k0f) obj;
                if (i != 3) {
                    return false;
                }
                an.x1(k0fVar.b);
                return true;
            case 3:
                c1f c1fVar = (c1f) obj;
                if (i == 6) {
                    z71 z71Var = c1fVar.h0;
                    if (z71Var.h0) {
                        z71Var.performClick();
                        return true;
                    }
                }
                return false;
            case 4:
                r1f r1fVar = (r1f) obj;
                if (i != 6) {
                    return false;
                }
                r1fVar.w0();
                return true;
            default:
                e2f e2fVar = (e2f) obj;
                EditText editText = e2fVar.a;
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
                if (!lowerCase.isEmpty() && e2fVar.b()) {
                    e2fVar.setError(false);
                    e2fVar.a();
                    Runnable runnable = e2fVar.r;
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
                    e2fVar.setError(false);
                    e2fVar.a();
                    Runnable runnable2 = e2fVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                e2fVar.setError(true);
                return true;
        }
    }
}
