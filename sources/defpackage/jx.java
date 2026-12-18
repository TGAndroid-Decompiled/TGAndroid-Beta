package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class jx extends URLSpan {
    public final byte a;
    public final kx b;

    public jx(kx kxVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = kxVar;
    }

    @Override
    public final void onClick(View view) {
        uu uuVar;
        byte b = this.a;
        kx kxVar = this.b;
        switch (b) {
            case 0:
                o oVar = kxVar.c;
                String url = getURL();
                ni6 ni6Var = oVar.b;
                ax axVar = oVar.d;
                HashSet hashSet = o.g1;
                if (ni6Var == null) {
                    uuVar = null;
                } else {
                    uuVar = new uu(oVar, axVar, ni6Var);
                }
                oVar.O(url, null, uuVar);
                return;
            default:
                kxVar.c.O(getURL(), null, null);
                return;
        }
    }
}
