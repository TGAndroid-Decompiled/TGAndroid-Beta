package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class slc implements cqc {
    public final byte a;

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                return;
            default:
                View view = (View) obj;
                if (view instanceof jdc) {
                    ((jdc) view).a(true);
                    return;
                }
                return;
        }
    }
}
