package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class hx extends URLSpan {
    public final byte a;
    public final ix b;

    public hx(ix ixVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = ixVar;
    }

    @Override
    public final void onClick(View view) {
        su suVar;
        byte b = this.a;
        ix ixVar = this.b;
        switch (b) {
            case 0:
                o oVar = ixVar.c;
                String url = getURL();
                jc6 jc6Var = oVar.b;
                yw ywVar = oVar.d;
                HashSet hashSet = o.d1;
                if (jc6Var == null) {
                    suVar = null;
                } else {
                    suVar = new su(oVar, ywVar, jc6Var);
                }
                oVar.O(url, null, suVar);
                return;
            default:
                ixVar.c.O(getURL(), null, null);
                return;
        }
    }
}
