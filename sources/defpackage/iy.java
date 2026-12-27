package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class iy extends URLSpan {
    public final byte a;
    public final jy b;

    public iy(jy jyVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = jyVar;
    }

    @Override
    public final void onClick(View view) {
        sv svVar;
        byte b = this.a;
        jy jyVar = this.b;
        switch (b) {
            case 0:
                o oVar = jyVar.c;
                String url = getURL();
                qj6 qj6Var = oVar.b;
                yx yxVar = oVar.d;
                HashSet hashSet = o.g1;
                if (qj6Var == null) {
                    svVar = null;
                } else {
                    svVar = new sv(oVar, yxVar, qj6Var);
                }
                oVar.O(url, null, svVar);
                return;
            default:
                jyVar.c.O(getURL(), null, null);
                return;
        }
    }
}
