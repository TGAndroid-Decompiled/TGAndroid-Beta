package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class jw extends URLSpan {
    public final byte a;
    public final kw b;

    public jw(kw kwVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = kwVar;
    }

    @Override
    public final void onClick(View view) {
        ut utVar;
        byte b = this.a;
        kw kwVar = this.b;
        switch (b) {
            case 0:
                o oVar = kwVar.c;
                String url = getURL();
                u96 u96Var = oVar.b;
                aw awVar = oVar.d;
                HashSet hashSet = o.d1;
                if (u96Var == null) {
                    utVar = null;
                } else {
                    utVar = new ut(oVar, awVar, u96Var);
                }
                oVar.O(url, null, utVar);
                return;
            default:
                kwVar.c.O(getURL(), null, null);
                return;
        }
    }
}
