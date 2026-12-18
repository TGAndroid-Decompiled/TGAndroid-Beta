package defpackage;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;
public final class dvc implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public dvc(Object obj, byte b) {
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
                evc evcVar = (evc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cm.w1(evcVar.O);
                }
                return false;
            case 1:
                ped pedVar = (ped) obj;
                if (i != 3) {
                    return false;
                }
                cm.w1(pedVar.b);
                return true;
            case 2:
                ffd ffdVar = (ffd) obj;
                if (i == 6) {
                    f71 f71Var = ffdVar.h0;
                    if (f71Var.h0) {
                        f71Var.performClick();
                        return true;
                    }
                }
                return false;
            case 3:
                vfd vfdVar = (vfd) obj;
                if (i != 6) {
                    return false;
                }
                vfdVar.u0();
                return true;
            default:
                igd igdVar = (igd) obj;
                EditText editText = igdVar.a;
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
                if (!lowerCase.isEmpty() && igdVar.b()) {
                    igdVar.setError(false);
                    igdVar.a();
                    Runnable runnable = igdVar.r;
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
                    igdVar.setError(false);
                    igdVar.a();
                    Runnable runnable2 = igdVar.r;
                    if (runnable2 == null) {
                        return true;
                    }
                    editText.post(runnable2);
                    return true;
                }
                igdVar.setError(true);
                return true;
        }
    }
}
