package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class k1b extends cm3 {
    public final l1b d5;

    public k1b(l1b l1bVar, Context context, int i, h8c h8cVar) {
        super(null, context, true, i, h8cVar);
        this.d5 = l1bVar;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        l1b l1bVar = this.d5;
        ArrayList arrayList = l1bVar.f;
        kza kzaVar = l1bVar.s;
        if (kzaVar != null && kzaVar.getAdapter() == l1bVar) {
            l1bVar.s.getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U < arrayList.size()) {
                return ((pba) arrayList.get(U)).b;
            }
            return false;
        }
        return false;
    }
}
