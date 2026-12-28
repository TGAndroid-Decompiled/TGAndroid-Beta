package defpackage;

import android.text.TextUtils;
import org.telegram.ui.l;
public final class pu implements Runnable {
    public final byte a;
    public final l b;
    public final String c;

    public pu(l lVar, String str, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                wc wcVar = lVar.l0.f0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                wcVar.setText(str);
                wc wcVar2 = lVar.l0.f0;
                wcVar2.setSelection(wcVar2.getText().length());
                nm.J3(lVar.l0.f0);
                return;
            default:
                e21.o(lVar.P, str, false, null);
                return;
        }
    }
}
