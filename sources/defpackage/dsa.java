package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class dsa extends ki3 {
    public final esa a5;

    public dsa(esa esaVar, Context context, int i, cyb cybVar) {
        super(null, context, true, i, cybVar);
        this.a5 = esaVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        esa esaVar = this.a5;
        ArrayList arrayList = esaVar.f;
        wpa wpaVar = esaVar.s;
        if (wpaVar != null && wpaVar.getAdapter() == esaVar) {
            esaVar.s.getClass();
            int T = RecyclerView.T(this);
            if (T >= 0 && T < arrayList.size()) {
                return ((m2a) arrayList.get(T)).b;
            }
            return false;
        }
        return false;
    }
}
