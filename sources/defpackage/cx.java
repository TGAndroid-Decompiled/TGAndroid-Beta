package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class cx extends URLSpan {
    public final byte a;
    public final dx b;

    public cx(dx dxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = dxVar;
    }

    @Override
    public final void onClick(View view) {
        nu nuVar;
        byte b = this.a;
        dx dxVar = this.b;
        switch (b) {
            case 0:
                o oVar = dxVar.c;
                String url = getURL();
                eb6 eb6Var = oVar.b;
                tw twVar = oVar.d;
                HashSet hashSet = o.d1;
                if (eb6Var == null) {
                    nuVar = null;
                } else {
                    nuVar = new nu(oVar, twVar, eb6Var);
                }
                oVar.O(url, null, nuVar);
                return;
            default:
                dxVar.c.O(getURL(), null, null);
                return;
        }
    }
}
