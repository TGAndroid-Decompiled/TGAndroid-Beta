package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class oqa extends xh3 {
    public final pqa a5;

    public oqa(pqa pqaVar, Context context, int i, ewb ewbVar) {
        super(null, context, true, i, ewbVar);
        this.a5 = pqaVar;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        pqa pqaVar = this.a5;
        ArrayList arrayList = pqaVar.f;
        hoa hoaVar = pqaVar.s;
        if (hoaVar != null && hoaVar.getAdapter() == pqaVar) {
            pqaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((a1a) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
