package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.l;
public final class sx extends URLSpan {
    public final byte a;
    public final tx b;

    public sx(tx txVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = txVar;
    }

    @Override
    public final void onClick(View view) {
        ev evVar;
        byte b = this.a;
        tx txVar = this.b;
        switch (b) {
            case 0:
                l lVar = txVar.c;
                String url = getURL();
                pd6 pd6Var = lVar.b;
                kx kxVar = lVar.d;
                HashSet hashSet = l.g1;
                if (pd6Var == null) {
                    evVar = null;
                } else {
                    evVar = new ev(lVar, kxVar, pd6Var);
                }
                lVar.O(url, null, evVar);
                return;
            default:
                txVar.c.O(getURL(), null, null);
                return;
        }
    }
}
