package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class ckc implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public ckc(Object obj, byte b) {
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
                dkc dkcVar = (dkc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    am.w1(dkcVar.L);
                }
                return false;
            case 1:
                y1d y1dVar = (y1d) obj;
                if (i != 3) {
                    return false;
                }
                am.w1(y1dVar.b);
                return true;
            case 2:
                p2d p2dVar = (p2d) obj;
                if (i == 6) {
                    l61 l61Var = p2dVar.e0;
                    if (l61Var.e0) {
                        l61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 3:
                g3d g3dVar = (g3d) obj;
                if (i != 6) {
                    return false;
                }
                g3dVar.o0();
                return true;
            default:
                t3d t3dVar = (t3d) obj;
                EditText editText = t3dVar.a;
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
                if (!lowerCase.isEmpty() && t3dVar.b()) {
                    t3dVar.setError(false);
                    t3dVar.a();
                    Runnable runnable = t3dVar.r;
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
                    t3dVar.setError(false);
                    t3dVar.a();
                    Runnable runnable2 = t3dVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                t3dVar.setError(true);
                return true;
        }
    }
}
