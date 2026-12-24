package defpackage;

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;
public final class ky extends URLSpan {
    public final byte a;
    public final ly b;

    public ky(ly lyVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = lyVar;
    }

    @Override
    public final void onClick(View view) {
        uv uvVar;
        byte b = this.a;
        ly lyVar = this.b;
        switch (b) {
            case 0:
                o oVar = lyVar.c;
                String url = getURL();
                wj6 wj6Var = oVar.b;
                ay ayVar = oVar.d;
                HashSet hashSet = o.g1;
                if (wj6Var == null) {
                    uvVar = null;
                } else {
                    uvVar = new uv(oVar, ayVar, wj6Var);
                }
                oVar.O(url, null, uvVar);
                return;
            default:
                lyVar.c.O(getURL(), null, null);
                return;
        }
    }
}
