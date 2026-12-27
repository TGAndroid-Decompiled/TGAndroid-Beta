package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class c1b extends vl3 {
    public final d1b e5;

    public c1b(d1b d1bVar, Context context, int i, krd krdVar) {
        super(null, context, true, i, krdVar);
        this.e5 = d1bVar;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        d1b d1bVar = this.e5;
        ArrayList arrayList = d1bVar.f;
        bza bzaVar = d1bVar.s;
        if (bzaVar != null && bzaVar.getAdapter() == d1bVar) {
            d1bVar.s.getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U < arrayList.size()) {
                return ((hba) arrayList.get(U)).b;
            }
            return false;
        }
        return false;
    }
}
