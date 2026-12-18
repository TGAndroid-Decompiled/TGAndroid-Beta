package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class gu implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public gu(o oVar, String str, byte b) {
        this.a = b;
        this.b = oVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        o oVar = this.b;
        switch (b) {
            case 0:
                uu0 uu0Var = oVar.l0.f0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                uu0Var.setText(str);
                uu0 uu0Var2 = oVar.l0.f0;
                uu0Var2.setSelection(uu0Var2.getText().length());
                cm.H3(oVar.l0.f0);
                return;
            default:
                l21.o(oVar.P, str, false, null);
                return;
        }
    }
}
