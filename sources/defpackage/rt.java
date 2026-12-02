package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class rt implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public rt(o oVar, String str, byte b) {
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
                vt0 vt0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                vt0Var.setText(str);
                vt0 vt0Var2 = oVar.i0.c0;
                vt0Var2.setSelection(vt0Var2.getText().length());
                ol.F3(oVar.i0.c0);
                return;
            default:
                k11.o(oVar.M, str, false, null);
                return;
        }
    }
}
