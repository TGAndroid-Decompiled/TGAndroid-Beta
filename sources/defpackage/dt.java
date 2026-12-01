package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class dt implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public dt(o oVar, String str, byte b) {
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
                jt0 jt0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                jt0Var.setText(str);
                jt0 jt0Var2 = oVar.i0.c0;
                jt0Var2.setSelection(jt0Var2.getText().length());
                gl.F3(oVar.i0.c0);
                return;
            default:
                y01.o(oVar.M, str, false, null);
                return;
        }
    }
}
