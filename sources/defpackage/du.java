package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class du implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public du(o oVar, String str, byte b) {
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
                gu0 gu0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                gu0Var.setText(str);
                gu0 gu0Var2 = oVar.i0.c0;
                gu0Var2.setSelection(gu0Var2.getText().length());
                bm.H3(oVar.i0.c0);
                return;
            default:
                v11.o(oVar.M, str, false, null);
                return;
        }
    }
}
