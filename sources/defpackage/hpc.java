package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class hpc implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public hpc(Object obj, byte b) {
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
                ipc ipcVar = (ipc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(ipcVar.L);
                }
                return false;
            case 1:
                m7d m7dVar = (m7d) obj;
                if (i != 3) {
                    return false;
                }
                bm.x1(m7dVar.b);
                return true;
            case 2:
                e8d e8dVar = (e8d) obj;
                if (i == 6) {
                    l61 l61Var = e8dVar.e0;
                    if (l61Var.e0) {
                        l61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 3:
                u8d u8dVar = (u8d) obj;
                if (i != 6) {
                    return false;
                }
                u8dVar.p0();
                return true;
            default:
                h9d h9dVar = (h9d) obj;
                EditText editText = h9dVar.a;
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
                if (!lowerCase.isEmpty() && h9dVar.b()) {
                    h9dVar.setError(false);
                    h9dVar.a();
                    Runnable runnable = h9dVar.r;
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
                    h9dVar.setError(false);
                    h9dVar.a();
                    Runnable runnable2 = h9dVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                h9dVar.setError(true);
                return true;
        }
    }
}
