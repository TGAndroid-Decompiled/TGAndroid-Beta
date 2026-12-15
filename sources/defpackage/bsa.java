package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class bsa extends ki3 {
    public final csa a5;

    public bsa(csa csaVar, Context context, int i, ayb aybVar) {
        super(null, context, true, i, aybVar);
        this.a5 = csaVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        csa csaVar = this.a5;
        ArrayList arrayList = csaVar.f;
        upa upaVar = csaVar.s;
        if (upaVar != null && upaVar.getAdapter() == csaVar) {
            csaVar.s.getClass();
            int T = RecyclerView.T(this);
            if (T >= 0 && T < arrayList.size()) {
                return ((k2a) arrayList.get(T)).b;
            }
            return false;
        }
        return false;
    }
}
