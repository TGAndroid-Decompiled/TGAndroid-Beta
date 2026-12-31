package defpackage;

import android.text.TextUtils;
import org.telegram.ui.l;
public final class ru implements Runnable {
    public final byte a;
    public final l b;
    public final String c;

    public ru(l lVar, String str, byte b) {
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
                yc ycVar = lVar.l0.f0;
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                ycVar.setText(str);
                yc ycVar2 = lVar.l0.f0;
                ycVar2.setSelection(ycVar2.getText().length());
                pm.J3(lVar.l0.f0);
                return;
            default:
                j4h.o(lVar.P, str, false, null);
                return;
        }
    }
}
