package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class fu implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public fu(o oVar, String str, byte b) {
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
                wc wcVar = oVar.i0.c0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                wcVar.setText(str);
                wc wcVar2 = oVar.i0.c0;
                wcVar2.setSelection(wcVar2.getText().length());
                hm.E3(oVar.i0.c0);
                return;
            default:
                m11.o(oVar.M, str, false, null);
                return;
        }
    }
}
