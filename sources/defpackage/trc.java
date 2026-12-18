package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class trc implements yvc {
    public final byte a;

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                return;
            default:
                View view = (View) obj;
                if (view instanceof djc) {
                    ((djc) view).a(true);
                    return;
                }
                return;
        }
    }
}
