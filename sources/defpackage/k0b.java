package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class k0b extends am3 {
    public final l0b d5;

    public k0b(l0b l0bVar, Context context, int i, z6c z6cVar) {
        super(null, context, true, i, z6cVar);
        this.d5 = l0bVar;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        l0b l0bVar = this.d5;
        ArrayList arrayList = l0bVar.f;
        kya kyaVar = l0bVar.s;
        if (kyaVar != null && kyaVar.getAdapter() == l0bVar) {
            l0bVar.s.getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U < arrayList.size()) {
                return ((paa) arrayList.get(U)).b;
            }
            return false;
        }
        return false;
    }
}
