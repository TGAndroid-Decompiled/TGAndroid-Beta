package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.l;
public final class ox extends URLSpan {
    public final byte a;
    public final px b;

    public ox(px pxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = pxVar;
    }

    @Override
    public final void onClick(View view) {
        fv fvVar;
        byte b = this.a;
        px pxVar = this.b;
        switch (b) {
            case 0:
                l lVar = pxVar.c;
                String url = getURL();
                ba6 ba6Var = lVar.b;
                gx gxVar = lVar.d;
                HashSet hashSet = l.g1;
                if (ba6Var == null) {
                    fvVar = null;
                } else {
                    fvVar = new fv(lVar, gxVar, ba6Var);
                }
                lVar.O(url, null, fvVar);
                return;
            default:
                pxVar.c.O(getURL(), null, null);
                return;
        }
    }
}
