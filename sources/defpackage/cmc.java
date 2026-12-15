package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class cmc implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public cmc(Object obj, byte b) {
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
                dmc dmcVar = (dmc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(dmcVar.L);
                }
                return false;
            case 1:
                c4d c4dVar = (c4d) obj;
                if (i != 3) {
                    return false;
                }
                bm.w1(c4dVar.b);
                return true;
            case 2:
                t4d t4dVar = (t4d) obj;
                if (i == 6) {
                    o61 o61Var = t4dVar.e0;
                    if (o61Var.e0) {
                        o61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 3:
                j5d j5dVar = (j5d) obj;
                if (i != 6) {
                    return false;
                }
                j5dVar.o0();
                return true;
            default:
                w5d w5dVar = (w5d) obj;
                EditText editText = w5dVar.a;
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
                if (!lowerCase.isEmpty() && w5dVar.b()) {
                    w5dVar.setError(false);
                    w5dVar.a();
                    Runnable runnable = w5dVar.r;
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
                    w5dVar.setError(false);
                    w5dVar.a();
                    Runnable runnable2 = w5dVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                w5dVar.setError(true);
                return true;
        }
    }
}
