package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class fla extends hh3 {
    public final gla e5;

    public fla(gla glaVar, Context context, int i, wue wueVar) {
        super(null, context, true, i, wueVar);
        this.e5 = glaVar;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        gla glaVar = this.e5;
        ArrayList arrayList = glaVar.f;
        yja yjaVar = glaVar.s;
        if (yjaVar != null && yjaVar.getAdapter() == glaVar) {
            glaVar.s.getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U < arrayList.size()) {
                return ((ox9) arrayList.get(U)).b;
            }
            return false;
        }
        return false;
    }
}
