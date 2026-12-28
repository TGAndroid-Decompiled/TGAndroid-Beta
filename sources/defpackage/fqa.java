package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class fqa extends xi3 {
    public final gqa e5;

    public fqa(gqa gqaVar, Context context, int i, wie wieVar) {
        super(null, context, true, i, wieVar);
        this.e5 = gqaVar;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        gqa gqaVar = this.e5;
        ArrayList arrayList = gqaVar.f;
        roa roaVar = gqaVar.s;
        if (roaVar != null && roaVar.getAdapter() == gqaVar) {
            gqaVar.s.getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U < arrayList.size()) {
                return ((r1a) arrayList.get(U)).b;
            }
            return false;
        }
        return false;
    }
}
