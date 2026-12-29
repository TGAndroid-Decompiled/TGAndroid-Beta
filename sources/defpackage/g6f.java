package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class g6f implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public g6f(Object obj, byte b) {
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
                i6f i6fVar = (i6f) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                i6fVar.K0();
                return true;
            case 1:
                bbf bbfVar = (bbf) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    nm.x1(bbfVar.O);
                }
                return false;
            case 2:
                quf qufVar = (quf) obj;
                if (i != 3) {
                    return false;
                }
                nm.x1(qufVar.b);
                return true;
            case 3:
                gvf gvfVar = (gvf) obj;
                if (i == 6) {
                    w61 w61Var = gvfVar.h0;
                    if (w61Var.h0) {
                        w61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 4:
                xvf xvfVar = (xvf) obj;
                if (i != 6) {
                    return false;
                }
                xvfVar.w0();
                return true;
            default:
                jwf jwfVar = (jwf) obj;
                EditText editText = jwfVar.a;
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
                if (!lowerCase.isEmpty() && jwfVar.b()) {
                    jwfVar.setError(false);
                    jwfVar.a();
                    Runnable runnable = jwfVar.r;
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
                    jwfVar.setError(false);
                    jwfVar.a();
                    Runnable runnable2 = jwfVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                jwfVar.setError(true);
                return true;
        }
    }
}
