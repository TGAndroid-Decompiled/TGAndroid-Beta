package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class cla extends xf3 {
    public final dla b5;

    public cla(dla dlaVar, Context context) {
        super(context, true);
        this.b5 = dlaVar;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        dla dlaVar = this.b5;
        ArrayList arrayList = dlaVar.f;
        xia xiaVar = dlaVar.s;
        if (xiaVar != null && xiaVar.getAdapter() == dlaVar) {
            dlaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((vv9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
