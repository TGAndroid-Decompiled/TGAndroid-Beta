package defpackage;

import android.text.TextUtils;
import org.telegram.ui.o;
public final class gv implements Runnable {
    public final byte a;
    public final o b;
    public final String c;

    public gv(o oVar, String str, byte b) {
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
                ad adVar = oVar.l0.f0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                adVar.setText(str);
                ad adVar2 = oVar.l0.f0;
                adVar2.setSelection(adVar2.getText().length());
                cn.I3(oVar.l0.f0);
                return;
            default:
                m31.o(oVar.P, str, false, null);
                return;
        }
    }
}
