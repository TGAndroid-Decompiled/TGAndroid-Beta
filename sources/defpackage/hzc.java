package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class hzc implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public hzc(Object obj, byte b) {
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
                nzc nzcVar = (nzc) obj;
                if (i == 6) {
                    o51 o51Var = nzcVar.e0;
                    if (o51Var.e0) {
                        o51Var.performClick();
                        return true;
                    }
                }
                return false;
            case 1:
                d0d d0dVar = (d0d) obj;
                if (i != 6) {
                    return false;
                }
                d0dVar.m0();
                return true;
            default:
                p0d p0dVar = (p0d) obj;
                EditText editText = p0dVar.a;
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
                if (!lowerCase.isEmpty() && p0dVar.b()) {
                    p0dVar.setError(false);
                    p0dVar.a();
                    Runnable runnable = p0dVar.r;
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
                    p0dVar.setError(false);
                    p0dVar.a();
                    Runnable runnable2 = p0dVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                p0dVar.setError(true);
                return true;
        }
    }
}
