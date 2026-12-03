package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class st implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public st(o oVar, String str, byte b) {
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
                wt0 wt0Var = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                wt0Var.setText(str);
                wt0 wt0Var2 = oVar.i0.c0;
                wt0Var2.setSelection(wt0Var2.getText().length());
                pl.G3(oVar.i0.c0);
                return;
            default:
                l11.o(oVar.M, str, false, null);
                return;
        }
    }
}
