package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class asa extends ki3 {
    public final bsa a5;

    public asa(bsa bsaVar, Context context, int i, yxb yxbVar) {
        super(null, context, true, i, yxbVar);
        this.a5 = bsaVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        bsa bsaVar = this.a5;
        ArrayList arrayList = bsaVar.f;
        tpa tpaVar = bsaVar.s;
        if (tpaVar != null && tpaVar.getAdapter() == bsaVar) {
            bsaVar.s.getClass();
            int T = RecyclerView.T(this);
            if (T >= 0 && T < arrayList.size()) {
                return ((j2a) arrayList.get(T)).b;
            }
            return false;
        }
        return false;
    }
}
