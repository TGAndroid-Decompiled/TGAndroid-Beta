package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class gx extends URLSpan {
    public final byte a;
    public final hx b;

    public gx(hx hxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = hxVar;
    }

    @Override
    public final void onClick(View view) {
        ru ruVar;
        byte b = this.a;
        hx hxVar = this.b;
        switch (b) {
            case 0:
                o oVar = hxVar.c;
                String url = getURL();
                ic6 ic6Var = oVar.b;
                xw xwVar = oVar.d;
                HashSet hashSet = o.d1;
                if (ic6Var == null) {
                    ruVar = null;
                } else {
                    ruVar = new ru(oVar, xwVar, ic6Var);
                }
                oVar.O(url, null, ruVar);
                return;
            default:
                hxVar.c.O(getURL(), null, null);
                return;
        }
    }
}
