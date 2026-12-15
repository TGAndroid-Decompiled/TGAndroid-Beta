package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class ejc implements cnc {
    public final byte a;

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                return;
            default:
                View view = (View) obj;
                if (view instanceof uac) {
                    ((uac) view).a(true);
                    return;
                }
                return;
        }
    }
}
