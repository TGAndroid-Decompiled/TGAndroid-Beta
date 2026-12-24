package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class uta extends ii3 {
    public final vta a5;

    public uta(vta vtaVar, Context context, int i, k0c k0cVar) {
        super(null, context, true, i, k0cVar);
        this.a5 = vtaVar;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        vta vtaVar = this.a5;
        ArrayList arrayList = vtaVar.f;
        tra traVar = vtaVar.s;
        if (traVar != null && traVar.getAdapter() == vtaVar) {
            vtaVar.s.getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U < arrayList.size()) {
                return ((g4a) arrayList.get(U)).b;
            }
            return false;
        }
        return false;
    }
}
