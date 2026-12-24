package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class eu implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public eu(o oVar, String str, byte b) {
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
                cu0 cu0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                cu0Var.setText(str);
                cu0 cu0Var2 = oVar.i0.c0;
                cu0Var2.setSelection(cu0Var2.getText().length());
                bm.I3(oVar.i0.c0);
                return;
            default:
                s11.o(oVar.M, str, false, null);
                return;
        }
    }
}
